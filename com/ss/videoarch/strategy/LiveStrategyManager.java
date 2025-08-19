package com.ss.videoarch.strategy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.dataCenter.config.PlatformDataFetcher;
import com.ss.videoarch.strategy.dataCenter.strategyData.DataWarehouse;
import com.ss.videoarch.strategy.dataCenter.strategyData.HistoryTableOperate;
import com.ss.videoarch.strategy.dataCenter.strategyData.StrategySQLiteWrapper;
import com.ss.videoarch.strategy.dataCenter.strategyData.model.SessionCacheInfos;
import com.ss.videoarch.strategy.featureCenter.FeatureFactory;
import com.ss.videoarch.strategy.featureCenter.featureType.TypePlayFeaturesCollector;
import com.ss.videoarch.strategy.featureCenter.featureType.TypePushFeaturesCollector;
import com.ss.videoarch.strategy.log.StrategyCenterLogger;
import com.ss.videoarch.strategy.log.VeLSCommonMonitorLogger;
import com.ss.videoarch.strategy.log.strategyMonitor.BaseLogInfo;
import com.ss.videoarch.strategy.network.LSNetworkManager;
import com.ss.videoarch.strategy.network.LSSettingsApi;
import com.ss.videoarch.strategy.network.NetworkMonitorLoader;
import com.ss.videoarch.strategy.strategy.liveio.LiveIOEngine;
import com.ss.videoarch.strategy.strategy.mpdPreload.MpdPreloadManager;
import com.ss.videoarch.strategy.strategy.networkStrategy.LSPreconnDataHandle;
import com.ss.videoarch.strategy.strategy.networkStrategy.LSPreconnManager;
import com.ss.videoarch.strategy.strategy.networkStrategy.MultiPath;
import com.ss.videoarch.strategy.strategy.networkStrategy.SettingsManager;
import com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer;
import com.ss.videoarch.strategy.strategy.smartStrategy.CharacterFetchStrategy;
import com.ss.videoarch.strategy.strategy.smartStrategy.PredictFirstPlayTime;
import com.ss.videoarch.strategy.strategy.smartStrategy.PredictShortTimeLeave;
import com.ss.videoarch.strategy.strategy.smartStrategy.StartPlayBufferStrategy;
import com.ss.videoarch.strategy.strategy.smartStrategy.SuperResolution;
import com.ss.videoarch.strategy.strategy.smartStrategy.SuperResolutionStrategy;
import com.ss.videoarch.strategy.strategy.smartStrategy.TopNHostStrategy;
import com.ss.videoarch.strategy.utils.JniTask;
import com.ss.videoarch.strategy.utils.LibraryLoader;
import com.ss.videoarch.strategy.utils.TTClassLoad;
import com.ss.videoarch.strategy.utils.VeLSUtils;
import com.ss.videoarch.strategy.utils.smartStrategy.PitayaWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LiveStrategyManager extends NativeObject implements ILiveStrategyCenter {
    public static List<String> mLibraryList = null;
    public static LiveIOEngine mLiveIOEngine = null;
    public static long mLoadLibraryTime = -1;
    public static boolean mLoadSoSuccess = false;
    public static SuperResolution mSRPredictEngine = null;
    public static long mStartStrategyTime = -1;
    public static volatile LiveStrategyManager sInstance;
    public Intent mBatteryIntent;
    public Handler mChildHandler;
    public Context mContext;
    public String mDeviceId;
    public boolean mDidLocalDNS;
    public IFunctionCalledByStrategyEngine mEngine;
    public boolean mFirstStart;
    public boolean mFirstUpdate;
    public IFunctionStartPTYInit mFunctionStartPTYInit;
    public Handler mHandler;
    public Map<Integer, IAppInfoBundle> mHashCodeToBundleMap;
    public JSONObject mInitInfo;
    public boolean mIsRunning;
    public final LSPreconnManager.OnPreconnMessageListener mLSPreconnListener;
    public long mLastEndTS;
    public String mLatestSessionId;
    public Map<String, IAppInfoBundle> mListenerMap;
    public boolean mLiveioStarted;
    public int mNetworkStatus;
    public DnsOptimizer.OnDoPreconnectListener mOnDoPreconnectListener;
    public DnsOptimizer.OnParseDnsCompletionListener mOnParseDnsCompletionListener;
    public Boolean mPTYSetUpAlready;
    public int mReceiveMessage;
    public Boolean mRetryFlag;
    public LSSettingsApi.Listener mSettingsListener;
    public long mTTLMs = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public ThreadPoolExecutor mThreadPool;
    public final BroadcastReceiver networkReceiver;

    private native void nativeCreate();

    private native void nativeSetNextRoomInfo(String str, int i, long j);

    private native void nativeSetStreamInfo(String str);

    private native void nativeStart();

    private native void nativeStartPreProcessor(String str, String str2, String str3);

    private native void nativeStop();

    private native void nativeStopSession(JSONObject jSONObject);

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public <T> T getInfo(String str, T t2) {
        return null;
    }

    public native String nativeExecuteCommand(int i, int i2, int i3, String str);

    public boolean isLiveIOStarted() {
        return this.mLiveioStarted;
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public String getStrategyCenterABTraceInfo() {
        if (!this.mIsRunning) {
            return "";
        }
        return LSSettings.inst().getStrategyABInfo();
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public String getStrategyCenterCommonTraceInfo() {
        if (!this.mIsRunning) {
            return "";
        }
        return LSSettings.inst().getStrategyCommonInfo();
    }

    public static LiveStrategyManager inst() {
        if (sInstance == null) {
            synchronized (LiveStrategyManager.class) {
                if (sInstance == null) {
                    sInstance = new LiveStrategyManager();
                }
            }
        }
        return sInstance;
    }

    private void loadQuicLibrary() {
        if (!loadLibrary("vcbasekit")) {
            return;
        }
        loadLibrary("ttquic");
    }

    public void createHandleForChildThread() {
        TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper()) { // from class: com.ss.videoarch.strategy.LiveStrategyManager.9
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_ss_videoarch_strategy_LiveStrategyManager$9_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_ss_videoarch_strategy_LiveStrategyManager$9_fork_by_async_handleMessage(Message message) {
                if (message == null) {
                    return;
                }
                switch (message.what) {
                    case 1024:
                        LiveStrategyManager.this.mReceiveMessage++;
                        if (LSSettings.inst().mEnablePerformanceOptimization == 1) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            LiveStrategyManager liveStrategyManager = LiveStrategyManager.this;
                            if ((jCurrentTimeMillis - liveStrategyManager.mLastEndTS) - (liveStrategyManager.mTTLMs + LSSettings.inst().mDelayTime) > 0) {
                                LSSettings.inst().mCount++;
                            } else {
                                LSSettings lSSettingsInst = LSSettings.inst();
                                LSSettings lSSettingsInst2 = LSSettings.inst();
                                int i = lSSettingsInst2.mCount - 1;
                                lSSettingsInst2.mCount = i;
                                lSSettingsInst.mCount = Math.max(i, 0);
                            }
                            LSSettings.inst().mDelayTime = Math.min(LSSettings.inst().mCount * LSSettings.inst().mCount, 10) * 60 * 1000;
                            LiveStrategyManager.this.mHandler.postDelayed(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.9.1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDnsOptimizer == 1 && LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mNodeLocalDnsRequestInterval != 0 && LiveStrategyManager.this.mReceiveMessage % LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mNodeLocalDnsRequestInterval == 0) {
                                        Set<String> domainResult = TopNHostStrategy.inst().parseDomainResult(TopNHostStrategy.inst().runStrategy());
                                        if (domainResult != null && domainResult.size() > 0) {
                                            DnsOptimizer.inst().mDoLocalDnsHosts = domainResult;
                                        }
                                        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableIPv6ProbeLoop == 1) {
                                            DnsOptimizer.inst().mHasParseIpv6Address = false;
                                            DnsOptimizer.inst().mIPV6ProbeResult = -1;
                                        }
                                        DnsOptimizer.inst().startLocalDns(LiveStrategyManager.this.mOnParseDnsCompletionListener, null);
                                        return;
                                    }
                                    LSNetworkManager.inst().settingsApi().postHttpRequest(null, true);
                                }
                            }, LSSettings.inst().mDelayTime);
                            break;
                        } else if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDnsOptimizer == 1 && LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mNodeLocalDnsRequestInterval != 0 && LiveStrategyManager.this.mReceiveMessage % LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mNodeLocalDnsRequestInterval == 0) {
                            DnsOptimizer.inst().startLocalDns(LiveStrategyManager.this.mOnParseDnsCompletionListener, null);
                            break;
                        } else {
                            LSNetworkManager.inst().settingsApi().postHttpRequest(null, false);
                            break;
                        }
                        break;
                    case 1025:
                        if (LiveStrategyManager.mSRPredictEngine != null && !SuperResolutionStrategy.inst().getEnableDynamicSR()) {
                            LiveStrategyManager.mSRPredictEngine.addSRPredictTask(false);
                            break;
                        } else {
                            SuperResolutionStrategy.inst().addSRPredictTask(false);
                            break;
                        }
                        break;
                    case 1026:
                        LiveStrategyManager.this.mThreadPool.submit(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.9.2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                IFunctionStartPTYInit iFunctionStartPTYInit = LiveStrategyManager.this.mFunctionStartPTYInit;
                                if (iFunctionStartPTYInit != null) {
                                    iFunctionStartPTYInit.InitPTYFunctionCalledByStrategy();
                                }
                            }
                        });
                        break;
                    case 1027:
                        TypePlayFeaturesCollector.inst().getTimerSerialInfo();
                        QmiHandler.removeMessages2(LiveStrategyManager.this.mHandler, 1027);
                        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableCollectTime != -1) {
                            LiveStrategyManager.this.mHandler.sendEmptyMessageDelayed(1027, LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableCollectTime);
                            break;
                        }
                        break;
                    case 1028:
                        if (PredictFirstPlayTime.inst().mIsFirst && LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUsePTY == 1 && PitayaWrapper.inst().getPtyInitResult()) {
                            PredictFirstPlayTime.inst().mIsFirst = false;
                            PredictFirstPlayTime.inst().runStrategy();
                            PredictFirstPlayTime.inst().saveDataToDB(-1L);
                            break;
                        }
                        break;
                    case 1029:
                        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUpdateCharToLiveIO == 1) {
                            CharacterFetchStrategy.inst().runStrategy();
                        }
                        QmiHandler.removeMessages2(LiveStrategyManager.this.mHandler, 1029);
                        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mUpdateCharToLiveIOTimer != -1) {
                            LiveStrategyManager.this.mHandler.sendEmptyMessageDelayed(1029, LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mUpdateCharToLiveIOTimer);
                            break;
                        }
                        break;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "LiveStrategyManager_createHandleForChildThread_mHandler");
        this.mHandler = transmitHandler;
    }

    public static class StrategyThreadFactory implements ThreadFactory {
        public final String mPrefix;
        public final ThreadGroup mThreadGroup;
        public final AtomicInteger mThreadNumber;

        public StrategyThreadFactory() {
            ThreadGroup threadGroup;
            this.mThreadNumber = new AtomicInteger(1);
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
            }
            this.mThreadGroup = threadGroup;
            this.mPrefix = "live-stream-strategy-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.mThreadGroup;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mPrefix);
            sb.append(this.mThreadNumber.getAndIncrement());
            TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb), 0L);
            if (transmitThread.isDaemon()) {
                transmitThread.setDaemon(false);
            }
            if (transmitThread.getPriority() != 1) {
                ThreadMethodProxy.setPriority(transmitThread, 1);
            }
            return transmitThread;
        }
    }

    private void onLiveIOStarted() throws JSONException {
        this.mLiveioStarted = true;
        if (!this.mIsRunning) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("liveio_started", 1);
            MultiPath.getInstance().notifyMultiPathChange(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.LiveStrategyManager", "onLiveIOStarted", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    static {
        List listAsList = Arrays.asList("livestrategy");
        ArrayList arrayList = new ArrayList();
        mLibraryList = arrayList;
        arrayList.addAll(listAsList);
        Iterator<String> it = mLibraryList.iterator();
        while (it.hasNext()) {
            mLoadSoSuccess = loadLibrary(it.next());
        }
        if (mLoadLibraryTime == -1) {
            mLoadLibraryTime = System.currentTimeMillis();
        }
        VeLSUtils.setLoadSoSuccess(mLoadSoSuccess);
    }

    public LiveStrategyManager() {
        Boolean bool = Boolean.FALSE;
        this.mRetryFlag = bool;
        this.mEngine = null;
        this.mPTYSetUpAlready = bool;
        this.mListenerMap = new ConcurrentHashMap();
        this.mHashCodeToBundleMap = new ConcurrentHashMap();
        this.mFirstStart = true;
        this.mFirstUpdate = true;
        this.mChildHandler = null;
        this.mDeviceId = "";
        this.mDidLocalDNS = false;
        this.mLatestSessionId = "";
        this.mNetworkStatus = 0;
        this.mLiveioStarted = false;
        this.mOnParseDnsCompletionListener = new DnsOptimizer.OnParseDnsCompletionListener() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.2
            @Override // com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.OnParseDnsCompletionListener
            public void onParseDnsComplete(final String str) {
                if (LSSettings.inst().mEnablePerformanceOptimization == 1) {
                    LiveStrategyManager.this.mHandler.post(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            LSNetworkManager.inst().settingsApi().postHttpRequest(str, true);
                        }
                    });
                } else {
                    LSNetworkManager.inst().settingsApi().postHttpRequest(str, false);
                }
            }
        };
        this.mOnDoPreconnectListener = new DnsOptimizer.OnDoPreconnectListener() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.3
            @Override // com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.OnDoPreconnectListener
            public void onReadyDoPreConnect(String str, String str2) {
                LiveIOEngine liveIOEngine = LiveStrategyManager.mLiveIOEngine;
                if (liveIOEngine != null) {
                    liveIOEngine.doPreConnectTask(str, str2);
                }
                if (LSSettings.inst().mEnableLSHotDomainPrecon == 1) {
                    LSPreconnManager.inst().preconnect(str, str2);
                }
            }
        };
        this.mLSPreconnListener = new LSPreconnManager.OnPreconnMessageListener() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.4
            @Override // com.ss.videoarch.strategy.strategy.networkStrategy.LSPreconnManager.OnPreconnMessageListener
            public String onPreconnMessageListener(String str) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject = new JSONObject().put("host", str);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.str.LiveStrategyManager$4", "onPreconnMessageListener", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                JSONObject nodeOptimizerInfos = DnsOptimizer.inst().getNodeOptimizerInfos(jSONObject, null);
                if (nodeOptimizerInfos == null) {
                    return null;
                }
                if (nodeOptimizerInfos.has("Ip")) {
                    return nodeOptimizerInfos.optString("Ip");
                }
                return "";
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: com.ss.videoarch.strategy.LiveStrategyManager.5
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_ss_videoarch_strategy_LiveStrategyManager$5_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_ss_videoarch_strategy_LiveStrategyManager$5_fork_by_async_handleMessage(Message message) {
                if (message == null) {
                    return;
                }
                switch (message.what) {
                    case 1024:
                        LiveStrategyManager.this.mReceiveMessage++;
                        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDnsOptimizer == 1 && LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mNodeLocalDnsRequestInterval != 0 && LiveStrategyManager.this.mReceiveMessage % LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mNodeLocalDnsRequestInterval == 0) {
                            Set<String> domainResult = TopNHostStrategy.inst().parseDomainResult(TopNHostStrategy.inst().runStrategy());
                            if (domainResult != null && domainResult.size() > 0) {
                                DnsOptimizer.inst().mDoLocalDnsHosts = domainResult;
                            }
                            DnsOptimizer.inst().startLocalDns(LiveStrategyManager.this.mOnParseDnsCompletionListener, null);
                            break;
                        } else {
                            LSNetworkManager.inst().settingsApi().postHttpRequest(null, false);
                            break;
                        }
                        break;
                    case 1026:
                        LiveStrategyManager.this.mThreadPool.submit(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.5.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                IFunctionStartPTYInit iFunctionStartPTYInit = LiveStrategyManager.this.mFunctionStartPTYInit;
                                if (iFunctionStartPTYInit != null) {
                                    iFunctionStartPTYInit.InitPTYFunctionCalledByStrategy();
                                }
                            }
                        });
                        break;
                    case 1027:
                        TypePlayFeaturesCollector.inst().getTimerSerialInfo();
                        QmiHandler.removeMessages2(LiveStrategyManager.this.mHandler, 1027);
                        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableCollectTime != -1) {
                            LiveStrategyManager.this.mHandler.sendEmptyMessageDelayed(1027, LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableCollectTime);
                            break;
                        }
                        break;
                    case 1028:
                        LiveStrategyManager.this.mThreadPool.submit(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.5.2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                if (PredictFirstPlayTime.inst().mIsFirst && LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUsePTY == 1 && PitayaWrapper.inst().getPtyInitResult()) {
                                    PredictFirstPlayTime.inst().mIsFirst = false;
                                    PredictFirstPlayTime.inst().runStrategy();
                                    PredictFirstPlayTime.inst().saveDataToDB(-1L);
                                }
                            }
                        });
                        break;
                    case 1029:
                        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUpdateCharToLiveIO == 1) {
                            CharacterFetchStrategy.inst().runStrategy();
                        }
                        QmiHandler.removeMessages2(LiveStrategyManager.this.mHandler, 1029);
                        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mUpdateCharToLiveIOTimer != -1) {
                            LiveStrategyManager.this.mHandler.sendEmptyMessageDelayed(1029, LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mUpdateCharToLiveIOTimer);
                            break;
                        }
                        break;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "LiveStrategyManager_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.networkReceiver = new BroadcastReceiver() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.6
            public AsyncContext _async_context;

            public void com_ss_videoarch_strategy_LiveStrategyManager$6_fork_by_transmit_onReceive(Context context, Intent intent) {
                com_ss_videoarch_strategy_LiveStrategyManager$6_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_ss_videoarch_strategy_LiveStrategyManager$6_fork_by_transmit_onReceive(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_ss_videoarch_strategy_LiveStrategyManager$6__onReceive$___twin___(Context context, Intent intent) {
                if (isInitialStickyBroadcast() || !"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                    return;
                }
                if (!LiveStrategyManager.isNetworkAvailable(context)) {
                    if (DnsOptimizer.inst().mCompleteFirstLocalDns) {
                        QmiHandler.removeMessages2(LiveStrategyManager.this.mHandler, 1024);
                        LiveStrategyManager.this.mHandler.post(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.6.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                DnsOptimizer.inst().resetResolveResults();
                                DnsOptimizer.inst().mHasResetDNSResults = true;
                            }
                        });
                        return;
                    }
                    return;
                }
                if (DnsOptimizer.inst().mCompleteFirstLocalDns) {
                    QmiHandler.removeMessages2(LiveStrategyManager.this.mHandler, 1024);
                    LiveStrategyManager.this.mHandler.post(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.6.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            DnsOptimizer.inst().mCurrentNetworkType = NetworkMonitorLoader.inst().getNetworkType();
                            DnsOptimizer.inst().resetResolveResults();
                            DnsOptimizer.inst().mHasResetDNSResults = true;
                            DnsOptimizer.inst().mHasParseIpv6Address = false;
                            DnsOptimizer.inst().mIPV6ProbeResult = -1;
                            DnsOptimizer.inst().startLocalDns(LiveStrategyManager.this.mOnParseDnsCompletionListener, null);
                        }
                    });
                }
                LiveIOEngine liveIOEngine = LiveStrategyManager.mLiveIOEngine;
                if (liveIOEngine != null) {
                    liveIOEngine.resetPreconnResults();
                }
            }

            public static void com_ss_videoarch_strategy_LiveStrategyManager$6_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass6 anonymousClass6, Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                com_ss_videoarch_strategy_LiveStrategyManager$6_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass6, context, intent);
            }

            public static void com_ss_videoarch_strategy_LiveStrategyManager$6_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass6 anonymousClass6, Context context, Intent intent) {
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                anonymousClass6.com_ss_videoarch_strategy_LiveStrategyManager$6__onReceive$___twin___(context, intent);
            }
        };
        TTClassLoad.init();
    }

    private int getSuggestSendingRate() {
        int iIntValue = 0;
        JSONObject jSONObject = (JSONObject) inst().getConfigAndStrategyByKeyInt(0, 20, null, new JSONObject());
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            String strRelease = "";
            while (itKeys.hasNext()) {
                String strValueOf = String.valueOf(itKeys.next());
                String strOptString = jSONObject.optString(strValueOf);
                if (!TextUtils.equals(strValueOf, "BandwidthDecision")) {
                    if (TextUtils.equals(strValueOf, "Bandwidth")) {
                        iIntValue = Integer.valueOf(strOptString).intValue();
                    }
                    if (!strRelease.equals("")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append("&");
                        strRelease = StringBuilderCache.release(sb);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(strValueOf);
                    sb2.append("=");
                    sb2.append(strOptString);
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
        }
        return iIntValue;
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void stop() {
        if (!this.mIsRunning) {
            return;
        }
        this.mIsRunning = false;
        QmiHandler.removeMessages2(this.mHandler, 1024);
        QmiHandler.removeMessages2(this.mHandler, 1025);
        QmiHandler.removeMessages2(this.mHandler, 1026);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.mContext, this.networkReceiver);
        this.mHandler.post(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DnsOptimizer.inst().stop();
            }
        });
        if (this.mSettingsListener != null) {
            LSNetworkManager.inst().settingsApi().removeListener(this.mSettingsListener);
            this.mSettingsListener = null;
        }
        if (mLoadSoSuccess) {
            nativeStop();
        }
    }

    public void updateGlobalSettings() {
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mPerfOptAsync != 1) {
            if (this.mFirstUpdate) {
                this.mFirstUpdate = false;
                if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDnsOptimizer == 1) {
                    DnsOptimizer.inst().setOnParseDnsCompletionListener(this.mOnParseDnsCompletionListener);
                }
                StartPlayBufferStrategy.inst().computeBufferOffset();
                Handler handler = this.mChildHandler;
                if (handler != null) {
                    initPitaya(handler);
                } else {
                    initPitaya(this.mHandler);
                }
            }
            SuperResolution superResolution = mSRPredictEngine;
            if (superResolution != null) {
                superResolution.updateSettings();
            }
        } else {
            if (this.mFirstUpdate) {
                this.mFirstUpdate = false;
                this.mThreadPool.execute(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.12
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDnsOptimizer == 1) {
                            DnsOptimizer.inst().setOnParseDnsCompletionListener(LiveStrategyManager.this.mOnParseDnsCompletionListener);
                        }
                        StartPlayBufferStrategy.inst().computeBufferOffset();
                        LiveStrategyManager liveStrategyManager = LiveStrategyManager.this;
                        Handler handler2 = liveStrategyManager.mChildHandler;
                        if (handler2 != null) {
                            liveStrategyManager.initPitaya(handler2);
                        } else {
                            liveStrategyManager.initPitaya(liveStrategyManager.mHandler);
                        }
                    }
                });
            }
            this.mThreadPool.execute(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.13
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SuperResolution superResolution2 = LiveStrategyManager.mSRPredictEngine;
                    if (superResolution2 != null) {
                        superResolution2.updateSettings();
                    }
                }
            });
        }
        long j = LSSettings.inst().mBasePostRequestInterval * 1000;
        long j2 = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        if (j >= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            j2 = LSSettings.inst().mBasePostRequestInterval * 1000;
        }
        this.mTTLMs = j2;
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDnsOptimizer == 1) {
            DnsOptimizer.inst().updateDnsResult(null);
        }
        QmiHandler.removeMessages2(this.mHandler, 1024);
        this.mHandler.sendEmptyMessageDelayed(1024, this.mTTLMs);
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void start() {
        boolean z;
        if (this.mIsRunning) {
            return;
        }
        this.mIsRunning = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.mContext, this.networkReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.mBatteryIntent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.mContext, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (LSSettings.inst().mPersistenceConfigInfo.mEnable == 1 && LSSettings.inst().mPersistenceConfigInfo.mHisTableEnable == 1) {
            HistoryTableOperate.setContext(this.mContext);
            List<SessionCacheInfos> sPData = HistoryTableOperate.getSPData();
            if (sPData != null && sPData.size() > 0) {
                HistoryTableOperate.replaceAllRecord(sPData);
                HistoryTableOperate.clearCacheData();
            }
        }
        BaseLogInfo.inst().mSDKStartCostTime = System.currentTimeMillis() - mLoadLibraryTime;
        if (LSSettings.inst().mEnableReduceReport != 1) {
            VeLSCommonMonitorLogger.onSDKStart();
        }
        if (LSSettings.inst().mEnableOpenPreconnect == 1) {
            DnsOptimizer.inst().setDoPreconnListener(this.mOnDoPreconnectListener);
            if (LSSettings.inst().mEnableLiveIO == 1 && LSSettings.inst().mEnableLiveIOEngine == 1) {
                LiveIOEngine liveIOEngine = new LiveIOEngine(this.mEngine);
                mLiveIOEngine = liveIOEngine;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.mContext).getAbsolutePath());
                sb.append("/pullstream.scfg");
                liveIOEngine.setLiveIOPreconnConfig(StringBuilderCache.release(sb));
            }
            if (LSSettings.inst().mEnableLSHotDomainPrecon == 1 || LSSettings.inst().mEnableLSRoomPrecon == 1) {
                LSPreconnManager.inst().setListener(this.mLSPreconnListener);
                LSPreconnManager.inst().setAppInfoBundle(this.mContext);
                loadQuicLibrary();
                if (mLoadSoSuccess) {
                    LSPreconnDataHandle.PreconnToggles preconnToggles = new LSPreconnDataHandle.PreconnToggles();
                    if (LSSettings.inst().mEnableLSH2QPrecon == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    preconnToggles.enableTTQuicH2Q = z;
                    preconnToggles.socketIdleTimeoutMs = LSSettings.inst().mSocketIdleTimeout;
                    preconnToggles.getPreconnIpTimeout = LSSettings.inst().mGetIpFromPreconTimeOut;
                    preconnToggles.enablePrecreate = LSSettings.inst().mEnableLSPrecreate;
                    LSPreconnManager.inst().setLSConnectToggles(preconnToggles);
                }
            }
        }
        if (LSSettings.inst().mEnableSR == 1) {
            SuperResolution superResolution = new SuperResolution();
            mSRPredictEngine = superResolution;
            superResolution.init();
        }
        if (LSSettings.inst().mEnablePerformanceOptimization == 1) {
            this.mThreadPool.execute(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws InterruptedException {
                    SuperResolution superResolution2;
                    if (Looper.myLooper() == null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
                    }
                    LiveStrategyManager.this.createHandleForChildThread();
                    LSSettings.inst().setHandler(LiveStrategyManager.this.mHandler);
                    DnsOptimizer.inst().setHandler(LiveStrategyManager.this.mHandler);
                    if (LSSettings.inst().mEnableSR == 1 && (superResolution2 = LiveStrategyManager.mSRPredictEngine) != null) {
                        superResolution2.setHandler(LiveStrategyManager.this.mHandler);
                    }
                    SuperResolutionStrategy.inst().setHandler(LiveStrategyManager.this.mHandler);
                    LiveStrategyManager liveStrategyManager = LiveStrategyManager.this;
                    liveStrategyManager.mChildHandler = liveStrategyManager.mHandler;
                    long j = LSSettings.inst().mStartUpDelay;
                    LSSettings.inst().getClass();
                    if (j != 0) {
                        try {
                            Thread.sleep(LSSettings.inst().mStartUpDelay);
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.s.vid8.str.LiveStrategyManager$8", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    LSNetworkManager.inst().settingsApi().setHandler(LiveStrategyManager.this.mHandler);
                    LSNetworkManager.inst().settingsApi().postHttpRequest(null, true);
                    Looper.loop();
                }
            });
        } else {
            LSNetworkManager.inst().settingsApi().postHttpRequest(null, false);
        }
        if (mLoadSoSuccess) {
            nativeStart();
            JniTask.getInstance().Start();
            if (LSSettings.inst().mPersistenceConfigInfo.mEnable == 1) {
                SettingsManager.getInstance().loadDB();
                if (!this.mDidLocalDNS) {
                    DnsOptimizer.inst().doPreDnsOperate(TopNHostStrategy.inst().runStrategy());
                }
            }
        }
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void setFunctionStartPTYInit(IFunctionStartPTYInit iFunctionStartPTYInit) {
        this.mFunctionStartPTYInit = iFunctionStartPTYInit;
    }

    public String setConfigToLiveIO(String str) {
        return nativeExecuteCommand(0, 54, 0, str);
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void releaseFeatureDataBundle(String str) {
        releaseHashCodeToBundleMap(str);
        this.mListenerMap.remove(str);
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void setIFunctionCalledByStrategyEngine(IFunctionCalledByStrategyEngine iFunctionCalledByStrategyEngine) {
        this.mEngine = iFunctionCalledByStrategyEngine;
        LiveIOEngine liveIOEngine = mLiveIOEngine;
        if (liveIOEngine != null) {
            liveIOEngine.setIFunctionCalledByStrategyEngine(iFunctionCalledByStrategyEngine);
        }
    }

    private String getStrategyConfigByName(String str) {
        if (LSSettings.inst().mStrategyConfigJSON == null) {
            return "";
        }
        return SettingsManager.getInstance().getStrategyConfigByName(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LSSettings.inst().mStrategyConfigJSON), str);
    }

    public static boolean loadLibrary(String str) {
        try {
            LibraryLoader.loadLibrary(str);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.str.LiveStrategyManager", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setHashCodeToBundleMap(IAppInfoBundle iAppInfoBundle) {
        if (LSSettings.inst().mEnableSetConfigToLiveIO == 1 && iAppInfoBundle != null) {
            this.mHashCodeToBundleMap.put(iAppInfoBundle.getAppInfoForKey("HashCode", 0), iAppInfoBundle);
        }
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void doLocalDnsOperator(Context context) {
        this.mDidLocalDNS = true;
        StrategySQLiteWrapper.inst(context);
        DataWarehouse.init(context);
        SettingsManager.getInstance().loadDB();
        DnsOptimizer.inst().doPreDnsOperate(TopNHostStrategy.inst().runStrategy());
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void setSupportSRScene(boolean z) {
        if (mSRPredictEngine != null && !SuperResolutionStrategy.inst().getEnableDynamicSR()) {
            mSRPredictEngine.setSupportSRScene(z);
        }
        SuperResolutionStrategy.inst().setSupportSRScene(z);
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void triggerSRPredict(JSONObject jSONObject) {
        if (mSRPredictEngine != null && !SuperResolutionStrategy.inst().getEnableDynamicSR()) {
            mSRPredictEngine.triggerSRPredict(jSONObject);
        } else {
            SuperResolutionStrategy.inst().triggerSRPredict(jSONObject);
        }
    }

    public static boolean isNetworkAvailable(Context context) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) == null) {
                return false;
            }
            if (!networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.LiveStrategyManager", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    private void releaseHashCodeToBundleMap(String str) {
        IAppInfoBundle iAppInfoBundle;
        if (LSSettings.inst().mEnableSetConfigToLiveIO == 1 && (iAppInfoBundle = this.mListenerMap.get(str)) != null) {
            this.mHashCodeToBundleMap.remove(iAppInfoBundle.getAppInfoForKey("HashCode", 0));
        }
    }

    private void sendEmptyMsg(final int i) {
        ThreadPoolExecutor threadPoolExecutor;
        if (LSSettings.inst().mEnablePerformanceOptimization == 1 && (threadPoolExecutor = this.mThreadPool) != null) {
            threadPoolExecutor.execute(new Runnable() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    QmiHandler.removeMessages2(LiveStrategyManager.this.mHandler, i);
                    LiveStrategyManager.this.mHandler.sendEmptyMessage(i);
                }
            });
        } else {
            QmiHandler.removeMessages2(this.mHandler, i);
            this.mHandler.sendEmptyMessage(i);
        }
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public String getPreconnResult(String str) {
        if (!mLoadSoSuccess || LSSettings.inst().mEnableLSRoomPrecon != 1 || LSSettings.inst().mEnableLSGetPreconIp != 1) {
            return "";
        }
        return LSPreconnManager.inst().getPreconnIp(str);
    }

    public void setNetworkStatus(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.LiveStrategyManager", "setNetworkStatus", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (jSONObject.has("multipath_network_status")) {
            this.mNetworkStatus = jSONObject.optInt("multipath_network_status");
            int i = this.mNetworkStatus;
            if (i == 0 || i == 1 || i == 2) {
                fireNotifyToPlayer("NetworkStatusChange", Integer.valueOf(i), "");
            }
        }
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void stopSession(JSONObject jSONObject) {
        if (mLoadSoSuccess) {
            nativeStopSession(jSONObject);
        }
        if (mSRPredictEngine != null && !SuperResolutionStrategy.inst().getEnableDynamicSR()) {
            mSRPredictEngine.stopSession(jSONObject);
        } else {
            SuperResolution.inst().stopSession(jSONObject);
        }
    }

    public void initPitaya(Handler handler) {
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUsePTY == 1) {
            PitayaWrapper.inst().setHandler(this.mHandler);
            PitayaWrapper.inst().mEnableInitByStrategy = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableInitPtyByStrategy;
            PitayaWrapper pitayaWrapperInst = PitayaWrapper.inst();
            Context context = this.mContext;
            JSONObject jSONObject = this.mInitInfo;
            BaseLogInfo.inst();
            pitayaWrapperInst.init(context, jSONObject, BaseLogInfo.REAL_SDK_APP_ID);
            if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableRegisterPtyFeatureCenter == 1) {
                PitayaWrapper.inst().registerPTYFeatureProducer();
            }
        }
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void setAppInfoBundle(IAppInfoBundle iAppInfoBundle) {
        LSSettings.inst().initWithAppInfoBundle(iAppInfoBundle);
        if (LSSettings.inst().mPersistenceConfigInfo.mEnable == 1) {
            StrategySQLiteWrapper.inst(this.mContext);
        }
        StrategyCenterLogger.init(this.mContext, this.mInitInfo);
        PlatformDataFetcher.init(iAppInfoBundle);
        if (iAppInfoBundle != null) {
            if (((Integer) iAppInfoBundle.getAppInfoForKey("live_sdk_enable_mpd_prelaod", 0)).intValue() == 1) {
                MpdPreloadManager.getInstance().init(this.mContext);
            }
            if (((Integer) iAppInfoBundle.getAppInfoForKey("live_sdk_enable_data_warehouse", 0)).intValue() == 1) {
                DataWarehouse.init(this.mContext);
            }
        }
    }

    public void registerStrategyConfigUpdate(String str, SettingsManager.StrategyConfigUpdateCallBack strategyConfigUpdateCallBack) {
        SettingsManager.getInstance().registerStrategyConfigUpdate(str, strategyConfigUpdateCallBack);
    }

    public <T> T getAppInfoForKey(String str, T t2) {
        if (str != null) {
            return (T) LSSettings.inst().getAppInfoForKey(str, t2);
        }
        return t2;
    }

    public long getInt64Value(String str, long j) {
        return ((Long) getAppInfoForKey(str, Long.valueOf(j))).longValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000c, code lost:
    
        if (r4 != 3) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getConfigAndStrategyBundle(int r4, org.json.JSONObject r5) {
        /*
            r3 = this;
            boolean r0 = r3.mIsRunning
            r2 = 0
            if (r0 != 0) goto L6
            return r2
        L6:
            if (r4 == 0) goto Lf
            r0 = 1
            if (r4 == r0) goto L19
            r0 = 3
            if (r4 == r0) goto Lf
        Le:
            return r2
        Lf:
            com.ss.videoarch.strategy.featureCenter.featureType.TypePlayFeaturesCollector r0 = com.ss.videoarch.strategy.featureCenter.featureType.TypePlayFeaturesCollector.inst()
            r0.setCurCallerInfo(r5)
            java.lang.String r1 = "2"
            goto L22
        L19:
            com.ss.videoarch.strategy.featureCenter.featureType.TypePushFeaturesCollector r0 = com.ss.videoarch.strategy.featureCenter.featureType.TypePushFeaturesCollector.inst()
            r0.setCurCallerInfo(r5)
            java.lang.String r1 = "1"
        L22:
            com.ss.videoarch.strategy.dataCenter.config.LSSettings r0 = com.ss.videoarch.strategy.dataCenter.config.LSSettings.inst()
            org.json.JSONObject r0 = r0.getGlobalStaticSettingsBundleByProjectKey(r1, r4)
            if (r0 == 0) goto Le
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.LiveStrategyManager.getConfigAndStrategyBundle(int, org.json.JSONObject):java.lang.String");
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public JSONObject getConfigAndStrategyJson(int i, JSONObject jSONObject) {
        String str;
        if (!this.mIsRunning) {
            return null;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    return null;
                }
                TypePlayFeaturesCollector.inst().setCurCallerInfo(jSONObject);
                str = "2";
            } else {
                TypePushFeaturesCollector.inst().setCurCallerInfo(jSONObject);
                str = ProfileManager.VERSION;
            }
        } else {
            TypePlayFeaturesCollector.inst().setCurCallerInfo(jSONObject);
            str = "2";
        }
        return LSSettings.inst().getGlobalStaticSettingsBundleByProjectKey(str, i);
    }

    public float getFloatValue(int i, float f) {
        String str;
        if (i != 12) {
            str = null;
        } else {
            str = "attenuation_coefficient";
        }
        try {
            f = ((Float) getAppInfoForKey(str, Float.valueOf(f))).floatValue();
            return f;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.LiveStrategyManager", "gflva", "java/lang/Exception", ProfileManager.VERSION);
            return f;
        }
    }

    public int getIntValue(int i, int i2) {
        String str;
        switch (i) {
            case 9:
                str = "min_start_play_buffer";
                break;
            case 10:
                str = "max_start_play_buffer";
                break;
            case 11:
                str = "attenuation_time_offset";
                break;
            default:
                str = null;
                break;
        }
        return ((Integer) getAppInfoForKey(str, Integer.valueOf(i2))).intValue();
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void setFeatureDataBundle(String str, IAppInfoBundle iAppInfoBundle) {
        if (this.mListenerMap.size() > LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mDataBundleCount) {
            this.mListenerMap.clear();
            this.mHashCodeToBundleMap.clear();
        }
        this.mLatestSessionId = str;
        this.mListenerMap.put(str, iAppInfoBundle);
        setHashCodeToBundleMap(iAppInfoBundle);
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void setEventInfo(int i, JSONObject jSONObject) {
        FeatureFactory.inst().setFeature(i, jSONObject);
        if (i == 61) {
            if (this.mFirstStart) {
                synchronized (this) {
                    if (this.mFirstStart) {
                        this.mFirstStart = false;
                        PredictFirstPlayTime.inst().saveDataToDB(System.currentTimeMillis() - mLoadLibraryTime);
                        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableCollectTime != -1) {
                            sendEmptyMsg(1027);
                        }
                        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mUpdateCharToLiveIOTimer != -1) {
                            sendEmptyMsg(1029);
                        }
                    } else {
                        return;
                    }
                }
            }
            PredictShortTimeLeave.inst().runStrategy();
            return;
        }
        if (i == 63) {
            if (mLoadSoSuccess) {
                inst().nativeStopSession(jSONObject);
            }
            SuperResolution superResolution = mSRPredictEngine;
            if (superResolution != null) {
                superResolution.stopSession(jSONObject);
            }
            SuperResolutionStrategy.inst().stopSession(jSONObject);
        }
    }

    public void init(Context context, JSONObject jSONObject) {
        this.mContext = context;
        if (mLoadSoSuccess) {
            nativeCreate();
        }
        if (jSONObject != null) {
            this.mInitInfo = jSONObject;
            if (jSONObject.has("host_aid") && (jSONObject.optString("host_aid").equals("1233") || jSONObject.optString("host_aid").equals("1180"))) {
                BaseLogInfo.inst();
                BaseLogInfo.REAL_SDK_APP_ID = "330360";
            }
            if (jSONObject.has("device_id")) {
                this.mDeviceId = jSONObject.optString("device_id");
            }
        }
        if (this.mSettingsListener == null) {
            this.mSettingsListener = new LSSettingsApi.Listener() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.7
                @Override // com.ss.videoarch.strategy.network.LSSettingsApi.Listener
                public void onSettingsUpdated(String str) {
                    if (str != null) {
                        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDnsOptimizer == 1) {
                            DnsOptimizer.inst().updateDnsResult(str);
                            return;
                        }
                        return;
                    }
                    LiveStrategyManager.this.updateGlobalSettings();
                }
            };
            LSNetworkManager.inst().settingsApi().addListener(this.mSettingsListener);
        }
        ThreadPoolExecutor threadPoolExecutorCustomThreadPool = LSNetworkManager.inst().customThreadPool();
        if (threadPoolExecutorCustomThreadPool == null) {
            TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(2, 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new StrategyThreadFactory());
            this.mThreadPool = transmitThreadPoolExecutor;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
            return;
        }
        this.mThreadPool = threadPoolExecutorCustomThreadPool;
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void setStreamInfo(String str, String str2, String str3) {
        if (mLoadSoSuccess) {
            nativeSetStreamInfo(str3);
        }
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public JSONObject PreProcessor(String str, String str2, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        nativeStartPreProcessor(str, str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return new JSONObject();
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void notifyInfo(int i, int i2, String str) {
        LiveIOEngine liveIOEngine;
        if (i != 0 && i != 1) {
            if (i == 2 && i2 == 0 && (liveIOEngine = mLiveIOEngine) != null) {
                liveIOEngine.savePreconnResult(str);
                return;
            }
            return;
        }
        if (i2 != 500) {
            return;
        }
        DnsOptimizer.inst().updateBlackIP(str);
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public void setRoomInfo(String str, int i, long j) {
        if (!mLoadSoSuccess) {
            return;
        }
        SettingsManager.getInstance().SetSDKParams(str);
        if (i == 50) {
            if (LSSettings.inst().mEnableLSRoomPrecon == 1) {
                LSPreconnManager.inst().setliveStartingTogglesFromStreamInfo(str, getSuggestSendingRate(), NetworkMonitorLoader.inst().getStringNetworkType());
                LSPreconnManager.inst().preconnect(str);
            }
            nativeSetNextRoomInfo(str, i, j);
        }
    }

    public <T> T fireNotifyToPlayer(String str, T t2, String str2) {
        IAppInfoBundle value;
        if (TextUtils.isEmpty(str)) {
            return t2;
        }
        if (TextUtils.isEmpty(str2)) {
            if (this.mListenerMap.containsKey(this.mLatestSessionId)) {
                value = this.mListenerMap.get(this.mLatestSessionId);
            } else {
                if (this.mListenerMap.isEmpty()) {
                    return t2;
                }
                Iterator<Map.Entry<String, IAppInfoBundle>> it = this.mListenerMap.entrySet().iterator();
                value = it.next().getValue();
                it.next().getKey();
            }
        } else {
            if (!this.mListenerMap.containsKey(str2)) {
                return t2;
            }
            value = this.mListenerMap.get(str2);
        }
        if (value != null) {
            return (T) value.getAppInfoForKey(str, t2);
        }
        return t2;
    }

    private void uploadNodeOptimizeService(JSONObject jSONObject, JSONObject jSONObject2, int i) {
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDnsOptimizer == 1) {
            DnsOptimizer.inst().mServiceMonitor.mCallIndex++;
            if (jSONObject2.has("hostList")) {
                DnsOptimizer.inst().mServiceMonitor.mCallerID = -1;
            } else if (jSONObject2.has("host")) {
                DnsOptimizer.inst().mServiceMonitor.mCallerID = i;
                DnsOptimizer.inst().mServiceMonitor.mLookUpDomain = jSONObject2.optString("host");
                DnsOptimizer.inst().mServiceMonitor.mStreamSessionVVId = jSONObject2.optString("stream_session_vv_id", "none");
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString("Ip", "none");
                    DnsOptimizer.inst().mServiceMonitor.mIsHit = !strOptString.equals("none") ? 1 : 0;
                    DnsOptimizer.inst().mServiceMonitor.mReturnIP = strOptString;
                    DnsOptimizer.inst().mServiceMonitor.mHitType = jSONObject.optString("EvaluatorSymbol", "none");
                    DnsOptimizer.inst().mServiceMonitor.mSDKStartCost = BaseLogInfo.inst().mSDKStartCostTime;
                    if (DnsOptimizer.inst().mServiceMonitor.mIsHit == 0) {
                        DnsOptimizer.inst().mServiceMonitor.mHasGetDomainInfos = jSONObject.optBoolean("HasGetDomainInfos", false) ? 1 : 0;
                        DnsOptimizer.inst().mServiceMonitor.mHostContained = jSONObject.optBoolean("IsHostContained", false) ? 1 : 0;
                        DnsOptimizer.inst().mServiceMonitor.mHasLocalDnsResult = jSONObject.optBoolean("HasLocalDNSResult", false) ? 1 : 0;
                        DnsOptimizer.inst().mServiceMonitor.mHasResetDns = jSONObject.optBoolean("HasResetDNSResults", false) ? 1 : 0;
                        DnsOptimizer.inst().mServiceMonitor.mIsRetryFailStopSchedule = jSONObject.optBoolean("RetryFailStopSchedule", false) ? 1 : 0;
                    }
                }
            }
            DnsOptimizer.inst().mServiceMonitor.uploadMonitorLog();
        }
    }

    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public JSONObject executeCommand(final int i, final int i2, final int i3, final JSONObject jSONObject) throws JSONException {
        ThreadPoolExecutor threadPoolExecutor;
        if (i2 == 405) {
            onLiveIOStarted();
            return null;
        }
        if (!mLoadSoSuccess || (threadPoolExecutor = this.mThreadPool) == null) {
            return null;
        }
        try {
            String str = (String) threadPoolExecutor.submit(new Callable<String>() { // from class: com.ss.videoarch.strategy.LiveStrategyManager.11
                @Override // java.util.concurrent.Callable
                public String call() throws JSONException {
                    Object appInfoForKey;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    int i4 = i2;
                    int i5 = 1;
                    if (i4 != 54) {
                        if (i4 != 55) {
                            if (i4 != 57) {
                                if (i4 != 58) {
                                    switch (i4) {
                                        case 401:
                                            if (LSSettings.inst().mEnableSetNetworkStatus == 1) {
                                                LiveStrategyManager.this.setNetworkStatus(jSONObject);
                                            }
                                            MultiPath.getInstance().setMultiPathInfo(jSONObject);
                                            return null;
                                        case 402:
                                            JSONObject multiPathInfo = MultiPath.getInstance().getMultiPathInfo(jSONObject);
                                            if (multiPathInfo == null) {
                                                return null;
                                            }
                                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(multiPathInfo);
                                        case 403:
                                            MultiPath.getInstance().notifyMultiPathChange(jSONObject);
                                            return null;
                                        case 404:
                                            JSONObject multiPathInfo2 = MultiPath.getInstance().getMultiPathInfo(null);
                                            if (multiPathInfo2 == null) {
                                                return null;
                                            }
                                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(multiPathInfo2);
                                    }
                                }
                                if (jSONObject.has("host")) {
                                    JSONObject jSONObjectSendDnsRequestByHost = DnsOptimizer.inst().sendDnsRequestByHost(jSONObject.optString("host"));
                                    if (jSONObjectSendDnsRequestByHost != null) {
                                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectSendDnsRequestByHost);
                                    }
                                }
                                return null;
                            }
                            QmiHandler.removeMessages2(LiveStrategyManager.this.mHandler, 1024);
                            LiveStrategyManager.this.mHandler.sendEmptyMessageDelayed(1024, 0L);
                            return null;
                        }
                        if (LSSettings.inst().mNodeInfos == null) {
                            i5 = 0;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("{\"result\":");
                        sb.append(i5);
                        sb.append("}");
                        return StringBuilderCache.release(sb);
                    }
                    if (LSSettings.inst().mEnableSetConfigToLiveIO != 1) {
                        return null;
                    }
                    IAppInfoBundle iAppInfoBundle = LiveStrategyManager.this.mHashCodeToBundleMap.get(Integer.valueOf(i3));
                    if (iAppInfoBundle != null && (appInfoForKey = iAppInfoBundle.getAppInfoForKey("LiveIOSessionId", "LiveIOSessionId")) != null) {
                        try {
                            jSONObject.put("session_id", appInfoForKey);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.vid8.str.LiveStrategyManager$11", "cal", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                    }
                    return LiveStrategyManager.this.nativeExecuteCommand(i, i2, i3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            }).get();
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                return new JSONObject(str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.LiveStrategyManager", "execom5", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        } catch (InterruptedException | ExecutionException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.str.LiveStrategyManager", "execom5", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object, org.json.JSONObject] */
    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    public <T> T getConfigAndStrategyByKeyStr(int i, String str, T t2, JSONObject jSONObject) {
        String str2;
        String strOptString = null;
        if (i != 0) {
            if (i != 1) {
                str2 = null;
            } else {
                TypePushFeaturesCollector.inst().setCurCallerInfo(jSONObject);
                str2 = ProfileManager.VERSION;
            }
        } else {
            TypePlayFeaturesCollector.inst().setCurCallerInfo(jSONObject);
            str2 = "2";
        }
        if (jSONObject != null && jSONObject.has("host") && jSONObject.has("stream_session_vv_id")) {
            jSONObject.optString("host");
            strOptString = jSONObject.optString("stream_session_vv_id");
        }
        if (str2 != null) {
            Map<String, IAppInfoBundle> map = this.mListenerMap;
            if (map != null && map.containsKey(strOptString) && LSSettings.inst().mSupportHotUpdateFunctionNameList.contains(str)) {
                List<String> arrayList = new ArrayList<>();
                if (LSSettings.inst().mSessionRequestHotUpdateParamsMap != null && LSSettings.inst().mSessionRequestHotUpdateParamsMap.containsKey(strOptString)) {
                    arrayList = LSSettings.inst().mSessionRequestHotUpdateParamsMap.get(strOptString);
                }
                arrayList.add(str);
                LSSettings.inst().mSessionRequestHotUpdateParamsMap.put(strOptString, arrayList);
            }
            ?? r2 = (T) LSSettings.inst().getCommonConfigByKey(str);
            if (r2 == 0) {
                return t2;
            }
            if (JSONObject.class.equals(r2.getClass())) {
                return (T) r2.toString();
            }
            return r2;
        }
        return t2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0207 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b5  */
    /* JADX WARN: Type inference failed for: r0v133 */
    /* JADX WARN: Type inference failed for: r0v134 */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v72, types: [T] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2, types: [T] */
    @Override // com.ss.videoarch.strategy.ILiveStrategyCenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T getConfigAndStrategyByKeyInt(int r18, int r19, T r20, org.json.JSONObject r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.LiveStrategyManager.getConfigAndStrategyByKeyInt(int, int, java.lang.Object, org.json.JSONObject):java.lang.Object");
    }
}
