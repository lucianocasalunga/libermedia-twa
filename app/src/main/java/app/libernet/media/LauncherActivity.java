/*
 * Copyright 2020 Google Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package app.libernet.media;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.core.view.WindowCompat;

public class LauncherActivity
        extends com.google.androidbrowserhelper.trusted.LauncherActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        super.onCreate(savedInstanceState);
    }

    @Override
    protected Uri getLaunchingUrl() {
        Intent intent = getIntent();
        String action = intent != null ? intent.getAction() : null;

        if (Intent.ACTION_SEND.equals(action) || Intent.ACTION_SEND_MULTIPLE.equals(action)) {
            String text = intent.getStringExtra(Intent.EXTRA_TEXT);
            String title = intent.getStringExtra(Intent.EXTRA_SUBJECT);
            String type = intent.getType();

            StringBuilder url = new StringBuilder("https://media.libernet.app/share-target");
            boolean first = true;

            if (title != null && !title.isEmpty()) {
                url.append("?title=").append(Uri.encode(title));
                first = false;
            }
            if (text != null && !text.isEmpty()) {
                url.append(first ? "?" : "&").append("text=").append(Uri.encode(text));
                first = false;
            }
            // Para compartilhamento de arquivos (image/*, video/*): abre a tela de upload
            if (first && type != null && (type.startsWith("image/") || type.startsWith("video/"))) {
                url.append("?from=file&type=").append(Uri.encode(type));
            }

            return Uri.parse(url.toString());
        }

        return super.getLaunchingUrl();
    }
}
