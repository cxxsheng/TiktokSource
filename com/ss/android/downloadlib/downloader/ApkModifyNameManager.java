package com.ss.android.downloadlib.downloader;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.util.package_info.PackageInfoUtils;
import com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.io.File;

/* loaded from: classes35.dex */
public class ApkModifyNameManager implements IDownloadCompleteHandler {
    /* renamed from: com_ss_android_downloadlib_downloader_ApkModifyNameManager_-1082224496_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m771x8abf3433(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1082224496);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    /* renamed from: com_ss_android_downloadlib_downloader_ApkModifyNameManager_-1082224496_android_media_MediaScannerConnection_scanFile, reason: not valid java name */
    public static void m772x602c465d(Context context, String[] strArr, String[] strArr2, MediaScannerConnection.OnScanCompletedListener onScanCompletedListener) {
        if (HeliosOptimize.shouldSkip(104400, MediaScannerConnection.class)) {
            MediaScannerConnection.scanFile(context, strArr, strArr2, onScanCompletedListener);
            return;
        }
        Object[] objArr = {context, strArr, strArr2, onScanCompletedListener};
        if (HeliosOptimize.shouldSkip(104400, MediaScannerConnection.class, objArr)) {
            MediaScannerConnection.scanFile(context, strArr, strArr2, onScanCompletedListener);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Context;[Ljava/lang/String;[Ljava/lang/String;Landroid/media/MediaScannerConnection$OnScanCompletedListener;)V");
        extraInfo.setHashTokenValue(-1082224496);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(104400, "android/media/MediaScannerConnection", "scanFile", MediaScannerConnection.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        MediaScannerConnection.scanFile(context, strArr, strArr2, onScanCompletedListener);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler
    public void handle(DownloadInfo downloadInfo) {
        if (downloadInfo != null && renameApk(downloadInfo)) {
            setContentUri(GlobalInfo.getContext(), downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler
    public boolean needHandle(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            return DownloadSettingUtils.shouldModifyApkName(DownloadSetting.obtain(downloadInfo.getId()));
        }
        return false;
    }

    private boolean renameApk(DownloadInfo downloadInfo) {
        DownloadFile downloadFile = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
        String appNameByPackageInfo = PackageInfoUtils.getAppNameByPackageInfo(GlobalInfo.getContext(), AppDownloadUtils.getPackageInfo(downloadInfo, downloadFile.getFile()), downloadFile.getAbsolutePath());
        if (TextUtils.isEmpty(appNameByPackageInfo)) {
            appNameByPackageInfo = downloadInfo.getName();
        }
        boolean zRenameTo = false;
        if (!TextUtils.isEmpty(appNameByPackageInfo)) {
            if (!appNameByPackageInfo.endsWith(".apk")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(appNameByPackageInfo);
                sb.append(".apk");
                appNameByPackageInfo = StringBuilderCache.release(sb);
            }
            if (appNameByPackageInfo.equals(downloadInfo.getName())) {
                return true;
            }
            if (DownloadFileUtils.isMediaUri(downloadInfo.getSavePath())) {
                Uri uri = Uri.parse(downloadInfo.getSavePath());
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", appNameByPackageInfo);
                GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(GlobalInfo.getContext().getContentResolver(), uri, contentValues, null, null);
                downloadInfo.setSavePath(uri.toString());
                downloadInfo.setName(appNameByPackageInfo);
                return true;
            }
            try {
                zRenameTo = downloadFile.getFile().renameTo(new File(downloadFile.getFile().getParent(), appNameByPackageInfo));
                if (zRenameTo) {
                    downloadInfo.setName(appNameByPackageInfo);
                    return zRenameTo;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.dow.ApkModifyNameManager", "ren3apk", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return zRenameTo;
    }

    private void setContentUri(Context context, final DownloadInfo downloadInfo) {
        if (DownloadFileUtils.isMediaUri(downloadInfo.getSavePath())) {
            downloadInfo.safePutToDBJsonData("file_content_uri", downloadInfo.getSavePath());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(downloadInfo.getSavePath());
        sb.append(File.separator);
        sb.append(downloadInfo.getName());
        String strRelease = StringBuilderCache.release(sb);
        try {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), DownloadDirUtils.getRootContentUri(), new String[]{"_id"}, "_data=? ", new String[]{strRelease}, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null && cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                downloadInfo.safePutToDBJsonData("file_content_uri", ContentUris.withAppendedId(DownloadDirUtils.getRootContentUri(), cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(m771x8abf3433(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_id"))).toString());
            } else {
                m772x602c465d(context, new String[]{strRelease}, new String[]{"application/vnd.android.package-archive"}, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.ss.android.downloadlib.downloader.ApkModifyNameManager.1
                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                    public void onScanCompleted(String str, Uri uri) {
                        if (uri != null) {
                            downloadInfo.safePutToDBJsonData("file_content_uri", uri.toString());
                            DownloadComponentManager.getDownloadCache().updateDownloadInfo(downloadInfo);
                        }
                    }
                });
            }
            DownloadUtils.safeClose(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
        } catch (Throwable th) {
            DownloadUtils.safeClose(null);
            throw th;
        }
    }
}
