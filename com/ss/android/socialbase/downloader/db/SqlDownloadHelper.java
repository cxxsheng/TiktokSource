package com.ss.android.socialbase.downloader.db;

import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes35.dex */
public class SqlDownloadHelper {
    public static int APP_VERSION_CODE_INDEX = -1;
    public static int AUXILIARY_JSONOBJECT_STRING_INDEX = -1;
    public static int BACKUP_URLS_STR_INDEX = -1;
    public static int BACKUP_URL_RETRY_COUNT_INDEX = -1;
    public static int BACK_CUR_BYTES_INDEX = -1;
    public static int CACHE_LIFE_TIME_MAX_INDEX = -1;
    public static int CDN_URLS_STR_INDEX = -1;
    public static int CHUNK_COUNT_INDEX = -1;
    public static int CUR_BYTES_INDEX = -1;
    public static int CUR_RETRY_TIME_INDEX = -1;
    public static int DEFAULT_HTTP_SERVICE_BACKUP_INDEX = -1;
    public static int DOWNLOAD_FINISH_TIMESTAMP_INDEX = -1;
    public static int DOWNLOAD_START_TIMESTAMP_INDEX = -1;
    public static int DOWNLOAD_TIME_INDEX = -1;
    public static int ETAG_INDEX = -1;
    public static int EXTRA_INDEX = -1;
    public static int FIRST_DOWNLOAD_INDEX = -1;
    public static int FIRST_SUCCESS_INDEX = -1;
    public static int FORCE_INDEX = -1;
    public static int HAS_DO_INSTALLATION_INDEX = -1;
    public static int ICON_URL_INDEX = -1;
    public static int ID_INDEX = -1;
    public static int INDEPENDENT_PROCESS_INDEX = -1;
    public static int INSTALLED_TIMESTAMP_INDEX = -1;
    public static int MD5_INDEX = -1;
    public static int MIME_TYPE_INDEX = -1;
    public static int MONITOR_SCENE_INDEX = -1;
    public static int NAME_INDEX = -1;
    public static int NEED_HTTPS_TO_HTTP_RETRY_INDEX = -1;
    public static int NOTIFICATION_ENABLE_INDEX = -1;
    public static int NOTIFICATION_VISIBILITY_INDEX = -1;
    public static int ONLY_WIFI_INDEX = -1;
    public static int PACKAGE_NAME_INDEX = -1;
    public static int PCDN_URLS_STR_INDEX = -1;
    public static int REAL_BACK_DOWNLOAD_TIME_INDEX = -1;
    public static int REAL_DOWNLOAD_TIME_INDEX = -1;
    public static int RETRY_COUNT_INDEX = -1;
    public static int SAVE_PATH_INDEX = -1;
    public static int STATUS_INDEX = -1;
    public static int TEMP_PATH_INDEX = -1;
    public static int TITLE_INDEX = -1;
    public static int TOTAL_BYTES_INDEX = -1;
    public static int URL_INDEX = -1;
    public static boolean isLoadIndex;

