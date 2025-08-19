package com.ss.android.socialbase.downloader.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.EnqueueType;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.depend.IDownloadCdnListener;
import com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadFileUriProvider;
import com.ss.android.socialbase.downloader.depend.IDownloadForbiddenHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadInterceptor;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener;
import com.ss.android.socialbase.downloader.depend.INotificationClickCallback;
import com.ss.android.socialbase.downloader.downloader.IDownloadStartCallback;
import com.ss.android.socialbase.downloader.downloader.IRetryDelayTimeCalculator;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService;
import com.ss.android.socialbase.downloader.service.IDownloadMonitorHelperService;
import com.ss.android.socialbase.downloader.service.IDownloadProcessDispatcherService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadTask {
    public boolean autoRemoveCallback;
    public boolean autoSetHashCodeForSameTask;
    public IDownloadCdnListener cdnListener;
    public IDownloadDepend depend;
    public IDownloadDiskSpaceHandler diskSpaceHandler;
    public final List<IDownloadCompleteHandler> downloadCompleteHandlers;
    public DownloadInfo downloadInfo;
    public DownloadInfo.Builder downloadInfoBuilder;
    public IDownloadFileUriProvider fileUriProvider;
    public IDownloadForbiddenHandler forbiddenHandler;
    public int hashCodeForSameTask;
    public IDownloadInterceptor interceptor;
    public int mPriority;
    public JSONObject mReplaceSetting;
    public final Map<Integer, IDownloadListener> mainThreadListeners;
    public IDownloadMonitorDepend monitorDepend;
    public boolean needDelayForCacheSync;
    public INotificationClickCallback notificationClickCallback;
    public IDownloadNotificationEventListener notificationEventListener;
    public final Map<Integer, IDownloadListener> notificationListeners;
    public final Map<Integer, ListenerType> singleListenerHashCodeMap;
    public final Map<ListenerType, IDownloadListener> singleListenerMap;
    public final Map<Integer, IDownloadListener> subThreadListeners;
    public DownloadThreadInfo threadInfo;
    public DownloadTimingInfo timingInfo;

    public DownloadTask headConnectionAvailable(boolean z) {
        return this;
    }

    public DownloadTask needChunkDowngradeRetry(boolean z) {
        return this;
    }

    public DownloadTask needRetryDelay(boolean z) {
        return this;
    }

    public DownloadTask needReuseChunkRunnable(boolean z) {
        return this;
    }

    public DownloadTask needReuseFirstConnection(boolean z) {
        return this;
    }

    public DownloadTask newSaveTempFileEnable(boolean z) {
        return this;
    }

    public DownloadTask retryDelayTimeArray(String str) {
        return this;
    }

    public DownloadTask retryDelayTimeCalculator(IRetryDelayTimeCalculator iRetryDelayTimeCalculator) {
        return this;
    }

    public IDownloadCdnListener getCdnListener() {
        return this.cdnListener;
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

    public DownloadInfo getDownloadInfo() {
        return this.downloadInfo;
    }

    public IDownloadFileUriProvider getFileUriProvider() {
        return this.fileUriProvider;
    }

    public IDownloadForbiddenHandler getForbiddenHandler() {
        return this.forbiddenHandler;
    }

    public int getHashCodeForSameTask() {
        return this.hashCodeForSameTask;
    }

    public IDownloadInterceptor getInterceptor() {
        return this.interceptor;
    }

    public IDownloadMonitorDepend getMonitorDepend() {
        return this.monitorDepend;
    }

    public INotificationClickCallback getNotificationClickCallback() {
        return this.notificationClickCallback;
    }

    public IDownloadNotificationEventListener getNotificationEventListener() {
        return this.notificationEventListener;
    }

    public int getTaskPriority() {
        return this.mPriority;
    }

    public DownloadThreadInfo getThreadInfo() {
        return this.threadInfo;
    }

    public DownloadTimingInfo getTimingInfo() {
        return this.timingInfo;
    }

    public boolean isAutoSetHashCodeForSameTask() {
        return this.autoSetHashCodeForSameTask;
    }

    public boolean isNeedDelayForCacheSync() {
        return this.needDelayForCacheSync;
    }

    public DownloadInfo buildDownloadInfo() {
        return this.downloadInfoBuilder.build();
    }

    public DownloadTask fastDownload() {
        this.downloadInfoBuilder.fastDownload();
        return this;
    }

    public DownloadTask handleRequest() {
        this.downloadInfoBuilder.handleRequest();
        return this;
    }

    public boolean canShowNotification() {
        DownloadInfo downloadInfo = this.downloadInfo;
        if (downloadInfo != null) {
            return downloadInfo.canShowNotification();
        }
        return false;
    }

    public int getDownloadId() {
        DownloadInfo downloadInfo = this.downloadInfo;
        if (downloadInfo == null) {
            return 0;
        }
        return downloadInfo.getId();
    }

    private void reportBizStack() {
        int iOptInt = DownloadSetting.obtainGlobal().optInt("monitor_biz_stack_length");
        if (iOptInt <= 0) {
            return;
        }
        this.downloadInfoBuilder.callStack(iOptInt);
    }

    public synchronized int autoCalAndGetHashCodeForSameTask() {
        IDownloadListener singleDownloadListener = getSingleDownloadListener(ListenerType.MAIN);
        if (singleDownloadListener != null || (singleDownloadListener = getSingleDownloadListener(ListenerType.SUB)) != null) {
            this.hashCodeForSameTask = singleDownloadListener.hashCode();
        }
        return this.hashCodeForSameTask;
    }

    public int download() {
        reportBizStack();
        if (DownloadSetting.obtainGlobal().optInt("fix_anr_remove_report_idle_status") <= 0) {
            return downloadImpl();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        handleBuildParams();
        this.downloadInfo = this.downloadInfoBuilder.build();
        DownloadTimingInfo downloadTimingInfo = this.timingInfo;
        downloadTimingInfo.callDownloadTime = jCurrentTimeMillis;
        downloadTimingInfo.buildDownloadInfoTime = System.currentTimeMillis();
        int id = this.downloadInfo.getId();
        ((IDownloadProcessDispatcherService) DownloadServiceManager.getService(IDownloadProcessDispatcherService.class)).tryDownload(this);
        return id;
    }

    public DownloadTask() {
        this.singleListenerMap = new ConcurrentHashMap();
        this.singleListenerHashCodeMap = new ConcurrentHashMap();
        this.needDelayForCacheSync = false;
        this.downloadCompleteHandlers = new CopyOnWriteArrayList();
        this.autoRemoveCallback = false;
        this.timingInfo = new DownloadTimingInfo();
        this.threadInfo = new DownloadThreadInfo();
        this.autoSetHashCodeForSameTask = true;
        this.mPriority = 0;
        this.downloadInfoBuilder = new DownloadInfo.Builder();
        this.mainThreadListeners = new ConcurrentHashMap();
        this.subThreadListeners = new ConcurrentHashMap();
        this.notificationListeners = new ConcurrentHashMap();
    }

    private int downloadImpl() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        handleBuildParams();
        this.downloadInfo = this.downloadInfoBuilder.build();
        DownloadTimingInfo downloadTimingInfo = this.timingInfo;
        downloadTimingInfo.callDownloadTime = jCurrentTimeMillis;
        downloadTimingInfo.buildDownloadInfoTime = System.currentTimeMillis();
        IDownloadProcessDispatcherService iDownloadProcessDispatcherService = (IDownloadProcessDispatcherService) DownloadServiceManager.getService(IDownloadProcessDispatcherService.class);
        if (iDownloadProcessDispatcherService.getDownloadInfo(this.downloadInfo.getId()) == null) {
            ((IDownloadMonitorHelperService) DownloadServiceManager.getService(IDownloadMonitorHelperService.class)).monitorSend(this, null, 0);
        }
        iDownloadProcessDispatcherService.tryDownload(this);
        DownloadInfo downloadInfo = this.downloadInfo;
        if (downloadInfo == null) {
            return 0;
        }
        return downloadInfo.getId();
    }

    public void addListenerToDownloadingSameTask() {
        DownloadInfo downloadInfo = this.downloadInfo;
        if (downloadInfo != null) {
            if (Logger.debugScene(downloadInfo)) {
                Logger.taskDebug("DownloadTask", this.downloadInfo, "addListenerToDownloadingSameTask", "Same task just tryDownloading, so add listener in last task instead of tryDownload");
            }
            if (!this.downloadInfo.isAddListenerToSameTask()) {
                this.downloadInfo.setAddListenerToSameTask(true);
            }
        }
        addListenerToDownloadingSameTask(ListenerType.MAIN);
        addListenerToDownloadingSameTask(ListenerType.SUB);
        ((IDownloadMonitorHelperService) DownloadServiceManager.getService(IDownloadMonitorHelperService.class)).monitorSendWithTaskMonitor(this.monitorDepend, this.downloadInfo, new BaseException(1003, "has another same task, add Listener to old task"), 0);
    }

    private void handleBuildParams() {
        JSONObject globalTaskSettings;
        JSONObject jSONObjectOptJSONObject;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        JSONObject jSONObjectOptJSONObject2;
        boolean z6;
        boolean z7;
        boolean z8;
        try {
            if (TextUtils.isEmpty(this.downloadInfoBuilder.monitorScene) || (globalTaskSettings = DownloadSetting.getGlobalTaskSettings()) == null || (jSONObjectOptJSONObject = globalTaskSettings.optJSONObject(this.downloadInfoBuilder.monitorScene)) == null) {
                return;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("replace_download_task_param");
            this.mReplaceSetting = jSONObjectOptJSONObject3;
            if (jSONObjectOptJSONObject3 == null) {
                return;
            }
            if (jSONObjectOptJSONObject3.has("ignore_interceptor")) {
                DownloadInfo.Builder builder = this.downloadInfoBuilder;
                if (this.mReplaceSetting.optInt("ignore_interceptor") > 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                builder.ignoreInterceptor(z8);
            }
            if (this.mReplaceSetting.has("inner_save_path")) {
                this.downloadInfoBuilder.savePath(DownloadDirUtils.getDownloadPath());
            }
            if (this.mReplaceSetting.has("auto_remove_callback")) {
                if (this.mReplaceSetting.optInt("auto_remove_callback") > 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                this.autoRemoveCallback = z7;
            }
            if (this.mReplaceSetting.has(MiPushMessage.KEY_EXTRA)) {
                this.downloadInfoBuilder.extra(this.mReplaceSetting.optString(MiPushMessage.KEY_EXTRA));
            }
            if (this.mReplaceSetting.has("only_wifi")) {
                DownloadInfo.Builder builder2 = this.downloadInfoBuilder;
                if (this.mReplaceSetting.optInt("only_wifi") > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                builder2.onlyWifi(z6);
            }
            if (this.mReplaceSetting.has("extra_headers") && (jSONObjectOptJSONObject2 = this.mReplaceSetting.optJSONObject("extra_headers")) != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    arrayList.add(new HttpHeader(next, jSONObjectOptJSONObject2.optString(next)));
                }
                this.downloadInfoBuilder.extraHeaders(arrayList);
            }
            if (this.mReplaceSetting.has("max_bytes")) {
                this.downloadInfoBuilder.maxBytes(this.mReplaceSetting.optInt("max_bytes"));
            }
            if (this.mReplaceSetting.has("retry_count")) {
                this.downloadInfoBuilder.retryCount(this.mReplaceSetting.optInt("retry_count"));
            }
            if (this.mReplaceSetting.has("force")) {
                DownloadInfo.Builder builder3 = this.downloadInfoBuilder;
                if (this.mReplaceSetting.optInt("force") > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                builder3.force(z5);
            }
            if (this.mReplaceSetting.has("show_notification")) {
                DownloadInfo.Builder builder4 = this.downloadInfoBuilder;
                if (this.mReplaceSetting.optInt("show_notification") > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                builder4.showNotification(z4);
            }
            if (this.mReplaceSetting.has("show_notification_for_auto_resumed")) {
                DownloadInfo.Builder builder5 = this.downloadInfoBuilder;
                if (this.mReplaceSetting.optInt("show_notification_for_auto_resumed") > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                builder5.showNotificationForAutoResumed(z3);
            }
            if (this.mReplaceSetting.has("executor_group")) {
                this.downloadInfoBuilder.executorGroup(this.mReplaceSetting.optInt("executor_group"));
            }
            if (this.mReplaceSetting.has("ttnet_protect_timeout")) {
                this.downloadInfoBuilder.ttnetProtectTimeout(this.mReplaceSetting.optLong("ttnet_protect_timeout"));
            }
            if (this.mReplaceSetting.has("add_ttnet_common_param")) {
                DownloadInfo.Builder builder6 = this.downloadInfoBuilder;
                if (this.mReplaceSetting.optInt("add_ttnet_common_param") > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                builder6.addTTNetCommonParam(z2);
            }
            if (this.mReplaceSetting.has("distinct_directory")) {
                DownloadInfo.Builder builder7 = this.downloadInfoBuilder;
                if (this.mReplaceSetting.optInt("distinct_directory") > 0) {
                    z = true;
                } else {
                    z = false;
                }
                builder7.distinctDirectory(z);
            }
            if (this.mReplaceSetting.has("fast_download") && this.mReplaceSetting.optInt("fast_download") > 0) {
                this.downloadInfoBuilder.fastDownload();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mo.dow42", "handleBuildParams", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error:");
            sb.append(th);
            Logger.globalError("DownloadTask", "beforeBuild", StringBuilderCache.release(sb));
        }
    }

    public DownloadTask autoRemoveCallback(boolean z) {
        this.autoRemoveCallback = z;
        return this;
    }

    public DownloadTask autoSetHashCodeForSameTask(boolean z) {
        this.autoSetHashCodeForSameTask = z;
        return this;
    }

    public DownloadTask cdnListener(IDownloadCdnListener iDownloadCdnListener) {
        this.cdnListener = iDownloadCdnListener;
        return this;
    }

    public DownloadTask depend(IDownloadDepend iDownloadDepend) {
        this.depend = iDownloadDepend;
        return this;
    }

    public DownloadTask diskSpaceHandler(IDownloadDiskSpaceHandler iDownloadDiskSpaceHandler) {
        this.diskSpaceHandler = iDownloadDiskSpaceHandler;
        return this;
    }

    public DownloadTask fileUriProvider(IDownloadFileUriProvider iDownloadFileUriProvider) {
        this.fileUriProvider = iDownloadFileUriProvider;
        return this;
    }

    public DownloadTask forbiddenHandler(IDownloadForbiddenHandler iDownloadForbiddenHandler) {
        this.forbiddenHandler = iDownloadForbiddenHandler;
        return this;
    }

    public DownloadTask hashCodeForSameTask(int i) {
        this.hashCodeForSameTask = i;
        return this;
    }

    public DownloadTask interceptor(IDownloadInterceptor iDownloadInterceptor) {
        this.interceptor = iDownloadInterceptor;
        return this;
    }

    public DownloadTask monitorDepend(IDownloadMonitorDepend iDownloadMonitorDepend) {
        this.monitorDepend = iDownloadMonitorDepend;
        return this;
    }

    public DownloadTask notificationClickCallback(INotificationClickCallback iNotificationClickCallback) {
        this.notificationClickCallback = iNotificationClickCallback;
        return this;
    }

    public DownloadTask notificationEventListener(IDownloadNotificationEventListener iDownloadNotificationEventListener) {
        this.notificationEventListener = iDownloadNotificationEventListener;
        return this;
    }

    public void setNeedDelayForCacheSync(boolean z) {
        this.needDelayForCacheSync = z;
    }

    public void setNotificationEventListener(IDownloadNotificationEventListener iDownloadNotificationEventListener) {
        this.notificationEventListener = iDownloadNotificationEventListener;
    }

    public DownloadTask setTaskPriority(int i) {
        this.mPriority = i;
        return this;
    }

    public DownloadTask(DownloadInfo downloadInfo) {
        this();
        this.downloadInfo = downloadInfo;
    }

    public DownloadTask accessHttpHeaderKeys(List<String> list) {
        this.downloadInfoBuilder.accessHttpHeaderKeys(list);
        return this;
    }

    public DownloadTask addListenerToSameTask(boolean z) {
        this.downloadInfoBuilder.addListenerToSameTask(z);
        return this;
    }

    public DownloadTask addTTNetCommonParam(boolean z) {
        this.downloadInfoBuilder.addTTNetCommonParam(z);
        return this;
    }

    public DownloadTask autoResumed(boolean z) {
        this.downloadInfoBuilder.autoResumed(z);
        return this;
    }

    public DownloadTask backUpUrlRetryCount(int i) {
        this.downloadInfoBuilder.backUpUrlRetryCount(i);
        return this;
    }

    public DownloadTask backUpUrls(List<String> list) {
        this.downloadInfoBuilder.backUpUrls(list);
        return this;
    }

    public DownloadTask cdnUrls(List<String> list) {
        this.downloadInfoBuilder.cdnUrls(list);
        return this;
    }

    public DownloadTask deleteCacheIfCheckFailed(boolean z) {
        this.downloadInfoBuilder.deleteCacheIfCheckFailed(z);
        return this;
    }

    public DownloadTask distinctDirectory(boolean z) {
        this.downloadInfoBuilder.distinctDirectory(z);
        return this;
    }

    public DownloadTask downloadSetting(JSONObject jSONObject) {
        this.downloadInfoBuilder.downloadSetting(jSONObject);
        return this;
    }

    public DownloadTask endOffset(long j) {
        this.downloadInfoBuilder.endOffset(j);
        return this;
    }

    public DownloadTask enqueueType(EnqueueType enqueueType) {
        this.downloadInfoBuilder.enqueueType(enqueueType);
        return this;
    }

    public DownloadTask executorGroup(int i) {
        this.downloadInfoBuilder.executorGroup(i);
        return this;
    }

    public DownloadTask expectFileLength(long j) {
        this.downloadInfoBuilder.expectFileLength(j);
        return this;
    }

    public DownloadTask expiredHttpCheck(boolean z) {
        this.downloadInfoBuilder.expiredHttpCheck(z);
        return this;
    }

    public DownloadTask expiredRedownload(boolean z) {
        this.downloadInfoBuilder.expiredRedownload(z);
        return this;
    }

    public DownloadTask extra(String str) {
        this.downloadInfoBuilder.extra(str);
        return this;
    }

    public DownloadTask extraHeaders(List<HttpHeader> list) {
        this.downloadInfoBuilder.extraHeaders(list);
        return this;
    }

    public DownloadTask extraMonitorStatus(int[] iArr) {
        this.downloadInfoBuilder.extraMonitorStatus(iArr);
        return this;
    }

    public DownloadTask force(boolean z) {
        this.downloadInfoBuilder.force(z);
        return this;
    }

    public DownloadTask iconUrl(String str) {
        this.downloadInfoBuilder.iconUrl(str);
        return this;
    }

    public DownloadTask ignoreDataVerify(boolean z) {
        this.downloadInfoBuilder.ignoreDataVerify(z);
        return this;
    }

    public DownloadTask ignoreInterceptor(boolean z) {
        this.downloadInfoBuilder.ignoreInterceptor(z);
        return this;
    }

    public DownloadTask isOpenLimitSpeed(boolean z) {
        this.downloadInfoBuilder.isOpenLimitSpeed(z);
        return this;
    }

    public DownloadTask maxBytes(int i) {
        this.downloadInfoBuilder.maxBytes(i);
        return this;
    }

    public DownloadTask maxProgressCount(int i) {
        this.downloadInfoBuilder.maxProgressCount(i);
        return this;
    }

    public DownloadTask md5(String str) {
        this.downloadInfoBuilder.md5(str);
        return this;
    }

    public DownloadTask mimeType(String str) {
        this.downloadInfoBuilder.mimeType(str);
        return this;
    }

    public DownloadTask minProgressTimeMsInterval(int i) {
        this.downloadInfoBuilder.minProgressTimeMsInterval(i);
        return this;
    }

    public DownloadTask monitorScene(String str) {
        this.downloadInfoBuilder.monitorScene(str);
        return this;
    }

    public DownloadTask name(String str) {
        this.downloadInfoBuilder.name(str);
        return this;
    }

    public DownloadTask needCurrentProcess(boolean z) {
        this.downloadInfoBuilder.needCurrentProcess(z);
        return this;
    }

    public DownloadTask needDefaultHttpServiceBackUp(boolean z) {
        this.downloadInfoBuilder.needDefaultHttpServiceBackUp(z);
        return this;
    }

    public DownloadTask needHttpsToHttpRetry(boolean z) {
        this.downloadInfoBuilder.needHttpsToHttpRetry(z);
        return this;
    }

    public DownloadTask needIndependentProcess(boolean z) {
        this.downloadInfoBuilder.needIndependentProcess(z);
        return this;
    }

    public DownloadTask needPostProgress(boolean z) {
        this.downloadInfoBuilder.needPostProgress(z);
        return this;
    }

    public DownloadTask needSDKMonitor(boolean z) {
        this.downloadInfoBuilder.needSDKMonitor(z);
        return this;
    }

    public DownloadTask onlyWifi(boolean z) {
        this.downloadInfoBuilder.onlyWifi(z);
        return this;
    }

    public DownloadTask outIp(String[] strArr) {
        this.downloadInfoBuilder.outIp(strArr);
        return this;
    }

    public DownloadTask outSize(int[] iArr) {
        this.downloadInfoBuilder.outSize(iArr);
        return this;
    }

    public DownloadTask packageName(String str) {
        this.downloadInfoBuilder.packageName(str);
        return this;
    }

    public DownloadTask pcdnUrls(List<String> list) {
        this.downloadInfoBuilder.pcdnUrls(list);
        return this;
    }

    public DownloadTask retryCount(int i) {
        this.downloadInfoBuilder.retryCount(i);
        return this;
    }

    public DownloadTask savePath(String str) {
        this.downloadInfoBuilder.savePath(str);
        return this;
    }

    public DownloadTask setAutoInstall(boolean z) {
        this.downloadInfoBuilder.setAutoInstall(z);
        return this;
    }

    public DownloadTask setCacheLifeTimeMax(long j) {
        this.downloadInfoBuilder.cacheLifeTimeMax(j);
        return this;
    }

    public DownloadTask showNotification(boolean z) {
        this.downloadInfoBuilder.showNotification(z);
        return this;
    }

    public DownloadTask showNotificationForAutoResumed(boolean z) {
        this.downloadInfoBuilder.showNotificationForAutoResumed(z);
        return this;
    }

    public DownloadTask startOffset(long j) {
        this.downloadInfoBuilder.startOffset(j);
        return this;
    }

    public DownloadTask taskKey(String str) {
        this.downloadInfoBuilder.taskKey(str);
        return this;
    }

    public DownloadTask tempPath(String str) {
        this.downloadInfoBuilder.tempPath(str);
        return this;
    }

    public DownloadTask throttleNetSpeed(long j) {
        this.downloadInfoBuilder.throttleNetSpeed(j);
        return this;
    }

    public DownloadTask throttleSmoothness(int i) {
        this.downloadInfoBuilder.throttleSmoothness(i);
        return this;
    }

    public DownloadTask title(String str) {
        this.downloadInfoBuilder.title(str);
        return this;
    }

    public DownloadTask ttnetProtectTimeout(long j) {
        this.downloadInfoBuilder.ttnetProtectTimeout(j);
        return this;
    }

    public DownloadTask url(String str) {
        this.downloadInfoBuilder.url(str);
        return this;
    }

    public IDownloadListener getSingleDownloadListener(ListenerType listenerType) {
        return this.singleListenerMap.get(listenerType);
    }

    public DownloadTask mainThreadListener(IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return this;
        }
        mainThreadListenerWithHashCode(iDownloadListener.hashCode(), iDownloadListener);
        return this;
    }

    public DownloadTask notificationListener(IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return this;
        }
        notificationListenerWithHashCode(iDownloadListener.hashCode(), iDownloadListener);
        return this;
    }

    public DownloadTask subThreadListener(IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return this;
        }
        subThreadListenerWithHashCode(iDownloadListener.hashCode(), iDownloadListener);
        return this;
    }

    public DownloadTask addDownloadCompleteHandler(IDownloadCompleteHandler iDownloadCompleteHandler) {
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

    public void asyncDownload(final IDownloadStartCallback iDownloadStartCallback) {
        reportBizStack();
        ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).submitSingleTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.model.DownloadTask.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iDownload = DownloadTask.this.download();
                IDownloadStartCallback iDownloadStartCallback2 = iDownloadStartCallback;
                if (iDownloadStartCallback2 != null) {
                    iDownloadStartCallback2.onStart(iDownload);
                }
            }
        });
    }

    public IDownloadCompleteHandler getDownloadCompleteHandlerByIndex(int i) {
        synchronized (this.downloadCompleteHandlers) {
            if (i < this.downloadCompleteHandlers.size()) {
                return this.downloadCompleteHandlers.get(i);
            }
            return null;
        }
    }

    public Map<Integer, IDownloadListener> getDownloadListeners(ListenerType listenerType) {
        if (listenerType == ListenerType.MAIN) {
            return this.mainThreadListeners;
        }
        if (listenerType == ListenerType.SUB) {
            return this.subThreadListeners;
        }
        if (listenerType == ListenerType.NOTIFICATION) {
            return this.notificationListeners;
        }
        return null;
    }

    public DownloadTask setDownloadCompleteHandlers(List<IDownloadCompleteHandler> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<IDownloadCompleteHandler> it = list.iterator();
            while (it.hasNext()) {
                addDownloadCompleteHandler(it.next());
            }
        }
        return this;
    }

    private void addListenerToDownloadingSameTask(ListenerType listenerType) {
        Map<Integer, IDownloadListener> downloadListeners = getDownloadListeners(listenerType);
        if (downloadListeners == null) {
            Logger.taskError("DownloadTask", getDownloadId(), "addListenerToDownloadingSameTask", "ListenerType is null");
            return;
        }
        for (IDownloadListener iDownloadListener : downloadListeners.values()) {
            if (iDownloadListener != null) {
                ((IDownloadProcessDispatcherService) DownloadServiceManager.getService(IDownloadProcessDispatcherService.class)).addDownloadListener(getDownloadId(), iDownloadListener, listenerType, false);
            }
        }
    }

    private int[] setToInt(Set<Integer> set) {
        if (set != null && !set.isEmpty()) {
            Object[] array = set.toArray();
            int[] iArr = new int[array.length];
            for (int i = 0; i < array.length; i++) {
                iArr[i] = ((Integer) array[i]).intValue();
            }
            return iArr;
        }
        return null;
    }

    public int[] getDownloadListenerHashCodeLists(ListenerType listenerType) {
        if (listenerType == ListenerType.MAIN) {
            return setToInt(this.mainThreadListeners.keySet());
        }
        if (listenerType == ListenerType.SUB) {
            return setToInt(this.subThreadListeners.keySet());
        }
        if (listenerType == ListenerType.NOTIFICATION) {
            return setToInt(this.notificationListeners.keySet());
        }
        return null;
    }

    public void copyInterfaceFromNewTask(DownloadTask downloadTask) {
        this.singleListenerMap.clear();
        this.singleListenerMap.putAll(downloadTask.singleListenerMap);
        synchronized (this.mainThreadListeners) {
            this.mainThreadListeners.clear();
            addAll(downloadTask.mainThreadListeners, this.mainThreadListeners);
        }
        synchronized (this.subThreadListeners) {
            this.subThreadListeners.clear();
            addAll(downloadTask.subThreadListeners, this.subThreadListeners);
        }
        synchronized (this.notificationListeners) {
            this.notificationListeners.clear();
            addAll(downloadTask.notificationListeners, this.notificationListeners);
        }
        this.notificationEventListener = downloadTask.notificationEventListener;
        this.interceptor = downloadTask.interceptor;
        this.depend = downloadTask.depend;
        this.monitorDepend = downloadTask.monitorDepend;
        this.forbiddenHandler = downloadTask.forbiddenHandler;
        this.diskSpaceHandler = downloadTask.diskSpaceHandler;
        this.notificationClickCallback = downloadTask.notificationClickCallback;
        this.fileUriProvider = downloadTask.fileUriProvider;
        synchronized (this.downloadCompleteHandlers) {
            this.downloadCompleteHandlers.clear();
            this.downloadCompleteHandlers.addAll(downloadTask.downloadCompleteHandlers);
        }
    }

    public void copyListenerFromPendingTask(DownloadTask downloadTask) {
        for (Map.Entry<ListenerType, IDownloadListener> entry : downloadTask.singleListenerMap.entrySet()) {
            if (entry != null && !this.singleListenerMap.containsKey(entry.getKey())) {
                this.singleListenerMap.put(entry.getKey(), entry.getValue());
            }
        }
        try {
            if (downloadTask.mainThreadListeners.size() != 0) {
                synchronized (this.mainThreadListeners) {
                    removeAll(this.mainThreadListeners, downloadTask.mainThreadListeners);
                    addAll(downloadTask.mainThreadListeners, this.mainThreadListeners);
                }
            }
            if (downloadTask.subThreadListeners.size() != 0) {
                synchronized (this.subThreadListeners) {
                    removeAll(this.subThreadListeners, downloadTask.subThreadListeners);
                    addAll(downloadTask.subThreadListeners, this.subThreadListeners);
                }
            }
            if (downloadTask.notificationListeners.size() != 0) {
                synchronized (this.notificationListeners) {
                    removeAll(this.notificationListeners, downloadTask.notificationListeners);
                    addAll(downloadTask.notificationListeners, this.notificationListeners);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mo.dow42", "copyListenerFromPendingTask", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void addAll(Map<Integer, IDownloadListener> map, Map<Integer, IDownloadListener> map2) {
        if (map != null && map2 != null) {
            for (Map.Entry<Integer, IDownloadListener> entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
    }

    private void copyListeners(Map<Integer, IDownloadListener> map, Map<Integer, IDownloadListener> map2) {
        map.clear();
        for (Map.Entry<Integer, IDownloadListener> entry : map2.entrySet()) {
            if (entry.getValue() != null) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
    }

    private void removeAll(Map<Integer, IDownloadListener> map, Map<Integer, IDownloadListener> map2) {
        if (map != null && map2 != null) {
            Iterator<Map.Entry<Integer, IDownloadListener>> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                map.remove(it.next().getKey());
            }
        }
    }

    public IDownloadListener getDownloadListenerByHashCode(ListenerType listenerType, int i) {
        if (listenerType == ListenerType.MAIN) {
            return this.mainThreadListeners.get(Integer.valueOf(i));
        }
        if (listenerType == ListenerType.SUB) {
            return this.subThreadListeners.get(Integer.valueOf(i));
        }
        if (listenerType == ListenerType.NOTIFICATION) {
            return this.notificationListeners.get(Integer.valueOf(i));
        }
        return null;
    }

    public DownloadTask mainThreadListenerWithHashCode(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener != null) {
            synchronized (this.mainThreadListeners) {
                this.mainThreadListeners.put(Integer.valueOf(i), iDownloadListener);
            }
            Map<ListenerType, IDownloadListener> map = this.singleListenerMap;
            ListenerType listenerType = ListenerType.MAIN;
            map.put(listenerType, iDownloadListener);
            synchronized (this.singleListenerHashCodeMap) {
                this.singleListenerHashCodeMap.put(Integer.valueOf(i), listenerType);
            }
            return this;
        }
        return this;
    }

    public DownloadTask notificationListenerWithHashCode(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener != null) {
            synchronized (this.notificationListeners) {
                this.notificationListeners.put(Integer.valueOf(i), iDownloadListener);
            }
            Map<ListenerType, IDownloadListener> map = this.singleListenerMap;
            ListenerType listenerType = ListenerType.NOTIFICATION;
            map.put(listenerType, iDownloadListener);
            synchronized (this.singleListenerHashCodeMap) {
                this.singleListenerHashCodeMap.put(Integer.valueOf(i), listenerType);
            }
            return this;
        }
        return this;
    }

    public void removeCallback(ListenerType listenerType, IDownloadListener iDownloadListener) {
        int iHashCode;
        if (this.autoRemoveCallback && listenerType != ListenerType.NONE) {
            if (Logger.debugScene(this.downloadInfo)) {
                DownloadInfo downloadInfo = this.downloadInfo;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ListenerType:");
                sb.append(listenerType);
                sb.append(" listener:");
                sb.append(iDownloadListener);
                Logger.taskDebug("DownloadTask", downloadInfo, "removeCallback", StringBuilderCache.release(sb));
            }
            if (iDownloadListener == null) {
                iHashCode = 0;
            } else {
                iHashCode = iDownloadListener.hashCode();
            }
            removeDownloadListener(iHashCode, iDownloadListener, listenerType, false);
        }
    }

    public DownloadTask subThreadListenerWithHashCode(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener != null) {
            synchronized (this.subThreadListeners) {
                this.subThreadListeners.put(Integer.valueOf(i), iDownloadListener);
            }
            Map<ListenerType, IDownloadListener> map = this.singleListenerMap;
            ListenerType listenerType = ListenerType.SUB;
            map.put(listenerType, iDownloadListener);
            synchronized (this.singleListenerHashCodeMap) {
                this.singleListenerHashCodeMap.put(Integer.valueOf(i), listenerType);
            }
            return this;
        }
        return this;
    }

    public void setDownloadListeners(Map<Integer, IDownloadListener> map, ListenerType listenerType) {
        if (map == null) {
            return;
        }
        try {
            if (listenerType == ListenerType.MAIN) {
                synchronized (this.mainThreadListeners) {
                    copyListeners(this.mainThreadListeners, map);
                }
                return;
            } else if (listenerType == ListenerType.SUB) {
                synchronized (this.subThreadListeners) {
                    copyListeners(this.subThreadListeners, map);
                }
                return;
            } else {
                if (listenerType == ListenerType.NOTIFICATION) {
                    synchronized (this.notificationListeners) {
                        copyListeners(this.notificationListeners, map);
                    }
                    return;
                }
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mo.dow42", "setDownloadListeners", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mo.dow42", "setDownloadListeners", "java/lang/Throwable", ProfileManager.VERSION);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
    }

    public void addDownloadListener(int i, IDownloadListener iDownloadListener, ListenerType listenerType, boolean z) {
        Map<ListenerType, IDownloadListener> map;
        if (iDownloadListener == null) {
            return;
        }
        if (z && (map = this.singleListenerMap) != null) {
            map.put(listenerType, iDownloadListener);
            synchronized (this.singleListenerHashCodeMap) {
                this.singleListenerHashCodeMap.put(Integer.valueOf(i), listenerType);
            }
        }
        Map<Integer, IDownloadListener> downloadListeners = getDownloadListeners(listenerType);
        if (downloadListeners == null) {
            return;
        }
        synchronized (downloadListeners) {
            downloadListeners.put(Integer.valueOf(i), iDownloadListener);
        }
    }

    public void removeDownloadListener(int i, IDownloadListener iDownloadListener, ListenerType listenerType, boolean z) {
        Map<Integer, IDownloadListener> downloadListeners = getDownloadListeners(listenerType);
        if (downloadListeners == null) {
            if (z && this.singleListenerMap.containsKey(listenerType)) {
                this.singleListenerMap.remove(listenerType);
                return;
            }
            return;
        }
        synchronized (downloadListeners) {
            if (z) {
                if (this.singleListenerMap.containsKey(listenerType)) {
                    iDownloadListener = this.singleListenerMap.get(listenerType);
                    this.singleListenerMap.remove(listenerType);
                }
                if (iDownloadListener != null) {
                    Iterator<Map.Entry<Integer, IDownloadListener>> it = downloadListeners.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (it.next().getValue() == iDownloadListener) {
                            it.remove();
                            break;
                        }
                    }
                }
            } else {
                downloadListeners.remove(Integer.valueOf(i));
                synchronized (this.singleListenerHashCodeMap) {
                    ListenerType listenerType2 = this.singleListenerHashCodeMap.get(Integer.valueOf(i));
                    if (listenerType2 != null && this.singleListenerMap.containsKey(listenerType2)) {
                        this.singleListenerMap.remove(listenerType2);
                        this.singleListenerHashCodeMap.remove(Integer.valueOf(i));
                    }
                }
            }
        }
    }
}
