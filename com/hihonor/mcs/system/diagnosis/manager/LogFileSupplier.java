package com.hihonor.mcs.system.diagnosis.manager;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Paths;

/* loaded from: classes3.dex */
public class LogFileSupplier {
    public static void fetchLogFile(Context context, Uri uri, File file) throws IOException {
        if (context == null || uri == null || file == null || TextUtils.isEmpty(uri.getScheme())) {
            return;
        }
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                Files.copy(inputStreamOpenInputStream, Paths.get(file.toString(), new String[0]), new CopyOption[0]);
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
            } finally {
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
