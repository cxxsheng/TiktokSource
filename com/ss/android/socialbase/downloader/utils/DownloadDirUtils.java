package com.ss.android.socialbase.downloader.utils;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import java.io.File;

/* loaded from: classes35.dex */
public class DownloadDirUtils {
    public static final long CALL_TIME;
    public static final String EXTERNAL_DOWNLOAD_DIRECTORY;
    public static String EXT_PUBLIC_DIR = "ByteDownload";
    public static String FAST_TEMP_PATH;
    public static volatile File dataDir;
    public static volatile File externalCacheDir;
    public static volatile File externalFilesDir;
    public static volatile File externalStorageDirectory;
    public static volatile File externalStoragePublicDirectory;
    public static volatile File filesDir;
    public static volatile Boolean isExternalStorageLegacy;
    public static volatile File obbDir;

    public static String getExternalRelativePath() {
        return EXTERNAL_DOWNLOAD_DIRECTORY;
    }

    public static Uri getRootContentUri() {
        return MediaStore.Files.getContentUri("external");
    }

    public static String getDefaultDataPath() {
        File filesDir2;
        Context appContext = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext();
        if (appContext != null && (filesDir2 = getFilesDir(appContext, false)) != null) {
            return filesDir2.getAbsolutePath();
        }
        return null;
    }

