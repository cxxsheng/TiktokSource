package com.ss.android.ugc.aweme.lancet.ipc;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import java.io.File;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class FileDirLancet {
    public static File cacheDir = null;
    public static File externalCacheDir = null;
    public static File externalFilesDir = null;
    public static File externalStorageDirectory = null;
    public static int externalStorageEmulated = -1;
    public static String externalStorageState;
    public static File filesDir;

    public static File getExternalStorageDirectory() {
        String absolutePath = null;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            externalStorageDirectory = null;
            return (File) Origin.call();
        }
        if (!IPCOpt.isExternalStorageCacheAvailable()) {
            externalStorageDirectory = null;
            return (File) Origin.call();
        }
        if (externalStorageDirectory != null && IPCOpt.optExternalStorage()) {
            if (IPCOpt.needCheck()) {
                File file = (File) Origin.call();
                if (file != null) {
                    absolutePath = file.getAbsolutePath();
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, externalStorageDirectory.getAbsolutePath());
            }
            return externalStorageDirectory;
        }
        File file2 = (File) Origin.call();
        externalStorageDirectory = file2;
        return file2;
    }

    public static String getExternalStorageState() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            externalStorageState = "";
            return (String) Origin.call();
        }
        if (!IPCOpt.isExternalStorageCacheAvailable()) {
            externalStorageState = "";
            return (String) Origin.call();
        }
        if (TextUtils.isEmpty(externalStorageState) || externalStorageState != "mounted" || !IPCOpt.optExternalStorage()) {
            externalStorageState = (String) Origin.call();
        }
        return externalStorageState;
    }

    public static boolean isExternalStorageEmulated() {
        int i = -1;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            externalStorageEmulated = -1;
            return ((Boolean) Origin.call()).booleanValue();
        }
        if (!IPCOpt.isExternalStorageCacheAvailable()) {
            externalStorageEmulated = -1;
            return ((Boolean) Origin.call()).booleanValue();
        }
        if (externalStorageEmulated == -1 || !IPCOpt.optExternalStorage()) {
            if (((Boolean) Origin.call()).booleanValue()) {
                i = 1;
            }
            externalStorageEmulated = i;
        }
        if (externalStorageEmulated > 0) {
            return true;
        }
        return false;
    }

    public File getCacheDir() {
        String absolutePath;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File file = (File) Origin.call();
            cacheDir = file;
            return file;
        }
        if (cacheDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File file2 = (File) Origin.call();
                if (file2 != null) {
                    absolutePath = file2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, cacheDir.getAbsolutePath());
            }
            return cacheDir;
        }
        File file3 = (File) Origin.call();
        cacheDir = file3;
        return file3;
    }

    public File getExternalCacheDir() {
        String absolutePath;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File file = (File) Origin.call();
            externalCacheDir = file;
            return file;
        }
        if (externalCacheDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File file2 = (File) Origin.call();
                if (file2 != null) {
                    absolutePath = file2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, externalCacheDir.getAbsolutePath());
            }
            return externalCacheDir;
        }
        File file3 = (File) Origin.call();
        externalCacheDir = file3;
        return file3;
    }

    public File getFilesDir() {
        String absolutePath;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File file = (File) Origin.call();
            filesDir = file;
            return file;
        }
        if (filesDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File file2 = (File) Origin.call();
                if (file2 != null) {
                    absolutePath = file2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, filesDir.getAbsolutePath());
            }
            return filesDir;
        }
        File file3 = (File) Origin.call();
        filesDir = file3;
        return file3;
    }

    public File getExternalFilesDir(String str) {
        String absolutePath;
        if (!TextUtils.isEmpty(str)) {
            return (File) Origin.call();
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            File file = (File) Origin.call();
            externalFilesDir = file;
            return file;
        }
        if (externalFilesDir != null && IPCOpt.optDir()) {
            if (IPCOpt.needCheck()) {
                File file2 = (File) Origin.call();
                if (file2 != null) {
                    absolutePath = file2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                IPCOpt.compareOpt("sm_dir", absolutePath, externalFilesDir.getAbsolutePath());
            }
            return externalFilesDir;
        }
        File file3 = (File) Origin.call();
        externalFilesDir = file3;
        return file3;
    }
}
