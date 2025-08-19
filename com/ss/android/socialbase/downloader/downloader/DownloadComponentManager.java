package com.ss.android.socialbase.downloader.downloader;

import X.C19586711dO;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.legoimpl.InitDownloadMonitorTask;
import com.ss.android.monitor.DownloadMonitor;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.constants.DownloadCacheSyncStatus;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.socialbase.downloader.depend.GlobalListenerAdaptor;
import com.ss.android.socialbase.downloader.depend.IDownloadCacheSyncStatusListener;
import com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadDBListener;
import com.ss.android.socialbase.downloader.depend.IDownloadInterceptor;
import com.ss.android.socialbase.downloader.depend.IDownloadNetworkHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadSettings;
import com.ss.android.socialbase.downloader.depend.IDownloadStatusListener;
import com.ss.android.socialbase.downloader.depend.IDownloadTaskExecuteListener;
import com.ss.android.socialbase.downloader.depend.IDownloadThreadCheckListener;
import com.ss.android.socialbase.downloader.depend.INotificationClickCallback;
import com.ss.android.socialbase.downloader.depend.ProcessCallback;
import com.ss.android.socialbase.downloader.downloader.ITTNetHandler;
import com.ss.android.socialbase.downloader.impls.AbsDownloadEngine;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadCache;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadEngine;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadHttpService;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadServiceHandler;
import com.ss.android.socialbase.downloader.impls.DownloadHandleService;
import com.ss.android.socialbase.downloader.impls.DownloadProxy;
import com.ss.android.socialbase.downloader.impls.NewDownloadEngine;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.DownloadThreadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.monitor.IDownloadMonitorListener;
import com.ss.android.socialbase.downloader.monitor.InnerEventListener;
import com.ss.android.socialbase.downloader.network.IDownloadDns;
import com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpService;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadIdGeneratorService;
import com.ss.android.socialbase.downloader.service.IDownloadMultiProcService;
import com.ss.android.socialbase.downloader.service.IDownloadNetworkService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.thread.DefaultThreadFactory;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import okhttp3.Dispatcher;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadComponentManager {
    public static volatile ExecutorService apkInstallThreadExecutor;
    public static volatile Context appContext;
    public static volatile ExecutorService chunkDownloadExecutor;
    public static volatile ExecutorService cpuThreadExecutor;
    public static volatile ExecutorService customThreadExecutor;
    public static volatile ExecutorService dbThreadExecutor;
    public static volatile IDownloadDns defaultDownloadDns;
    public static volatile IDownloadHttpService defaultHttpService;
    public static volatile IDownloadCache downloadCache;
    public static final List<IDownloadCacheSyncStatusListener> downloadCacheSyncStatusListeners;
    public static volatile IDownloadDBListener downloadDBListener;
    public static final AtomicBoolean downloadDBListener_config_Lazy_lock;
    public static volatile IDownloadDns downloadDns;
    public static volatile AbsDownloadEngine downloadEngine;
    public static InnerEventListener downloadEventListener;
    public static volatile IDownloadInterceptor downloadInterceptor;
    public static volatile IDownloadLaunchHandler downloadLaunchHandler;
    public static volatile IDownloadMemoryInfoListener downloadMemoryInfoListener;
    public static final AtomicBoolean downloadMemoryInfoListener_config_Lazy_lock;
    public static volatile IDownloadMonitorListener downloadMonitorListener;
    public static volatile IDownloadNetworkHandler downloadNetworkHandler;
    public static volatile DownloadReceiver downloadReceiver;
    public static volatile IDownloadServiceHandler downloadServiceHandler;
    public static volatile IDownloadSettings downloadSettings;
    public static volatile IDownloadStatusListener downloadStatusListener;
    public static final List<IDownloadTaskExecuteListener> downloadTaskExecuteListeners;
    public static volatile ExecutorService fastThreadExecutor;
    public static final int fixedCPUPoolSize;
    public static final int fixedDBPoolSize;
    public static final int fixedIOPoolSize;
    public static final int fixedMIXPoolSize;
    public static volatile ExecutorService globalThrottleDownloadExecutor;
    public static volatile boolean hasInit;
    public static volatile IDownloadHttpService httpService;
    public static boolean httpServiceInit;
    public static volatile ITTNetHandler iTTNetHandler;
    public static volatile IDownloadServiceHandler independentDownloadServiceHandler;
    public static volatile IndependentHolderCreator independentHolderCreator;
    public static volatile ExecutorService ioThreadExecutor;
    public static volatile ExecutorService mixApkDownloadExecutor;
    public static volatile ExecutorService mixDefaultDownloadExecutor;
    public static volatile ExecutorService mixFrequentDownloadExecutor;
    public static volatile IMonitorConfig monitorConfig;
    public static boolean needAutoRefreshUnSuccessTask;
    public static volatile INotificationClickCallback notificationClickCallback;
    public static volatile ExecutorService okHttpDispatcherExecutor;
    public static IReserveWifiStatusListener reserveWifiStatusListener;
    public static volatile ScheduledExecutorService scheduledExecutor;
    public static volatile ExecutorService segmentThreadExecutor;
    public static volatile ExecutorService singleThreadExecutor;
    public static volatile IDownloadThreadCheckListener threadCheckListener;
    public static int writeBufferSize;
    public static volatile List<ProcessCallback> processCallbacks = new CopyOnWriteArrayList();
    public static volatile boolean downloadInMultiProcess = false;
    public static volatile OkHttpClient sOkHttpClient = null;
    public static final List<IDownloadCompleteHandler> downloadCompleteHandlers = new ArrayList();
    public static boolean isReceiverRegistered = false;
    public static volatile boolean enableLruCache = false;

    public interface IndependentHolderCreator {

        public interface OnMainProcessRebindErrorListener {
            void onRebindError();
        }

        ISqlDownloadCache createCache(OnMainProcessRebindErrorListener onMainProcessRebindErrorListener);

        IDownloadProxy createProxy();

        IDownloadServiceHandler createServiceHandler();
    }

    public static void setNotAutoRebootService(boolean z) {
    }

    public static void set_com_ss_android_socialbase_downloader_downloader_DownloadComponentManager_downloadDBListener_Lazy(IDownloadDBListener iDownloadDBListener) {
        downloadDBListener = iDownloadDBListener;
        downloadDBListener_config_Lazy_lock.set(true);
    }

    public static void set_com_ss_android_socialbase_downloader_downloader_DownloadComponentManager_downloadMemoryInfoListener_Lazy(IDownloadMemoryInfoListener iDownloadMemoryInfoListener) {
        downloadMemoryInfoListener = iDownloadMemoryInfoListener;
        downloadMemoryInfoListener_config_Lazy_lock.set(true);
    }

    public static ExecutorService getCustomThreadExecutor() {
        return customThreadExecutor;
    }

    public static List<IDownloadCompleteHandler> getDownloadCompleteHandlers() {
        return downloadCompleteHandlers;
    }

    public static IDownloadDns getDownloadDns() {
        return downloadDns;
    }

    public static IDownloadInterceptor getDownloadInterceptor() {
        return downloadInterceptor;
    }

    public static IDownloadMonitorListener getDownloadMonitorListener() {
        return downloadMonitorListener;
    }

    public static IDownloadStatusListener getDownloadStatusListener() {
        return downloadStatusListener;
    }

    public static IDownloadThreadCheckListener getDownloadThreadCheckListener() {
        return threadCheckListener;
    }

    public static IDownloadHttpService getHttpService() {
        return httpService;
    }

    public static IndependentHolderCreator getIndependentHolderCreator() {
        return independentHolderCreator;
    }

    public static INotificationClickCallback getNotificationClickCallback() {
        return notificationClickCallback;
    }

    public static List<ProcessCallback> getProcessCallbacks() {
        return processCallbacks;
    }

    public static IReserveWifiStatusListener getReserveWifiStatusListener() {
        return reserveWifiStatusListener;
    }

    public static int getWriteBufferSize() {
        return writeBufferSize;
    }

    public static boolean isEnableLruCache() {
        return enableLruCache;
    }

    public static boolean isInit() {
        return hasInit;
    }

    public static boolean needAutoRefreshUnSuccessTask() {
        return needAutoRefreshUnSuccessTask;
    }

    public static IDownloadDBListener getDownloadDBListener() {
        return get_com_ss_android_socialbase_downloader_downloader_DownloadComponentManager_downloadDBListener_Lazy();
    }

    public static IDownloadMemoryInfoListener getDownloadMemoryInfoListener() {
        return get_com_ss_android_socialbase_downloader_downloader_DownloadComponentManager_downloadMemoryInfoListener_Lazy();
    }

    public static void initDownloadCacheImmediately() {
        getDownloadCache().initImmediately();
    }

    public static boolean supportMultiProc() {
        if (independentHolderCreator != null) {
            return true;
        }
        return false;
    }

    public static synchronized Context getAppContext() {
        return appContext;
    }

    public static JSONObject getDownloadSetting() {
        JSONObject jSONObject;
        if (downloadSettings == null || (jSONObject = downloadSettings.get()) == null) {
            return DownloadConstants.EMPTY_JSON;
        }
        return jSONObject;
    }

    public static InnerEventListener getEventListener() {
        if (downloadEventListener == null) {
            downloadEventListener = new InnerEventListener() { // from class: com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.4
                @Override // com.ss.android.socialbase.downloader.monitor.InnerEventListener
                public void onEvent(int i, String str, JSONObject jSONObject) {
                }

                @Override // com.ss.android.socialbase.downloader.monitor.InnerEventListener
                public void onUnityEvent(int i, String str, JSONObject jSONObject) {
                }
            };
        }
        return downloadEventListener;
    }

    public static ExecutorService getIOThreadExecutor() {
        if (ioThreadExecutor != null) {
            return ioThreadExecutor;
        }
        return getCPUThreadExecutor();
    }

    public static ExecutorService getMixApkThreadExecutor() {
        if (mixApkDownloadExecutor != null) {
            return mixApkDownloadExecutor;
        }
        return getMixDefaultThreadExecutor();
    }

    public static ExecutorService getMixFrequentThreadExecutor() {
        if (mixFrequentDownloadExecutor != null) {
            return mixFrequentDownloadExecutor;
        }
        return getMixDefaultThreadExecutor();
    }

    public static synchronized IMonitorConfig getMonitorConfig() {
        return monitorConfig;
    }

    public static synchronized boolean isDownloadInMultiProcess() {
        return downloadInMultiProcess;
    }

    public static boolean isGlobalThreadPoolOptEnabled() {
        if (DownloadSetting.getGlobalSettings().optInt("global_thread_pool_opt", 0) <= 0) {
            return false;
        }
        return true;
    }

    public static synchronized boolean isHttpServiceInit() {
        return httpServiceInit;
    }

    public static boolean isThrottleThreadPoolOptEnabled() {
        if (DownloadSetting.getGlobalSettings().optInt("throttle_thread_pool_opt", 0) <= 0) {
            return false;
        }
        return true;
    }

    public static void enableLruCache() {
        enableLruCache = true;
        if (Logger.debug()) {
            Logger.globalDebug("DownloadComponentManager", "enableLruCache", "Run");
        }
    }

    public static void ensureOPPO() {
        if (TextUtils.isEmpty(DownloadConstants.LOWER_OPPO)) {
            DownloadConstants.LOWER_OPPO = "oppo";
            DownloadConstants.UPPER_OPPO = DownloadConstants.LOWER_OPPO.toUpperCase();
        }
    }

    public static IDownloadDns getDefaultDownloadDns() {
        if (defaultDownloadDns == null) {
            synchronized (DownloadComponentManager.class) {
                if (defaultDownloadDns == null) {
                    defaultDownloadDns = new IDownloadDns() { // from class: com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.3
                        @Override // com.ss.android.socialbase.downloader.network.IDownloadDns
                        public List<InetAddress> lookup(String str) {
                            return Dns.SYSTEM.lookup(str);
                        }
                    };
                }
            }
        }
        return defaultDownloadDns;
    }

    public static IDownloadHttpService getDefaultHttpService() {
        if (defaultHttpService == null) {
            synchronized (DownloadComponentManager.class) {
                if (defaultHttpService == null) {
                    defaultHttpService = new DefaultDownloadHttpService();
                }
            }
        }
        return defaultHttpService;
    }

    public static IDownloadCache getDownloadCache() {
        if (downloadCache == null) {
            synchronized (DownloadComponentManager.class) {
                if (downloadCache == null) {
                    downloadCache = new DefaultDownloadCache();
                }
            }
        }
        return downloadCache;
    }

    public static OkHttpClient getDownloadClient() {
        if (sOkHttpClient == null) {
            synchronized (DownloadComponentManager.class) {
                if (sOkHttpClient == null) {
                    sOkHttpClient = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(createDownloadClientBuilder());
                }
            }
        }
        return sOkHttpClient;
    }

    public static AbsDownloadEngine getDownloadEngine() {
        if (downloadEngine == null) {
            synchronized (DownloadComponentManager.class) {
                if (downloadEngine == null) {
                    setDownloadEngine();
                }
            }
        }
        return downloadEngine;
    }

    public static synchronized IDownloadLaunchHandler getDownloadLaunchHandler() {
        if (!DownloadUtils.ENABLE_APP_DOWNLOADER) {
            return null;
        }
        return downloadLaunchHandler;
    }

    public static IDownloadServiceHandler getDownloadServiceHandler() {
        if (downloadServiceHandler == null) {
            synchronized (DownloadComponentManager.class) {
                if (downloadServiceHandler == null) {
                    downloadServiceHandler = new DefaultDownloadServiceHandler();
                }
            }
        }
        return downloadServiceHandler;
    }

    public static ITTNetHandler getTTNetHandler() {
        if (iTTNetHandler == null) {
            synchronized (DownloadComponentManager.class) {
                if (iTTNetHandler == null) {
                    iTTNetHandler = new ITTNetHandler.DefaultTTNetHandler();
                }
            }
        }
        return iTTNetHandler;
    }

    public static void setDownloadEngine() {
        if (DownloadHelper.getCacheSettingInt("optimize_download_cache") > 0) {
            downloadEngine = new NewDownloadEngine();
        } else {
            downloadEngine = new DefaultDownloadEngine();
        }
    }

    public static IDownloadServiceHandler getIndependentDownloadServiceHandler() {
        if (independentDownloadServiceHandler == null) {
            synchronized (DownloadComponentManager.class) {
                if (independentDownloadServiceHandler == null) {
                    if (independentHolderCreator != null) {
                        independentDownloadServiceHandler = independentHolderCreator.createServiceHandler();
                    } else {
                        return getDownloadServiceHandler();
                    }
                }
            }
        }
        return independentDownloadServiceHandler;
    }

    public static ScheduledExecutorService getScheduledExecutorService() {
        if (scheduledExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (scheduledExecutor == null) {
                    scheduledExecutor = new TransmitScheduledThreadPoolExecutor(4, new DefaultThreadFactory("DownloadThreadPool-Schedule", true));
                }
            }
        }
        return scheduledExecutor;
    }

    public static ExecutorService getSegmentDownloadThreadExecutorService() {
        if (segmentThreadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (segmentThreadExecutor == null) {
                    TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(1, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("DownloadThreadPool-segment-fixed", true));
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadComponentManager", "getSegmentDownloadThreadExecutorService", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    segmentThreadExecutor = transmitThreadPoolExecutor;
                }
            }
        }
        return segmentThreadExecutor;
    }

    public static IDownloadDBListener get_com_ss_android_socialbase_downloader_downloader_DownloadComponentManager_downloadDBListener_Lazy() {
        AtomicBoolean atomicBoolean = downloadDBListener_config_Lazy_lock;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Lazy<DownloadMonitor> lazy = InitDownloadMonitorTask.a;
                    downloadDBListener = C19586711dO.LIZ();
                }
            }
        }
        return downloadDBListener;
    }

    public static IDownloadMemoryInfoListener get_com_ss_android_socialbase_downloader_downloader_DownloadComponentManager_downloadMemoryInfoListener_Lazy() {
        AtomicBoolean atomicBoolean = downloadMemoryInfoListener_config_Lazy_lock;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Lazy<DownloadMonitor> lazy = InitDownloadMonitorTask.a;
                    downloadMemoryInfoListener = C19586711dO.LIZ();
                }
            }
        }
        return downloadMemoryInfoListener;
    }

    public static synchronized void unRegisterDownloadReceiver() {
        try {
            if (isReceiverRegistered && downloadReceiver != null && appContext != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(appContext, downloadReceiver);
                isReceiverRegistered = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.dow.DownloadComponentManager", "unRegisterDownloadReceiver", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors() + 1;
        fixedCPUPoolSize = iAvailableProcessors;
        fixedIOPoolSize = (Runtime.getRuntime().availableProcessors() * 2) + 1;
        fixedMIXPoolSize = iAvailableProcessors;
        fixedDBPoolSize = iAvailableProcessors;
        writeBufferSize = DownloadConstants.TTNET_DEFAULT_BUFFER_SIZE;
        downloadCacheSyncStatusListeners = new ArrayList();
        downloadTaskExecuteListeners = new ArrayList();
        needAutoRefreshUnSuccessTask = true;
        hasInit = false;
        IDownloadMultiProcService iDownloadMultiProcService = (IDownloadMultiProcService) DownloadServiceManager.getService(IDownloadMultiProcService.class);
        if (iDownloadMultiProcService != null) {
            iDownloadMultiProcService.registerIndependentServiceCreator();
        }
        downloadMemoryInfoListener_config_Lazy_lock = new AtomicBoolean(false);
        downloadDBListener_config_Lazy_lock = new AtomicBoolean(false);
    }

    public static OkHttpClient.Builder createDownloadClientBuilder() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        int iOptInt = DownloadSetting.getGlobalSettings().optInt("connect_timeout", 30000);
        int iOptInt2 = DownloadSetting.getGlobalSettings().optInt("io_timeout", 30000);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builder.connectTimeout(iOptInt, timeUnit);
        long j = iOptInt2;
        builder.readTimeout(j, timeUnit);
        builder.writeTimeout(j, timeUnit);
        builder.retryOnConnectionFailure(true);
        builder.followRedirects(true);
        builder.protocols(Collections.singletonList(Protocol.HTTP_1_1));
        if (okHttpDispatcherExecutor != null) {
            builder.dispatcher(new Dispatcher(okHttpDispatcherExecutor));
        }
        return builder;
    }

    public static ExecutorService getApkInstallThreadExecutor() {
        long j;
        if (apkInstallThreadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (apkInstallThreadExecutor == null) {
                    if (isGlobalThreadPoolOptEnabled()) {
                        j = 15;
                    } else {
                        j = 60;
                    }
                    TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(2, 2, j, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("DownloadThreadPool-apk-install", true));
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadComponentManager", "getApkInstallThreadExecutor", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    apkInstallThreadExecutor = transmitThreadPoolExecutor;
                }
            }
        }
        return apkInstallThreadExecutor;
    }

    public static ExecutorService getCPUThreadExecutor() {
        long j;
        int i;
        if (cpuThreadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (cpuThreadExecutor == null) {
                    int i2 = fixedCPUPoolSize;
                    if (isGlobalThreadPoolOptEnabled()) {
                        i = i2 / 2;
                        j = 8;
                    } else {
                        j = 15;
                        i = i2;
                    }
                    TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i, i2, j, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("DownloadThreadPool-cpu-fixed", true));
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadComponentManager", "getCPUThreadExecutor", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    cpuThreadExecutor = transmitThreadPoolExecutor;
                }
            }
        }
        return cpuThreadExecutor;
    }

    public static ExecutorService getChunkDownloadThreadExecutorService() {
        long j;
        int i;
        if (chunkDownloadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (chunkDownloadExecutor == null) {
                    int i2 = fixedIOPoolSize;
                    if (isGlobalThreadPoolOptEnabled()) {
                        i = i2 / 2;
                        j = 8;
                    } else {
                        j = 15;
                        i = i2;
                    }
                    TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i, i2, j, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("DownloadThreadPool-chunk-fixed", true));
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadComponentManager", "getChunkDownloadThreadExecutorService", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    chunkDownloadExecutor = transmitThreadPoolExecutor;
                }
            }
        }
        return chunkDownloadExecutor;
    }

    public static ExecutorService getDBThreadExecutorService() {
        long j;
        int i;
        if (dbThreadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (dbThreadExecutor == null) {
                    int i2 = fixedDBPoolSize;
                    if (isGlobalThreadPoolOptEnabled()) {
                        i = i2 / 2;
                        j = 8;
                    } else {
                        j = 15;
                        i = i2;
                    }
                    TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i, i2, j, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("DownloadThreadPool-db-fixed", true));
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadComponentManager", "getDBThreadExecutorService", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    dbThreadExecutor = transmitThreadPoolExecutor;
                }
            }
        }
        return dbThreadExecutor;
    }

    public static ExecutorService getFastThreadExecutor() {
        long j;
        if (fastThreadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (fastThreadExecutor == null) {
                    int iOptInt = DownloadSetting.getGlobalSettings().optInt("fast_download_thread_pool_size_limit");
                    if (iOptInt <= 0) {
                        iOptInt = 20;
                    }
                    if (isGlobalThreadPoolOptEnabled()) {
                        j = 15;
                    } else {
                        j = 60;
                    }
                    fastThreadExecutor = new TransmitThreadPoolExecutor(0, iOptInt, j, TimeUnit.SECONDS, new SynchronousQueue(), new DefaultThreadFactory("DownloadThreadPool-Fast", true));
                }
            }
        }
        return fastThreadExecutor;
    }

    public static ExecutorService getGlobalThrottleThreadExecutor() {
        long j;
        if (globalThrottleDownloadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (globalThrottleDownloadExecutor == null) {
                    int i = fixedMIXPoolSize;
                    int i2 = i * 2;
                    if (isThrottleThreadPoolOptEnabled()) {
                        i2 = i;
                        j = 8;
                    } else {
                        j = 15;
                    }
                    TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i2, i * 2, j, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("DownloadThreadPool-global-throttle", true));
                    if (isThrottleThreadPoolOptEnabled()) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadComponentManager", "getGlobalThrottleThreadExecutor", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                    globalThrottleDownloadExecutor = transmitThreadPoolExecutor;
                }
            }
        }
        return globalThrottleDownloadExecutor;
    }

    public static ExecutorService getMixDefaultThreadExecutor() {
        long j;
        int i;
        if (mixDefaultDownloadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (mixDefaultDownloadExecutor == null) {
                    int i2 = fixedMIXPoolSize;
                    if (isGlobalThreadPoolOptEnabled()) {
                        i = i2 / 2;
                        j = 8;
                    } else {
                        j = 15;
                        i = i2;
                    }
                    TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i, i2, j, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("DownloadThreadPool-mix-fixed", true));
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadComponentManager", "getMixDefaultThreadExecutor", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    mixDefaultDownloadExecutor = transmitThreadPoolExecutor;
                }
            }
        }
        return mixDefaultDownloadExecutor;
    }

    public static ExecutorService getSingleThreadExecutorService() {
        long j;
        if (singleThreadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (singleThreadExecutor == null) {
                    if (isGlobalThreadPoolOptEnabled()) {
                        j = 30;
                    } else {
                        j = 60;
                    }
                    TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(1, 1, j, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("DTP-Single", true));
                    if (isGlobalThreadPoolOptEnabled()) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadComponentManager", "getSingleThreadExecutorService", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                    singleThreadExecutor = transmitThreadPoolExecutor;
                }
            }
        }
        return singleThreadExecutor;
    }

    public static synchronized void registerDownloadReceiver() {
        if (downloadReceiver == null) {
            downloadReceiver = new DownloadReceiver();
        }
        if (isReceiverRegistered) {
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
            intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
            intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
            intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
            intentFilter.addAction("android.intent.action.MEDIA_EJECT");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(appContext, downloadReceiver, intentFilter);
            isReceiverRegistered = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadComponentManager", "registerDownloadReceiver", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static synchronized void setDownloadInMultiProcess() {
        if (!downloadInMultiProcess && supportMultiProc()) {
            try {
                Intent intent = new Intent(getAppContext(), (Class<?>) DownloadHandleService.class);
                intent.setAction("com.ss.android.downloader.action.MULTI_PROCESS_NOTIFY");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(getAppContext(), intent);
                if (!DownloadHelper.isDownloaderProcess()) {
                    submitIOTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            DownloadComponentManager.registerIndependentService(true);
                        }
                    });
                }
                downloadInMultiProcess = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadComponentManager", "setDownloadInMultiProcess", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public static void setLoggerReport() {
        boolean z;
        try {
            JSONObject downloadSetting = getDownloadSetting();
            int iOptInt = downloadSetting.optInt("downloader_alog_level");
            if (Logger.debug()) {
                Logger.globalDebug("DownloadComponentManager", "setLoggerReport", "ALogLevel:" + iOptInt);
            }
            if (iOptInt <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = downloadSetting.optJSONArray("downloader_alog_task_scene_list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        arrayList.add(strOptString);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            if (downloadSetting.optInt("downloader_logger_global_report") > 0) {
                z = true;
            } else {
                z = false;
            }
            JSONArray jSONArrayOptJSONArray2 = downloadSetting.optJSONArray("downloader_logger_task_report_scene_list");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        arrayList2.add(strOptString2);
                    }
                }
            }
            Logger.setLogReportParams(iOptInt, z, arrayList2, arrayList);
            if (Logger.alog()) {
                Logger.globalDebug("DownloadComponentManager", "setLoggerReport", "Setting: " + getDownloadSetting());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadComponentManager", "setLoggerReport", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadComponentManager", "setLoggerReport", "Error:" + th);
        }
    }

    public static void setDownloadDBListener(IDownloadDBListener iDownloadDBListener) {
        set_com_ss_android_socialbase_downloader_downloader_DownloadComponentManager_downloadDBListener_Lazy(iDownloadDBListener);
    }

    public static void setDownloadMemoryInfoListener(IDownloadMemoryInfoListener iDownloadMemoryInfoListener) {
        set_com_ss_android_socialbase_downloader_downloader_DownloadComponentManager_downloadMemoryInfoListener_Lazy(iDownloadMemoryInfoListener);
    }

    public static void setDownloadNetworkHandler(IDownloadNetworkHandler iDownloadNetworkHandler) {
        downloadNetworkHandler = iDownloadNetworkHandler;
    }

    public static void setDownloadStatusListener(IDownloadStatusListener iDownloadStatusListener) {
        downloadStatusListener = iDownloadStatusListener;
    }

    public static void needAutoRefreshUnSuccessTask(boolean z) {
        needAutoRefreshUnSuccessTask = z;
    }

    public static void setCPUThreadExecutor(ExecutorService executorService) {
        if (executorService != null) {
            cpuThreadExecutor = executorService;
        }
    }

    public static void setChunkDownloadExecutor(ExecutorService executorService) {
        if (executorService != null) {
            chunkDownloadExecutor = executorService;
        }
    }

    public static void setCustomThreadExecutor(ExecutorService executorService) {
        if (executorService != null) {
            customThreadExecutor = executorService;
        }
    }

    public static void setDBThreadExecutor(ExecutorService executorService) {
        if (executorService != null) {
            dbThreadExecutor = executorService;
        }
    }

    public static void setDownloadEventListener(InnerEventListener innerEventListener) {
        downloadEventListener = GlobalListenerAdaptor.addListener(innerEventListener);
    }

    public static void setDownloadMonitorListener(IDownloadMonitorListener iDownloadMonitorListener) {
        if (iDownloadMonitorListener != null) {
            downloadMonitorListener = iDownloadMonitorListener;
        }
    }

    public static void setDownloadThreadCheckListener(IDownloadThreadCheckListener iDownloadThreadCheckListener) {
        if (iDownloadThreadCheckListener != null) {
            threadCheckListener = iDownloadThreadCheckListener;
        }
    }

    public static void setIOThreadExecutor(ExecutorService executorService) {
        if (executorService != null) {
            ioThreadExecutor = executorService;
        }
    }

    public static void setMixApkDownloadExecutor(ExecutorService executorService) {
        if (executorService != null) {
            mixApkDownloadExecutor = executorService;
        }
    }

    public static void setMixDefaultDownloadExecutor(ExecutorService executorService) {
        if (executorService != null) {
            mixDefaultDownloadExecutor = executorService;
        }
    }

    public static void setMixFrequentDownloadExecutor(ExecutorService executorService) {
        if (executorService != null) {
            mixFrequentDownloadExecutor = executorService;
        }
    }

    public static void setOkHttpDispatcherExecutor(ExecutorService executorService) {
        if (executorService != null) {
            okHttpDispatcherExecutor = executorService;
        }
    }

    public static void setReserveWifiStatusListener(IReserveWifiStatusListener iReserveWifiStatusListener) {
        reserveWifiStatusListener = GlobalListenerAdaptor.addListener(iReserveWifiStatusListener);
    }

    public static void submitCPUTask(Runnable runnable) {
        submitCPUTask(runnable, false);
    }

    public static void submitIOTask(Runnable runnable) {
        submitIOTask(runnable, false);
    }

    public static void addProcessCallback(ProcessCallback processCallback) {
        if (processCallback == null) {
            return;
        }
        processCallbacks.add(processCallback);
    }

    public static synchronized void coverComponent(DownloaderBuilder downloaderBuilder) {
        setDownloadBuilder(downloaderBuilder);
    }

    public static void registerAsync(final boolean z) {
        submitIOTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DownloadComponentManager.registerIndependentService(z);
                DownloadComponentManager.registerDownloadReceiver();
                Context appContext2 = DownloadComponentManager.getAppContext();
                if (appContext2 != null) {
                    DownloadUtils.getCurProcessName(appContext2);
                }
                DownloadDirUtils.getDownloadFastTempPath();
                DownloadHelper.updateCacheSetting();
            }
        });
    }

    public static void setDownloadInterceptor(IDownloadInterceptor iDownloadInterceptor) {
        if (iDownloadInterceptor != null) {
            downloadInterceptor = GlobalListenerAdaptor.addListener(iDownloadInterceptor);
        }
    }

    public static void setDownloadSetting(IDownloadSettings iDownloadSettings) {
        downloadSettings = iDownloadSettings;
        DownloadSetting.init();
        Logger.alogE("DownloadComponentManager", "Run setDownloadSetting");
    }

    public static void setHttpService(IDownloadHttpService iDownloadHttpService) {
        boolean z;
        if (iDownloadHttpService != null) {
            httpService = iDownloadHttpService;
        }
        if (httpService != null) {
            z = true;
        } else {
            z = false;
        }
        httpServiceInit = z;
    }

    public static void setIdGenerator(IDownloadIdGenerator iDownloadIdGenerator) {
        if (iDownloadIdGenerator != null) {
            ((IDownloadIdGeneratorService) DownloadServiceManager.getService(IDownloadIdGeneratorService.class)).setDownloadIdGenerator(iDownloadIdGenerator);
        }
    }

    public static void setNotificationClickCallback(INotificationClickCallback iNotificationClickCallback) {
        if (iNotificationClickCallback != null) {
            notificationClickCallback = GlobalListenerAdaptor.addListener(iNotificationClickCallback);
        }
    }

    public static void submitSingleTask(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        getSingleThreadExecutorService().execute(runnable);
    }

    public static void addDownloadCompleteHandler(IDownloadCompleteHandler iDownloadCompleteHandler) {
        List<IDownloadCompleteHandler> list = downloadCompleteHandlers;
        synchronized (list) {
            if (iDownloadCompleteHandler != null) {
                if (!list.contains(iDownloadCompleteHandler)) {
                    list.add(iDownloadCompleteHandler);
                }
            }
        }
    }

    public static int getDownloadId(DownloadInfo downloadInfo) {
        return ((IDownloadIdGeneratorService) DownloadServiceManager.getService(IDownloadIdGeneratorService.class)).generate(downloadInfo);
    }

    public static void registerDownloadCacheSyncListener(IDownloadCacheSyncStatusListener iDownloadCacheSyncStatusListener) {
        List<IDownloadCacheSyncStatusListener> list = downloadCacheSyncStatusListeners;
        synchronized (list) {
            if (iDownloadCacheSyncStatusListener != null) {
                if (!list.contains(iDownloadCacheSyncStatusListener)) {
                    list.add(iDownloadCacheSyncStatusListener);
                }
            }
        }
    }

    public static void registerDownloadTaskExecuteListener(IDownloadTaskExecuteListener iDownloadTaskExecuteListener) {
        List<IDownloadTaskExecuteListener> list = downloadTaskExecuteListeners;
        synchronized (list) {
            if (iDownloadTaskExecuteListener != null) {
                if (!list.contains(iDownloadTaskExecuteListener)) {
                    list.add(iDownloadTaskExecuteListener);
                }
            }
        }
    }

    public static void registerIndependentService(boolean z) {
        if (z && !DownloadUtils.optimizeMultiProcess()) {
            DownloadProxy.get(true).startService();
        }
    }

    public static void removeDownloadCompleteHandler(IDownloadCompleteHandler iDownloadCompleteHandler) {
        List<IDownloadCompleteHandler> list = downloadCompleteHandlers;
        synchronized (list) {
            if (iDownloadCompleteHandler != null) {
                if (list.contains(iDownloadCompleteHandler)) {
                    list.remove(iDownloadCompleteHandler);
                }
            }
        }
    }

    public static void setDownloadCompleteHandlers(List<IDownloadCompleteHandler> list) {
        List<IDownloadCompleteHandler> list2 = downloadCompleteHandlers;
        if (list2.isEmpty()) {
            synchronized (list2) {
                list2.addAll(list);
            }
        }
    }

    public static synchronized void setDownloadLaunchHandler(IDownloadLaunchHandler iDownloadLaunchHandler) {
        if (iDownloadLaunchHandler != null) {
            downloadLaunchHandler = iDownloadLaunchHandler;
            if (downloadCache instanceof DefaultDownloadCache) {
                ((DefaultDownloadCache) downloadCache).resumeUnCompleteTaskMayDelayed();
            }
        }
    }

    public static void submitDBTask(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (!DownloadUtils.isMainThread()) {
            runnable.run();
        } else {
            getDBThreadExecutorService().execute(runnable);
        }
    }

    public static void unRegisterDownloadCacheSyncListener(IDownloadCacheSyncStatusListener iDownloadCacheSyncStatusListener) {
        List<IDownloadCacheSyncStatusListener> list = downloadCacheSyncStatusListeners;
        synchronized (list) {
            if (iDownloadCacheSyncStatusListener != null) {
                if (list.contains(iDownloadCacheSyncStatusListener)) {
                    list.remove(iDownloadCacheSyncStatusListener);
                }
            }
        }
    }

    public static void unRegisterDownloadTaskExecuteListener(IDownloadTaskExecuteListener iDownloadTaskExecuteListener) {
        List<IDownloadTaskExecuteListener> list = downloadTaskExecuteListeners;
        synchronized (list) {
            if (iDownloadTaskExecuteListener != null) {
                if (list.contains(iDownloadTaskExecuteListener)) {
                    list.remove(iDownloadTaskExecuteListener);
                }
            }
        }
    }

    public static void onDownloadCacheSyncCallback(DownloadCacheSyncStatus downloadCacheSyncStatus) {
        List<IDownloadCacheSyncStatusListener> list = downloadCacheSyncStatusListeners;
        synchronized (list) {
            for (IDownloadCacheSyncStatusListener iDownloadCacheSyncStatusListener : list) {
                if (iDownloadCacheSyncStatusListener != null) {
                    if (downloadCacheSyncStatus == DownloadCacheSyncStatus.SYNC_START) {
                        iDownloadCacheSyncStatusListener.onStart();
                    } else if (downloadCacheSyncStatus == DownloadCacheSyncStatus.SYNC_SUCCESS) {
                        iDownloadCacheSyncStatusListener.onSuccess();
                    }
                }
            }
            if (downloadCacheSyncStatus == DownloadCacheSyncStatus.SYNC_SUCCESS) {
                downloadCacheSyncStatusListeners.clear();
            }
        }
    }

    public static synchronized void setAppContext(Context context) {
        if (context != null) {
            if (appContext == null) {
                appContext = context.getApplicationContext();
                AppStatusManager.getInstance().init(appContext);
                if (Logger.debug()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Context:");
                    sb.append(context);
                    Logger.globalDebug("DownloadComponentManager", "setAppContext", StringBuilderCache.release(sb));
                }
            }
        }
    }

    public static void setIndependentServiceCreator(IndependentHolderCreator independentHolderCreator2) {
        if (DownloadUtils.optimizeMultiProcess()) {
            return;
        }
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Creator: ");
            sb.append(independentHolderCreator2);
            Logger.globalDebug("DownloadComponentManager", "setIndependentServiceCreator", StringBuilderCache.release(sb));
        }
        independentHolderCreator = independentHolderCreator2;
    }

    public static synchronized void initComponent(DownloaderBuilder downloaderBuilder) {
        boolean z;
        if (hasInit) {
            Logger.globalError("DownloadComponentManager", "initComponent", "Component has init");
            return;
        }
        boolean z2 = downloadInMultiProcess;
        setDownloadBuilder(downloaderBuilder);
        setLoggerReport();
        if (downloadCache == null) {
            downloadCache = new DefaultDownloadCache();
        }
        if (downloadServiceHandler == null) {
            downloadServiceHandler = new DefaultDownloadServiceHandler();
        }
        if (independentDownloadServiceHandler == null && independentHolderCreator != null) {
            independentDownloadServiceHandler = independentHolderCreator.createServiceHandler();
        }
        if (downloadEngine == null) {
            setDownloadEngine();
        }
        if (downloadInMultiProcess && !z2 && !DownloadHelper.isDownloaderProcess()) {
            z = true;
        } else {
            z = false;
        }
        registerAsync(z);
        ensureOPPO();
        hasInit = true;
    }

    public static void setDownloadBuilder(DownloaderBuilder downloaderBuilder) {
        if (downloaderBuilder != null) {
            if (downloaderBuilder.getContext() != null) {
                setAppContext(downloaderBuilder.getContext());
            }
            if (downloaderBuilder.getIdGenerator() != null) {
                setIdGenerator(downloaderBuilder.getIdGenerator());
            }
            if (downloaderBuilder.getNotificationClickCallback() != null) {
                setNotificationClickCallback(downloaderBuilder.getNotificationClickCallback());
            }
            if (downloaderBuilder.getHttpService() != null) {
                setHttpService(downloaderBuilder.getHttpService());
            }
            if (downloaderBuilder.getDownloadLaunchHandler() != null) {
                setDownloadLaunchHandler(downloaderBuilder.getDownloadLaunchHandler());
            }
            if (downloaderBuilder.getCPUThreadExecutor() != null) {
                setCPUThreadExecutor(downloaderBuilder.getCPUThreadExecutor());
            }
            if (downloaderBuilder.getIOThreadExecutor() != null) {
                setIOThreadExecutor(downloaderBuilder.getIOThreadExecutor());
            }
            if (downloaderBuilder.getMixDefaultDownloadExecutor() != null) {
                setMixDefaultDownloadExecutor(downloaderBuilder.getMixDefaultDownloadExecutor());
            }
            if (downloaderBuilder.getMixFrequentDownloadExecutor() != null) {
                setMixFrequentDownloadExecutor(downloaderBuilder.getMixFrequentDownloadExecutor());
            }
            if (downloaderBuilder.getMixApkDownloadExecutor() != null) {
                setMixApkDownloadExecutor(downloaderBuilder.getMixApkDownloadExecutor());
            }
            if (downloaderBuilder.getDBThreadExecutor() != null) {
                setDBThreadExecutor(downloaderBuilder.getDBThreadExecutor());
            }
            if (downloaderBuilder.getChunkThreadExecutor() != null) {
                setChunkDownloadExecutor(downloaderBuilder.getChunkThreadExecutor());
            }
            if (downloaderBuilder.getOkHttpDispatcherExecutor() != null) {
                setOkHttpDispatcherExecutor(downloaderBuilder.getOkHttpDispatcherExecutor());
            }
            if (downloaderBuilder.getCustomThreadExecutor() != null) {
                setCustomThreadExecutor(downloaderBuilder.getCustomThreadExecutor());
            }
            if (!downloaderBuilder.getDownloadCompleteHandlers().isEmpty()) {
                setDownloadCompleteHandlers(downloaderBuilder.getDownloadCompleteHandlers());
            }
            if (downloaderBuilder.getMonitorConfig() != null) {
                monitorConfig = downloaderBuilder.getMonitorConfig();
            }
            if (downloaderBuilder.getWriteBufferSize() > 1024) {
                writeBufferSize = downloaderBuilder.getWriteBufferSize();
            }
            if (downloaderBuilder.isDownloadInMultiProcess()) {
                downloadInMultiProcess = true;
            }
            if (downloaderBuilder.getTTNetHandler() != null) {
                iTTNetHandler = downloaderBuilder.getTTNetHandler();
                if (iTTNetHandler.isTTNetEnable()) {
                    setHttpService(iTTNetHandler.getTTNetDownloadHttpService());
                } else {
                    setHttpService(getDefaultHttpService());
                }
            }
            if (downloaderBuilder.getDownloadSetting() != null) {
                setDownloadSetting(downloaderBuilder.getDownloadSetting());
            }
            if (downloaderBuilder.getDownloadDns() != null) {
                downloadDns = downloaderBuilder.getDownloadDns();
            }
            if (downloaderBuilder.getDownloadInterceptor() != null) {
                setDownloadInterceptor(downloaderBuilder.getDownloadInterceptor());
            }
            needAutoRefreshUnSuccessTask(downloaderBuilder.needAutoRefreshUnSuccessTask());
            if (downloaderBuilder.getDownloadMonitorListener() != null) {
                setDownloadMonitorListener(downloaderBuilder.getDownloadMonitorListener());
            }
        }
    }

    public static IDownloadHeadHttpConnection downloadWithHeadConnection(String str, List<HttpHeader> list) {
        return ((IDownloadNetworkService) DownloadServiceManager.getService(IDownloadNetworkService.class)).downloadWithConnection(true, 0, str, list);
    }

    public static int getDownloadId(String str, String str2) {
        return ((IDownloadIdGenerator) DownloadServiceManager.getService(IDownloadIdGeneratorService.class)).generate(str, str2);
    }

    public static String handleConnection(String str, List<HttpHeader> list) {
        if (downloadNetworkHandler == null) {
            return str;
        }
        String strHandle = downloadNetworkHandler.handle(str, list);
        if (!TextUtils.isEmpty(strHandle)) {
            return strHandle;
        }
        return str;
    }

    public static void onDownloadTaskFinish(DownloadTask downloadTask, int i) {
        List<IDownloadTaskExecuteListener> list = downloadTaskExecuteListeners;
        synchronized (list) {
            for (IDownloadTaskExecuteListener iDownloadTaskExecuteListener : list) {
                if (iDownloadTaskExecuteListener != null) {
                    iDownloadTaskExecuteListener.onFinish(downloadTask, i);
                }
            }
        }
    }

    public static void onDownloadTaskStart(DownloadTask downloadTask, int i) {
        List<IDownloadTaskExecuteListener> list = downloadTaskExecuteListeners;
        synchronized (list) {
            for (IDownloadTaskExecuteListener iDownloadTaskExecuteListener : list) {
                if (iDownloadTaskExecuteListener != null) {
                    iDownloadTaskExecuteListener.onStart(downloadTask, i);
                }
            }
        }
    }

    public static void submitCPUTask(Runnable runnable, boolean z) {
        if (runnable == null) {
            return;
        }
        if (z && !DownloadUtils.isMainThread()) {
            runnable.run();
        } else {
            getCPUThreadExecutor().execute(runnable);
        }
    }

    public static void submitIOTask(Runnable runnable, boolean z) {
        if (runnable == null) {
            return;
        }
        if (z && !DownloadUtils.isMainThread()) {
            runnable.run();
        } else {
            getIOThreadExecutor().execute(runnable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long clearAllDownloadCache(boolean r14, java.util.Set<java.lang.String> r15) {
        /*
            java.lang.String r5 = "DownloadComponentManager"
            java.lang.String r4 = "clearAllDownloadCache"
            r12 = 0
            com.ss.android.socialbase.downloader.downloader.IDownloadCache r10 = getDownloadCache()     // Catch: java.lang.Throwable -> La3
            boolean r2 = r10.ensureDownloadCacheSyncSuccess()     // Catch: java.lang.Throwable -> La3
            boolean r0 = com.ss.android.socialbase.downloader.logger.Logger.debug()     // Catch: java.lang.Throwable -> La3
            if (r0 == 0) goto L27
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> La3
            java.lang.String r0 = "DownloadCache sync:"
            r1.append(r0)     // Catch: java.lang.Throwable -> La3
            r1.append(r2)     // Catch: java.lang.Throwable -> La3
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> La3
            com.ss.android.socialbase.downloader.logger.Logger.globalDebug(r5, r4, r0)     // Catch: java.lang.Throwable -> La3
        L27:
            java.util.List r0 = r10.getAllDownloadInfo()     // Catch: java.lang.Throwable -> La3
            if (r0 != 0) goto L39
            boolean r0 = com.ss.android.socialbase.downloader.logger.Logger.debug()     // Catch: java.lang.Throwable -> La3
            if (r0 == 0) goto L38
            java.lang.String r0 = "DownloadInfos is null"
            com.ss.android.socialbase.downloader.logger.Logger.globalDebug(r5, r4, r0)     // Catch: java.lang.Throwable -> La3
        L38:
            return r12
        L39:
            com.ss.android.socialbase.downloader.impls.AbsDownloadEngine r9 = getDownloadEngine()     // Catch: java.lang.Throwable -> La3
            java.util.Iterator r11 = r0.iterator()     // Catch: java.lang.Throwable -> La3
            r1 = 0
        L43:
            boolean r0 = r11.hasNext()     // Catch: java.lang.Throwable -> La0
            if (r0 == 0) goto Lca
            java.lang.Object r8 = r11.next()     // Catch: java.lang.Throwable -> La0
            com.ss.android.socialbase.downloader.model.DownloadInfo r8 = (com.ss.android.socialbase.downloader.model.DownloadInfo) r8     // Catch: java.lang.Throwable -> La0
            int r0 = r8.getId()     // Catch: java.lang.Throwable -> La0
            boolean r0 = r9.isDownloading(r0)     // Catch: java.lang.Throwable -> La0
            if (r0 != 0) goto L43
            java.lang.String r0 = r8.getSavePath()     // Catch: java.lang.Throwable -> La0
            boolean r0 = com.ss.android.socialbase.downloader.utils.DownloadDirUtils.isSavePathSecurity(r0)     // Catch: java.lang.Throwable -> La0
            if (r0 == 0) goto L43
            if (r15 == 0) goto L7a
            java.lang.String r0 = r8.getMonitorScene()     // Catch: java.lang.Throwable -> La0
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> La0
            if (r0 != 0) goto L7a
            java.lang.String r0 = r8.getMonitorScene()     // Catch: java.lang.Throwable -> La0
            boolean r0 = r15.contains(r0)     // Catch: java.lang.Throwable -> La0
            if (r0 == 0) goto L7a
            goto L43
        L7a:
            long r6 = r8.getCurBytes()     // Catch: java.lang.Throwable -> La0
            int r0 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r0 <= 0) goto L87
            long r6 = r8.getCurBytes()     // Catch: java.lang.Throwable -> La0
            long r1 = r1 + r6
        L87:
            if (r14 == 0) goto L43
            int r0 = r8.getId()     // Catch: java.lang.Throwable -> La0
            r10.removeDownloadTaskData(r0)     // Catch: java.lang.Throwable -> La0
            java.lang.String r6 = r8.getSavePath()     // Catch: java.lang.Throwable -> La0
            java.lang.String r3 = r8.getTempPath()     // Catch: java.lang.Throwable -> La0
            java.lang.String r0 = r8.getName()     // Catch: java.lang.Throwable -> La0
            com.ss.android.socialbase.downloader.utils.DownloadUtils.clearDownloadFile(r6, r3, r0)     // Catch: java.lang.Throwable -> La0
            goto L43
        La0:
            r3 = move-exception
            r12 = r1
            goto La4
        La3:
            r3 = move-exception
        La4:
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "1"
            java.lang.String r0 = "c.s.a.soc26.dow.dow.DownloadComponentManager"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r4, r2, r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
            boolean r0 = com.ss.android.socialbase.downloader.logger.Logger.debug()
            if (r0 == 0) goto Lc9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Error:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.socialbase.downloader.logger.Logger.globalDebug(r5, r4, r0)
        Lc9:
            r1 = r12
        Lca:
            boolean r0 = com.ss.android.socialbase.downloader.logger.Logger.debug()
            if (r0 == 0) goto Leb
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ClearSize:"
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = " clear:"
            r3.append(r0)
            r3.append(r14)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            com.ss.android.socialbase.downloader.logger.Logger.globalDebug(r5, r4, r0)
        Leb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.clearAllDownloadCache(boolean, java.util.Set):long");
    }

    public static void updateCurrentDownloadThreadInfo(DownloadTask downloadTask, boolean z) {
        Map<String, DownloadThreadInfo.ThreadExecutorInfo> map;
        if (downloadTask != null && !downloadTask.getDownloadInfo().isFastDownload()) {
            if (z) {
                map = downloadTask.getThreadInfo().beforeDownloadThreadExecutors;
            } else {
                map = downloadTask.getThreadInfo().afterDownloadThreadExecutors;
            }
            if (!map.isEmpty()) {
                return;
            }
            map.put("cpu", DownloadThreadInfo.parse(cpuThreadExecutor));
            map.put("io", DownloadThreadInfo.parse(ioThreadExecutor));
            map.put("mixDefault", DownloadThreadInfo.parse(mixDefaultDownloadExecutor));
            map.put("mixApk", DownloadThreadInfo.parse(mixApkDownloadExecutor));
            map.put("db", DownloadThreadInfo.parse(dbThreadExecutor));
            map.put("chunk", DownloadThreadInfo.parse(chunkDownloadExecutor));
            map.put("segment", DownloadThreadInfo.parse(segmentThreadExecutor));
            map.put("okHttp", DownloadThreadInfo.parse(okHttpDispatcherExecutor));
            map.put("schedule", DownloadThreadInfo.parse(scheduledExecutor));
            map.put("single", DownloadThreadInfo.parse(singleThreadExecutor));
            map.put("custom", DownloadThreadInfo.parse(customThreadExecutor));
        }
    }

    public static Future submitScheduleTask(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            return null;
        }
        return getScheduledExecutorService().schedule(runnable, j, timeUnit);
    }

    public static IDownloadHttpConnection downloadWithConnection(boolean z, int i, String str, List<HttpHeader> list) {
        return ((IDownloadNetworkService) DownloadServiceManager.getService(IDownloadNetworkService.class)).downloadWithConnection(z, i, handleConnection(str, list), list);
    }

    public static IDownloadHttpConnection downloadWithConnection(boolean z, int i, String str, String str2, List<HttpHeader> list, int i2, boolean z2, DownloadInfo downloadInfo) {
        return ((IDownloadNetworkService) DownloadServiceManager.getService(IDownloadNetworkService.class)).downloadWithConnection(z, i, handleConnection(str, list), str2, list, i2, z2, downloadInfo);
    }
}