    public static String getDownloadPath() {
        return getValidDownloadPath(Downloader.getInstance(((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext()).getGlobalSaveDir());
    }

    public static String getDownloadTempPath() {
        return getValidDownloadPath(Downloader.getInstance(((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext()).getGlobalSaveTempDir());
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Environment.DIRECTORY_DOWNLOADS);
        sb.append(File.separator);
        sb.append(EXT_PUBLIC_DIR);
        EXTERNAL_DOWNLOAD_DIRECTORY = StringBuilderCache.release(sb);
        CALL_TIME = SystemClock.uptimeMillis();
        FAST_TEMP_PATH = null;
        externalCacheDir = null;
        obbDir = null;
        filesDir = null;
        externalFilesDir = null;
        externalStorageDirectory = null;
        dataDir = null;
        externalStoragePublicDirectory = null;
        isExternalStorageLegacy = null;
    }

    public static String getDefaultExtPrivatePath() {
        try {
            Context appContext = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext();
            if (appContext != null) {
                return getExternalFilesDir(appContext, false).getAbsolutePath();
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadDirUtils", "getDefaultExtPrivatePath", "java/lang/Exception", ProfileManager.VERSION);
            Logger.globalError("DownloadDirUtils", "getDefaultExtPrivatePath", "Error:" + e);
            return null;
        }
    }

    public static String getExtPublicDownloadPath() {
        try {
            return getExternalStoragePublicDirectory(false).getAbsolutePath();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadDirUtils", "getExtPublicDownloadPath", "java/lang/Exception", ProfileManager.VERSION);
            Logger.globalError("DownloadDirUtils", "getExtPublicDownloadPath", "Error:" + e);
            return null;
        }
    }

    public static String getGlobalSavePath() {
        try {
            File globalSaveDir = Downloader.getInstance(((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext()).getGlobalSaveDir();
            if (globalSaveDir != null) {
                return globalSaveDir.getAbsolutePath();
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadDirUtils", "getGlobalSavePath", "java/lang/Exception", ProfileManager.VERSION);
            Logger.globalError("DownloadDirUtils", "getGlobalSavePath", "Error:" + e);
            return null;
        }
    }

    public static String getDefaultExtPublicPath() {
        try {
            return getExternalStorageDirectory(false).getPath() + File.separator + DownloadSetting.obtainGlobal().optString("default_save_dir_name", EXT_PUBLIC_DIR);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadDirUtils", "getDefaultExtPublicPath", "java/lang/Exception", ProfileManager.VERSION);
            Logger.globalError("DownloadDirUtils", "getDefaultExtPublicPath", "Error:" + e);
            return null;
        }
    }

    public static String getDownloadFastTempPath() {
        String str = FAST_TEMP_PATH;
        if (str != null) {
            return str;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(getFilesDir(((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext(), false));
            String str2 = File.separator;
            sb.append(str2);
            sb.append("download");
            sb.append(str2);
            sb.append("temp_fast_download");
            sb.append(str2);
            sb.append(CALL_TIME);
            String string = sb.toString();
            FAST_TEMP_PATH = string;
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadDirUtils", "getDownloadFastTempPath", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.globalError("DownloadDirUtils", "getDownloadFastTempPath", "Error:" + th);
            return null;
        }
    }

    public static void forceLoadStoragePathCache(Context context) {
        getExternalCacheDir(context, true);
        getObbDirStr(context, true);
        getFilesDir(context, true);
        getExternalFilesDir(context, true);
        getExternalStorageDirectory(true);
        getDataDirectory(true);
        getExternalStoragePublicDirectory(true);
        isExternalStorageLegacy(true);
    }

    public static File getDataDirectory(boolean z) {
        if (dataDir != null && !z) {
            return dataDir;
        }
        try {
            dataDir = Environment.getDataDirectory();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadDirUtils", "getDataDirectory", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadDirUtils", "getDataDirectory", "Error:" + th);
        }
        return dataDir;
    }

    public static File getExternalStorageDirectory(boolean z) {
        if (externalStorageDirectory != null && !z) {
            return externalStorageDirectory;
        }
        try {
            externalStorageDirectory = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadDirUtils", "getExternalStorageDirectory", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadDirUtils", "getExternalStorageDirectory", "Error:" + th);
        }
        return externalStorageDirectory;
    }

    public static File getExternalStoragePublicDirectory(boolean z) {
        if (externalStoragePublicDirectory != null && !z) {
            return externalStoragePublicDirectory;
        }
        try {
            externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadDirUtils", "getExternalStoragePublicDirectory", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadDirUtils", "getExternalStoragePublicDirectory", "Error:" + th);
        }
        return externalStoragePublicDirectory;
    }

    public static boolean isValidDirectory(File file) {
        if (file == null) {
            return false;
        }
        try {
            if (!file.exists() && !file.mkdirs()) {
                return false;
            }
            if (!file.isDirectory()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadDirUtils", "isValidDirectory", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static String getValidDownloadPath(File file) {
        Context appContext = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext();
        if (isValidDirectory(file)) {
            return file.getAbsolutePath();
        }
        if (appContext == null) {
            Logger.globalError("DownloadDirUtils", "getValidDownloadPath", "Context is null");
            return null;
        }
        if (DownloadSetting.obtainGlobal().optInt("fix_save_external_dir") > 0) {
            return getDefaultDataPath();
        }
        File externalFilesDir2 = getExternalFilesDir(appContext, false);
        if (isValidDirectory(externalFilesDir2)) {
            return externalFilesDir2.getAbsolutePath();
        }
        return getDefaultDataPath();
    }

    public static boolean isExternalStorageLegacy(boolean z) {
        if (isExternalStorageLegacy != null && !z) {
            return isExternalStorageLegacy.booleanValue();
        }
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                isExternalStorageLegacy = Boolean.valueOf(Environment.isExternalStorageLegacy());
            } else {
                isExternalStorageLegacy = Boolean.FALSE;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadDirUtils", "isExternalStorageLegacy", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadDirUtils", "isExternalStorageLegacy", "Error:" + th);
        }
        return isExternalStorageLegacy.booleanValue();
    }

    public static boolean isSavePathSecurity(String str) {
        Context appContext = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext();
        if (appContext != null && !TextUtils.isEmpty(str)) {
            try {
                File dataDirectory = getDataDirectory(false);
                if (dataDirectory != null && str.startsWith(dataDirectory.getAbsolutePath())) {
                    return true;
                }
                File externalCacheDir2 = getExternalCacheDir(appContext, false);
                if (externalCacheDir2 != null) {
                    if (str.startsWith(externalCacheDir2.getParent())) {
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadDirUtils", "isSavePathSecurity", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                Logger.globalError("DownloadDirUtils", "isSavePathSecurity", "Error:" + e);
            }
        }
        return false;
    }

    public static File getExternalCacheDir(Context context, boolean z) {
        if (externalCacheDir != null && !z) {
            return externalCacheDir;
        }
        try {
            externalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadDirUtils", "gext2cadir", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadDirUtils", "getExternalCacheDir", "Error:" + th);
        }
        return externalCacheDir;
    }

    public static File getExternalFilesDir(Context context, boolean z) {
        if (externalFilesDir != null && !z) {
            return externalFilesDir;
        }
        try {
            externalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, Environment.DIRECTORY_DOWNLOADS);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadDirUtils", "getExternalFilesDir", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadDirUtils", "getExternalFilesDir", "Error:" + th);
        }
        return externalFilesDir;
    }

    public static File getFilesDir(Context context, boolean z) {
        if (filesDir != null && !z) {
            return filesDir;
        }
        try {
            filesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadDirUtils", "gfil3dir", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadDirUtils", "getFilesDir", "Error:" + th);
        }
        return filesDir;
    }

    public static File getObbDirStr(Context context, boolean z) {
        if (obbDir != null && !z) {
            return obbDir;
        }
        try {
            obbDir = context.getObbDir();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.DownloadDirUtils", "getObbDirStr", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadDirUtils", "getObbDirStr", "Error:" + th);
        }
        return obbDir;
    }
}
