package com.ss.android.socialbase.appdownloader;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener;
import com.ss.android.socialbase.downloader.constants.EnqueueType;
import com.ss.android.socialbase.downloader.depend.IDownloadCdnListener;
import com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadFileUriProvider;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend;
import com.ss.android.socialbase.downloader.depend.INotificationClickCallback;
import com.ss.android.socialbase.downloader.downloader.IRetryDelayTimeCalculator;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.notification.AbsNotificationItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AppTaskBuilder {
    public int antiHijackErrorCode;
    public IAppDownloadEventListener appDownloadEventListener;
    public boolean autoInstall;
    public boolean autoInstallWithNotification;
    public boolean autoInstallWithoutNotification;
    public boolean autoResumed;
    public int backUpUrlRetryCount;
    public List<String> backUpUrls;
    public Object bpeaToken;
    public long cacheLifeTimeMax;
    public IDownloadCdnListener cdnListener;
    public List<String> cdnUrls;
    public Context context;
    public IDownloadDepend depend;
    public IDownloadDiskSpaceHandler diskSpaceHandler;
    public boolean distinctDirectory;
    public List<IDownloadCompleteHandler> downloadCompleteHandlers;
    public JSONObject downloadSetting;
    public EnqueueType enqueueType;
    public int executorGroup;
    public long expectFileLength;
    public String extra;
    public int[] extraMonitorStatus;
    public IDownloadFileUriProvider fileUriProvider;
    public boolean force;
    public List<HttpHeader> headers;
    public String iconUrl;
    public boolean ignoreInterceptor;
    public String mExternalSavePath;
    public boolean mHandleRequest;
    public String mInstallBizParamsJson;
    public String mInstallBizType;
    public String mInstallCertId;
    public IDownloadListener mSubThreadListener;
    public IDownloadListener mainThreadListener;
    public int maxProgressCount;
    public String md5;
    public String mimeType;
    public int minProgressTimeMsInterval;
    public IDownloadMonitorDepend monitorDepend;
    public String monitorScene;
    public String name;
    public boolean needDefaultHttpServiceBackUp;
    public boolean needHttpsToHttpRetry;
    public boolean needIndependentProcess;
    public boolean needSDKMonitor;
    public boolean needWifi;
    public INotificationClickCallback notificationClickCallback;
    public AbsNotificationItem notificationItem;
    public IDownloadListener notificationListener;
    public String packageName;
    public List<String> pcdnUrls;
    public int retryCount;
    public String saveName;
    public String savePath;
    public boolean showNotification;
    public boolean showNotificationForAutoResumed;
    public String taskKey;
    public int taskPriority;
    public long throttleNetSpeed;
    public int throttleSmoothness;
    public String url;

    public AppTaskBuilder handleRequest() {
        this.mHandleRequest = true;
        return this;
    }

    public AppTaskBuilder headConnectionAvailable(boolean z) {
        return this;
    }

    public AppTaskBuilder needChunkDowngradeRetry(boolean z) {
        return this;
    }

    public AppTaskBuilder needRetryDelay(boolean z) {
        return this;
    }

    public AppTaskBuilder needReuseChunkRunnable(boolean z) {
        return this;
    }

    public AppTaskBuilder needReuseFirstConnection(boolean z) {
        return this;
    }

    public AppTaskBuilder retryDelayTimeArray(String str) {
        return this;
    }

    public AppTaskBuilder retryDelayTimeCalculator(IRetryDelayTimeCalculator iRetryDelayTimeCalculator) {
        return this;
    }

    public int getAntiHijackErrorCode() {
        return this.antiHijackErrorCode;
    }

    public IAppDownloadEventListener getAppDownloadEventListener() {
        return this.appDownloadEventListener;
    }

    public int getBackUpUrlRetryCount() {
        return this.backUpUrlRetryCount;
    }

    public List<String> getBackUpUrls() {
        return this.backUpUrls;
    }

    public Object getBpeaToken() {
        return this.bpeaToken;
    }

    public long getCacheLifeTimeMax() {
        return this.cacheLifeTimeMax;
    }

    public IDownloadCdnListener getCdnListener() {
        return this.cdnListener;
    }

    public List<String> getCdnUrls() {
        return this.cdnUrls;
    }

    public Context getContext() {
        return this.context;
    }

    public IDownloadDepend getDepend() {
        return this.depend;
    }

    public IDownloadDiskSpaceHandler getDiskSpaceHandler() {
        return this.diskSpaceHandler;
    }

    public List<IDownloadCompleteHandler> getDownloadCompleteHandlers() {
        return this.downloadCompleteHandlers;
    }

    public JSONObject getDownloadSetting() {
        return this.downloadSetting;
    }

    public EnqueueType getEnqueueType() {
        return this.enqueueType;
    }

    public int getExecutorGroup() {
        return this.executorGroup;
    }

    public long getExpectFileLength() {
        return this.expectFileLength;
    }

    public String getExternalSavePath() {
        return this.mExternalSavePath;
    }

    public String getExtra() {
        return this.extra;
    }

    public int[] getExtraMonitorStatus() {
        return this.extraMonitorStatus;
    }

    public IDownloadFileUriProvider getFileUriProvider() {
        return this.fileUriProvider;
    }

    public List<HttpHeader> getHeaders() {
        return this.headers;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getInstallBizParamsJson() {
        return this.mInstallBizParamsJson;
    }

    public String getInstallBizType() {
        return this.mInstallBizType;
    }

    public String getInstallCertId() {
        return this.mInstallCertId;
    }

    public IDownloadListener getMainThreadListener() {
        return this.mainThreadListener;
    }

    public int getMaxProgressCount() {
        return this.maxProgressCount;
    }

    public String getMd5() {
        return this.md5;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public int getMinProgressTimeMsInterval() {
        return this.minProgressTimeMsInterval;
    }

    public IDownloadMonitorDepend getMonitorDepend() {
        return this.monitorDepend;
    }

    public String getMonitorScene() {
        return this.monitorScene;
    }

    public String getName() {
        return this.name;
    }

    public INotificationClickCallback getNotificationClickCallback() {
        return this.notificationClickCallback;
    }

    public AbsNotificationItem getNotificationItem() {
        return this.notificationItem;
    }

    public IDownloadListener getNotificationListener() {
        return this.notificationListener;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public List<String> getPcdnUrls() {
        return this.pcdnUrls;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public String getSaveName() {
        return this.saveName;
    }

    public String getSavePath() {
        return this.savePath;
    }

    public IDownloadListener getSubThreadListener() {
        return this.mSubThreadListener;
    }

    public String getTaskKey() {
        return this.taskKey;
    }

    public int getTaskPriority() {
        return this.taskPriority;
    }

    public long getThrottleNetSpeed() {
        return this.throttleNetSpeed;
    }

    public int getThrottleSmoothness() {
        return this.throttleSmoothness;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isAutoInstall() {
        return this.autoInstall;
    }

    public boolean isAutoInstallWithNotification() {
        return this.autoInstallWithNotification;
    }

    public boolean isAutoInstallWithoutNotification() {
        return this.autoInstallWithoutNotification;
    }

    public boolean isAutoResumed() {
        return this.autoResumed;
    }

    public boolean isDistinctDirectory() {
        return this.distinctDirectory;
    }

    public boolean isForce() {
        return this.force;
    }

    public boolean isHandleRequest() {
        return this.mHandleRequest;
    }

    public boolean isIgnoreInterceptor() {
        return this.ignoreInterceptor;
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

    public boolean isNeedSDKMonitor() {
        return this.needSDKMonitor;
    }

    public boolean isNeedWifi() {
        return this.needWifi;
    }

    public boolean isShowNotification() {
        return this.showNotification;
    }

    public boolean isShowNotificationForAutoResumed() {
        return this.showNotificationForAutoResumed;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppTaskBuilder{context=");
        sb.append(this.context);
        sb.append(", url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", backUpUrls=");
        sb.append(this.backUpUrls);
        sb.append(", name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", taskPriority=");
        sb.append(this.taskPriority);
        sb.append(", saveName='");
        sb.append(this.saveName);
        sb.append('\'');
        sb.append(", savePath='");
        sb.append(this.savePath);
        sb.append('\'');
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(", showNotification=");
        sb.append(this.showNotification);
        sb.append(", autoInstallWithoutNotification=");
        sb.append(this.autoInstallWithoutNotification);
        sb.append(", autoInstallWithNotification=");
        sb.append(this.autoInstallWithNotification);
        sb.append(", needWifi=");
        sb.append(this.needWifi);
        sb.append(", mainThreadListener=");
        sb.append(this.mainThreadListener);
        sb.append(", notificationListener=");
        sb.append(this.notificationListener);
        sb.append(", extra='");
        sb.append(this.extra);
        sb.append('\'');
        sb.append(", mimeType='");
        sb.append(this.mimeType);
        sb.append('\'');
        sb.append(", needHttpsToHttpRetry=");
        sb.append(this.needHttpsToHttpRetry);
        sb.append(", notificationItem=");
        sb.append(this.notificationItem);
        sb.append(", autoResumed=");
        sb.append(this.autoResumed);
        sb.append(", showNotificationForAutoResumed=");
        sb.append(this.showNotificationForAutoResumed);
        sb.append(", packageName='");
        sb.append(this.packageName);
        sb.append('\'');
        sb.append(", md5='");
        sb.append(this.md5);
        sb.append('\'');
        sb.append(", expectFileLength=");
        sb.append(this.expectFileLength);
        sb.append(", force=");
        sb.append(this.force);
        sb.append(", retryCount=");
        sb.append(this.retryCount);
        sb.append(", backUpUrlRetryCount=");
        sb.append(this.backUpUrlRetryCount);
        sb.append(", needDefaultHttpServiceBackUp=");
        sb.append(this.needDefaultHttpServiceBackUp);
        sb.append(", needIndependentProcess=");
        sb.append(this.needIndependentProcess);
        sb.append(", enqueueType=");
        sb.append(this.enqueueType);
        sb.append(", minProgressTimeMsInterval=");
        sb.append(this.minProgressTimeMsInterval);
        sb.append(", maxProgressCount=");
        sb.append(this.maxProgressCount);
        sb.append(", monitorDepend=");
        sb.append(this.monitorDepend);
        sb.append(", depend=");
        sb.append(this.depend);
        sb.append(", appDownloadEventListener=");
        sb.append(this.appDownloadEventListener);
        sb.append(", fileUriProvider=");
        sb.append(this.fileUriProvider);
        sb.append(", diskSpaceHandler=");
        sb.append(this.diskSpaceHandler);
        sb.append(", notificationClickCallback=");
        sb.append(this.notificationClickCallback);
        sb.append(", cdnListener=");
        sb.append(this.cdnListener);
        sb.append(", downloadSetting=");
        sb.append(this.downloadSetting);
        sb.append(", iconUrl='");
        sb.append(this.iconUrl);
        sb.append('\'');
        sb.append(", downloadCompleteHandlers=");
        sb.append(this.downloadCompleteHandlers);
        sb.append(", executorGroup=");
        sb.append(this.executorGroup);
        sb.append(", throttleNetSpeed=");
        sb.append(this.throttleNetSpeed);
        sb.append(", throttleSmoothness=");
        sb.append(this.throttleSmoothness);
        sb.append(", antiHijackErrorCode=");
        sb.append(this.antiHijackErrorCode);
        sb.append(", distinctDirectory=");
        sb.append(this.distinctDirectory);
        sb.append(", autoInstall=");
        sb.append(this.autoInstall);
        sb.append(", ignoreInterceptor=");
        sb.append(this.ignoreInterceptor);
        sb.append(", bpeaToken=");
        sb.append(this.bpeaToken);
        sb.append(", needSDKMonitor=");
        sb.append(this.needSDKMonitor);
        sb.append(", monitorScene='");
        sb.append(this.monitorScene);
        sb.append('\'');
        sb.append(", cacheLifeTimeMax=");
        sb.append(this.cacheLifeTimeMax);
        sb.append(", extraMonitorStatus=");
        sb.append(Arrays.toString(this.extraMonitorStatus));
        sb.append(", taskKey='");
        sb.append(this.taskKey);
        sb.append('\'');
        sb.append(", pcdnUrls=");
        sb.append(this.pcdnUrls);
        sb.append(", cdnUrls=");
        sb.append(this.cdnUrls);
        sb.append(", mExternalSavePath='");
        sb.append(this.mExternalSavePath);
        sb.append('\'');
        sb.append(", mInstallBizType=");
        sb.append(this.mInstallBizType);
        sb.append(", mInstallCertId='");
        sb.append(this.mInstallCertId);
        sb.append('\'');
        sb.append(", mInstallBizParamsJson='");
        sb.append(this.mInstallBizParamsJson);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public AppTaskBuilder appDownloadEventListener(IAppDownloadEventListener iAppDownloadEventListener) {
        this.appDownloadEventListener = iAppDownloadEventListener;
        return this;
    }

    public AppTaskBuilder autoInstall(boolean z) {
        this.autoInstall = z;
        return this;
    }

    public AppTaskBuilder autoInstallWithNotification(boolean z) {
        this.autoInstallWithNotification = z;
        return this;
    }

    public AppTaskBuilder autoInstallWithoutNotification(boolean z) {
        this.autoInstallWithoutNotification = z;
        return this;
    }

    public AppTaskBuilder autoResumed(boolean z) {
        this.autoResumed = z;
        return this;
    }

    public AppTaskBuilder backUpUrlRetryCount(int i) {
        this.backUpUrlRetryCount = i;
        return this;
    }

    public AppTaskBuilder backUpUrls(List<String> list) {
        this.backUpUrls = list;
        return this;
    }

    public AppTaskBuilder cdnListener(IDownloadCdnListener iDownloadCdnListener) {
        this.cdnListener = iDownloadCdnListener;
        return this;
    }

    public AppTaskBuilder cdnUrls(List<String> list) {
        this.cdnUrls = list;
        return this;
    }

    public AppTaskBuilder depend(IDownloadDepend iDownloadDepend) {
        this.depend = iDownloadDepend;
        return this;
    }

    public AppTaskBuilder diskSpaceHandler(IDownloadDiskSpaceHandler iDownloadDiskSpaceHandler) {
        this.diskSpaceHandler = iDownloadDiskSpaceHandler;
        return this;
    }

    public AppTaskBuilder distinctDirectory(boolean z) {
        this.distinctDirectory = z;
        return this;
    }

    public AppTaskBuilder downloadSetting(JSONObject jSONObject) {
        this.downloadSetting = jSONObject;
        return this;
    }

    public AppTaskBuilder enqueueType(EnqueueType enqueueType) {
        this.enqueueType = enqueueType;
        return this;
    }

    public AppTaskBuilder executorGroup(int i) {
        this.executorGroup = i;
        return this;
    }

    public AppTaskBuilder expectFileLength(long j) {
        this.expectFileLength = j;
        return this;
    }

    public AppTaskBuilder externalSavePath(String str) {
        this.mExternalSavePath = str;
        return this;
    }

    public AppTaskBuilder extra(String str) {
        this.extra = str;
        return this;
    }

    public AppTaskBuilder extraMonitorStatus(int[] iArr) {
        this.extraMonitorStatus = iArr;
        return this;
    }

    public AppTaskBuilder fileUriProvider(IDownloadFileUriProvider iDownloadFileUriProvider) {
        this.fileUriProvider = iDownloadFileUriProvider;
        return this;
    }

    public AppTaskBuilder force(boolean z) {
        this.force = z;
        return this;
    }

    public AppTaskBuilder headers(List<HttpHeader> list) {
        this.headers = list;
        return this;
    }

    public AppTaskBuilder iconUrl(String str) {
        this.iconUrl = str;
        return this;
    }

    public AppTaskBuilder ignoreInterceptor(boolean z) {
        this.ignoreInterceptor = z;
        return this;
    }

    public AppTaskBuilder installBizParamsJson(String str) {
        this.mInstallBizParamsJson = str;
        return this;
    }

    public AppTaskBuilder installBizType(String str) {
        this.mInstallBizType = str;
        return this;
    }

    public AppTaskBuilder installCertId(String str) {
        this.mInstallCertId = str;
        return this;
    }

    public AppTaskBuilder mainThreadListener(IDownloadListener iDownloadListener) {
        this.mainThreadListener = iDownloadListener;
        return this;
    }

    public AppTaskBuilder maxProgressCount(int i) {
        this.maxProgressCount = i;
        return this;
    }

    public AppTaskBuilder md5(String str) {
        this.md5 = str;
        return this;
    }

    public AppTaskBuilder mimeType(String str) {
        this.mimeType = str;
        return this;
    }

    public AppTaskBuilder minProgressTimeMsInterval(int i) {
        this.minProgressTimeMsInterval = i;
        return this;
    }

    public AppTaskBuilder monitorDepend(IDownloadMonitorDepend iDownloadMonitorDepend) {
        this.monitorDepend = iDownloadMonitorDepend;
        return this;
    }

    public AppTaskBuilder monitorScene(String str) {
        this.monitorScene = str;
        return this;
    }

    public AppTaskBuilder name(String str) {
        this.name = str;
        return this;
    }

    public AppTaskBuilder needDefaultHttpServiceBackUp(boolean z) {
        this.needDefaultHttpServiceBackUp = z;
        return this;
    }

    public AppTaskBuilder needHttpsToHttpRetry(boolean z) {
        this.needHttpsToHttpRetry = z;
        return this;
    }

    public AppTaskBuilder needIndependentProcess(boolean z) {
        this.needIndependentProcess = z;
        return this;
    }

    public AppTaskBuilder needSDKMonitor(boolean z) {
        this.needSDKMonitor = z;
        return this;
    }

    public AppTaskBuilder needWifi(boolean z) {
        this.needWifi = z;
        return this;
    }

    public AppTaskBuilder notificationClickCallback(INotificationClickCallback iNotificationClickCallback) {
        this.notificationClickCallback = iNotificationClickCallback;
        return this;
    }

    public AppTaskBuilder notificationItem(AbsNotificationItem absNotificationItem) {
        this.notificationItem = absNotificationItem;
        return this;
    }

    public AppTaskBuilder notificationListener(IDownloadListener iDownloadListener) {
        this.notificationListener = iDownloadListener;
        return this;
    }

    public AppTaskBuilder packageName(String str) {
        this.packageName = str;
        return this;
    }

    public AppTaskBuilder pcdnUrls(List<String> list) {
        this.pcdnUrls = list;
        return this;
    }

    public AppTaskBuilder retryCount(int i) {
        this.retryCount = i;
        return this;
    }

    public AppTaskBuilder saveName(String str) {
        this.saveName = str;
        return this;
    }

    public AppTaskBuilder savePath(String str) {
        this.savePath = str;
        return this;
    }

    public void setAntiHijackErrorCode(int i) {
        this.antiHijackErrorCode = i;
    }

    public AppTaskBuilder setCacheLifeTimeMax(long j) {
        this.cacheLifeTimeMax = j;
        return this;
    }

    public AppTaskBuilder showNotification(boolean z) {
        this.showNotification = z;
        return this;
    }

    public AppTaskBuilder showNotificationForAutoResumed(boolean z) {
        this.showNotificationForAutoResumed = z;
        return this;
    }

    public AppTaskBuilder subThreadListener(IDownloadListener iDownloadListener) {
        this.mSubThreadListener = iDownloadListener;
        return this;
    }

    public AppTaskBuilder taskKey(String str) {
        this.taskKey = str;
        return this;
    }

    public AppTaskBuilder taskPriority(int i) {
        this.taskPriority = i;
        return this;
    }

    public AppTaskBuilder throttleNetSpeed(long j) {
        this.throttleNetSpeed = j;
        return this;
    }

    public AppTaskBuilder throttleSmoothness(int i) {
        this.throttleSmoothness = i;
        return this;
    }

    public AppTaskBuilder addDownloadCompleteHandler(IDownloadCompleteHandler iDownloadCompleteHandler) {
        synchronized (this.downloadCompleteHandlers) {
            if (iDownloadCompleteHandler != null) {
                if (!this.downloadCompleteHandlers.contains(iDownloadCompleteHandler)) {
                    this.downloadCompleteHandlers.add(iDownloadCompleteHandler);
                    return this;
                }
            }
            return this;
        }
    }

    public AppTaskBuilder(Context context, String str) {
        this(context, str, null);
    }

    public AppTaskBuilder(Context context, String str, Object obj) {
        this.showNotification = true;
        this.autoInstallWithNotification = true;
        this.mimeType = "application/vnd.android.package-archive";
        this.retryCount = 5;
        this.needDefaultHttpServiceBackUp = true;
        this.enqueueType = EnqueueType.ENQUEUE_NONE;
        this.minProgressTimeMsInterval = 150;
        this.downloadCompleteHandlers = new ArrayList();
        this.autoInstall = true;
        this.ignoreInterceptor = false;
        this.needSDKMonitor = true;
        this.context = context.getApplicationContext();
        this.url = str;
        this.bpeaToken = obj;
    }
}