    /* renamed from: com_ss_android_socialbase_downloader_db_SqlDownloadHelper_-658538791_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m800x7f61bd57(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-658538791);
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

    public static int parseDownloadId(Cursor cursor) {
        return cursor.getInt(ID_INDEX);
    }

    public static DownloadInfo parsePartialDownloadInfo(Cursor cursor) {
        DownloadInfo downloadInfo = new DownloadInfo();
        parsePartialDownloadInfo(cursor, downloadInfo, parseMonitorScene(cursor, downloadInfo));
        return downloadInfo;
    }

    public static boolean loadDownloadInfoIndex(Cursor cursor) {
        if (isLoadIndex) {
            return true;
        }
        try {
            ID_INDEX = m800x7f61bd57(cursor, "_id");
            NAME_INDEX = m800x7f61bd57(cursor, "name");
            TITLE_INDEX = m800x7f61bd57(cursor, MiPushMessage.KEY_TITLE);
            URL_INDEX = m800x7f61bd57(cursor, "url");
            SAVE_PATH_INDEX = m800x7f61bd57(cursor, "savePath");
            TEMP_PATH_INDEX = m800x7f61bd57(cursor, "tempPath");
            STATUS_INDEX = m800x7f61bd57(cursor, "status");
            CUR_BYTES_INDEX = m800x7f61bd57(cursor, "curBytes");
            FORCE_INDEX = m800x7f61bd57(cursor, "force");
            MIME_TYPE_INDEX = m800x7f61bd57(cursor, "mimeType");
            CACHE_LIFE_TIME_MAX_INDEX = m800x7f61bd57(cursor, "cacheLifeTimeMax");
            AUXILIARY_JSONOBJECT_STRING_INDEX = m800x7f61bd57(cursor, "auxiliaryJsonobjectString");
            DOWNLOAD_START_TIMESTAMP_INDEX = m800x7f61bd57(cursor, "downloadStartTimeStamp");
            MONITOR_SCENE_INDEX = m800x7f61bd57(cursor, "monitorScene");
            CHUNK_COUNT_INDEX = m800x7f61bd57(cursor, "chunkCount");
            BACK_CUR_BYTES_INDEX = m800x7f61bd57(cursor, "backCurBytes");
            TOTAL_BYTES_INDEX = m800x7f61bd57(cursor, "totalBytes");
            ETAG_INDEX = m800x7f61bd57(cursor, "eTag");
            ONLY_WIFI_INDEX = m800x7f61bd57(cursor, "onlyWifi");
            RETRY_COUNT_INDEX = m800x7f61bd57(cursor, "retryCount");
            EXTRA_INDEX = m800x7f61bd57(cursor, MiPushMessage.KEY_EXTRA);
            NOTIFICATION_ENABLE_INDEX = m800x7f61bd57(cursor, "notificationEnable");
            NOTIFICATION_VISIBILITY_INDEX = m800x7f61bd57(cursor, "notificationVisibility");
            FIRST_DOWNLOAD_INDEX = m800x7f61bd57(cursor, "isFirstDownload");
            FIRST_SUCCESS_INDEX = m800x7f61bd57(cursor, "isFirstSuccess");
            NEED_HTTPS_TO_HTTP_RETRY_INDEX = m800x7f61bd57(cursor, "needHttpsToHttpRetry");
            DOWNLOAD_TIME_INDEX = m800x7f61bd57(cursor, "downloadTime");
            PACKAGE_NAME_INDEX = m800x7f61bd57(cursor, "packageName");
            MD5_INDEX = m800x7f61bd57(cursor, "md5");
            CUR_RETRY_TIME_INDEX = m800x7f61bd57(cursor, "curRetryTime");
            DEFAULT_HTTP_SERVICE_BACKUP_INDEX = m800x7f61bd57(cursor, "defaultHttpServiceBackUp");
            BACKUP_URLS_STR_INDEX = m800x7f61bd57(cursor, "backUpUrlsStr");
            BACKUP_URL_RETRY_COUNT_INDEX = m800x7f61bd57(cursor, "backUpUrlRetryCount");
            REAL_DOWNLOAD_TIME_INDEX = m800x7f61bd57(cursor, "realDownloadTime");
            REAL_BACK_DOWNLOAD_TIME_INDEX = m800x7f61bd57(cursor, "realBackDownloadTime");
            INDEPENDENT_PROCESS_INDEX = m800x7f61bd57(cursor, "independentProcess");
            ICON_URL_INDEX = m800x7f61bd57(cursor, "iconUrl");
            APP_VERSION_CODE_INDEX = m800x7f61bd57(cursor, "appVersionCode");
            DOWNLOAD_FINISH_TIMESTAMP_INDEX = m800x7f61bd57(cursor, "downloadFinishTimeStamp");
            INSTALLED_TIMESTAMP_INDEX = m800x7f61bd57(cursor, "installedTimeStamp");
            HAS_DO_INSTALLATION_INDEX = m800x7f61bd57(cursor, "hasDoInstallation");
            PCDN_URLS_STR_INDEX = m800x7f61bd57(cursor, "pcdnUrlsStr");
            CDN_URLS_STR_INDEX = m800x7f61bd57(cursor, "cdnUrlsStr");
            isLoadIndex = true;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadHelper", "loadDownloadInfoIndex", "java/lang/Exception", ProfileManager.VERSION);
            DownloadMonitorHelper.monitorDownloadOtherError(e);
            Logger.globalError("SqlDownloadHelper", "loadDownloadInfoIndex", "Error:" + e);
            return false;
        }
    }

    public static boolean parseMonitorScene(Cursor cursor, DownloadInfo downloadInfo) {
        String string = cursor.getString(MONITOR_SCENE_INDEX);
        if (!TextUtils.isEmpty(string)) {
            downloadInfo.setMonitorScene(string);
            return false;
        }
        String string2 = cursor.getString(AUXILIARY_JSONOBJECT_STRING_INDEX);
        if (TextUtils.isEmpty(string2)) {
            return true;
        }
        downloadInfo.setDbJsonDataString(string2);
        downloadInfo.unsafeEnsureDBJsonData();
        downloadInfo.setMonitorScene(downloadInfo.getDBJsonString("monitor_scene"));
        return true;
    }

    public static void parseAllRemainingDownloadInfo(Cursor cursor, DownloadInfo downloadInfo) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        try {
            downloadInfo.setChunkCount(cursor.getInt(CHUNK_COUNT_INDEX));
            downloadInfo.setBackCurBytes(cursor.getLong(BACK_CUR_BYTES_INDEX));
            downloadInfo.setTotalBytes(cursor.getLong(TOTAL_BYTES_INDEX));
            downloadInfo.seteTag(cursor.getString(ETAG_INDEX));
            boolean z8 = false;
            if (cursor.getInt(ONLY_WIFI_INDEX) != 0) {
                z = true;
            } else {
                z = false;
            }
            downloadInfo.setOnlyWifi(z);
            downloadInfo.setRetryCount(cursor.getInt(RETRY_COUNT_INDEX));
            downloadInfo.setExtra(cursor.getString(EXTRA_INDEX));
            if (cursor.getInt(NOTIFICATION_ENABLE_INDEX) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            downloadInfo.setShowNotification(z2);
            downloadInfo.setNotificationVisibility(cursor.getInt(NOTIFICATION_VISIBILITY_INDEX));
            if (cursor.getInt(FIRST_DOWNLOAD_INDEX) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            downloadInfo.setFirstDownload(z3);
            if (cursor.getInt(FIRST_SUCCESS_INDEX) == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            downloadInfo.setFirstSuccess(z4);
            if (cursor.getInt(NEED_HTTPS_TO_HTTP_RETRY_INDEX) == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            downloadInfo.setNeedHttpsToHttpRetry(z5);
            downloadInfo.setDownloadTime(cursor.getLong(DOWNLOAD_TIME_INDEX));
            downloadInfo.setPackageName(cursor.getString(PACKAGE_NAME_INDEX));
            downloadInfo.setMd5(cursor.getString(MD5_INDEX));
            downloadInfo.setCurRetryTime(cursor.getInt(CUR_RETRY_TIME_INDEX));
            if (cursor.getInt(DEFAULT_HTTP_SERVICE_BACKUP_INDEX) == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            downloadInfo.setNeedDefaultHttpServiceBackUp(z6);
            downloadInfo.setBackUpUrlsStr(cursor.getString(BACKUP_URLS_STR_INDEX));
            downloadInfo.setBackUpUrlRetryCount(cursor.getInt(BACKUP_URL_RETRY_COUNT_INDEX));
            downloadInfo.setRealDownloadTime(cursor.getLong(REAL_DOWNLOAD_TIME_INDEX));
            downloadInfo.setRealBackDownloadTime(cursor.getLong(REAL_BACK_DOWNLOAD_TIME_INDEX));
            if (cursor.getInt(INDEPENDENT_PROCESS_INDEX) == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            downloadInfo.setNeedIndependentProcess(z7);
            downloadInfo.setIconUrl(cursor.getString(ICON_URL_INDEX));
            downloadInfo.setAppVersionCode(cursor.getInt(APP_VERSION_CODE_INDEX));
            downloadInfo.setDownloadFinishTimeStamp(cursor.getLong(DOWNLOAD_FINISH_TIMESTAMP_INDEX));
            downloadInfo.setInstalledTimeStamp(cursor.getLong(INSTALLED_TIMESTAMP_INDEX));
            if (cursor.getInt(HAS_DO_INSTALLATION_INDEX) == 1) {
                z8 = true;
            }
            downloadInfo.setHasDoInstallation(z8);
            downloadInfo.setPcdnUrlsStr(cursor.getString(PCDN_URLS_STR_INDEX));
            downloadInfo.setCdnUrlsStr(cursor.getString(CDN_URLS_STR_INDEX));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadHelper", "parseAllRemainingDownloadInfo", "java/lang/Exception", ProfileManager.VERSION);
            DownloadMonitorHelper.monitorDownloadOtherError(e);
            Logger.globalError("SqlDownloadHelper", "parseAllRemainingDownloadInfo", "Error:" + e);
        }
    }

    public static DownloadInfo parsePartialDownloadInfo(Cursor cursor, DownloadInfo downloadInfo, boolean z) {
        boolean z2;
        try {
            downloadInfo.setId(cursor.getInt(ID_INDEX));
            downloadInfo.setName(cursor.getString(NAME_INDEX));
            downloadInfo.setTitle(cursor.getString(TITLE_INDEX));
            downloadInfo.setUrl(cursor.getString(URL_INDEX));
            downloadInfo.setSavePath(cursor.getString(SAVE_PATH_INDEX));
            downloadInfo.setTempPath(cursor.getString(TEMP_PATH_INDEX));
            downloadInfo.setStatus(cursor.getInt(STATUS_INDEX));
            downloadInfo.setCurBytes(cursor.getLong(CUR_BYTES_INDEX));
            if (cursor.getInt(FORCE_INDEX) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            downloadInfo.setForce(z2);
            downloadInfo.setMimeType(cursor.getString(MIME_TYPE_INDEX));
            downloadInfo.setCacheLifeTimeMax(cursor.getLong(CACHE_LIFE_TIME_MAX_INDEX));
            downloadInfo.setDownloadStartTimeStamp(cursor.getLong(DOWNLOAD_START_TIMESTAMP_INDEX));
            if (!z) {
                downloadInfo.setDbJsonDataString(cursor.getString(AUXILIARY_JSONOBJECT_STRING_INDEX));
                return downloadInfo;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.SqlDownloadHelper", "parsePartialDownloadInfo", "java/lang/Exception", ProfileManager.VERSION);
            DownloadMonitorHelper.monitorDownloadOtherError(e);
            Logger.globalError("SqlDownloadHelper", "parsePartialDownloadInfo", "Error:" + e);
        }
        return downloadInfo;
    }
}
