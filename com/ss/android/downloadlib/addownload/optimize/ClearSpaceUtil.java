package com.ss.android.downloadlib.addownload.optimize;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/* loaded from: classes35.dex */
public class ClearSpaceUtil {
    public static void clearCompleteApk() {
        List<DownloadInfo> successedDownloadInfosWithMimeType = Downloader.getInstance(GlobalInfo.getContext()).getSuccessedDownloadInfosWithMimeType("application/vnd.android.package-archive");
        if (successedDownloadInfosWithMimeType != null && !successedDownloadInfosWithMimeType.isEmpty()) {
            for (int i = 0; i < successedDownloadInfosWithMimeType.size(); i++) {
                DownloadInfo downloadInfo = successedDownloadInfosWithMimeType.get(i);
                if (downloadInfo != null && !TextUtils.isEmpty(downloadInfo.getTargetFilePath())) {
                    File file = new File(downloadInfo.getTargetFilePath());
                    if (file.exists()) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - file.lastModified();
                        long jOptInt = DownloadSetting.obtain(downloadInfo.getId()).optInt("download_complete_file_expire_hours", 0) * 3600000;
                        if (jOptInt <= 0) {
                            jOptInt = 604800000;
                        }
                        if (jCurrentTimeMillis >= jOptInt || ToolUtils.isApkInstalled(GlobalInfo.getContext(), downloadInfo.getTargetFilePath())) {
                            deleteFile(file);
                        }
                    }
                }
            }
        }
    }

    public static void clearUnCompleteApk() {
        List<DownloadInfo> unCompletedDownloadAppInfos = AppDownloader.getInstance().getUnCompletedDownloadAppInfos(GlobalInfo.getContext());
        if (unCompletedDownloadAppInfos != null && unCompletedDownloadAppInfos.size() > 0) {
            for (int i = 0; i < unCompletedDownloadAppInfos.size(); i++) {
                DownloadInfo downloadInfo = unCompletedDownloadAppInfos.get(i);
                File file = new File(downloadInfo.getTempPath(), downloadInfo.getTempName());
                long jLastModified = file.lastModified();
                long jOptInt = DownloadSetting.obtain(downloadInfo.getId()).optInt("download_file_expire_hours", 0) * 3600000;
                if (jOptInt <= 0) {
                    jOptInt = 604800000;
                }
                if (file.isFile() && file.exists() && System.currentTimeMillis() - jLastModified >= jOptInt) {
                    deleteFile(file);
                    Downloader.getInstance(GlobalInfo.getContext()).clearDownloadData(downloadInfo.getId());
                }
            }
        }
    }

    public static void clearAppCacheDir(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        if (context != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context)) != null) {
            try {
                deletePath(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.opt.ClearSpaceUtil", "clearAppCacheDir", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void deleteFile(File file) throws IOException {
        FileOutputStream fileOutputStream;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(ProfileManager.VERSION.getBytes());
                    fileOutputStream.close();
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.opt.ClearSpaceUtil", "delfi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.dow1.add1.opt.ClearSpaceUtil", "delfi", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } catch (Throwable th) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                        throw th;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.dow1.add1.opt.ClearSpaceUtil", "delfi", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            fileOutputStream = null;
        } catch (Throwable th2) {
            throw th2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static void deletePath(String str) {
        String strRelease;
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        if (file.isFile()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return;
        }
        String[] list = file.list();
        if (list == null) {
            return;
        }
        for (String str2 : list) {
            if (str2 != null) {
                String str3 = File.separator;
                if (str.endsWith(str3)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(str2);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(str3);
                    sb2.append(str2);
                    strRelease = StringBuilderCache.release(sb2);
                }
                File file2 = new File(strRelease);
                if (file2.isFile()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
                if (file2.isDirectory()) {
                    deletePath(strRelease);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }
}
