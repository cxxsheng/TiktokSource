package com.ss.android.socialbase.downloader.model;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.constants.AsyncHandleStatus;
import com.ss.android.socialbase.downloader.constants.ByteInvalidRetryStatus;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.constants.EnqueueType;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService;
import com.ss.android.socialbase.downloader.service.IDownloadIdGeneratorService;
import com.ss.android.socialbase.downloader.service.IDownloadProcessDispatcherService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadInfo implements Parcelable {
    public static final Parcelable.Creator<DownloadInfo> CREATOR = new Parcelable.Creator<DownloadInfo>() { // from class: com.ss.android.socialbase.downloader.model.DownloadInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DownloadInfo[] newArray(int i) {
            return new DownloadInfo[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DownloadInfo createFromParcel(Parcel parcel) {
            return new DownloadInfo(parcel);
        }
    };
    public static boolean OPTIMIZE_MONITOR_LOAD;
    public List<String> accessHttpHeaderKeys;
    public boolean addListenerToSameTask;
    public boolean addTTNetCommonParam;
    public AtomicLong allConnectTime;
    public int appVersionCode;
    public AsyncHandleStatus asyncHandleStatus;
    public boolean autoResumed;
    public AtomicLong backCurBytes;
    public int backUpUrlRetryCount;
    public boolean backUpUrlUsed;
    public List<String> backUpUrls;
    public String backUpUrlsStr;
    public int bindValueCount;
    public ByteInvalidRetryStatus byteInvalidRetryStatus;
    public long cacheLifeTimeMax;
    public String callStack;
    public List<String> cdnUrls;
    public String cdnUrlsStr;
    public int chunkCount;
    public String contentEncoding;
    public int curBackUpUrlIndex;
    public AtomicLong curBytes;
    public int curNetworkRetryCount;
    public int curRetryTime;
    public JSONObject dbJsonData;
    public String dbJsonDataString;
    public boolean deleteCacheIfCheckFailed;
    public long downloadFinishTimeStamp;
    public long downloadStartTimeStamp;
    public long downloadTime;
    public String eTag;
    public EnqueueType enqueueType;
    public boolean expiredHttpCheck;
    public boolean expiredRedownload;
    public String extra;
    public List<HttpHeader> extraHeaders;
    public int[] extraMonitorStatus;
    public BaseException failedException;
    public boolean fastDownload;
    public String filePackageName;
    public List<String> forbiddenBackupUrls;
    public boolean force;
    public boolean handleRequest;
    public boolean hasDoInstallation;
    public Map<String, String> httpHeaders;
    public String httpRequestHeader;
    public String httpResponseHeader;
    public int httpStatusCode;
    public String httpStatusMessage;
    public boolean httpsToHttpRetryUsed;
    public String iconUrl;
    public int id;
    public boolean ignoreDataVerify;
    public Boolean ignoreInterceptor;
    public long installedTimeStamp;
    public int interceptFlag;
    public Boolean isAutoInstallWithoutNotification;
    public boolean isCacheExistsInDownloading;
    public boolean isFirstDownload;
    public boolean isFirstSuccess;
    public boolean isForbiddenRetryed;
    public long lastNotifyProgressTime;
    public int mDBInitStatus;
    public boolean mDownloadFromReserveWifi;
    public int mTaskSleepTime;
    public int maxBytes;
    public int maxProgressCount;
    public String md5;
    public long md5Time;
    public String mimeType;
    public int minProgressTimeMsInterval;
    public String monitorScene;
    public String name;
    public boolean needCurrentProcess;
    public boolean needDefaultHttpServiceBackUp;
    public boolean needHttpsToHttpRetry;
    public boolean needIndependentProcess;
    public boolean needPostProgress;
    public boolean needSDKMonitor;
    public String networkQuality;
    public int notificationVisibility;
    public boolean onlyWifi;
    public boolean openLimitSpeed;
    public String[] outIp;
    public int[] outSize;
    public SoftReference<PackageInfo> packageInfoRef;
    public String packageName;
    public JSONObject pcdnStats;
    public List<String> pcdnUrls;
    public String pcdnUrlsStr;
    public long realBackDownloadTime;
    public long realDownloadTime;
    public long realStartDownloadTime;
    public String requestLog;
    public int retryCount;
    public String savePath;
    public boolean showNotification;
    public boolean showNotificationForAutoResumed;
    public boolean showNotificationForNetworkResumed;
    public JSONObject spData;
    public long startDownloadTime;
    public AtomicInteger status;
    public int statusAtDbInit;
    public boolean successByCache;
    public boolean supportPartial;
    public ConcurrentHashMap<String, Object> tempCacheData;
    public String tempPath;
    public long throttleNetSpeed;
    public int throttleSmoothness;
    public String title;
    public long totalBytes;
    public long ttnetProtectTimeout;
    public String url;
    public long verifyCurBytes;
    public long xTotalBytes;

    /* renamed from: com_ss_android_socialbase_downloader_model_DownloadInfo_-1923572804_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static void m803x5ee0da90(PackageInfo packageInfo, String str) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            packageInfo.packageName = str;
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            packageInfo.packageName = str;
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1923572804);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            resultPreInvoke.getReturnValue();
        } else {
            packageInfo.packageName = str;
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, null, extraInfo, true);
        }
    }

    public static String com_ss_android_socialbase_downloader_model_DownloadInfo_1844429415_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1844429415);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setDeleteCacheIfCheckFailed() {
        this.deleteCacheIfCheckFailed = true;
    }

    public void setForbiddenRetryed() {
        this.isForbiddenRetryed = true;
    }

    public List<String> getAccessHttpHeaderKeys() {
        return this.accessHttpHeaderKeys;
    }

    public int getAppVersionCode() {
        return this.appVersionCode;
    }

    public AsyncHandleStatus getAsyncHandleStatus() {
        return this.asyncHandleStatus;
    }

    public int getBackUpUrlRetryCount() {
        return this.backUpUrlRetryCount;
    }

    public List<String> getBackUpUrls() {
        return this.backUpUrls;
    }

    public int getBindValueCount() {
        return this.bindValueCount;
    }

    public ByteInvalidRetryStatus getByteInvalidRetryStatus() {
        return this.byteInvalidRetryStatus;
    }

    public long getCacheLifeTimeMax() {
        return this.cacheLifeTimeMax;
    }

    public String getCallStack() {
        return this.callStack;
    }

    public List<String> getCdnUrls() {
        return this.cdnUrls;
    }

    public int getChunkCount() {
        return this.chunkCount;
    }

    public String getContentEncoding() {
        return this.contentEncoding;
    }

    public int getCurBackUpUrlIndex() {
        return this.curBackUpUrlIndex;
    }

    public int getCurNetworkRetryCount() {
        return this.curNetworkRetryCount;
    }

    public int getCurRetryTime() {
        return this.curRetryTime;
    }

    public int getDBInitStatus() {
        return this.mDBInitStatus;
    }

    public long getDownloadFinishTimeStamp() {
        return this.downloadFinishTimeStamp;
    }

    public long getDownloadStartTimeStamp() {
        return this.downloadStartTimeStamp;
    }

    public long getDownloadTime() {
        return this.downloadTime;
    }

    public EnqueueType getEnqueueType() {
        return this.enqueueType;
    }

    public String getExtra() {
        return this.extra;
    }

    public List<HttpHeader> getExtraHeaders() {
        return this.extraHeaders;
    }

    public int[] getExtraMonitorStatus() {
        return this.extraMonitorStatus;
    }

    public BaseException getFailedException() {
        return this.failedException;
    }

    public String getFilePackageName() {
        return this.filePackageName;
    }

    public List<String> getForbiddenBackupUrls() {
        return this.forbiddenBackupUrls;
    }

    public Map<String, String> getHttpHeaders() {
        return this.httpHeaders;
    }

    public String getHttpRequestHeader() {
        return this.httpRequestHeader;
    }

    public String getHttpResponseHeader() {
        return this.httpResponseHeader;
    }

    public int getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public String getHttpStatusMessage() {
        return this.httpStatusMessage;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public long getInstalledTimeStamp() {
        return this.installedTimeStamp;
    }

    public int getInterceptFlag() {
        return this.interceptFlag;
    }

    public boolean getIsFirstDownload() {
        return this.isFirstDownload;
    }

    public int getMaxBytes() {
        return this.maxBytes;
    }

    public int getMaxProgressCount() {
        return this.maxProgressCount;
    }

    public String getMd5() {
        return this.md5;
    }

    public long getMd5Time() {
        return this.md5Time;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getMonitorScene() {
        return this.monitorScene;
    }

    public String getName() {
        return this.name;
    }

    public String getNetworkQuality() {
        return this.networkQuality;
    }

    public int getNotificationVisibility() {
        return this.notificationVisibility;
    }

    public boolean getOpenLimitSpeed() {
        return this.openLimitSpeed;
    }

    public String[] getOutIp() {
        return this.outIp;
    }

    public int[] getOutSize() {
        return this.outSize;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public JSONObject getPcdnStats() {
        return this.pcdnStats;
    }

    public List<String> getPcdnUrls() {
        return this.pcdnUrls;
    }

    public int getRawId() {
        return this.id;
    }

    public long getRawRealBackDownloadTime() {
        return this.realBackDownloadTime;
    }

    public long getRawRealDownloadTime() {
        return this.realDownloadTime;
    }

    public String getRawTempPath() {
        return this.tempPath;
    }

    public String getRawTitle() {
        return this.title;
    }

    public String getRequestLog() {
        return this.requestLog;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public String getSavePath() {
        return this.savePath;
    }

    public int getStatusAtDbInit() {
        return this.statusAtDbInit;
    }

    public int getTaskSleepTime() {
        return this.mTaskSleepTime;
    }

    public long getThrottleNetSpeed() {
        return this.throttleNetSpeed;
    }

    public int getThrottleSmoothness() {
        return this.throttleSmoothness;
    }

    public long getTotalBytes() {
        return this.totalBytes;
    }

    public long getTtnetProtectTimeout() {
        return this.ttnetProtectTimeout;
    }

    public String getUrl() {
        return this.url;
    }

    public long getVerifyCurBytes() {
        return this.verifyCurBytes;
    }

    public long getXTotalBytes() {
        return this.xTotalBytes;
    }

    public String geteTag() {
        return this.eTag;
    }

    public boolean isAddListenerToSameTask() {
        return this.addListenerToSameTask;
    }

    public boolean isAddTTNetCommonParam() {
        return this.addTTNetCommonParam;
    }

    public boolean isAutoResumed() {
        return this.autoResumed;
    }

    public boolean isBackUpUrlUsed() {
        return this.backUpUrlUsed;
    }

    public boolean isCacheExistsInDownloading() {
        return this.isCacheExistsInDownloading;
    }

    public boolean isDeleteCacheIfCheckFailed() {
        return this.deleteCacheIfCheckFailed;
    }

    public boolean isDownloadFromReserveWifi() {
        return this.mDownloadFromReserveWifi;
    }

    public boolean isExpiredHttpCheck() {
        return this.expiredHttpCheck;
    }

    public boolean isExpiredRedownload() {
        return this.expiredRedownload;
    }

    public boolean isFastDownload() {
        return this.fastDownload;
    }

    public boolean isFirstSuccess() {
        return this.isFirstSuccess;
    }

    public boolean isForbiddenRetryed() {
        return this.isForbiddenRetryed;
    }

    public boolean isForce() {
        return this.force;
    }

    public boolean isHandleRequest() {
        return this.handleRequest;
    }

    public boolean isHasDoInstallation() {
        return this.hasDoInstallation;
    }

    public boolean isHttpsToHttpRetryUsed() {
        return this.httpsToHttpRetryUsed;
    }

    public boolean isIgnoreDataVerify() {
        return this.ignoreDataVerify;
    }

    public boolean isNeedCurrentProcess() {
        return this.needCurrentProcess;
    }

    public boolean isNeedDefaultHttpServiceBackUp() {
        return this.needDefaultHttpServiceBackUp;
    }

    public boolean isNeedHttpsToHttpRetry() {
        return this.needHttpsToHttpRetry;
    }

    public boolean isNeedIndependentProcess() {
        return this.needIndependentProcess;
    }

    public boolean isNeedPostProgress() {
        return this.needPostProgress;
    }

    public boolean isNeedSDKMonitor() {
        return this.needSDKMonitor;
    }

    public boolean isOnlyWifi() {
        return this.onlyWifi;
    }

    public boolean isShowNotification() {
        return this.showNotification;
    }

    public boolean isShowNotificationForAutoResumed() {
        return this.showNotificationForAutoResumed;
    }

    public boolean isShowNotificationForNetworkResumed() {
        return this.showNotificationForNetworkResumed;
    }

    public boolean isSuccessByCache() {
        return this.successByCache;
    }

    public boolean isSupportPartial() {
        return this.supportPartial;
    }

    public static class Builder {
        public List<String> accessHttpHeaderKeys;
        public boolean addListenerToSameTask;
        public boolean addTTNetCommonParam;
        public int appVersionCode;
        public boolean autoResumed;
        public int backUpUrlRetryCount;
        public List<String> backUpUrls;
        public long cacheLifeTimeMax;
        public String callStack;
        public List<String> cdnUrls;
        public boolean deleteCacheIfCheckFailed;
        public boolean distinctDirectory;
        public JSONObject downloadSetting;
        public int executorGroup;
        public long expectFileLength;
        public boolean expiredHttpCheck;
        public boolean expiredRedownload;
        public String extra;
        public List<HttpHeader> extraHeaders;
        public int[] extraMonitorStatus;
        public boolean fastDownload;
        public boolean force;
        public boolean handleRequest;
        public String iconUrl;
        public boolean ignoreDataVerify;
        public boolean ignoreInterceptor;
        public int maxBytes;
        public int maxProgressCount;
        public String md5;
        public String mimeType;
        public int minProgressTimeMsInterval;
        public String monitorScene;
        public String name;
        public boolean needCurrentProcess;
        public boolean needHttpsToHttpRetry;
        public boolean needIndependentProcess;
        public boolean onlyWifi;
        public boolean openLimitSpeed;
        public String[] outIp;
        public int[] outSize;
        public String packageName;
        public List<String> pcdnUrls;
        public int retryCount;
        public String savePath;
        public boolean showNotification;
        public boolean showNotificationForAutoResumed;
        public long startOffset;
        public String taskKey;
        public String tempPath;
        public long throttleNetSpeed;
        public int throttleSmoothness;
        public String title;
        public long ttnetProtectTimeout;
        public String url;
        public boolean needPostProgress = true;
        public boolean autoInstall = true;
        public boolean needDefaultHttpServiceBackUp = true;
        public EnqueueType enqueueType = EnqueueType.ENQUEUE_NONE;
        public long endOffset = -1;
        public boolean needSDKMonitor = true;

        public Builder fastDownload() {
            this.fastDownload = true;
            return this;
        }

        public Builder handleRequest() {
            this.handleRequest = true;
            return this;
        }

        public DownloadInfo build() {
            return new DownloadInfo(this);
        }

        public Builder() {
        }

        public Builder accessHttpHeaderKeys(List<String> list) {
            this.accessHttpHeaderKeys = list;
            return this;
        }

        public Builder addListenerToSameTask(boolean z) {
            this.addListenerToSameTask = z;
            return this;
        }

        public Builder addTTNetCommonParam(boolean z) {
            this.addTTNetCommonParam = z;
            return this;
        }

        public Builder appVersionCode(int i) {
            this.appVersionCode = i;
            return this;
        }

        public Builder autoResumed(boolean z) {
            this.autoResumed = z;
            return this;
        }

        public Builder backUpUrlRetryCount(int i) {
            this.backUpUrlRetryCount = i;
            return this;
        }

        public Builder backUpUrls(List<String> list) {
            this.backUpUrls = list;
            return this;
        }

        public Builder cacheLifeTimeMax(long j) {
            this.cacheLifeTimeMax = j;
            return this;
        }

        public Builder cdnUrls(List<String> list) {
            this.cdnUrls = list;
            return this;
        }

        public Builder deleteCacheIfCheckFailed(boolean z) {
            this.deleteCacheIfCheckFailed = z;
            return this;
        }

        public Builder distinctDirectory(boolean z) {
            this.distinctDirectory = z;
            return this;
        }

        public Builder downloadSetting(JSONObject jSONObject) {
            this.downloadSetting = jSONObject;
            return this;
        }

        public Builder endOffset(long j) {
            this.endOffset = j;
            return this;
        }

        public Builder enqueueType(EnqueueType enqueueType) {
            this.enqueueType = enqueueType;
            return this;
        }

        public Builder executorGroup(int i) {
            this.executorGroup = i;
            return this;
        }

        public Builder expectFileLength(long j) {
            this.expectFileLength = j;
            return this;
        }

        public Builder expiredHttpCheck(boolean z) {
            this.expiredHttpCheck = z;
            return this;
        }

        public Builder expiredRedownload(boolean z) {
            this.expiredRedownload = z;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder extraHeaders(List<HttpHeader> list) {
            this.extraHeaders = list;
            return this;
        }

        public Builder extraMonitorStatus(int[] iArr) {
            this.extraMonitorStatus = iArr;
            return this;
        }

        public Builder force(boolean z) {
            this.force = z;
            return this;
        }

        public Builder iconUrl(String str) {
            this.iconUrl = str;
            return this;
        }

        public Builder ignoreDataVerify(boolean z) {
            this.ignoreDataVerify = z;
            return this;
        }

        public Builder ignoreInterceptor(boolean z) {
            this.ignoreInterceptor = z;
            return this;
        }

        public Builder isOpenLimitSpeed(boolean z) {
            this.openLimitSpeed = z;
            return this;
        }

        public Builder maxBytes(int i) {
            this.maxBytes = i;
            return this;
        }

        public Builder maxProgressCount(int i) {
            this.maxProgressCount = i;
            return this;
        }

        public Builder md5(String str) {
            this.md5 = str;
            return this;
        }

        public Builder mimeType(String str) {
            this.mimeType = str;
            return this;
        }

        public Builder minProgressTimeMsInterval(int i) {
            this.minProgressTimeMsInterval = i;
            return this;
        }

        public Builder monitorScene(String str) {
            this.monitorScene = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder needCurrentProcess(boolean z) {
            this.needCurrentProcess = z;
            return this;
        }

        public Builder needDefaultHttpServiceBackUp(boolean z) {
            this.needDefaultHttpServiceBackUp = z;
            return this;
        }

        public Builder needHttpsToHttpRetry(boolean z) {
            this.needHttpsToHttpRetry = z;
            return this;
        }

        public Builder needIndependentProcess(boolean z) {
            this.needIndependentProcess = z;
            return this;
        }

        public Builder needPostProgress(boolean z) {
            this.needPostProgress = z;
            return this;
        }

        public Builder needSDKMonitor(boolean z) {
            this.needSDKMonitor = z;
            return this;
        }

        public Builder onlyWifi(boolean z) {
            this.onlyWifi = z;
            return this;
        }

        public Builder outIp(String[] strArr) {
            this.outIp = strArr;
            return this;
        }

        public Builder outSize(int[] iArr) {
            this.outSize = iArr;
            return this;
        }

        public Builder packageName(String str) {
            this.packageName = str;
            return this;
        }

        public Builder pcdnUrls(List<String> list) {
            this.pcdnUrls = list;
            return this;
        }

        public Builder retryCount(int i) {
            this.retryCount = i;
            return this;
        }

        public Builder savePath(String str) {
            this.savePath = str;
            return this;
        }

        public Builder setAutoInstall(boolean z) {
            this.autoInstall = z;
            return this;
        }

        public Builder showNotification(boolean z) {
            this.showNotification = z;
            return this;
        }

        public Builder showNotificationForAutoResumed(boolean z) {
            this.showNotificationForAutoResumed = z;
            return this;
        }

        public Builder taskKey(String str) {
            this.taskKey = str;
            return this;
        }

        public Builder tempPath(String str) {
            this.tempPath = str;
            return this;
        }

        public Builder throttleNetSpeed(long j) {
            this.throttleNetSpeed = j;
            return this;
        }

        public Builder throttleSmoothness(int i) {
            this.throttleSmoothness = i;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder ttnetProtectTimeout(long j) {
            this.ttnetProtectTimeout = j;
            return this;
        }

        public Builder url(String str) {
            this.url = str;
            return this;
        }

        public Builder startOffset(long j) {
            if (j > 0) {
                this.startOffset = j;
            }
            return this;
        }

        public Builder(String str) {
            this.url = str;
        }

        public Builder callStack(int i) {
            try {
                String stackTraceString = Log.getStackTraceString(new Throwable());
                this.callStack = stackTraceString;
                if (stackTraceString != null && stackTraceString.length() > i) {
                    this.callStack = this.callStack.substring(0, i);
                    return this;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mo.DownloadInfo$Builder", "callStack", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.globalError("DownloadInfo", "callStack", "Error:" + th);
            }
            return this;
        }
    }

    public static class RawBuilder extends Builder {
        public long backCurBytes;
        public String backUpUrlsStr;
        public String cdnUrlsStr;
        public int chunkCount;
        public long curBytes;
        public int curRetryTime;
        public String dbJsonDataString;
        public long downloadFinishTimeStamp;
        public long downloadStartTimeStamp;
        public long downloadTime;
        public String etag;
        public boolean hasDoInstallation;
        public int id;
        public long installedTimeStamp;
        public boolean isFirstDownload;
        public boolean isFirstSuccess;
        public int notificationVisibility;
        public String pcdnUrlsStr;
        public long realBackDownloadTime;
        public long realDownloadTime;
        public int status;
        public long totalBytes;

        @Override // com.ss.android.socialbase.downloader.model.DownloadInfo.Builder
        public DownloadInfo build() {
            return new DownloadInfo(this);
        }
    }

    public ConcurrentHashMap<String, Object> getTempCacheData() {
        ensureTempCacheData();
        return this.tempCacheData;
    }

    public String getTempName() {
        return DownloadUtils.getTempFileName(this.name);
    }

    public boolean isChunked() {
        return DownloadUtils.isChunkedTask(this.totalBytes);
    }

    public boolean isDownloaded() {
        return DownloadUtils.isFileDownloaded(this);
    }

    public void resetCacheLifeTimeMax() {
        this.cacheLifeTimeMax = 0L;
    }

    public void resetRealStartDownloadTime() {
        this.realStartDownloadTime = 0L;
    }

    public void setLastNotifyProgressTime() {
        this.lastNotifyProgressTime = SystemClock.uptimeMillis();
    }

    public boolean cacheExpierd() {
        if (!isDownloaded()) {
            return true;
        }
        return DownloadUtils.cacheExpired(this);
    }

    public boolean checkMd5Valid() {
        return DownloadUtils.checkMd5Valid(getSavePath(), getName(), this.md5);
    }

    public long getBackCurBytes() {
        AtomicLong atomicLong = this.backCurBytes;
        if (atomicLong != null) {
            return atomicLong.get();
        }
        return 0L;
    }

    public String getBackUpUrlsStr() {
        if (this.backUpUrlsStr == null) {
            this.backUpUrlsStr = DownloadUtils.listToJsonString(this.backUpUrls);
        }
        return this.backUpUrlsStr;
    }

    public String getCdnUrlsStr() {
        if (this.cdnUrlsStr == null) {
            this.cdnUrlsStr = DownloadUtils.listToJsonString(this.cdnUrls);
        }
        return this.cdnUrlsStr;
    }

    public long getCurBytes() {
        AtomicLong atomicLong = this.curBytes;
        if (atomicLong != null) {
            return atomicLong.get();
        }
        return 0L;
    }

    public long getDownloadPrepareTime() {
        ensureDBJsonData();
        return this.dbJsonData.optLong("dbjson_key_download_prepare_time");
    }

    public String getDownloadSettingString() {
        ensureDBJsonData();
        return this.dbJsonData.optString("download_setting");
    }

    public long getEndOffset() {
        ensureDBJsonData();
        return this.dbJsonData.optLong("end_offset", -1L);
    }

    public int getExecutorGroup() {
        ensureDBJsonData();
        return this.dbJsonData.optInt("executor_group", 2);
    }

    public long getExpectFileLength() {
        ensureDBJsonData();
        return this.dbJsonData.optLong("dbjson_key_expect_file_length");
    }

    public int getFailedResumeCount() {
        ensureSpData();
        return this.spData.optInt("failed_resume_count", 0);
    }

    public long getFirstSpeedTime() {
        ensureDBJsonData();
        return this.dbJsonData.optLong("dbjson_key_first_speed_time");
    }

    public String getInstallBizParamsJson() {
        ensureSpData();
        return this.spData.optString("install_biz_params_json");
    }

    public String getInstallBizType() {
        ensureSpData();
        return this.spData.optString("install_biz_type");
    }

    public String getInstallCertId() {
        ensureSpData();
        return this.spData.optString("install_cert_id");
    }

    public long getLastDownloadTime() {
        ensureDBJsonData();
        return this.dbJsonData.optLong("dbjson_last_start_download_time", 0L);
    }

    public long getLastFailedResumeTime() {
        ensureSpData();
        return this.spData.optLong("last_failed_resume_time", 0L);
    }

    public long getLastUninstallResumeTime() {
        ensureSpData();
        return this.spData.optLong("last_unins_resume_time", 0L);
    }

    public int getLinkMode() {
        ensureDBJsonData();
        return this.dbJsonData.optInt("link_mode");
    }

    public int getMinProgressTimeMsInterval() {
        int i = this.minProgressTimeMsInterval;
        if (i < 1000) {
            return 1000;
        }
        return i;
    }

    public PackageInfo getPackageInfo() {
        SoftReference<PackageInfo> softReference = this.packageInfoRef;
        if (softReference == null) {
            return null;
        }
        return softReference.get();
    }

    public int getPausedResumeCount() {
        ensureSpData();
        return this.spData.optInt("paused_resume_count", 0);
    }

    public String getPcdnUrlsStr() {
        if (this.pcdnUrlsStr == null) {
            this.pcdnUrlsStr = DownloadUtils.listToJsonString(this.pcdnUrls);
        }
        return this.pcdnUrlsStr;
    }

    public long getRealBackDownloadTime() {
        return TimeUnit.NANOSECONDS.toMillis(this.realBackDownloadTime);
    }

    public long getRealDownloadTime() {
        return TimeUnit.NANOSECONDS.toMillis(this.realDownloadTime);
    }

    public int getRealStatus() {
        AtomicInteger atomicInteger = this.status;
        if (atomicInteger != null) {
            return atomicInteger.get();
        }
        return 0;
    }

    public String getRedirectPartialUrlResults() {
        ensureDBJsonData();
        return this.dbJsonData.optString("redirect_partial_url_results");
    }

    public int getRetryScheduleCount() {
        ensureDBJsonData();
        return this.dbJsonData.optInt("retry_schedule_count", 0);
    }

    public long getStartOffset() {
        ensureDBJsonData();
        return this.dbJsonData.optLong("start_offset");
    }

    public int getStatus() {
        AtomicInteger atomicInteger = this.status;
        if (atomicInteger != null) {
            int i = atomicInteger.get();
            if (i == -5) {
                return -2;
            }
            return i;
        }
        return 0;
    }

    public int getTTMd5CheckStatus() {
        ensureDBJsonData();
        return this.dbJsonData.optInt("ttmd5_check_status", -1);
    }

    public String getTargetFilePath() {
        return DownloadUtils.getTargetFilePath(this.savePath, this.name);
    }

    public String getTaskKey() {
        ensureDBJsonData();
        return this.dbJsonData.optString("task_key");
    }

    public String getTempFilePath() {
        return DownloadUtils.getTempFilePath(this.savePath, this.tempPath, this.name);
    }

    public String getTempPath() {
        return DownloadUtils.getTempFileSavePath(this.savePath, this.tempPath);
    }

    public String getTitle() {
        if (TextUtils.isEmpty(this.title)) {
            return this.name;
        }
        return this.title;
    }

    public int getUninstallResumeCount() {
        ensureSpData();
        return this.spData.optInt("unins_resume_count", 0);
    }

    public boolean hasPauseReservedOnWifi() {
        if ((getReserveWifiStatus() & 1) > 0) {
            return true;
        }
        return false;
    }

    public boolean isAutoInstall() {
        ensureDBJsonData();
        if (this.dbJsonData.optInt("auto_install", 1) == 1) {
            return true;
        }
        return false;
    }

    public boolean isDownloadOverStatus() {
        return DownloadStatus.isDownloadOver(getStatus());
    }

    public boolean isDownloadingStatus() {
        return DownloadStatus.isDownloading(getStatus());
    }

    public boolean isNewTask() {
        if (getStatus() == 0) {
            return true;
        }
        return false;
    }

    public boolean isPauseReserveOnWifi() {
        if ((getReserveWifiStatus() & 2) > 0) {
            return true;
        }
        return false;
    }

    public boolean isSavePathRedirected() {
        ensureDBJsonData();
        return this.dbJsonData.optBoolean("is_save_path_redirected", false);
    }

    public boolean isWaitingWifiStatus() {
        BaseException baseException = this.failedException;
        if (baseException != null && baseException.getErrorCode() == 1013) {
            return true;
        }
        return false;
    }

    public void updateRealStartDownloadTime() {
        if (this.realStartDownloadTime == 0) {
            this.realStartDownloadTime = System.nanoTime();
        }
    }

    private void ensureTempCacheData() {
        if (this.tempCacheData == null) {
            synchronized (this) {
                if (this.tempCacheData == null) {
                    this.tempCacheData = new ConcurrentHashMap<>();
                }
            }
        }
    }

    private int getReserveWifiStatus() {
        ensureSpData();
        int iOptInt = 0;
        try {
            iOptInt = this.spData.optInt("pause_reserve_on_wifi", 0);
            return iOptInt;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "getReserveWifiStatus", "java/lang/Exception", ProfileManager.VERSION);
            return iOptInt;
        }
    }

    public boolean canNotifyProgress() {
        if (this.lastNotifyProgressTime != 0 && SystemClock.uptimeMillis() - this.lastNotifyProgressTime <= 20) {
            return false;
        }
        return true;
    }

    public boolean canReStartAsyncTask() {
        if (getStatus() != -3 && this.asyncHandleStatus == AsyncHandleStatus.ASYNC_HANDLE_WAITING) {
            return true;
        }
        return false;
    }

    public boolean canReplaceHttpForRetry() {
        if (!TextUtils.isEmpty(this.url) && this.url.startsWith("https") && this.needHttpsToHttpRetry && !this.httpsToHttpRetryUsed) {
            return true;
        }
        return false;
    }

    public boolean canShowNotification() {
        if (!this.autoResumed) {
            if (!this.showNotification) {
                return false;
            }
            return true;
        }
        if (!this.showNotificationForAutoResumed && !this.showNotificationForNetworkResumed) {
            return false;
        }
        return true;
    }

    public boolean canSkipStatusHandler() {
        AsyncHandleStatus asyncHandleStatus;
        if (getStatus() != 8 && (asyncHandleStatus = this.asyncHandleStatus) != AsyncHandleStatus.ASYNC_HANDLE_WAITING && asyncHandleStatus != AsyncHandleStatus.ASYNC_HANDLE_RESTART && this.byteInvalidRetryStatus != ByteInvalidRetryStatus.BYTE_INVALID_RETRY_STATUS_RESTART) {
            return false;
        }
        return true;
    }

    public int checkMd5Status() {
        return DownloadUtils.checkMd5Status(new DownloadFile(getSavePath(), getName()), this.md5);
    }

    public long getAllConnectTime() {
        ensureDBJsonData();
        if (this.allConnectTime == null) {
            this.allConnectTime = new AtomicLong(this.dbJsonData.optLong("dbjson_key_all_connect_time"));
        }
        return this.allConnectTime.get();
    }

    public long getCacheExpiredTime() {
        ensureSpData();
        long jOptLong = -1;
        try {
            jOptLong = this.spData.optLong("cache-control/expired_time", -1L);
            return jOptLong;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "getCacheExpiredTime", "java/lang/Exception", ProfileManager.VERSION);
            return jOptLong;
        }
    }

    public int getCurRetryTimeInTotal() {
        int i = this.curRetryTime;
        if (this.backUpUrlUsed) {
            int i2 = i + this.retryCount;
            int i3 = this.curBackUpUrlIndex;
            if (i3 > 0) {
                return i2 + (i3 * this.backUpUrlRetryCount);
            }
            return i2;
        }
        return i;
    }

    public String getDBJsonDataString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str = this.dbJsonDataString;
        if (str != null) {
            return str;
        }
        ensureDBJsonData();
        synchronized (this.dbJsonData) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.dbJsonData);
            this.dbJsonDataString = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public int getId() {
        if (this.id == 0) {
            this.id = ((IDownloadIdGeneratorService) DownloadServiceManager.getService(IDownloadIdGeneratorService.class)).generate(this);
        }
        return this.id;
    }

    public String getLastModified() {
        ensureSpData();
        String strOptString = null;
        try {
            strOptString = this.spData.optString("last-modified", null);
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "getLastModified", "java/lang/Exception", ProfileManager.VERSION);
            return strOptString;
        }
    }

    public int getTotalRetryCount() {
        int i = this.retryCount;
        List<String> list = this.backUpUrls;
        if (list != null && !list.isEmpty()) {
            return i + (this.backUpUrlRetryCount * this.backUpUrls.size());
        }
        return i;
    }

    public boolean hasNextBackupUrl() {
        int i;
        List<String> list = this.backUpUrls;
        if (list != null && list.size() > 0) {
            if (!this.backUpUrlUsed || ((i = this.curBackUpUrlIndex) >= 0 && i < this.backUpUrls.size() - 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isDownloadWithWifiValid() {
        if (isOnlyWifi() && !DownloadUtils.isWifi(((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext())) {
            return false;
        }
        return true;
    }

    public boolean isEntityInvalid() {
        if (!TextUtils.isEmpty(this.url) && !TextUtils.isEmpty(this.name) && !TextUtils.isEmpty(this.savePath)) {
            return false;
        }
        return true;
    }

    public boolean isPauseReserveWithWifiValid() {
        if (!this.mDownloadFromReserveWifi || (isPauseReserveOnWifi() && DownloadUtils.isWifi(((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext()))) {
            return true;
        }
        return false;
    }

    public void reset() {
        setCurBytes(0L, true);
        setBackCurBytes(0L);
        this.totalBytes = 0L;
        this.chunkCount = 1;
        this.downloadTime = 0L;
        this.realStartDownloadTime = 0L;
        this.realDownloadTime = 0L;
        this.realBackDownloadTime = 0L;
    }

    public void startPauseReserveOnWifi() throws JSONException {
        ensureSpData();
        try {
            this.spData.put("pause_reserve_on_wifi", 3);
            updateSpData();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "startPauseReserveOnWifi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public boolean statusInPause() {
        if (getRealStatus() != -2 && getRealStatus() != -5) {
            return false;
        }
        return true;
    }

    public void stopPauseReserveOnWifi() throws JSONException {
        ensureSpData();
        try {
            this.spData.put("pause_reserve_on_wifi", 1);
            updateSpData();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "stopPauseReserveOnWifi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void updateDownloadTime() {
        if (this.startDownloadTime == 0) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.startDownloadTime;
        if (this.downloadTime < 0) {
            this.downloadTime = 0L;
        }
        if (jUptimeMillis > 0) {
            this.downloadTime = jUptimeMillis;
        }
    }

    public void updateStartDownloadTime() {
        this.startDownloadTime = SystemClock.uptimeMillis();
        if (this.fastDownload) {
            return;
        }
        safePutToDBJsonData("dbjson_last_start_download_time", Long.valueOf(System.currentTimeMillis()));
    }

    public DownloadInfo() {
        this.needDefaultHttpServiceBackUp = true;
        this.asyncHandleStatus = AsyncHandleStatus.ASYNC_HANDLE_NONE;
        this.supportPartial = true;
        this.needSDKMonitor = true;
        this.interceptFlag = -1;
        this.chunkCount = 1;
        this.isFirstDownload = true;
        this.isFirstSuccess = true;
        this.byteInvalidRetryStatus = ByteInvalidRetryStatus.BYTE_INVALID_RETRY_STATUS_NONE;
        this.enqueueType = EnqueueType.ENQUEUE_NONE;
    }

    private void ensureDBJsonData() {
        if (this.dbJsonData == null) {
            synchronized (this) {
                if (this.dbJsonData == null) {
                    try {
                        if (!TextUtils.isEmpty(this.dbJsonDataString)) {
                            this.dbJsonData = new JSONObject(this.dbJsonDataString);
                            this.dbJsonDataString = null;
                        } else {
                            this.dbJsonData = new JSONObject();
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mo.DownloadInfo", "ensureDBJsonData", "java/lang/Throwable", ProfileManager.VERSION);
                        this.dbJsonData = new JSONObject();
                    }
                }
            }
        }
    }

    public void changeSkipStatus() {
        AsyncHandleStatus asyncHandleStatus;
        if (getStatus() == 8 || (asyncHandleStatus = this.asyncHandleStatus) == AsyncHandleStatus.ASYNC_HANDLE_WAITING || asyncHandleStatus == AsyncHandleStatus.ASYNC_HANDLE_RESTART) {
            setAsyncHandleStatus(AsyncHandleStatus.ASYNC_HANDLE_DOWNLOADING);
        }
        if (this.byteInvalidRetryStatus == ByteInvalidRetryStatus.BYTE_INVALID_RETRY_STATUS_RESTART) {
            setByteInvalidRetryStatus(ByteInvalidRetryStatus.BYTE_INVALID_RETRY_STATUS_DOWNLOADING);
        }
    }

    public void erase() {
        setCurBytes(0L, true);
        setBackCurBytes(0L);
        this.totalBytes = 0L;
        this.chunkCount = 1;
        this.downloadTime = 0L;
        this.realStartDownloadTime = 0L;
        this.realDownloadTime = 0L;
        this.realBackDownloadTime = 0L;
        this.curRetryTime = 0;
        this.isFirstDownload = true;
        this.isFirstSuccess = true;
        this.backUpUrlUsed = false;
        this.httpsToHttpRetryUsed = false;
        this.eTag = null;
        this.failedException = null;
        this.tempCacheData = null;
        this.packageInfoRef = null;
    }

    public String getBackUpUrl() {
        List<String> list;
        int i;
        if (this.backUpUrlUsed && (list = this.backUpUrls) != null && list.size() > 0 && (i = this.curBackUpUrlIndex) >= 0 && i < this.backUpUrls.size()) {
            String str = this.backUpUrls.get(this.curBackUpUrlIndex);
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            return "";
        }
        return "";
    }

    public int getDownloadProcess() {
        if (this.totalBytes <= 0) {
            return 0;
        }
        if (getCurBytes() > this.totalBytes) {
            return 100;
        }
        return (int) ((getCurBytes() * 100) / this.totalBytes);
    }

    public double getDownloadSpeed() {
        double curBytes = getCurBytes() / 1048576.0d;
        double realDownloadTime = getRealDownloadTime() / 1000.0d;
        if (curBytes > 0.0d && realDownloadTime > 0.0d) {
            return curBytes / realDownloadTime;
        }
        return -1.0d;
    }

    public boolean isAutoInstallWithoutNotification() {
        if (this.isAutoInstallWithoutNotification == null) {
            if (!TextUtils.isEmpty(this.extra)) {
                try {
                    this.isAutoInstallWithoutNotification = Boolean.valueOf(new JSONObject(this.extra).optBoolean("auto_install_without_notification", false));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "isAutoInstallWithoutNotification", "org/json/JSONException", ProfileManager.VERSION);
                    this.isAutoInstallWithoutNotification = Boolean.FALSE;
                }
            } else {
                this.isAutoInstallWithoutNotification = Boolean.FALSE;
            }
        }
        return this.isAutoInstallWithoutNotification.booleanValue();
    }

    public boolean isCanResumeFromBreakPointStatus() {
        int status = getStatus();
        if (status == 4 || status == 3 || status == -1 || status == 5 || status == 8 || ((status == 1 || status == 2) && getCurBytes() > 0)) {
            return true;
        }
        return false;
    }

    public boolean isFileDataExists() {
        if (isEntityInvalid()) {
            return false;
        }
        File file = new File(getTempPath(), getTempName());
        boolean zExists = file.exists();
        boolean zIsDirectory = file.isDirectory();
        if (!zExists || zIsDirectory) {
            return false;
        }
        return true;
    }

    public boolean isFirstDownload() {
        if (!this.isFirstDownload || TextUtils.isEmpty(getTempPath()) || TextUtils.isEmpty(getTempName())) {
            return false;
        }
        return !new File(getTempPath(), getTempName()).exists();
    }

    public boolean isIgnoreInterceptor() {
        if (this.ignoreInterceptor == null) {
            ensureDBJsonData();
            boolean z = false;
            if (this.dbJsonData.optInt("ignore_intercept", 0) == 1) {
                z = true;
            }
            this.ignoreInterceptor = Boolean.valueOf(z);
        }
        return this.ignoreInterceptor.booleanValue();
    }

    public boolean isPauseByNotification() {
        if (!TextUtils.isEmpty(this.extra)) {
            try {
                return new JSONObject(this.extra).optBoolean("pause_by_notification");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "isPauseByNotification", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }

    public boolean trySwitchToNextBackupUrl() {
        if (this.backUpUrlUsed) {
            this.curBackUpUrlIndex++;
        }
        List<String> list = this.backUpUrls;
        if (list != null && list.size() != 0 && this.curBackUpUrlIndex >= 0) {
            while (this.curBackUpUrlIndex < this.backUpUrls.size()) {
                if (!TextUtils.isEmpty(this.backUpUrls.get(this.curBackUpUrlIndex))) {
                    this.backUpUrlUsed = true;
                    return true;
                }
                this.curBackUpUrlIndex++;
            }
        }
        return false;
    }

    public void unsafeEnsureDBJsonData() {
        if (this.dbJsonData != null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(this.dbJsonDataString)) {
                this.dbJsonData = new JSONObject(this.dbJsonDataString);
            } else {
                this.dbJsonData = new JSONObject();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mo.DownloadInfo", "unsafeEnsureDBJsonData", "java/lang/Throwable", ProfileManager.VERSION);
            this.dbJsonData = new JSONObject();
        }
        this.dbJsonDataString = null;
    }

    public void updateSpData() {
        Context appContext;
        if (this.spData != null && (appContext = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext()) != null) {
            KevaSpAopHook.getSharedPreferences(appContext, "sp_download_info", 0).edit().putString(Integer.toString(getId()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.spData)).apply();
        }
    }

    private void ensureSpData() {
        if (this.spData == null) {
            Context appContext = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext();
            if (appContext != null) {
                String string = KevaSpAopHook.getSharedPreferences(appContext, "sp_download_info", 0).getString(Long.toString(getId()), "");
                if (!TextUtils.isEmpty(string)) {
                    try {
                        this.spData = new JSONObject(string);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "ensureSpData", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            if (this.spData == null) {
                this.spData = new JSONObject();
            }
        }
    }

    private void parseMonitorSetting() {
        if (OPTIMIZE_MONITOR_LOAD && !TextUtils.isEmpty(this.monitorScene)) {
            return;
        }
        unsafeEnsureDBJsonData();
        this.needSDKMonitor = this.dbJsonData.optBoolean("need_sdk_monitor", false);
        this.monitorScene = this.dbJsonData.optString("monitor_scene", "");
        JSONArray jSONArrayOptJSONArray = this.dbJsonData.optJSONArray("extra_monitor_status");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            this.extraMonitorStatus = new int[jSONArrayOptJSONArray.length()];
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.extraMonitorStatus[i] = jSONArrayOptJSONArray.optInt(i);
            }
        }
    }

    public String getConnectionUrl() {
        List<String> list;
        int i;
        List<String> list2;
        String str = this.url;
        if (getStatus() == 8 && (list2 = this.forbiddenBackupUrls) != null && !list2.isEmpty() && !this.backUpUrlUsed) {
            return this.forbiddenBackupUrls.get(0);
        }
        if (this.backUpUrlUsed && (list = this.backUpUrls) != null && list.size() > 0 && (i = this.curBackUpUrlIndex) >= 0 && i < this.backUpUrls.size()) {
            String str2 = this.backUpUrls.get(this.curBackUpUrlIndex);
            if (TextUtils.isEmpty(str2)) {
                return str;
            }
            return str2;
        }
        if (TextUtils.isEmpty(this.url) || !this.url.startsWith("https") || !this.needHttpsToHttpRetry || !this.httpsToHttpRetryUsed) {
            return str;
        }
        return this.url.replaceFirst("https", "http");
    }

    public PackageInfo getPackageInfoWithCache() {
        ensureDBJsonData();
        String strOptString = this.dbJsonData.optString("app_package_info");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        try {
            String[] strArrSplit = strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            PackageInfo packageInfo = new PackageInfo();
            m803x5ee0da90(packageInfo, strArrSplit[0]);
            packageInfo.versionName = strArrSplit[1];
            packageInfo.versionCode = Integer.parseInt(strArrSplit[2]);
            return packageInfo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mo.DownloadInfo", "getPackageInfoWithCache", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadInfo{id=");
        sb.append(this.id);
        sb.append(", name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", title='");
        sb.append(this.title);
        sb.append('\'');
        sb.append(", url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", savePath='");
        sb.append(this.savePath);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public boolean isFileDataValid() {
        if (isEntityInvalid()) {
            return false;
        }
        File file = new File(getTempPath(), getTempName());
        boolean zExists = file.exists();
        boolean zIsDirectory = file.isDirectory();
        if (Logger.debugScene(this)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Temp file:");
            sb.append(file);
            sb.append("IsExists:");
            sb.append(zExists);
            sb.append(" isDirectory: ");
            sb.append(zIsDirectory);
            Logger.taskDebug("DownloadInfo", this, "isFileDataValid", StringBuilderCache.release(sb));
        }
        if (zExists && !zIsDirectory) {
            long length = file.length();
            long curBytes = getCurBytes();
            if (curBytes > 0) {
                long j = this.totalBytes;
                if (j > 0 && this.chunkCount > 0 && length >= curBytes && length <= j) {
                    if (Logger.debugScene(this)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Valid, FileLength+");
                        sb2.append(length);
                        sb2.append(" curBytes:");
                        sb2.append(curBytes);
                        Logger.taskDebug("DownloadInfo", this, "isFileDataValid", StringBuilderCache.release(sb2));
                        return true;
                    }
                    return true;
                }
            }
            if (Logger.debugScene(this)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Invalid, Cur = ");
                sb3.append(curBytes);
                sb3.append(",totalBytes =");
                sb3.append(this.totalBytes);
                sb3.append(",fileLength=");
                sb3.append(length);
                sb3.append(", chunkCount:");
                sb3.append(this.chunkCount);
                Logger.taskDebug("DownloadInfo", this, "isFileDataValid", StringBuilderCache.release(sb3));
            }
        }
        return false;
    }

    public boolean isFileDataValidOptimize() {
        if (isEntityInvalid()) {
            return false;
        }
        File file = new File(getTempPath(), getTempName());
        boolean zExists = file.exists();
        if (!zExists) {
            if (Logger.debugScene(this)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Temp file:");
                sb.append(file);
                sb.append("IsExists:");
                sb.append(zExists);
                Logger.taskDebug("DownloadInfo", this, "isFileDataValid", StringBuilderCache.release(sb));
            }
            return false;
        }
        boolean zIsDirectory = file.isDirectory();
        if (zIsDirectory) {
            if (Logger.debugScene(this)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Temp file:");
                sb2.append(file);
                sb2.append("IsDirectory:");
                sb2.append(zIsDirectory);
                Logger.taskDebug("DownloadInfo", this, "isFileDataValid", StringBuilderCache.release(sb2));
            }
            return false;
        }
        long curBytes = getCurBytes();
        if (curBytes > 0 && this.totalBytes > 0 && this.chunkCount > 0) {
            long length = file.length();
            if (length >= curBytes && length <= this.totalBytes) {
                if (Logger.debugScene(this)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Valid, FileLength+");
                    sb3.append(length);
                    sb3.append(" curBytes:");
                    sb3.append(curBytes);
                    Logger.taskDebug("DownloadInfo", this, "isFileDataValid", StringBuilderCache.release(sb3));
                    return true;
                }
                return true;
            }
            if (Logger.debugScene(this)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Invalid, Cur = ");
                sb4.append(curBytes);
                sb4.append(",totalBytes =");
                sb4.append(this.totalBytes);
                sb4.append(",fileLength=");
                sb4.append(length);
                sb4.append(", chunkCount:");
                sb4.append(this.chunkCount);
                Logger.taskDebug("DownloadInfo", this, "isFileDataValid", StringBuilderCache.release(sb4));
            }
            return false;
        }
        if (Logger.debugScene(this)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Invalid, Cur = ");
            sb5.append(curBytes);
            sb5.append(",totalBytes =");
            sb5.append(this.totalBytes);
            sb5.append(", chunkCount:");
            sb5.append(this.chunkCount);
            Logger.taskDebug("DownloadInfo", this, "isFileDataValid", StringBuilderCache.release(sb5));
        }
        return false;
    }

    public String toDetailString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadInfo{id=");
        sb.append(this.id);
        sb.append(", name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", title='");
        sb.append(this.title);
        sb.append('\'');
        sb.append(", url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", savePath='");
        sb.append(this.savePath);
        sb.append('\'');
        sb.append(", tempPath='");
        sb.append(this.tempPath);
        sb.append('\'');
        sb.append(", onlyWifi=");
        sb.append(this.onlyWifi);
        sb.append(", extra='");
        sb.append(this.extra);
        sb.append('\'');
        sb.append(", extraHeaders=");
        sb.append(this.extraHeaders);
        sb.append(", maxBytes=");
        sb.append(this.maxBytes);
        sb.append(", outIp=");
        sb.append(Arrays.toString(this.outIp));
        sb.append(", outSize=");
        sb.append(Arrays.toString(this.outSize));
        sb.append(", retryCount=");
        sb.append(this.retryCount);
        sb.append(", backUpUrlRetryCount=");
        sb.append(this.backUpUrlRetryCount);
        sb.append(", force=");
        sb.append(this.force);
        sb.append(", needPostProgress=");
        sb.append(this.needPostProgress);
        sb.append(", maxProgressCount=");
        sb.append(this.maxProgressCount);
        sb.append(", minProgressTimeMsInterval=");
        sb.append(this.minProgressTimeMsInterval);
        sb.append(", backUpUrls=");
        sb.append(this.backUpUrls);
        sb.append(", showNotification=");
        sb.append(this.showNotification);
        sb.append(", mimeType='");
        sb.append(this.mimeType);
        sb.append('\'');
        sb.append(", needHttpsToHttpRetry=");
        sb.append(this.needHttpsToHttpRetry);
        sb.append(", cacheLifeTimeMax=");
        sb.append(this.cacheLifeTimeMax);
        sb.append(", pcdnUrls=");
        sb.append(this.pcdnUrls);
        sb.append(", cdnUrls=");
        sb.append(this.cdnUrls);
        sb.append(", pcdnUrlsStr='");
        sb.append(this.pcdnUrlsStr);
        sb.append('\'');
        sb.append(", cdnUrlsStr='");
        sb.append(this.cdnUrlsStr);
        sb.append('\'');
        sb.append(", packageName='");
        sb.append(this.packageName);
        sb.append('\'');
        sb.append(", filePackageName='");
        sb.append(this.filePackageName);
        sb.append('\'');
        sb.append(", md5='");
        sb.append(this.md5);
        sb.append('\'');
        sb.append(", allConnectTime=");
        sb.append(this.allConnectTime);
        sb.append(", needDefaultHttpServiceBackUp=");
        sb.append(this.needDefaultHttpServiceBackUp);
        sb.append(", eTag='");
        sb.append(this.eTag);
        sb.append('\'');
        sb.append(", curRetryTime=");
        sb.append(this.curRetryTime);
        sb.append(", asyncHandleStatus=");
        sb.append(this.asyncHandleStatus);
        sb.append(", ignoreDataVerify=");
        sb.append(this.ignoreDataVerify);
        sb.append(", needIndependentProcess=");
        sb.append(this.needIndependentProcess);
        sb.append(", needCurrentProcess=");
        sb.append(this.needCurrentProcess);
        sb.append(", supportPartial=");
        sb.append(this.supportPartial);
        sb.append(", iconUrl='");
        sb.append(this.iconUrl);
        sb.append('\'');
        sb.append(", curNetworkRetryCount=");
        sb.append(this.curNetworkRetryCount);
        sb.append(", needSDKMonitor=");
        sb.append(this.needSDKMonitor);
        sb.append(", monitorScene='");
        sb.append(this.monitorScene);
        sb.append('\'');
        sb.append(", extraMonitorStatus=");
        sb.append(Arrays.toString(this.extraMonitorStatus));
        sb.append(", expiredRedownload=");
        sb.append(this.expiredRedownload);
        sb.append(", expiredHttpCheck=");
        sb.append(this.expiredHttpCheck);
        sb.append(", deleteCacheIfCheckFailed=");
        sb.append(this.deleteCacheIfCheckFailed);
        sb.append(", successByCache=");
        sb.append(this.successByCache);
        sb.append(", ignoreInterceptor=");
        sb.append(this.ignoreInterceptor);
        sb.append(", interceptFlag=");
        sb.append(this.interceptFlag);
        sb.append(", downloadStartTimeStamp=");
        sb.append(this.downloadStartTimeStamp);
        sb.append(", downloadFinishTimeStamp=");
        sb.append(this.downloadFinishTimeStamp);
        sb.append(", installedTimeStamp=");
        sb.append(this.installedTimeStamp);
        sb.append(", hasDoInstallation=");
        sb.append(this.hasDoInstallation);
        sb.append(", networkQuality='");
        sb.append(this.networkQuality);
        sb.append('\'');
        sb.append(", curBackUpUrlIndex=");
        sb.append(this.curBackUpUrlIndex);
        sb.append(", notificationVisibility=");
        sb.append(this.notificationVisibility);
        sb.append(", chunkCount=");
        sb.append(this.chunkCount);
        sb.append(", curBytes=");
        sb.append(this.curBytes);
        sb.append(", totalBytes=");
        sb.append(this.totalBytes);
        sb.append(", xTotalBytes=");
        sb.append(this.xTotalBytes);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", isFirstDownload=");
        sb.append(this.isFirstDownload);
        sb.append(", isFirstSuccess=");
        sb.append(this.isFirstSuccess);
        sb.append(", downloadTime=");
        sb.append(this.downloadTime);
        sb.append(", realDownloadTime=");
        sb.append(this.realDownloadTime);
        sb.append(", backUpUrlUsed=");
        sb.append(this.backUpUrlUsed);
        sb.append(", httpsToHttpRetryUsed=");
        sb.append(this.httpsToHttpRetryUsed);
        sb.append(", startDownloadTime=");
        sb.append(this.startDownloadTime);
        sb.append(", realStartDownloadTime=");
        sb.append(this.realStartDownloadTime);
        sb.append(", bindValueCount=");
        sb.append(this.bindValueCount);
        sb.append(", autoResumed=");
        sb.append(this.autoResumed);
        sb.append(", showNotificationForAutoResumed=");
        sb.append(this.showNotificationForAutoResumed);
        sb.append(", showNotificationForNetworkResumed=");
        sb.append(this.showNotificationForNetworkResumed);
        sb.append(", forbiddenBackupUrls=");
        sb.append(this.forbiddenBackupUrls);
        sb.append(", byteInvalidRetryStatus=");
        sb.append(this.byteInvalidRetryStatus);
        sb.append(", enqueueType=");
        sb.append(this.enqueueType);
        sb.append(", httpStatusCode=");
        sb.append(this.httpStatusCode);
        sb.append(", httpStatusMessage='");
        sb.append(this.httpStatusMessage);
        sb.append('\'');
        sb.append(", lastNotifyProgressTime=");
        sb.append(this.lastNotifyProgressTime);
        sb.append(", isForbiddenRetryed=");
        sb.append(this.isForbiddenRetryed);
        sb.append(", appVersionCode=");
        sb.append(this.appVersionCode);
        sb.append(", throttleNetSpeed=");
        sb.append(this.throttleNetSpeed);
        sb.append(", throttleSmoothness=");
        sb.append(this.throttleSmoothness);
        sb.append(", openLimitSpeed=");
        sb.append(this.openLimitSpeed);
        sb.append(", isCacheExistsInDownloading=");
        sb.append(this.isCacheExistsInDownloading);
        sb.append(", contentEncoding='");
        sb.append(this.contentEncoding);
        sb.append('\'');
        sb.append(", addListenerToSameTask=");
        sb.append(this.addListenerToSameTask);
        sb.append(", backUpUrlsStr='");
        sb.append(this.backUpUrlsStr);
        sb.append('\'');
        sb.append(", failedException=");
        sb.append(this.failedException);
        sb.append(", pcdnStats=");
        sb.append(this.pcdnStats);
        sb.append(", spData=");
        sb.append(this.spData);
        sb.append(", dbJsonData=");
        sb.append(this.dbJsonData);
        sb.append(", dbJsonDataString='");
        sb.append(this.dbJsonDataString);
        sb.append('\'');
        sb.append(", tempCacheData=");
        sb.append(this.tempCacheData);
        sb.append(", statusAtDbInit=");
        sb.append(this.statusAtDbInit);
        sb.append(", mDownloadFromReserveWifi=");
        sb.append(this.mDownloadFromReserveWifi);
        sb.append(", packageInfoRef=");
        sb.append(this.packageInfoRef);
        sb.append(", ttnetProtectTimeout=");
        sb.append(this.ttnetProtectTimeout);
        sb.append(", addTTNetCommonParam=");
        sb.append(this.addTTNetCommonParam);
        sb.append(", accessHttpHeaderKeys=");
        sb.append(this.accessHttpHeaderKeys);
        sb.append(", httpHeaders=");
        sb.append(this.httpHeaders);
        sb.append(", isAutoInstallWithoutNotification=");
        sb.append(this.isAutoInstallWithoutNotification);
        sb.append(", callStack=");
        sb.append(this.callStack);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static void setOptimizeMonitorLoad(boolean z) {
        OPTIMIZE_MONITOR_LOAD = z;
    }

    public void setAddListenerToSameTask(boolean z) {
        this.addListenerToSameTask = z;
    }

    public void setAppVersionCode(int i) {
        this.appVersionCode = i;
    }

    public void setAsyncHandleStatus(AsyncHandleStatus asyncHandleStatus) {
        this.asyncHandleStatus = asyncHandleStatus;
    }

    public void setAutoResumed(boolean z) {
        this.autoResumed = z;
    }

    public void setBackUpUrlRetryCount(int i) {
        this.backUpUrlRetryCount = i;
    }

    public void setByteInvalidRetryStatus(ByteInvalidRetryStatus byteInvalidRetryStatus) {
        this.byteInvalidRetryStatus = byteInvalidRetryStatus;
    }

    public void setCacheExistsInDownloading(boolean z) {
        this.isCacheExistsInDownloading = z;
    }

    public void setCacheLifeTimeMax(long j) {
        this.cacheLifeTimeMax = j;
    }

    public void setCdnUrlsStr(String str) {
        this.cdnUrlsStr = str;
    }

    public void setChunkCount(int i) {
        this.chunkCount = i;
    }

    public void setContentEncoding(String str) {
        this.contentEncoding = str;
    }

    public void setCurNetworkRetryCount(int i) {
        this.curNetworkRetryCount = i;
    }

    public void setCurRetryTime(int i) {
        this.curRetryTime = i;
    }

    public void setDBInitStatus(int i) {
        this.mDBInitStatus = i;
    }

    public void setDbJsonDataString(String str) {
        this.dbJsonDataString = str;
    }

    public void setDownloadFinishTimeStamp(long j) {
        this.downloadFinishTimeStamp = j;
    }

    public void setDownloadFromReserveWifi(boolean z) {
        this.mDownloadFromReserveWifi = z;
    }

    public void setDownloadStartTimeStamp(long j) {
        this.downloadStartTimeStamp = j;
    }

    public void setDownloadTime(long j) {
        this.downloadTime = j;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setFailedException(BaseException baseException) {
        this.failedException = baseException;
    }

    public void setFilePackageName(String str) {
        this.filePackageName = str;
    }

    public void setFirstDownload(boolean z) {
        this.isFirstDownload = z;
    }

    public void setFirstSuccess(boolean z) {
        this.isFirstSuccess = z;
    }

    public void setForce(boolean z) {
        this.force = z;
    }

    public void setHasDoInstallation(boolean z) {
        this.hasDoInstallation = z;
    }

    public void setHttpHeaders(Map<String, String> map) {
        this.httpHeaders = map;
    }

    public void setHttpRequestHeader(String str) {
        this.httpRequestHeader = str;
    }

    public void setHttpResponseHeader(String str) {
        this.httpResponseHeader = str;
    }

    public void setHttpStatusCode(int i) {
        this.httpStatusCode = i;
    }

    public void setHttpStatusMessage(String str) {
        this.httpStatusMessage = str;
    }

    public void setHttpsToHttpRetryUsed(boolean z) {
        this.httpsToHttpRetryUsed = z;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setIgnoreDataVerify(boolean z) {
        this.ignoreDataVerify = z;
    }

    public void setInstalledTimeStamp(long j) {
        this.installedTimeStamp = j;
    }

    public void setInterceptFlag(int i) {
        this.interceptFlag = i;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setMd5Time(long j) {
        this.md5Time = j;
    }

    public void setMimeType(String str) {
        this.mimeType = str;
    }

    public void setMonitorScene(String str) {
        this.monitorScene = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNeedDefaultHttpServiceBackUp(boolean z) {
        this.needDefaultHttpServiceBackUp = z;
    }

    public void setNeedHttpsToHttpRetry(boolean z) {
        this.needHttpsToHttpRetry = z;
    }

    public void setNeedIndependentProcess(boolean z) {
        this.needIndependentProcess = z;
    }

    public void setNetworkQuality(String str) {
        this.networkQuality = str;
    }

    public void setNotificationVisibility(int i) {
        this.notificationVisibility = i;
    }

    public void setOnlyWifi(boolean z) {
        this.onlyWifi = z;
    }

    public void setOpenLimitSpeed(boolean z) {
        this.openLimitSpeed = z;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setPcdnStats(JSONObject jSONObject) {
        this.pcdnStats = jSONObject;
    }

    public void setPcdnUrlsStr(String str) {
        this.pcdnUrlsStr = str;
    }

    public void setRealBackDownloadTime(long j) {
        this.realBackDownloadTime = j;
    }

    public void setRealDownloadTime(long j) {
        this.realDownloadTime = j;
    }

    public void setRequestLog(String str) {
        this.requestLog = str;
    }

    public void setRetryCount(int i) {
        this.retryCount = i;
    }

    public void setSavePath(String str) {
        this.savePath = str;
    }

    public void setShowNotification(boolean z) {
        this.showNotification = z;
    }

    public void setShowNotificationForAutoResumed(boolean z) {
        this.showNotificationForAutoResumed = z;
    }

    public void setShowNotificationForNetworkResumed(boolean z) {
        this.showNotificationForNetworkResumed = z;
    }

    public void setStatusAtDbInit(int i) {
        this.statusAtDbInit = i;
    }

    public void setSuccessByCache(boolean z) {
        this.successByCache = z;
    }

    public void setSupportPartial(boolean z) {
        this.supportPartial = z;
    }

    public void setTaskSleepTime(int i) {
        this.mTaskSleepTime = i;
    }

    public void setTempPath(String str) {
        this.tempPath = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTotalBytes(long j) {
        this.totalBytes = j;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVerifyCurBytes(long j) {
        this.verifyCurBytes = j;
    }

    public void setXTotalBytes(long j) {
        this.xTotalBytes = j;
    }

    public void seteTag(String str) {
        this.eTag = str;
    }

    public void setPackageInfo(PackageInfo packageInfo) {
        this.packageInfoRef = new SoftReference<>(packageInfo);
    }

    public void setRedirectPartialUrlResults(String str) {
        safePutToDBJsonData("redirect_partial_url_results", str);
    }

    public int getAntiHijackErrorCode(int i) {
        ensureDBJsonData();
        return this.dbJsonData.optInt("anti_hijack_error_code", i);
    }

    public int getDBJsonInt(String str) {
        ensureDBJsonData();
        return this.dbJsonData.optInt(str);
    }

    public String getDBJsonString(String str) {
        ensureDBJsonData();
        return this.dbJsonData.optString(str);
    }

    public int getSpIntVal(String str) {
        ensureSpData();
        return this.spData.optInt(str, 0);
    }

    public long getSpLongVal(String str) {
        ensureSpData();
        return this.spData.optLong(str, 0L);
    }

    public String getSpStringVal(String str) {
        ensureSpData();
        return this.spData.optString(str, null);
    }

    public void setAntiHijackErrorCode(int i) {
        safePutToDBJsonData("anti_hijack_error_code", Integer.valueOf(i));
    }

    public void setBackCurBytes(long j) {
        AtomicLong atomicLong = this.backCurBytes;
        if (atomicLong != null) {
            atomicLong.set(j);
        } else {
            this.backCurBytes = new AtomicLong(j);
        }
    }

    public void setCurBytes(long j) {
        AtomicLong atomicLong = this.curBytes;
        if (atomicLong != null) {
            atomicLong.set(j);
        } else {
            this.curBytes = new AtomicLong(j);
        }
    }

    public void setFirstSpeedTime(long j) {
        safePutToDBJsonData("dbjson_key_first_speed_time", Long.valueOf(j));
    }

    public void setLinkMode(int i) {
        safePutToDBJsonData("link_mode", Integer.valueOf(i));
    }

    public void setRetryScheduleCount(int i) {
        safePutToDBJsonData("retry_schedule_count", Integer.valueOf(i));
    }

    public void setSavePathRedirected(boolean z) {
        safePutToDBJsonData("is_save_path_redirected", Boolean.valueOf(z));
    }

    public void setStatus(int i) {
        AtomicInteger atomicInteger = this.status;
        if (atomicInteger != null) {
            atomicInteger.set(i);
        } else {
            this.status = new AtomicInteger(i);
        }
    }

    public void setTTMd5CheckStatus(int i) {
        safePutToDBJsonData("ttmd5_check_status", Integer.valueOf(i));
    }

    public void setThrottleNetSpeed(long j) {
        setThrottleNetSpeed(j, -1);
    }

    public DownloadInfo(Cursor cursor) {
        this.needDefaultHttpServiceBackUp = true;
        this.asyncHandleStatus = AsyncHandleStatus.ASYNC_HANDLE_NONE;
        this.supportPartial = true;
        this.needSDKMonitor = true;
        this.interceptFlag = -1;
        this.chunkCount = 1;
        this.isFirstDownload = true;
        this.isFirstSuccess = true;
        this.byteInvalidRetryStatus = ByteInvalidRetryStatus.BYTE_INVALID_RETRY_STATUS_NONE;
        this.enqueueType = EnqueueType.ENQUEUE_NONE;
    }

    public long getMinByteIntervalForPostToMainThread(long j) {
        int i = this.maxProgressCount;
        if (i <= 0) {
            i = 100;
        }
        long j2 = j / (i + 1);
        if (j2 <= 0) {
            return Config.DEFAULT_MAX_FILE_LENGTH;
        }
        return j2;
    }

    public void increaseAllConnectTime(long j) {
        if (j > 0) {
            getAllConnectTime();
            safePutToDBJsonData("dbjson_key_all_connect_time", Long.valueOf(this.allConnectTime.addAndGet(j)));
        }
    }

    public void increaseCurBytes(long j) {
        this.curBytes.addAndGet(j);
        if (!this.fastDownload && AppStatusManager.getInstance().isAppBackground()) {
            this.backCurBytes.addAndGet(j);
        }
    }

    public void increaseDownloadPrepareTime(long j) {
        if (this.fastDownload) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (jCurrentTimeMillis > 0) {
            safePutToDBJsonData("dbjson_key_download_prepare_time", Long.valueOf(getDownloadPrepareTime() + jCurrentTimeMillis));
        }
    }

    public void resetDataForEtagEndure(String str) throws JSONException {
        setCurBytes(0L, true);
        setBackCurBytes(0L);
        setTotalBytes(0L);
        seteTag(str);
        setChunkCount(1);
        setLastModified(null);
        this.downloadTime = 0L;
        this.realStartDownloadTime = 0L;
        this.realDownloadTime = 0L;
        this.realBackDownloadTime = 0L;
    }

    public void setBackUpUrlsStr(String str) {
        if (!TextUtils.isEmpty(str) && getStatus() != -3) {
            this.backUpUrlsStr = str;
            this.backUpUrls = DownloadUtils.jsonStringTolist(str);
        }
    }

    public void setCacheExpiredTime(long j) throws JSONException {
        ensureSpData();
        try {
            this.spData.put("cache-control/expired_time", j);
            updateSpData();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "setCacheExpiredTime", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setFailedResumeCount(int i) throws JSONException {
        ensureSpData();
        try {
            this.spData.put("failed_resume_count", i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "setFailedResumeCount", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setLastFailedResumeTime(long j) throws JSONException {
        ensureSpData();
        try {
            this.spData.put("last_failed_resume_time", j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "setLastFailedResumeTime", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setLastModified(String str) throws JSONException {
        ensureSpData();
        try {
            this.spData.put("last-modified", str);
            updateSpData();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "setLastModified", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setLastUninstallResumeTime(long j) throws JSONException {
        ensureSpData();
        try {
            this.spData.put("last_unins_resume_time", j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "setLastUninstallResumeTime", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setPausedResumeCount(int i) throws JSONException {
        ensureSpData();
        try {
            this.spData.put("paused_resume_count", i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "setPausedResumeCount", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setUninstallResumeCount(int i) throws JSONException {
        ensureSpData();
        try {
            this.spData.put("unins_resume_count", i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "setUninstallResumeCount", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void updateCurRetryTime(int i) {
        int i2;
        if (this.backUpUrlUsed) {
            i2 = this.backUpUrlRetryCount;
        } else {
            i2 = this.retryCount;
        }
        int i3 = i2 - i;
        this.curRetryTime = i3;
        if (i3 < 0) {
            this.curRetryTime = 0;
        }
    }

    private void convertEnqueueType(int i) {
        EnqueueType enqueueType = EnqueueType.ENQUEUE_HEAD;
        if (i == enqueueType.ordinal()) {
            this.enqueueType = enqueueType;
            return;
        }
        EnqueueType enqueueType2 = EnqueueType.ENQUEUE_TAIL;
        if (i == enqueueType2.ordinal()) {
            this.enqueueType = enqueueType2;
            return;
        }
        EnqueueType enqueueType3 = EnqueueType.NEW_ENQUEUE_NORMAL;
        if (i == enqueueType3.ordinal()) {
            this.enqueueType = enqueueType3;
            return;
        }
        EnqueueType enqueueType4 = EnqueueType.NEW_ENQUEUE_IMMEDIATE;
        if (i == enqueueType4.ordinal()) {
            this.enqueueType = enqueueType4;
        } else {
            this.enqueueType = EnqueueType.ENQUEUE_NONE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void refreshBackupUrls(boolean z) {
        List<String> list = this.forbiddenBackupUrls;
        if (list != null && list.size() > z) {
            List<String> list2 = this.backUpUrls;
            if (list2 == null) {
                this.backUpUrls = new ArrayList();
            } else {
                list2.clear();
            }
            this.backUpUrlUsed = false;
            this.curBackUpUrlIndex = 0;
            for (int i = z; i < this.forbiddenBackupUrls.size(); i++) {
                this.backUpUrls.add(this.forbiddenBackupUrls.get(i));
            }
        }
    }

    public boolean equalsTask(DownloadInfo downloadInfo) {
        String str;
        String str2;
        if (downloadInfo == null || (str = this.url) == null || !str.equals(downloadInfo.getUrl()) || (str2 = this.savePath) == null || !str2.equals(downloadInfo.getSavePath())) {
            return false;
        }
        return true;
    }

    public void setInstallBizParamsJson(String str) throws JSONException {
        ensureSpData();
        try {
            this.spData.put("install_biz_params_json", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "setInstallBizParamsJson", "java/lang/Exception", ProfileManager.VERSION);
            int i = this.id;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error:");
            sb.append(e);
            Logger.taskError("DownloadInfo", i, "setInstallBizParamsJson", StringBuilderCache.release(sb));
        }
    }

    public void setInstallBizType(String str) throws JSONException {
        ensureSpData();
        try {
            this.spData.put("install_biz_type", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "setInstallBizType", "java/lang/Exception", ProfileManager.VERSION);
            int i = this.id;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error:");
            sb.append(e);
            Logger.taskError("DownloadInfo", i, "setInstallBizType", StringBuilderCache.release(sb));
        }
    }

    public void setInstallCertId(String str) throws JSONException {
        ensureSpData();
        try {
            this.spData.put("install_cert_id", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "setInstallCertId", "java/lang/Exception", ProfileManager.VERSION);
            int i = this.id;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error:");
            sb.append(e);
            Logger.taskError("DownloadInfo", i, "setInstallCertId", StringBuilderCache.release(sb));
        }
    }

    public void setPackageInfoToCache(PackageInfo packageInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(com_ss_android_socialbase_downloader_model_DownloadInfo_1844429415_android_content_pm_PackageInfo_packageName(packageInfo));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(packageInfo.versionName);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(packageInfo.versionCode);
        safePutToDBJsonData("app_package_info", StringBuilderCache.release(sb));
    }

    public void setPauseByNotification(boolean z) throws JSONException {
        JSONObject jSONObject;
        try {
            if (TextUtils.isEmpty(this.extra)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(this.extra);
            }
            jSONObject.put("pause_by_notification", z);
            this.extra = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "setPauseByNotification", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void updateRealDownloadTime(boolean z) {
        long jNanoTime = System.nanoTime();
        long j = this.realStartDownloadTime;
        if (j <= 0) {
            if (z) {
                this.realStartDownloadTime = jNanoTime;
                return;
            }
            return;
        }
        long j2 = jNanoTime - j;
        if (z) {
            this.realStartDownloadTime = jNanoTime;
        } else {
            this.realStartDownloadTime = 0L;
        }
        if (j2 > 0) {
            this.realDownloadTime += j2;
            if (!this.fastDownload && AppStatusManager.getInstance().isAppBackground()) {
                this.realBackDownloadTime += j2;
            }
        }
    }

    public DownloadInfo(Parcel parcel) {
        this.needDefaultHttpServiceBackUp = true;
        this.asyncHandleStatus = AsyncHandleStatus.ASYNC_HANDLE_NONE;
        this.supportPartial = true;
        this.needSDKMonitor = true;
        this.interceptFlag = -1;
        this.chunkCount = 1;
        this.isFirstDownload = true;
        this.isFirstSuccess = true;
        this.byteInvalidRetryStatus = ByteInvalidRetryStatus.BYTE_INVALID_RETRY_STATUS_NONE;
        this.enqueueType = EnqueueType.ENQUEUE_NONE;
        readFromParcel(parcel);
    }

    private void mergeAuxiliaryJSONObject(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        ensureDBJsonData();
        synchronized (this.dbJsonData) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (!this.dbJsonData.has(next) && objOpt != null) {
                        this.dbJsonData.put(next, objOpt);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "mergeAuxiliaryJSONObject", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.dbJsonDataString = null;
        }
        parseMonitorSetting();
    }

    public DownloadInfo(RawBuilder rawBuilder) {
        this.needDefaultHttpServiceBackUp = true;
        this.asyncHandleStatus = AsyncHandleStatus.ASYNC_HANDLE_NONE;
        this.supportPartial = true;
        this.needSDKMonitor = true;
        this.interceptFlag = -1;
        this.chunkCount = 1;
        this.isFirstDownload = true;
        this.isFirstSuccess = true;
        this.byteInvalidRetryStatus = ByteInvalidRetryStatus.BYTE_INVALID_RETRY_STATUS_NONE;
        this.enqueueType = EnqueueType.ENQUEUE_NONE;
        this.id = rawBuilder.id;
        this.name = rawBuilder.name;
        this.title = rawBuilder.title;
        this.url = rawBuilder.url;
        this.savePath = rawBuilder.savePath;
        this.tempPath = rawBuilder.tempPath;
        this.chunkCount = rawBuilder.chunkCount;
        setStatus(rawBuilder.status);
        setCurBytes(rawBuilder.curBytes);
        setBackCurBytes(rawBuilder.backCurBytes);
        this.totalBytes = rawBuilder.totalBytes;
        this.eTag = rawBuilder.etag;
        this.onlyWifi = rawBuilder.onlyWifi;
        this.force = rawBuilder.force;
        this.retryCount = rawBuilder.retryCount;
        this.extra = rawBuilder.extra;
        this.mimeType = rawBuilder.mimeType;
        this.showNotification = rawBuilder.showNotification;
        this.notificationVisibility = rawBuilder.notificationVisibility;
        this.isFirstDownload = rawBuilder.isFirstDownload;
        this.isFirstSuccess = rawBuilder.isFirstSuccess;
        this.needHttpsToHttpRetry = rawBuilder.needHttpsToHttpRetry;
        this.downloadTime = rawBuilder.downloadTime;
        this.packageName = rawBuilder.packageName;
        this.md5 = rawBuilder.md5;
        this.curRetryTime = rawBuilder.curRetryTime;
        this.needDefaultHttpServiceBackUp = rawBuilder.needDefaultHttpServiceBackUp;
        this.backUpUrlsStr = rawBuilder.backUpUrlsStr;
        this.backUpUrlRetryCount = rawBuilder.backUpUrlRetryCount;
        this.realDownloadTime = rawBuilder.realDownloadTime;
        this.realBackDownloadTime = rawBuilder.realBackDownloadTime;
        this.needIndependentProcess = rawBuilder.needIndependentProcess;
        this.needCurrentProcess = rawBuilder.needCurrentProcess;
        this.dbJsonDataString = rawBuilder.dbJsonDataString;
        this.iconUrl = rawBuilder.iconUrl;
        this.appVersionCode = rawBuilder.appVersionCode;
        this.downloadStartTimeStamp = rawBuilder.downloadStartTimeStamp;
        this.downloadFinishTimeStamp = rawBuilder.downloadFinishTimeStamp;
        this.installedTimeStamp = rawBuilder.installedTimeStamp;
        this.hasDoInstallation = rawBuilder.hasDoInstallation;
        this.pcdnUrlsStr = rawBuilder.pcdnUrlsStr;
        this.cdnUrlsStr = rawBuilder.cdnUrlsStr;
        this.cacheLifeTimeMax = rawBuilder.cacheLifeTimeMax;
        this.monitorScene = rawBuilder.monitorScene;
        try {
            parseMonitorSetting();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mo.DownloadInfo", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public DownloadInfo(Builder builder) throws JSONException {
        this.needDefaultHttpServiceBackUp = true;
        this.asyncHandleStatus = AsyncHandleStatus.ASYNC_HANDLE_NONE;
        this.supportPartial = true;
        this.needSDKMonitor = true;
        this.interceptFlag = -1;
        this.chunkCount = 1;
        this.isFirstDownload = true;
        this.isFirstSuccess = true;
        this.byteInvalidRetryStatus = ByteInvalidRetryStatus.BYTE_INVALID_RETRY_STATUS_NONE;
        this.enqueueType = EnqueueType.ENQUEUE_NONE;
        if (builder == null) {
            return;
        }
        int i = 0;
        this.status = new AtomicInteger(0);
        this.curBytes = new AtomicLong(0L);
        this.monitorScene = builder.monitorScene;
        this.fastDownload = builder.fastDownload;
        this.name = builder.name;
        this.url = builder.url;
        String downloadPath = builder.savePath;
        if (TextUtils.isEmpty(downloadPath)) {
            try {
                downloadPath = DownloadDirUtils.getDownloadPath();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mo.DownloadInfo", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        this.savePath = downloadPath;
        this.handleRequest = builder.handleRequest;
        if (builder.fastDownload) {
            this.tempPath = DownloadDirUtils.getDownloadFastTempPath();
            return;
        }
        this.backCurBytes = new AtomicLong(0L);
        this.tempPath = builder.tempPath;
        unsafeEnsureDBJsonData();
        unsafePutToDBJsonData("task_key", builder.taskKey);
        if (TextUtils.isEmpty(this.tempPath) && !DownloadDirUtils.isSavePathSecurity(downloadPath)) {
            this.tempPath = DownloadDirUtils.getDownloadTempPath();
        }
        if (builder.distinctDirectory && ((IDownloadProcessDispatcherService) DownloadServiceManager.getService(IDownloadProcessDispatcherService.class)).getDownloadInfo(getId()) == null) {
            this.savePath = DownloadUtils.generateDistinctDirectory(this.savePath, this.url);
            this.tempPath = DownloadUtils.generateDistinctDirectory(this.tempPath, this.url);
        }
        this.extra = builder.extra;
        this.onlyWifi = builder.onlyWifi;
        this.extraHeaders = builder.extraHeaders;
        this.maxBytes = builder.maxBytes;
        this.retryCount = builder.retryCount;
        this.backUpUrlRetryCount = builder.backUpUrlRetryCount;
        this.force = builder.force;
        this.outIp = builder.outIp;
        this.outSize = builder.outSize;
        this.needPostProgress = builder.needPostProgress;
        this.maxProgressCount = builder.maxProgressCount;
        this.minProgressTimeMsInterval = builder.minProgressTimeMsInterval;
        this.backUpUrls = builder.backUpUrls;
        this.showNotification = builder.showNotification;
        this.mimeType = builder.mimeType;
        this.needHttpsToHttpRetry = builder.needHttpsToHttpRetry;
        this.autoResumed = builder.autoResumed;
        this.showNotificationForAutoResumed = builder.showNotificationForAutoResumed;
        this.needDefaultHttpServiceBackUp = builder.needDefaultHttpServiceBackUp;
        this.packageName = builder.packageName;
        this.md5 = builder.md5;
        this.needIndependentProcess = builder.needIndependentProcess;
        this.needCurrentProcess = builder.needCurrentProcess;
        this.enqueueType = builder.enqueueType;
        this.ignoreDataVerify = builder.ignoreDataVerify;
        this.addListenerToSameTask = builder.addListenerToSameTask;
        this.iconUrl = builder.iconUrl;
        this.throttleNetSpeed = builder.throttleNetSpeed;
        this.throttleSmoothness = builder.throttleSmoothness;
        this.openLimitSpeed = builder.openLimitSpeed;
        this.title = builder.title;
        this.callStack = builder.callStack;
        JSONObject jSONObject = builder.downloadSetting;
        if (jSONObject != null) {
            DownloadSetting.addTaskDownloadSetting(getId(), builder.monitorScene, jSONObject);
            unsafePutToDBJsonData("download_setting", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        unsafePutToDBJsonData("dbjson_key_expect_file_length", Long.valueOf(builder.expectFileLength));
        unsafePutToDBJsonData("executor_group", Integer.valueOf(builder.executorGroup));
        unsafePutToDBJsonData("auto_install", Integer.valueOf(builder.autoInstall ? 1 : 0));
        this.needSDKMonitor = builder.needSDKMonitor;
        this.extraMonitorStatus = builder.extraMonitorStatus;
        this.expiredRedownload = builder.expiredRedownload;
        this.expiredHttpCheck = builder.expiredHttpCheck;
        this.deleteCacheIfCheckFailed = builder.deleteCacheIfCheckFailed;
        this.ttnetProtectTimeout = builder.ttnetProtectTimeout;
        this.addTTNetCommonParam = builder.addTTNetCommonParam;
        Boolean boolValueOf = Boolean.valueOf(builder.ignoreInterceptor);
        this.ignoreInterceptor = boolValueOf;
        if (boolValueOf.booleanValue() || ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getDownloadInterceptor() == null) {
            this.interceptFlag = 0;
        }
        this.accessHttpHeaderKeys = builder.accessHttpHeaderKeys;
        this.pcdnUrls = builder.pcdnUrls;
        this.cdnUrls = builder.cdnUrls;
        this.cacheLifeTimeMax = builder.cacheLifeTimeMax;
        unsafePutToDBJsonData("ignore_intercept", Integer.valueOf(builder.ignoreInterceptor ? 1 : 0));
        unsafePutToDBJsonData("start_offset", Long.valueOf(builder.startOffset));
        unsafePutToDBJsonData("end_offset", Long.valueOf(builder.endOffset));
        if (OPTIMIZE_MONITOR_LOAD) {
            return;
        }
        unsafePutToDBJsonData("need_sdk_monitor", Boolean.valueOf(this.needSDKMonitor));
        unsafePutToDBJsonData("monitor_scene", this.monitorScene);
        try {
            JSONArray jSONArray = new JSONArray();
            int[] iArr = this.extraMonitorStatus;
            if (iArr != null && iArr.length > 0) {
                while (true) {
                    int[] iArr2 = this.extraMonitorStatus;
                    if (i >= iArr2.length) {
                        break;
                    }
                    jSONArray.put(iArr2[i]);
                    i++;
                }
            }
            unsafePutToDBJsonData("extra_monitor_status", jSONArray);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.mo.DownloadInfo", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public void bindValue(SQLiteStatement sQLiteStatement) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        if (sQLiteStatement == null) {
            return;
        }
        this.bindValueCount = 0;
        sQLiteStatement.clearBindings();
        int i = this.bindValueCount + 1;
        this.bindValueCount = i;
        sQLiteStatement.bindLong(i, this.id);
        int i2 = this.bindValueCount + 1;
        this.bindValueCount = i2;
        String str = this.url;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        sQLiteStatement.bindString(i2, str);
        int i3 = this.bindValueCount + 1;
        this.bindValueCount = i3;
        String str3 = this.savePath;
        if (str3 == null) {
            str3 = "";
        }
        sQLiteStatement.bindString(i3, str3);
        int i4 = this.bindValueCount + 1;
        this.bindValueCount = i4;
        String str4 = this.tempPath;
        if (str4 == null) {
            str4 = "";
        }
        sQLiteStatement.bindString(i4, str4);
        int i5 = this.bindValueCount + 1;
        this.bindValueCount = i5;
        String str5 = this.name;
        if (str5 == null) {
            str5 = "";
        }
        sQLiteStatement.bindString(i5, str5);
        int i6 = this.bindValueCount + 1;
        this.bindValueCount = i6;
        sQLiteStatement.bindLong(i6, this.chunkCount);
        int i7 = this.bindValueCount + 1;
        this.bindValueCount = i7;
        sQLiteStatement.bindLong(i7, getStatus());
        int i8 = this.bindValueCount + 1;
        this.bindValueCount = i8;
        sQLiteStatement.bindLong(i8, getCurBytes());
        int i9 = this.bindValueCount + 1;
        this.bindValueCount = i9;
        sQLiteStatement.bindLong(i9, this.totalBytes);
        int i10 = this.bindValueCount + 1;
        this.bindValueCount = i10;
        String str6 = this.eTag;
        if (str6 == null) {
            str6 = "";
        }
        sQLiteStatement.bindString(i10, str6);
        int i11 = this.bindValueCount + 1;
        this.bindValueCount = i11;
        long j9 = 1;
        if (this.onlyWifi) {
            j = 1;
        } else {
            j = 0;
        }
        sQLiteStatement.bindLong(i11, j);
        int i12 = this.bindValueCount + 1;
        this.bindValueCount = i12;
        if (this.force) {
            j2 = 1;
        } else {
            j2 = 0;
        }
        sQLiteStatement.bindLong(i12, j2);
        int i13 = this.bindValueCount + 1;
        this.bindValueCount = i13;
        sQLiteStatement.bindLong(i13, this.retryCount);
        int i14 = this.bindValueCount + 1;
        this.bindValueCount = i14;
        String str7 = this.extra;
        if (str7 == null) {
            str7 = "";
        }
        sQLiteStatement.bindString(i14, str7);
        int i15 = this.bindValueCount + 1;
        this.bindValueCount = i15;
        String str8 = this.mimeType;
        if (str8 == null) {
            str8 = "";
        }
        sQLiteStatement.bindString(i15, str8);
        int i16 = this.bindValueCount + 1;
        this.bindValueCount = i16;
        String str9 = this.title;
        if (str9 == null) {
            str9 = "";
        }
        sQLiteStatement.bindString(i16, str9);
        int i17 = this.bindValueCount + 1;
        this.bindValueCount = i17;
        if (this.showNotification) {
            j3 = 1;
        } else {
            j3 = 0;
        }
        sQLiteStatement.bindLong(i17, j3);
        int i18 = this.bindValueCount + 1;
        this.bindValueCount = i18;
        sQLiteStatement.bindLong(i18, this.notificationVisibility);
        int i19 = this.bindValueCount + 1;
        this.bindValueCount = i19;
        if (this.isFirstDownload) {
            j4 = 1;
        } else {
            j4 = 0;
        }
        sQLiteStatement.bindLong(i19, j4);
        int i20 = this.bindValueCount + 1;
        this.bindValueCount = i20;
        if (this.isFirstSuccess) {
            j5 = 1;
        } else {
            j5 = 0;
        }
        sQLiteStatement.bindLong(i20, j5);
        int i21 = this.bindValueCount + 1;
        this.bindValueCount = i21;
        if (this.needHttpsToHttpRetry) {
            j6 = 1;
        } else {
            j6 = 0;
        }
        sQLiteStatement.bindLong(i21, j6);
        int i22 = this.bindValueCount + 1;
        this.bindValueCount = i22;
        sQLiteStatement.bindLong(i22, this.downloadTime);
        int i23 = this.bindValueCount + 1;
        this.bindValueCount = i23;
        String str10 = this.packageName;
        if (str10 == null) {
            str10 = "";
        }
        sQLiteStatement.bindString(i23, str10);
        int i24 = this.bindValueCount + 1;
        this.bindValueCount = i24;
        String str11 = this.md5;
        if (str11 == null) {
            str11 = "";
        }
        sQLiteStatement.bindString(i24, str11);
        int i25 = this.bindValueCount + 1;
        this.bindValueCount = i25;
        sQLiteStatement.bindLong(i25, 0L);
        int i26 = this.bindValueCount + 1;
        this.bindValueCount = i26;
        sQLiteStatement.bindLong(i26, this.curRetryTime);
        int i27 = this.bindValueCount + 1;
        this.bindValueCount = i27;
        sQLiteStatement.bindLong(i27, 0L);
        int i28 = this.bindValueCount + 1;
        this.bindValueCount = i28;
        if (this.needDefaultHttpServiceBackUp) {
            j7 = 1;
        } else {
            j7 = 0;
        }
        sQLiteStatement.bindLong(i28, j7);
        int i29 = this.bindValueCount + 1;
        this.bindValueCount = i29;
        sQLiteStatement.bindLong(i29, 0L);
        int i30 = this.bindValueCount + 1;
        this.bindValueCount = i30;
        sQLiteStatement.bindString(i30, "");
        int i31 = this.bindValueCount + 1;
        this.bindValueCount = i31;
        sQLiteStatement.bindLong(i31, 0L);
        int i32 = this.bindValueCount + 1;
        this.bindValueCount = i32;
        sQLiteStatement.bindString(i32, getBackUpUrlsStr());
        int i33 = this.bindValueCount + 1;
        this.bindValueCount = i33;
        sQLiteStatement.bindLong(i33, this.backUpUrlRetryCount);
        int i34 = this.bindValueCount + 1;
        this.bindValueCount = i34;
        sQLiteStatement.bindLong(i34, this.realDownloadTime);
        int i35 = this.bindValueCount + 1;
        this.bindValueCount = i35;
        sQLiteStatement.bindLong(i35, 0L);
        int i36 = this.bindValueCount + 1;
        this.bindValueCount = i36;
        if (this.needIndependentProcess) {
            j8 = 1;
        } else {
            j8 = 0;
        }
        sQLiteStatement.bindLong(i36, j8);
        int i37 = this.bindValueCount + 1;
        this.bindValueCount = i37;
        sQLiteStatement.bindString(i37, getDBJsonDataString());
        int i38 = this.bindValueCount + 1;
        this.bindValueCount = i38;
        String str12 = this.iconUrl;
        if (str12 == null) {
            str12 = "";
        }
        sQLiteStatement.bindString(i38, str12);
        int i39 = this.bindValueCount + 1;
        this.bindValueCount = i39;
        sQLiteStatement.bindLong(i39, this.appVersionCode);
        int i40 = this.bindValueCount + 1;
        this.bindValueCount = i40;
        sQLiteStatement.bindString(i40, "");
        int i41 = this.bindValueCount + 1;
        this.bindValueCount = i41;
        sQLiteStatement.bindLong(i41, this.downloadStartTimeStamp);
        int i42 = this.bindValueCount + 1;
        this.bindValueCount = i42;
        sQLiteStatement.bindLong(i42, this.downloadFinishTimeStamp);
        int i43 = this.bindValueCount + 1;
        this.bindValueCount = i43;
        sQLiteStatement.bindLong(i43, this.installedTimeStamp);
        int i44 = this.bindValueCount + 1;
        this.bindValueCount = i44;
        if (!this.hasDoInstallation) {
            j9 = 0;
        }
        sQLiteStatement.bindLong(i44, j9);
        int i45 = this.bindValueCount + 1;
        this.bindValueCount = i45;
        sQLiteStatement.bindLong(i45, this.cacheLifeTimeMax);
        int i46 = this.bindValueCount + 1;
        this.bindValueCount = i46;
        sQLiteStatement.bindString(i46, getPcdnUrlsStr());
        int i47 = this.bindValueCount + 1;
        this.bindValueCount = i47;
        sQLiteStatement.bindString(i47, getCdnUrlsStr());
        int i48 = this.bindValueCount + 1;
        this.bindValueCount = i48;
        sQLiteStatement.bindLong(i48, getBackCurBytes());
        int i49 = this.bindValueCount + 1;
        this.bindValueCount = i49;
        sQLiteStatement.bindLong(i49, this.realBackDownloadTime);
        int i50 = this.bindValueCount + 1;
        this.bindValueCount = i50;
        String str13 = this.monitorScene;
        if (str13 != null) {
            str2 = str13;
        }
        sQLiteStatement.bindString(i50, str2);
    }

    public void readFromParcel(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        this.id = parcel.readInt();
        this.name = parcel.readString();
        this.title = parcel.readString();
        this.url = parcel.readString();
        this.savePath = parcel.readString();
        this.tempPath = parcel.readString();
        boolean z24 = true;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.onlyWifi = z;
        this.extra = parcel.readString();
        this.extraHeaders = parcel.createTypedArrayList(HttpHeader.CREATOR);
        this.maxBytes = parcel.readInt();
        this.outIp = parcel.createStringArray();
        this.outSize = parcel.createIntArray();
        this.retryCount = parcel.readInt();
        this.backUpUrlRetryCount = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.force = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.needPostProgress = z3;
        this.maxProgressCount = parcel.readInt();
        this.minProgressTimeMsInterval = parcel.readInt();
        this.backUpUrls = parcel.createStringArrayList();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.showNotification = z4;
        this.mimeType = parcel.readString();
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.needHttpsToHttpRetry = z5;
        this.packageName = parcel.readString();
        this.md5 = parcel.readString();
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.needDefaultHttpServiceBackUp = z6;
        this.eTag = parcel.readString();
        this.curRetryTime = parcel.readInt();
        this.networkQuality = parcel.readString();
        this.curBackUpUrlIndex = parcel.readInt();
        this.notificationVisibility = parcel.readInt();
        this.chunkCount = parcel.readInt();
        setCurBytes(parcel.readLong());
        setBackCurBytes(parcel.readLong());
        this.totalBytes = parcel.readLong();
        setStatus(parcel.readInt());
        this.downloadTime = parcel.readLong();
        this.realDownloadTime = parcel.readLong();
        this.realBackDownloadTime = parcel.readLong();
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.backUpUrlUsed = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.httpsToHttpRetryUsed = z8;
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.autoResumed = z9;
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.showNotificationForAutoResumed = z10;
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.showNotificationForNetworkResumed = z11;
        this.forbiddenBackupUrls = parcel.createStringArrayList();
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.needIndependentProcess = z12;
        convertEnqueueType(parcel.readInt());
        this.httpStatusCode = parcel.readInt();
        this.httpStatusMessage = parcel.readString();
        if (parcel.readByte() != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.isForbiddenRetryed = z13;
        if (parcel.readByte() != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.addListenerToSameTask = z14;
        this.failedException = (BaseException) parcel.readParcelable(BaseException.class.getClassLoader());
        this.dbJsonDataString = parcel.readString();
        if (parcel.readByte() != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.supportPartial = z15;
        this.iconUrl = parcel.readString();
        this.appVersionCode = parcel.readInt();
        if (parcel.readByte() != 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.expiredRedownload = z16;
        if (parcel.readByte() != 0) {
            z17 = true;
        } else {
            z17 = false;
        }
        this.deleteCacheIfCheckFailed = z17;
        if (parcel.readByte() != 0) {
            z18 = true;
        } else {
            z18 = false;
        }
        this.successByCache = z18;
        if (parcel.readByte() != 0) {
            z19 = true;
        } else {
            z19 = false;
        }
        this.expiredHttpCheck = z19;
        this.xTotalBytes = parcel.readLong();
        this.interceptFlag = parcel.readInt();
        this.accessHttpHeaderKeys = parcel.createStringArrayList();
        this.httpHeaders = parcel.readHashMap(getClass().getClassLoader());
        this.downloadStartTimeStamp = parcel.readLong();
        this.downloadFinishTimeStamp = parcel.readLong();
        this.installedTimeStamp = parcel.readLong();
        if (parcel.readByte() != 0) {
            z20 = true;
        } else {
            z20 = false;
        }
        this.hasDoInstallation = z20;
        if (parcel.readByte() != 0) {
            z21 = true;
        } else {
            z21 = false;
        }
        this.isCacheExistsInDownloading = z21;
        this.cacheLifeTimeMax = parcel.readLong();
        this.pcdnUrls = parcel.createStringArrayList();
        this.cdnUrls = parcel.createStringArrayList();
        this.contentEncoding = parcel.readString();
        if (parcel.readByte() != 0) {
            z22 = true;
        } else {
            z22 = false;
        }
        this.fastDownload = z22;
        if (parcel.readByte() != 0) {
            z23 = true;
        } else {
            z23 = false;
        }
        this.handleRequest = z23;
        this.md5Time = parcel.readLong();
        this.httpRequestHeader = parcel.readString();
        this.httpResponseHeader = parcel.readString();
        this.requestLog = parcel.readString();
        this.verifyCurBytes = parcel.readLong();
        if (parcel.readByte() == 0) {
            z24 = false;
        }
        this.needCurrentProcess = z24;
        this.monitorScene = parcel.readString();
        this.callStack = parcel.readString();
        parseMonitorSetting();
    }

    public void setForbiddenBackupUrls(List<String> list, boolean z) {
        this.forbiddenBackupUrls = list;
        refreshBackupUrls(z);
    }

    public void setThrottleNetSpeed(long j, int i) {
        this.throttleNetSpeed = j;
        this.throttleSmoothness = i;
    }

    private void unsafePutToDBJsonData(String str, Object obj) throws JSONException {
        try {
            this.dbJsonData.put(str, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "unsafePutToDBJsonData", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void safePutToDBJsonData(String str, Object obj) {
        ensureDBJsonData();
        synchronized (this.dbJsonData) {
            try {
                this.dbJsonData.put(str, obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "safePutToDBJsonData", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.dbJsonDataString = null;
        }
    }

    public void setCurBytes(long j, boolean z) {
        if (z) {
            setCurBytes(j);
        } else {
            if (j <= getCurBytes()) {
                return;
            }
            setCurBytes(j);
        }
    }

    public void setSpValue(String str, String str2) throws JSONException {
        ensureSpData();
        try {
            this.spData.put(str, str2);
            updateSpData();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.DownloadInfo", "setSpValue", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void copyFromCacheData(DownloadInfo downloadInfo, boolean z) {
        if (downloadInfo == null) {
            return;
        }
        setChunkCount(downloadInfo.getChunkCount());
        setTotalBytes(downloadInfo.getTotalBytes());
        setCurBytes(downloadInfo.getCurBytes(), true);
        setBackCurBytes(downloadInfo.getBackCurBytes());
        this.realDownloadTime = downloadInfo.realDownloadTime;
        this.realBackDownloadTime = downloadInfo.realBackDownloadTime;
        if (!downloadInfo.canSkipStatusHandler() && !canSkipStatusHandler()) {
            this.curRetryTime = 0;
            this.isForbiddenRetryed = false;
            this.backUpUrlUsed = false;
            this.curBackUpUrlIndex = 0;
            this.httpsToHttpRetryUsed = false;
        } else {
            this.curRetryTime = downloadInfo.getCurRetryTime();
        }
        seteTag(downloadInfo.geteTag());
        setMimeType(downloadInfo.getMimeType());
        if (z) {
            setStatus(downloadInfo.getStatus());
        }
        this.isFirstDownload = downloadInfo.getIsFirstDownload();
        this.isFirstSuccess = downloadInfo.isFirstSuccess();
        this.downloadStartTimeStamp = downloadInfo.getDownloadStartTimeStamp();
        this.downloadFinishTimeStamp = downloadInfo.getDownloadFinishTimeStamp();
        this.installedTimeStamp = downloadInfo.getInstalledTimeStamp();
        this.hasDoInstallation = downloadInfo.hasDoInstallation;
        mergeAuxiliaryJSONObject(downloadInfo.dbJsonData);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.title);
        parcel.writeString(this.url);
        parcel.writeString(this.savePath);
        parcel.writeString(this.tempPath);
        parcel.writeByte(this.onlyWifi ? (byte) 1 : (byte) 0);
        parcel.writeString(this.extra);
        parcel.writeTypedList(this.extraHeaders);
        parcel.writeInt(this.maxBytes);
        parcel.writeStringArray(this.outIp);
        parcel.writeIntArray(this.outSize);
        parcel.writeInt(this.retryCount);
        parcel.writeInt(this.backUpUrlRetryCount);
        parcel.writeByte(this.force ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needPostProgress ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.maxProgressCount);
        parcel.writeInt(this.minProgressTimeMsInterval);
        parcel.writeStringList(this.backUpUrls);
        parcel.writeByte(this.showNotification ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mimeType);
        parcel.writeByte(this.needHttpsToHttpRetry ? (byte) 1 : (byte) 0);
        parcel.writeString(this.packageName);
        parcel.writeString(this.md5);
        parcel.writeByte(this.needDefaultHttpServiceBackUp ? (byte) 1 : (byte) 0);
        parcel.writeString(this.eTag);
        parcel.writeInt(this.curRetryTime);
        parcel.writeString(this.networkQuality);
        parcel.writeInt(this.curBackUpUrlIndex);
        parcel.writeInt(this.notificationVisibility);
        parcel.writeInt(this.chunkCount);
        parcel.writeLong(getCurBytes());
        parcel.writeLong(getBackCurBytes());
        parcel.writeLong(this.totalBytes);
        parcel.writeInt(getRealStatus());
        parcel.writeLong(this.downloadTime);
        parcel.writeLong(this.realDownloadTime);
        parcel.writeLong(this.realBackDownloadTime);
        parcel.writeByte(this.backUpUrlUsed ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.httpsToHttpRetryUsed ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.autoResumed ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showNotificationForAutoResumed ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showNotificationForNetworkResumed ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.forbiddenBackupUrls);
        parcel.writeByte(this.needIndependentProcess ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.enqueueType.ordinal());
        parcel.writeInt(this.httpStatusCode);
        parcel.writeString(this.httpStatusMessage);
        parcel.writeByte(this.isForbiddenRetryed ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.addListenerToSameTask ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.failedException, i);
        parcel.writeString(getDBJsonDataString());
        parcel.writeByte(this.supportPartial ? (byte) 1 : (byte) 0);
        parcel.writeString(this.iconUrl);
        parcel.writeInt(this.appVersionCode);
        parcel.writeByte(this.expiredRedownload ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.deleteCacheIfCheckFailed ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.successByCache ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.expiredHttpCheck ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.xTotalBytes);
        parcel.writeInt(this.interceptFlag);
        parcel.writeStringList(this.accessHttpHeaderKeys);
        parcel.writeMap(this.httpHeaders);
        parcel.writeLong(this.downloadStartTimeStamp);
        parcel.writeLong(this.downloadFinishTimeStamp);
        parcel.writeLong(this.installedTimeStamp);
        parcel.writeByte(this.hasDoInstallation ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCacheExistsInDownloading ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.cacheLifeTimeMax);
        parcel.writeStringList(this.pcdnUrls);
        parcel.writeStringList(this.cdnUrls);
        parcel.writeString(this.contentEncoding);
        parcel.writeByte(this.fastDownload ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.handleRequest ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.md5Time);
        parcel.writeString(this.httpRequestHeader);
        parcel.writeString(this.httpResponseHeader);
        parcel.writeString(this.requestLog);
        parcel.writeLong(this.verifyCurBytes);
        parcel.writeByte(this.needCurrentProcess ? (byte) 1 : (byte) 0);
        parcel.writeString(this.monitorScene);
        parcel.writeString(this.callStack);
    }
}
