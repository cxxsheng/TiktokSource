package com.ss.android.downloadlib.utils;

import java.io.File;

/* loaded from: classes6.dex */
public class FileUtils {
    public static long getLastModifiedTime(File file) {
        if (file != null && file.exists()) {
            return getLastModifiedTime(file, file.lastModified(), 0);
        }
        return 0L;
    }

    public static long getLastModifiedTime(File file, long j, int i) {
        File[] fileArrListFiles;
        if (file != null && file.exists()) {
            j = Math.max(j, file.lastModified());
            int i2 = i + 1;
            if (i2 >= 50) {
                return j;
            }
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    j = Math.max(j, getLastModifiedTime(file2, j, i2));
                }
            }
        }
        return j;
    }
}
