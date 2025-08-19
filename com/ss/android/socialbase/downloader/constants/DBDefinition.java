package com.ss.android.socialbase.downloader.constants;

import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes35.dex */
public interface DBDefinition {
    public static final String[] DOWNLOAD_ALL_COLUMNS = {"_id", "url", "savePath", "tempPath", "name", "chunkCount", "status", "curBytes", "totalBytes", "eTag", "onlyWifi", "force", "retryCount", MiPushMessage.KEY_EXTRA, "mimeType", MiPushMessage.KEY_TITLE, "notificationEnable", "notificationVisibility", "isFirstDownload", "isFirstSuccess", "needHttpsToHttpRetry", "downloadTime", "packageName", "md5", "retryDelay", "curRetryTime", "retryDelayStatus", "defaultHttpServiceBackUp", "chunkRunnableReuse", "retryDelayTimeArray", "chunkDowngradeRetry", "backUpUrlsStr", "backUpUrlRetryCount", "realDownloadTime", "retryScheduleMinutes", "independentProcess", "auxiliaryJsonobjectString", "iconUrl", "appVersionCode", "taskId", "downloadStartTimeStamp", "downloadFinishTimeStamp", "installedTimeStamp", "hasDoInstallation", "cacheLifeTimeMax", "pcdnUrlsStr", "cdnUrlsStr", "backCurBytes", "realBackDownloadTime", "monitorScene"};
    public static final String[] DOWNLOAD_PK_COLUMNS = {"_id"};
    public static final String[] SEGMENT_ALL_COLUMNS = {"_id", "info"};
    public static final String[] SEGMENT_PK_COLUMNS = {"_id"};
}
