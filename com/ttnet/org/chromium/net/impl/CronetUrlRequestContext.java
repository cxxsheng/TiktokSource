package com.ttnet.org.chromium.net.impl;

import android.os.ConditionVariable;
import android.os.Process;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.base.ObserverList;
import com.ttnet.org.chromium.base.PowerMonitor;
import com.ttnet.org.chromium.net.BidirectionalStream;
import com.ttnet.org.chromium.net.CronetEngine;
import com.ttnet.org.chromium.net.ExperimentalBidirectionalStream;
import com.ttnet.org.chromium.net.NetworkQualityRttListener;
import com.ttnet.org.chromium.net.NetworkQualityThroughputListener;
import com.ttnet.org.chromium.net.RequestFinishedInfo;
import com.ttnet.org.chromium.net.TTAppInfoProvider;
import com.ttnet.org.chromium.net.TTEventListener;
import com.ttnet.org.chromium.net.TTMonitorProvider;
import com.ttnet.org.chromium.net.TTMpaService;
import com.ttnet.org.chromium.net.TTNetDiagnosisRequest;
import com.ttnet.org.chromium.net.TTSamplingSettingProvider;
import com.ttnet.org.chromium.net.TTThreadConfigInfoProvider;
import com.ttnet.org.chromium.net.TTWebsocketConnection;
import com.ttnet.org.chromium.net.UrlRequest;
import com.ttnet.org.chromium.net.impl.CronetEngineBuilderImpl;
import com.ttnet.org.chromium.net.impl.CronetLogger;
import com.ttnet.org.chromium.net.impl.VersionSafeCallbacks;
import com.ttnet.org.chromium.net.urlconnection.CronetHttpURLConnection;
import com.ttnet.org.chromium.net.urlconnection.CronetURLStreamHandlerFactory;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.InterruptedIOException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandlerFactory;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/* loaded from: classes49.dex */
public class CronetUrlRequestContext extends CronetEngineBase {
    public static final String LOG_TAG = "CronetUrlRequestContext";
    public static final HashSet<String> sInUseStoragePaths = new HashSet<>();
    public final AtomicInteger mActiveRequestCount;
    public TTAppInfoProvider mAppInfoProvider;
    public TTMonitorProvider mAppMonitorProvider;
    public final int mCronetEngineId;
    public double[] mDownstreamPacketLossRate;
    public double[] mDownstreamPacketLossRateVariance;
    public int mDownstreamThroughputKbps;
    public int mEffectiveConnectionType;
    public int mEffectiveHrttMs;
    public int mEffectiveRxThroughputKbps;
    public int mEffectiveTrttMs;
    public TTEventListener mEventListener;
    public final Object mFinishedListenerLock;
    public final Map<RequestFinishedInfo.Listener, VersionSafeCallbacks.RequestFinishedInfoListener> mFinishedListenerMap;
    public int[] mGroupHttpRttMs;
    public int[] mGroupTransportRttMs;
    public int mHttpRttMs;
    public final String mInUseStoragePath;
    public final ConditionVariable mInitCompleted;
    public boolean mIsLogging;
    public boolean mIsStoppingNetLog;
    public boolean mListenAppStateIndependently;
    public final Object mLock;
    public final CronetLogger mLogger;
    public long mNetworkHandle;
    public final boolean mNetworkQualityEstimatorEnabled;
    public final Object mNetworkQualityLevelLock;
    public final Object mNetworkQualityLock;
    public Thread mNetworkThread;
    public int mNql;
    public final ObserverList<VersionSafeCallbacks.NetworkQualityRttListenerWrapper> mRttListenerList;
    public final boolean mSkipLogging;
    public final ConditionVariable mStopNetLogCompleted;
    public TTThreadConfigInfoProvider.Callback mThreadConfigCallback;
    public Map<TTThreadConfigInfoProvider.ThreadType, TTThreadConfigInfoProvider.BindCore> mThreadTypeBindCoreMap;
    public final Object mThreadTypeIdLock;
    public Map<TTThreadConfigInfoProvider.ThreadType, Integer> mThreadTypeIdMap;
    public final ObserverList<VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper> mThroughputListenerList;
    public int mTransportRttMs;
    public double[] mUpstreamPacketLossRate;
    public double[] mUpstreamPacketLossRateVariance;
    public long mUrlRequestContextAdapter;
    public String[] mWatchingGroups;

    public interface Natives {
        void addClientOpaqueData(long j, CronetUrlRequestContext cronetUrlRequestContext, String[] strArr, byte[] bArr, byte[] bArr2, long j2, long j3);

        void addPkp(long j, String str, byte[][] bArr, boolean z, long j2);

        void addQuicHint(long j, String str, int i, int i2);

        void addSamplingSetting(long j, CronetUrlRequestContext cronetUrlRequestContext, TTSamplingSettingProvider.TTSlaSamplingSetting tTSlaSamplingSetting);

        void clearClientOpaqueData(long j, CronetUrlRequestContext cronetUrlRequestContext);

        void configureNetworkQualityEstimatorForTesting(long j, CronetUrlRequestContext cronetUrlRequestContext, boolean z, boolean z2, boolean z3);

        void controlHttpDNSConfig(long j, CronetUrlRequestContext cronetUrlRequestContext, boolean z, boolean z2, boolean z3);

        long createRequestContextAdapter(long j);

        long createRequestContextConfig(String str, String str2, boolean z, String str3, boolean z2, boolean z3, boolean z4, int i, long j, String str4, long j2, boolean z5, boolean z6, int i2);

        void destroy(long j, CronetUrlRequestContext cronetUrlRequestContext);

        void enableTTBizHttpDns(long j, CronetUrlRequestContext cronetUrlRequestContext, boolean z, String str, String str2, String str3, boolean z2, String str4);

        byte[] getHistogramDeltas();

        long[] getOpaqueFuncAddress();

        void initALogFuncAddr(long j);

        void initRequestContextOnInitThread(long j, CronetUrlRequestContext cronetUrlRequestContext);

        void notifySwitchToMultiNetwork(long j, CronetUrlRequestContext cronetUrlRequestContext, boolean z);

        void parseTNCConfigFromSystemHTTPRequest(long j, CronetUrlRequestContext cronetUrlRequestContext, String str, String str2, String str3, String str4, String str5, String str6);

        void preconnectUrl(long j, CronetUrlRequestContext cronetUrlRequestContext, String str, int i, String str2);

        void provideRTTObservations(long j, CronetUrlRequestContext cronetUrlRequestContext, boolean z);

        void provideThroughputObservations(long j, CronetUrlRequestContext cronetUrlRequestContext, boolean z);

        void removeClientOpaqueData(long j, CronetUrlRequestContext cronetUrlRequestContext, String str);

        void reportNetDiagnosisUserLog(long j, CronetUrlRequestContext cronetUrlRequestContext, String str);

        void runInBackGround(long j, CronetUrlRequestContext cronetUrlRequestContext, boolean z);

        void setAlogFuncAddr(long j, CronetUrlRequestContext cronetUrlRequestContext, long j2);

        void setAppStartUpState(long j, CronetUrlRequestContext cronetUrlRequestContext, int i);

        void setClientOpaqueData(long j, String[] strArr, byte[] bArr, byte[] bArr2);

        void setCookieInitCompleted(long j, CronetUrlRequestContext cronetUrlRequestContext);

        void setHostResolverRules(long j, CronetUrlRequestContext cronetUrlRequestContext, String str);

        int setMinLogLevel(int i);

        void setProxy(long j, CronetUrlRequestContext cronetUrlRequestContext, String str);

        void setRouteSelectionBestHost(long j, CronetUrlRequestContext cronetUrlRequestContext, String str, String str2);

        void setTTNetInitConfig(long j, int i, boolean z, boolean z2, String str, String str2, String str3, boolean z3, String str4, String str5, byte[][] bArr, TTThreadConfigInfoProvider.ThreadConfigInfo[] threadConfigInfoArr, boolean z4, boolean z5, boolean z6, String str6, TTAppInfoProvider.AppInfo appInfo, long j2, boolean z7, boolean z8, boolean z9, TTSamplingSettingProvider.TTSlaSamplingSetting tTSlaSamplingSetting, boolean z10, String str7);

        void setZstdFuncAddr(long j, CronetUrlRequestContext cronetUrlRequestContext, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9);

        boolean skipLogging(long j, CronetUrlRequestContext cronetUrlRequestContext);

        void startNetLogToDisk(long j, CronetUrlRequestContext cronetUrlRequestContext, String str, boolean z, int i);

        boolean startNetLogToFile(long j, CronetUrlRequestContext cronetUrlRequestContext, String str, boolean z);

        void startThrottle(long j, CronetUrlRequestContext cronetUrlRequestContext, String[] strArr, int i, long j2);

        void stopNetLog(long j, CronetUrlRequestContext cronetUrlRequestContext);

        void stopThrottle(long j, CronetUrlRequestContext cronetUrlRequestContext, String[] strArr, int i);

        void triggerTNCRequestByUser(long j, CronetUrlRequestContext cronetUrlRequestContext, boolean z);

        void triggerWiFiToCellularByThirdParty(long j, CronetUrlRequestContext cronetUrlRequestContext);

        void tryStartNetDetect(long j, CronetUrlRequestContext cronetUrlRequestContext, String[] strArr, int i, int i2);

        void ttDnsResolve(long j, CronetUrlRequestContext cronetUrlRequestContext, String str, int i, String str2, String str3);

        void ttUrlDispatch(long j, CronetUrlRequestContext cronetUrlRequestContext, URLDispatch uRLDispatch, String str, boolean z);

        void updateStoreRegionFromServer(long j, CronetUrlRequestContext cronetUrlRequestContext, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11);
    }

    public int getCronetEngineId() {
        return this.mCronetEngineId;
    }

    public CronetLogger getCronetLogger() {
        return this.mLogger;
    }

    private void onColdStartFinish() {
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onColdStartFinish();
        }
    }

    private void onTLBDecompressFail() {
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onTLBDecompressFail();
        }
    }

    @Override // com.ttnet.org.chromium.net.CronetEngine
    public TTMpaService createTTMpaService() {
        return new TTCronetMpaService(this);
    }

    @Override // com.ttnet.org.chromium.net.CronetEngine
    public URLStreamHandlerFactory createURLStreamHandlerFactory() {
        return new CronetURLStreamHandlerFactory(this);
    }

    public void onRequestDestroyed() {
        this.mActiveRequestCount.decrementAndGet();
    }

    public void onRequestStarted() {
        this.mActiveRequestCount.incrementAndGet();
    }

    public void stopNetLogCompleted() {
        this.mStopNetLogCompleted.open();
    }

    private void checkHaveAdapter() {
        if (haveRequestContextAdapter()) {
        } else {
            throw new IllegalStateException("Engine is shut down.");
        }
    }

    private boolean haveRequestContextAdapter() {
        if (this.mUrlRequestContextAdapter != 0) {
            return true;
        }
        return false;
    }

    private TTAppInfoProvider.AppInfo onGetAppInfo() {
        TTAppInfoProvider tTAppInfoProvider = this.mAppInfoProvider;
        if (tTAppInfoProvider != null) {
            return tTAppInfoProvider.getAppInfo();
        }
        return null;
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public int getEffectiveHttpRtt() {
        int i;
        synchronized (this.mNetworkQualityLevelLock) {
            i = this.mEffectiveHrttMs;
        }
        return i;
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public int getEffectiveRxThroughput() {
        int i;
        synchronized (this.mNetworkQualityLevelLock) {
            i = this.mEffectiveRxThroughputKbps;
        }
        return i;
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public int getEffectiveTransportRtt() {
        int i;
        synchronized (this.mNetworkQualityLevelLock) {
            i = this.mEffectiveTrttMs;
        }
        return i;
    }

    @Override // com.ttnet.org.chromium.net.CronetEngine
    public byte[] getGlobalMetricsDeltas() {
        return CronetUrlRequestContextJni.get().getHistogramDeltas();
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public int getNetworkQualityLevel() {
        int i;
        synchronized (this.mNetworkQualityLevelLock) {
            i = this.mNql;
        }
        return i;
    }

    public long getUrlRequestContextAdapter() {
        long j;
        synchronized (this.mLock) {
            checkHaveAdapter();
            j = this.mUrlRequestContextAdapter;
        }
        return j;
    }

    private CronetLogger.CronetVersion buildCronetVersion() {
        return new CronetLogger.CronetVersion(getVersionString().split("/")[1].split("@")[0]);
    }

    public static CronetLogger.CronetSource getCronetSource() {
        if (CronetEngine.class.getClassLoader().equals(CronetUrlRequest.class.getClassLoader())) {
            return CronetLogger.CronetSource.CRONET_SOURCE_STATICALLY_LINKED;
        }
        return CronetLogger.CronetSource.CRONET_SOURCE_PLAY_SERVICES;
    }

    private int getLoggingLevel() {
        String str = LOG_TAG;
        if (Log.isLoggable(str, 2)) {
            return -2;
        }
        if (Log.isLoggable(str, 3)) {
            return -1;
        }
        return 3;
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void clearClientOpaqueData() {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().clearClientOpaqueData(this.mUrlRequestContextAdapter, this);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public int getDownstreamThroughputKbps() {
        int i;
        if (this.mNetworkQualityEstimatorEnabled) {
            synchronized (this.mNetworkQualityLock) {
                i = this.mDownstreamThroughputKbps;
                if (i == -1) {
                    i = -1;
                }
            }
            return i;
        }
        throw new IllegalStateException("Network quality estimator must be enabled");
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public int getEffectiveConnectionType() {
        int i;
        if (this.mNetworkQualityEstimatorEnabled) {
            synchronized (this.mNetworkQualityLock) {
                i = this.mEffectiveConnectionType;
            }
            return i;
        }
        throw new IllegalStateException("Network quality estimator must be enabled");
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public int getHttpRttMs() {
        int i;
        if (this.mNetworkQualityEstimatorEnabled) {
            synchronized (this.mNetworkQualityLock) {
                i = this.mHttpRttMs;
                if (i == -1) {
                    i = -1;
                }
            }
            return i;
        }
        throw new IllegalStateException("Network quality estimator must be enabled");
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public int getTransportRttMs() {
        int i;
        if (this.mNetworkQualityEstimatorEnabled) {
            synchronized (this.mNetworkQualityLock) {
                i = this.mTransportRttMs;
                if (i == -1) {
                    i = -1;
                }
            }
            return i;
        }
        throw new IllegalStateException("Network quality estimator must be enabled");
    }

    @Override // com.ttnet.org.chromium.net.CronetEngine
    public String getVersionString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cronet/");
        sb.append(ImplVersion.getCronetVersionWithLastChange());
        return StringBuilderCache.release(sb);
    }

    public boolean hasRequestFinishedListener() {
        boolean z;
        synchronized (this.mFinishedListenerLock) {
            if (!this.mFinishedListenerMap.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine, com.ttnet.org.chromium.net.CronetEngine
    public void setCookieInitCompleted() {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().setCookieInitCompleted(this.mUrlRequestContextAdapter, this);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void triggerWiFiToCellularByThirdParty() {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().triggerWiFiToCellularByThirdParty(this.mUrlRequestContextAdapter, this);
        }
    }

    /* renamed from: com.ttnet.org.chromium.net.impl.CronetUrlRequestContext$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {
        public static final /* synthetic */ int[] $SwitchMap$com$ttnet$org$chromium$net$TTThreadConfigInfoProvider$BindCore;

        static {
            int[] iArr = new int[TTThreadConfigInfoProvider.BindCore.values().length];
            $SwitchMap$com$ttnet$org$chromium$net$TTThreadConfigInfoProvider$BindCore = iArr;
            try {
                iArr[TTThreadConfigInfoProvider.BindCore.BIG_CORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ttnet$org$chromium$net$TTThreadConfigInfoProvider$BindCore[TTThreadConfigInfoProvider.BindCore.LITTLE_CORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ttnet$org$chromium$net$TTThreadConfigInfoProvider$BindCore[TTThreadConfigInfoProvider.BindCore.CANCEL_BIND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void initNetworkThread() {
        this.mNetworkThread = ThreadMethodProxy.currentThread();
        this.mInitCompleted.open();
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChromiumNet");
        sb.append(Process.getThreadPriority(0));
        ThreadMethodProxy.setName(threadCurrentThread, StringBuilderCache.release(sb));
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onCronetBootSucceed();
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public Map<String, int[]> getGroupRttEstimates() {
        if (this.mNetworkQualityEstimatorEnabled) {
            HashMap map = new HashMap();
            synchronized (this.mNetworkQualityLock) {
                if (this.mWatchingGroups == null) {
                    return map;
                }
                int i = 0;
                while (true) {
                    String[] strArr = this.mWatchingGroups;
                    if (i < strArr.length) {
                        map.put(strArr[i], new int[]{this.mGroupTransportRttMs[i], this.mGroupHttpRttMs[i]});
                        i++;
                    } else {
                        return map;
                    }
                }
            }
        } else {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine, com.ttnet.org.chromium.net.CronetEngine
    public List<Long> getOpaqueFuncAddress() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mLock) {
            for (long j : CronetUrlRequestContextJni.get().getOpaqueFuncAddress()) {
                arrayList.add(Long.valueOf(j));
            }
        }
        return arrayList;
    }

    @Override // com.ttnet.org.chromium.net.CronetEngine
    public void stopNetLog() {
        synchronized (this.mLock) {
            checkHaveAdapter();
            if (this.mIsLogging && !this.mIsStoppingNetLog) {
                CronetUrlRequestContextJni.get().stopNetLog(this.mUrlRequestContextAdapter, this);
                this.mIsStoppingNetLog = true;
                this.mStopNetLogCompleted.block();
                this.mStopNetLogCompleted.close();
                synchronized (this.mLock) {
                    this.mIsStoppingNetLog = false;
                    this.mIsLogging = false;
                }
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.CronetEngine
    public void shutdown() {
        if (this.mInUseStoragePath != null) {
            HashSet<String> hashSet = sInUseStoragePaths;
            synchronized (hashSet) {
                hashSet.remove(this.mInUseStoragePath);
            }
        }
        synchronized (this.mLock) {
            checkHaveAdapter();
            if (this.mActiveRequestCount.get() == 0) {
                if (ThreadMethodProxy.currentThread() == this.mNetworkThread) {
                    throw new IllegalThreadStateException("Cannot shutdown from network thread.");
                }
            } else {
                throw new IllegalStateException("Cannot shutdown with active requests.");
            }
        }
        this.mInitCompleted.block();
        stopNetLog();
        synchronized (this.mLock) {
            if (!haveRequestContextAdapter()) {
                return;
            }
            CronetUrlRequestContextJni.get().destroy(this.mUrlRequestContextAdapter, this);
            this.mUrlRequestContextAdapter = 0L;
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void bindToNetwork(long j) {
        this.mNetworkHandle = j;
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void registerAppInfoProvider(TTAppInfoProvider tTAppInfoProvider) {
        this.mAppInfoProvider = tTAppInfoProvider;
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void registerAppMonitorProvider(TTMonitorProvider tTMonitorProvider) {
        this.mAppMonitorProvider = tTMonitorProvider;
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void registerEventListener(TTEventListener tTEventListener) {
        this.mEventListener = tTEventListener;
    }

    private void onClientIPChanged(String str) {
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onClientIPChanged(str);
        }
    }

    private void onNetworkQualityTypeChangedV3(int i) {
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onNetworkQualityTypeChangedV3(i);
        }
    }

    private void onTTNetDetectInfoChanged(String str) {
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onTTNetDetectInfoChanged(str);
        }
    }

    private void onUserSpecifiedNetworkEnabled(boolean z) {
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onUserSpecifiedNetworkEnabled(z);
        }
    }

    public boolean isNetworkThread(Thread thread) {
        if (thread == this.mNetworkThread) {
            return true;
        }
        return false;
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public double getDownstreamPacketLossRate(int i) {
        double d;
        handleProtocolException(i);
        synchronized (this.mNetworkQualityLock) {
            d = this.mUpstreamPacketLossRate[i];
        }
        return d;
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public double getDownstreamPacketLossRateVariance(int i) {
        double d;
        handleProtocolException(i);
        synchronized (this.mNetworkQualityLock) {
            d = this.mDownstreamPacketLossRateVariance[i];
        }
        return d;
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public double getUpstreamPacketLossRate(int i) {
        double d;
        handleProtocolException(i);
        synchronized (this.mNetworkQualityLock) {
            d = this.mUpstreamPacketLossRate[i];
        }
        return d;
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public double getUpstreamPacketLossRateVariance(int i) {
        double d;
        handleProtocolException(i);
        synchronized (this.mNetworkQualityLock) {
            d = this.mUpstreamPacketLossRateVariance[i];
        }
        return d;
    }

    @Override // com.ttnet.org.chromium.net.CronetEngine
    public URLConnection openConnection(URL url) {
        return openConnection(url, Proxy.NO_PROXY);
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void removeRequestFinishedListener(RequestFinishedInfo.Listener listener) {
        synchronized (this.mFinishedListenerLock) {
            this.mFinishedListenerMap.remove(listener);
        }
    }

    private void onEffectiveConnectionTypeChanged(int i) {
        synchronized (this.mNetworkQualityLock) {
            this.mEffectiveConnectionType = i;
            TTEventListener tTEventListener = this.mEventListener;
            if (tTEventListener != null) {
                tTEventListener.onEffectiveConnectionTypeChanged(i);
            }
        }
    }

    private void onNQLChanged(int i) {
        synchronized (this.mNetworkQualityLevelLock) {
            this.mNql = i;
            TTEventListener tTEventListener = this.mEventListener;
            if (tTEventListener != null) {
                tTEventListener.onNetworkQualityLevelChanged(i);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void addRequestFinishedListener(RequestFinishedInfo.Listener listener) {
        synchronized (this.mFinishedListenerLock) {
            this.mFinishedListenerMap.put(listener, new VersionSafeCallbacks.RequestFinishedInfoListener(listener));
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void addSamplingSetting(TTSamplingSettingProvider.TTSlaSamplingSetting tTSlaSamplingSetting) {
        synchronized (this.mLock) {
            checkHaveAdapter();
            CronetUrlRequestContextJni.get().addSamplingSetting(this.mUrlRequestContextAdapter, this, tTSlaSamplingSetting);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void notifySwitchToMultiNetwork(boolean z) {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().notifySwitchToMultiNetwork(this.mUrlRequestContextAdapter, this, z);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void removeClientOpaqueData(String str) {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().removeClientOpaqueData(this.mUrlRequestContextAdapter, this, str);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void reportNetDiagnosisUserLog(String str) {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().reportNetDiagnosisUserLog(this.mUrlRequestContextAdapter, this, str);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void runInBackGround(boolean z) {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().runInBackGround(this.mUrlRequestContextAdapter, this, z);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine, com.ttnet.org.chromium.net.CronetEngine
    public void setAppStartUpState(int i) {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().setAppStartUpState(this.mUrlRequestContextAdapter, this, i);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine, com.ttnet.org.chromium.net.CronetEngine
    public void setHostResolverRules(String str) {
        synchronized (this.mLock) {
            checkHaveAdapter();
            CronetUrlRequestContextJni.get().setHostResolverRules(this.mUrlRequestContextAdapter, this, str);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void setProxy(String str) {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().setProxy(this.mUrlRequestContextAdapter, this, str);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void triggerGetDomain(boolean z) {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().triggerTNCRequestByUser(this.mUrlRequestContextAdapter, this, z);
        }
    }

    public static int convertConnectionTypeToApiValue(int i) {
        if (i != 0) {
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    i2 = 3;
                    if (i != 3) {
                        i2 = 4;
                        if (i != 4) {
                            if (i == 5) {
                                return 5;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Internal Error: Illegal EffectiveConnectionType value ");
                            sb.append(i);
                            throw new RuntimeException(StringBuilderCache.release(sb));
                        }
                    }
                }
            }
            return i2;
        }
        return 0;
    }

    private void handleProtocolException(int i) {
        if (this.mNetworkQualityEstimatorEnabled) {
            if (i != 0 && i != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error protocol: ");
                sb.append(i);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            return;
        }
        throw new IllegalStateException("Network quality estimator must be enabled");
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void addRttListener(NetworkQualityRttListener networkQualityRttListener) {
        if (this.mNetworkQualityEstimatorEnabled) {
            synchronized (this.mNetworkQualityLock) {
                if (this.mRttListenerList.isEmpty()) {
                    synchronized (this.mLock) {
                        checkHaveAdapter();
                        CronetUrlRequestContextJni.get().provideRTTObservations(this.mUrlRequestContextAdapter, this, true);
                    }
                }
                this.mRttListenerList.addObserver(new VersionSafeCallbacks.NetworkQualityRttListenerWrapper(networkQualityRttListener));
            }
            return;
        }
        throw new IllegalStateException("Network quality estimator must be enabled");
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void addThroughputListener(NetworkQualityThroughputListener networkQualityThroughputListener) {
        if (this.mNetworkQualityEstimatorEnabled) {
            synchronized (this.mNetworkQualityLock) {
                if (this.mThroughputListenerList.isEmpty()) {
                    synchronized (this.mLock) {
                        checkHaveAdapter();
                        CronetUrlRequestContextJni.get().provideThroughputObservations(this.mUrlRequestContextAdapter, this, true);
                    }
                }
                this.mThroughputListenerList.addObserver(new VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper(networkQualityThroughputListener));
            }
            return;
        }
        throw new IllegalStateException("Network quality estimator must be enabled");
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void bindBigCore(int i) {
        synchronized (this.mThreadTypeIdLock) {
            if (this.mThreadConfigCallback == null) {
                return;
            }
            TTThreadConfigInfoProvider.ThreadType threadType = TTThreadConfigInfoProvider.ThreadType.values()[i];
            if (this.mThreadTypeIdMap.containsKey(threadType)) {
                this.mThreadConfigCallback.bindBigCore(this.mThreadTypeIdMap.get(threadType).intValue());
            } else {
                this.mThreadTypeBindCoreMap.put(threadType, TTThreadConfigInfoProvider.BindCore.BIG_CORE);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void bindLittleCore(int i) {
        synchronized (this.mThreadTypeIdLock) {
            if (this.mThreadConfigCallback == null) {
                return;
            }
            TTThreadConfigInfoProvider.ThreadType threadType = TTThreadConfigInfoProvider.ThreadType.values()[i];
            if (this.mThreadTypeIdMap.containsKey(threadType)) {
                this.mThreadConfigCallback.bindLittleCore(this.mThreadTypeIdMap.get(threadType).intValue());
            } else {
                this.mThreadTypeBindCoreMap.put(threadType, TTThreadConfigInfoProvider.BindCore.LITTLE_CORE);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void removeRttListener(NetworkQualityRttListener networkQualityRttListener) {
        if (this.mNetworkQualityEstimatorEnabled) {
            synchronized (this.mNetworkQualityLock) {
                if (this.mRttListenerList.removeObserver(new VersionSafeCallbacks.NetworkQualityRttListenerWrapper(networkQualityRttListener)) && this.mRttListenerList.isEmpty()) {
                    synchronized (this.mLock) {
                        checkHaveAdapter();
                        CronetUrlRequestContextJni.get().provideRTTObservations(this.mUrlRequestContextAdapter, this, false);
                    }
                }
            }
            return;
        }
        throw new IllegalStateException("Network quality estimator must be enabled");
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void removeThroughputListener(NetworkQualityThroughputListener networkQualityThroughputListener) {
        if (this.mNetworkQualityEstimatorEnabled) {
            synchronized (this.mNetworkQualityLock) {
                if (this.mThroughputListenerList.removeObserver(new VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper(networkQualityThroughputListener)) && this.mThroughputListenerList.isEmpty()) {
                    synchronized (this.mLock) {
                        checkHaveAdapter();
                        CronetUrlRequestContextJni.get().provideThroughputObservations(this.mUrlRequestContextAdapter, this, false);
                    }
                }
            }
            return;
        }
        throw new IllegalStateException("Network quality estimator must be enabled");
    }

    public void reportRequestFinished(final RequestFinishedInfo requestFinishedInfo) {
        synchronized (this.mFinishedListenerLock) {
            if (this.mFinishedListenerMap.isEmpty()) {
                return;
            }
            Iterator it = new ArrayList(this.mFinishedListenerMap.values()).iterator();
            while (it.hasNext()) {
                final VersionSafeCallbacks.RequestFinishedInfoListener requestFinishedInfoListener = (VersionSafeCallbacks.RequestFinishedInfoListener) it.next();
                postObservationTaskToExecutor(requestFinishedInfoListener.getExecutor(), new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetUrlRequestContext.5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        requestFinishedInfoListener.onRequestFinished(requestFinishedInfo);
                    }
                });
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void resetCoreBind(int i) {
        synchronized (this.mThreadTypeIdLock) {
            if (this.mThreadConfigCallback == null) {
                return;
            }
            TTThreadConfigInfoProvider.ThreadType threadType = TTThreadConfigInfoProvider.ThreadType.values()[i];
            if (this.mThreadTypeIdMap.containsKey(threadType)) {
                this.mThreadConfigCallback.resetCoreBind(this.mThreadTypeIdMap.get(threadType).intValue());
            } else {
                this.mThreadTypeBindCoreMap.put(threadType, TTThreadConfigInfoProvider.BindCore.CANCEL_BIND);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine, com.ttnet.org.chromium.net.CronetEngine
    public void setAlogFuncAddr(long j) {
        synchronized (this.mLock) {
            checkHaveAdapter();
            String str = LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Set alog func addr: ");
            sb.append(j);
            Log.e(str, StringBuilderCache.release(sb), new Object[0]);
            CronetUrlRequestContextJni.get().setAlogFuncAddr(this.mUrlRequestContextAdapter, this, j);
        }
    }

    private String constructControlHeaders(Map<String, String> map) {
        String strRelease = "";
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!key.isEmpty() && !value.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(key);
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(value);
                    sb.append("\r\n");
                    sb.append(strRelease);
                    strRelease = StringBuilderCache.release(sb);
                }
            }
        }
        return strRelease;
    }

    private void onThreadIdChanged(int[] iArr) {
        synchronized (this.mThreadTypeIdLock) {
            for (int i = 0; i < iArr.length - 1; i += 2) {
                TTThreadConfigInfoProvider.ThreadType threadType = TTThreadConfigInfoProvider.ThreadType.values()[iArr[i]];
                int i2 = iArr[i + 1];
                this.mThreadTypeIdMap.put(threadType, Integer.valueOf(i2));
                if (this.mThreadTypeBindCoreMap.containsKey(threadType) && this.mThreadConfigCallback != null) {
                    int i3 = AnonymousClass6.$SwitchMap$com$ttnet$org$chromium$net$TTThreadConfigInfoProvider$BindCore[this.mThreadTypeBindCoreMap.get(threadType).ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 == 3) {
                                this.mThreadConfigCallback.resetCoreBind(i2);
                            }
                        } else {
                            this.mThreadConfigCallback.bindLittleCore(i2);
                        }
                    } else {
                        this.mThreadConfigCallback.bindBigCore(i2);
                    }
                }
            }
        }
    }

    public CronetUrlRequestContext(CronetEngineBuilderImpl cronetEngineBuilderImpl) {
        boolean zSkipLogging;
        Object obj = new Object();
        this.mLock = obj;
        this.mInitCompleted = new ConditionVariable(false);
        this.mActiveRequestCount = new AtomicInteger(0);
        this.mNetworkQualityLock = new Object();
        this.mFinishedListenerLock = new Object();
        this.mEffectiveConnectionType = 0;
        this.mHttpRttMs = -1;
        this.mTransportRttMs = -1;
        this.mDownstreamThroughputKbps = -1;
        ObserverList<VersionSafeCallbacks.NetworkQualityRttListenerWrapper> observerList = new ObserverList<>();
        this.mRttListenerList = observerList;
        ObserverList<VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper> observerList2 = new ObserverList<>();
        this.mThroughputListenerList = observerList2;
        this.mFinishedListenerMap = new HashMap();
        this.mNetworkQualityLevelLock = new Object();
        this.mEffectiveHrttMs = -1;
        this.mEffectiveTrttMs = -1;
        this.mEffectiveRxThroughputKbps = -1;
        this.mUpstreamPacketLossRate = new double[]{-1.0d, -1.0d};
        this.mUpstreamPacketLossRateVariance = new double[]{-1.0d, -1.0d};
        this.mDownstreamPacketLossRate = new double[]{-1.0d, -1.0d};
        this.mDownstreamPacketLossRateVariance = new double[]{-1.0d, -1.0d};
        Object obj2 = new Object();
        this.mThreadTypeIdLock = obj2;
        this.mThreadTypeIdMap = new HashMap();
        this.mThreadTypeBindCoreMap = new HashMap();
        this.mStopNetLogCompleted = new ConditionVariable();
        this.mNetworkHandle = -1L;
        this.mCronetEngineId = hashCode();
        observerList.disableThreadAsserts();
        observerList2.disableThreadAsserts();
        this.mNetworkQualityEstimatorEnabled = cronetEngineBuilderImpl.networkQualityEstimatorEnabled();
        CronetLibraryLoader.ensureInitialized(cronetEngineBuilderImpl.getContext(), cronetEngineBuilderImpl);
        CronetUrlRequestContextJni.get().setMinLogLevel(getLoggingLevel());
        if (cronetEngineBuilderImpl.httpCacheMode() == 1) {
            String strStoragePath = cronetEngineBuilderImpl.storagePath();
            this.mInUseStoragePath = strStoragePath;
            HashSet<String> hashSet = sInUseStoragePaths;
            synchronized (hashSet) {
                if (!hashSet.add(strStoragePath)) {
                    throw new IllegalStateException("Disk cache storage path already in use");
                }
            }
        } else {
            this.mInUseStoragePath = null;
        }
        this.mAppInfoProvider = cronetEngineBuilderImpl.getAppInfoProvider();
        this.mAppMonitorProvider = cronetEngineBuilderImpl.getAppMonitorProvider();
        this.mEventListener = cronetEngineBuilderImpl.getEventListener();
        this.mListenAppStateIndependently = cronetEngineBuilderImpl.getListenAppStateIndependently();
        synchronized (obj2) {
            this.mThreadConfigCallback = cronetEngineBuilderImpl.threadConfigCallbackImpl();
        }
        synchronized (obj) {
            long jCreateRequestContextAdapter = CronetUrlRequestContextJni.get().createRequestContextAdapter(createNativeUrlRequestContextConfig(cronetEngineBuilderImpl));
            this.mUrlRequestContextAdapter = jCreateRequestContextAdapter;
            if (jCreateRequestContextAdapter != 0) {
                zSkipLogging = CronetUrlRequestContextJni.get().skipLogging(this.mUrlRequestContextAdapter, this);
                this.mSkipLogging = zSkipLogging;
            } else {
                throw new NullPointerException("Context Adapter creation failed.");
            }
        }
        if (zSkipLogging) {
            this.mLogger = CronetLoggerFactory.createNoOpLogger();
        } else {
            this.mLogger = CronetLoggerFactory.createLogger(cronetEngineBuilderImpl.getContext(), getCronetSource());
        }
        try {
            this.mLogger.logCronetEngineCreation(getCronetEngineId(), new CronetLogger.CronetEngineBuilderInfo(cronetEngineBuilderImpl), buildCronetVersion(), getCronetSource());
        } catch (RuntimeException e) {
            Log.e(LOG_TAG, "Error while trying to log CronetEngine creation: ", e);
        }
        CronetLibraryLoader.postToInitThread(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetUrlRequestContext.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                CronetLibraryLoader.ensureInitializedOnInitThread();
                CronetLibraryLoader.createNetworkChangeNotifierOnInitThread();
                PowerMonitor.setListenAppStateIndependently(CronetUrlRequestContext.this.mListenAppStateIndependently);
                PowerMonitor.create();
                synchronized (CronetUrlRequestContext.this.mLock) {
                    Natives natives = CronetUrlRequestContextJni.get();
                    CronetUrlRequestContext cronetUrlRequestContext = CronetUrlRequestContext.this;
                    natives.initRequestContextOnInitThread(cronetUrlRequestContext.mUrlRequestContextAdapter, cronetUrlRequestContext);
                }
            }
        });
    }

    public static long createNativeUrlRequestContextConfig(CronetEngineBuilderImpl cronetEngineBuilderImpl) {
        byte[][] bArr;
        String absolutePath = "";
        try {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(cronetEngineBuilderImpl.getContext());
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
                absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath();
            }
        } catch (Throwable unused) {
        }
        long jCreateRequestContextConfig = CronetUrlRequestContextJni.get().createRequestContextConfig(cronetEngineBuilderImpl.getUserAgent(), cronetEngineBuilderImpl.storagePath(), cronetEngineBuilderImpl.quicEnabled(), cronetEngineBuilderImpl.getDefaultQuicUserAgentId(), cronetEngineBuilderImpl.http2Enabled(), cronetEngineBuilderImpl.brotliEnabled(), cronetEngineBuilderImpl.cacheDisabled(), cronetEngineBuilderImpl.httpCacheMode(), cronetEngineBuilderImpl.httpCacheMaxSize(), cronetEngineBuilderImpl.experimentalOptions(), cronetEngineBuilderImpl.mockCertVerifier(), cronetEngineBuilderImpl.networkQualityEstimatorEnabled(), cronetEngineBuilderImpl.publicKeyPinningBypassForLocalTrustAnchorsEnabled(), cronetEngineBuilderImpl.threadPriority(0));
        if (jCreateRequestContextConfig != 0) {
            for (CronetEngineBuilderImpl.QuicHint quicHint : cronetEngineBuilderImpl.quicHints()) {
                CronetUrlRequestContextJni.get().addQuicHint(jCreateRequestContextConfig, quicHint.mHost, quicHint.mPort, quicHint.mAlternatePort);
            }
            for (CronetEngineBuilderImpl.Pkp pkp : cronetEngineBuilderImpl.publicKeyPins()) {
                CronetUrlRequestContextJni.get().addPkp(jCreateRequestContextConfig, pkp.mHost, pkp.mHashes, pkp.mIncludeSubdomains, pkp.mExpirationDate.getTime());
            }
            ArrayList<byte[]> opaqueData = cronetEngineBuilderImpl.getOpaqueData();
            TTThreadConfigInfoProvider.ThreadConfigInfo[] threadConfigInfoArr = null;
            if (opaqueData != null && !opaqueData.isEmpty()) {
                bArr = (byte[][]) opaqueData.toArray(new byte[opaqueData.size()][]);
            } else {
                bArr = null;
            }
            ArrayList<TTThreadConfigInfoProvider.ThreadConfigInfo> arrayListThreadConfigInfoList = cronetEngineBuilderImpl.threadConfigInfoList();
            if (arrayListThreadConfigInfoList != null && !arrayListThreadConfigInfoList.isEmpty()) {
                threadConfigInfoArr = (TTThreadConfigInfoProvider.ThreadConfigInfo[]) arrayListThreadConfigInfoList.toArray(new TTThreadConfigInfoProvider.ThreadConfigInfo[arrayListThreadConfigInfoList.size()]);
            }
            CronetUrlRequestContextJni.get().setTTNetInitConfig(jCreateRequestContextConfig, cronetEngineBuilderImpl.getAppSecurityLevel(), cronetEngineBuilderImpl.httpDnsEnabled(), cronetEngineBuilderImpl.verboseLogEnabled(), absolutePath, cronetEngineBuilderImpl.getProxyConfig(), cronetEngineBuilderImpl.getGetDomainDefaultJSON(), cronetEngineBuilderImpl.boeProxyEnabled(), cronetEngineBuilderImpl.getBypassBOEJSON(), cronetEngineBuilderImpl.getStoreIdcRuleJSON(), bArr, threadConfigInfoArr, cronetEngineBuilderImpl.tncSecureModeEnabled(), cronetEngineBuilderImpl.isMainProcess(), cronetEngineBuilderImpl.lazyInitIPC(), cronetEngineBuilderImpl.processName(), cronetEngineBuilderImpl.TTAppInfoSubset(), cronetEngineBuilderImpl.ttnetInitStart(), cronetEngineBuilderImpl.optInit(), cronetEngineBuilderImpl.optNqeDefault(), cronetEngineBuilderImpl.optNqePersist(), cronetEngineBuilderImpl.samplingSetting(), cronetEngineBuilderImpl.optStack(), cronetEngineBuilderImpl.threadStackInitReason());
            Map<String[], Pair<byte[], byte[]>> clientOpaqueData = cronetEngineBuilderImpl.getClientOpaqueData();
            if (clientOpaqueData != null && !clientOpaqueData.isEmpty()) {
                for (Map.Entry<String[], Pair<byte[], byte[]>> entry : clientOpaqueData.entrySet()) {
                    CronetUrlRequestContextJni.get().setClientOpaqueData(jCreateRequestContextConfig, entry.getKey(), (byte[]) entry.getValue().first, (byte[]) entry.getValue().second);
                }
            }
            CronetUrlRequestContextJni.get().initALogFuncAddr(cronetEngineBuilderImpl.aLogFuncAddr());
            return jCreateRequestContextConfig;
        }
        throw new IllegalArgumentException("Experimental options parsing failed.");
    }

    private void onMultiNetStateChanged(int i, int i2) {
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onMultiNetStateChanged(i, i2);
        }
    }

    private void onSendAppMonitorEvent(String str, String str2) {
        TTMonitorProvider tTMonitorProvider = this.mAppMonitorProvider;
        if (tTMonitorProvider != null) {
            tTMonitorProvider.sendAppMonitorEvent(str, str2);
        }
    }

    private void onTNCUpdateFailed(String[] strArr, String str) {
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onTNCUpdateFailed(strArr, str);
        }
    }

    private void onWiFiToCellStateChanged(int i, int i2) {
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onMultiNetworkStateChanged(i, i2);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public URLConnection openConnection(URL url, Proxy proxy) {
        return openConnection(url, proxy, false);
    }

    private boolean handleApiSample(String str, String str2) {
        TTMonitorProvider tTMonitorProvider = this.mAppMonitorProvider;
        if (tTMonitorProvider != null) {
            return tTMonitorProvider.handleApiSample(str, str2);
        }
        return false;
    }

    public Map<String, String> onCallToAddSecurityFactor(String str, Map<String, String> map) {
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener == null) {
            return null;
        }
        return tTEventListener.onCallToAddSecurityFactor(str, map);
    }

    private void onPublicIPsChanged(String[] strArr, String[] strArr2) {
        if (this.mEventListener != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            ArrayList arrayList2 = new ArrayList(strArr2.length);
            Collections.addAll(arrayList, strArr);
            Collections.addAll(arrayList2, strArr2);
            this.mEventListener.onPublicIPsChanged(arrayList, arrayList2);
        }
    }

    public static void postObservationTaskToExecutor(Executor executor, Runnable runnable) {
        try {
            executor.execute(runnable);
        } catch (RejectedExecutionException e) {
            Log.e(LOG_TAG, "Exception posting task to executor", e);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void setRouteSelectionBestHost(String str, String str2) {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().setRouteSelectionBestHost(this.mUrlRequestContextAdapter, this, str, str2);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void stopThrottle(String[] strArr, int i) {
        synchronized (this.mLock) {
            checkHaveAdapter();
            CronetUrlRequestContextJni.get().stopThrottle(this.mUrlRequestContextAdapter, this, strArr, i);
        }
    }

    private void onDropReasonChanged(boolean z, int[] iArr) {
        if (this.mEventListener != null) {
            List<Integer> arrayList = new ArrayList<>();
            if (iArr != null) {
                arrayList = (List) Arrays.stream(iArr).boxed().collect(Collectors.toList());
            }
            this.mEventListener.onDropReasonChanged(z, arrayList);
        }
    }

    @Override // com.ttnet.org.chromium.net.CronetEngine
    public void startNetLogToFile(String str, boolean z) {
        synchronized (this.mLock) {
            checkHaveAdapter();
            if (this.mIsLogging) {
                return;
            }
            if (CronetUrlRequestContextJni.get().startNetLogToFile(this.mUrlRequestContextAdapter, this, str, z)) {
                this.mIsLogging = true;
                return;
            }
            throw new RuntimeException("Unable to start NetLog");
        }
    }

    private String[] addSecurityFactor(String str, String[] strArr) {
        HashMap map = new HashMap();
        int i = 0;
        for (int i2 = 0; i2 < strArr.length; i2 += 2) {
            map.put(strArr[i2].toLowerCase(Locale.US), strArr[i2 + 1]);
        }
        Map<String, String> mapOnCallToAddSecurityFactor = onCallToAddSecurityFactor(str, map);
        if (mapOnCallToAddSecurityFactor == null) {
            return null;
        }
        String[] strArr2 = new String[mapOnCallToAddSecurityFactor.size() * 2];
        for (Map.Entry<String, String> entry : mapOnCallToAddSecurityFactor.entrySet()) {
            strArr2[i] = entry.getKey();
            strArr2[i + 1] = entry.getValue();
            i += 2;
        }
        return strArr2;
    }

    private void onTNCConfigChanged(String str, String str2, String str3) {
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onServerConfigUpdated(str, str2, str3);
        }
    }

    private void onTNCRequestSucceeded(boolean z, boolean z2, int i) {
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onTncRequestSucceeded(z, z2, i);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public ExperimentalBidirectionalStream.Builder newBidirectionalStreamBuilder(String str, BidirectionalStream.Callback callback, Executor executor) {
        return new BidirectionalStreamBuilderImpl(str, callback, executor, this);
    }

    @Override // com.ttnet.org.chromium.net.impl.CronetEngineBase, com.ttnet.org.chromium.net.ExperimentalCronetEngine, com.ttnet.org.chromium.net.CronetEngine
    public /* bridge */ /* synthetic */ UrlRequest.Builder newUrlRequestBuilder(String str, UrlRequest.Callback callback, Executor executor) {
        return super.newUrlRequestBuilder(str, callback, executor);
    }

    private void onGroupRTTOrThroughputEstimatesComputed(String[] strArr, int[] iArr, int[] iArr2) {
        synchronized (this.mNetworkQualityLock) {
            this.mWatchingGroups = strArr;
            this.mGroupTransportRttMs = iArr;
            this.mGroupHttpRttMs = iArr2;
        }
    }

    private void onNetworkQualityRttAndThroughputNotified(int i, int i2, int i3) {
        synchronized (this.mNetworkQualityLevelLock) {
            this.mEffectiveHrttMs = i;
            this.mEffectiveTrttMs = i2;
            this.mEffectiveRxThroughputKbps = i3;
            TTEventListener tTEventListener = this.mEventListener;
            if (tTEventListener != null) {
                tTEventListener.onNetworkQualityRttAndThroughputNotified(i, i2, i3);
            }
        }
    }

    private void onRTTOrThroughputEstimatesComputed(int i, int i2, int i3) {
        synchronized (this.mNetworkQualityLock) {
            this.mHttpRttMs = i;
            this.mTransportRttMs = i2;
            this.mDownstreamThroughputKbps = i3;
            TTEventListener tTEventListener = this.mEventListener;
            if (tTEventListener != null) {
                tTEventListener.onRTTOrThroughputEstimatesComputed(i, i2, i3);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void configureNetworkQualityEstimatorForTesting(boolean z, boolean z2, boolean z3) {
        if (this.mNetworkQualityEstimatorEnabled) {
            synchronized (this.mLock) {
                checkHaveAdapter();
                CronetUrlRequestContextJni.get().configureNetworkQualityEstimatorForTesting(this.mUrlRequestContextAdapter, this, z, z2, z3);
            }
            return;
        }
        throw new IllegalStateException("Network quality estimator must be enabled");
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void preconnectUrl(String str, int i, Map<String, String> map) {
        synchronized (this.mLock) {
            checkHaveAdapter();
            CronetUrlRequestContextJni.get().preconnectUrl(this.mUrlRequestContextAdapter, this, str, i, constructControlHeaders(map));
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void setHttpDnsForTesting(boolean z, boolean z2, boolean z3) {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().controlHttpDNSConfig(this.mUrlRequestContextAdapter, this, z, z2, z3);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void startNetLogToDisk(String str, boolean z, int i) {
        synchronized (this.mLock) {
            checkHaveAdapter();
            if (this.mIsLogging) {
                return;
            }
            CronetUrlRequestContextJni.get().startNetLogToDisk(this.mUrlRequestContextAdapter, this, str, z, i);
            this.mIsLogging = true;
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void startThrottle(String[] strArr, int i, long j) {
        synchronized (this.mLock) {
            checkHaveAdapter();
            CronetUrlRequestContextJni.get().startThrottle(this.mUrlRequestContextAdapter, this, strArr, i, j);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void tryStartNetDetect(String[] strArr, int i, int i2) {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().tryStartNetDetect(this.mUrlRequestContextAdapter, this, strArr, i, i2);
        }
    }

    private void onRttObservation(final int i, final long j, final int i2) {
        synchronized (this.mNetworkQualityLock) {
            Iterator<VersionSafeCallbacks.NetworkQualityRttListenerWrapper> it = this.mRttListenerList.iterator();
            while (it.hasNext()) {
                final VersionSafeCallbacks.NetworkQualityRttListenerWrapper next = it.next();
                postObservationTaskToExecutor(next.getExecutor(), new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetUrlRequestContext.3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        next.onRttObservation(i, j, i2);
                    }
                });
            }
        }
    }

    private void onThroughputObservation(final int i, final long j, final int i2) {
        synchronized (this.mNetworkQualityLock) {
            Iterator<VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper> it = this.mThroughputListenerList.iterator();
            while (it.hasNext()) {
                final VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper next = it.next();
                postObservationTaskToExecutor(next.getExecutor(), new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetUrlRequestContext.4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        next.onThroughputObservation(i, j, i2);
                    }
                });
            }
        }
    }

    public String onRequestInterceptorToStart(String str, String[] strArr, String[] strArr2) {
        if (this.mEventListener == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < strArr.length; i += 2) {
            map.put(strArr[i].toLowerCase(Locale.US), strArr[i + 1]);
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr2) {
            arrayList.add(str2);
        }
        return this.mEventListener.onRequestInterceptorToStart(str, map, arrayList);
    }

    @Override // com.ttnet.org.chromium.net.CronetEngine
    public URLConnection openConnection(URL url, Proxy proxy, boolean z) {
        if (proxy.type() == Proxy.Type.DIRECT) {
            String protocol = url.getProtocol();
            if (!"http".equals(protocol) && !"https".equals(protocol)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpected protocol:");
                sb.append(protocol);
                throw new UnsupportedOperationException(StringBuilderCache.release(sb));
            }
            return new CronetHttpURLConnection(url, this, z);
        }
        throw new UnsupportedOperationException();
    }

    public String onResponseInterceptorToStart(String str, String[] strArr, int i) {
        if (this.mEventListener == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < strArr.length; i2 += 2) {
            arrayList.add(new AbstractMap.SimpleImmutableEntry(strArr[i2].toLowerCase(Locale.US), strArr[i2 + 1]));
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ArrayList arrayList2 = new ArrayList();
            if (treeMap.containsKey(entry.getKey())) {
                arrayList2.addAll((Collection) treeMap.get(entry.getKey()));
            }
            arrayList2.add(entry.getValue());
            treeMap.put(entry.getKey(), Collections.unmodifiableList(arrayList2));
        }
        return this.mEventListener.onResponseInterceptorToStart(str, treeMap, i);
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public Map<String, String> ttUrlDispatch(String str, int i, boolean z) throws InterruptedIOException {
        URLDispatch uRLDispatch = new URLDispatch(str);
        synchronized (this.mLock) {
            checkHaveAdapter();
            CronetUrlRequestContextJni.get().ttUrlDispatch(this.mUrlRequestContextAdapter, this, uRLDispatch, str, z);
        }
        uRLDispatch.waitResult(i);
        HashMap map = new HashMap();
        map.put("final_url", uRLDispatch.getFinalUrl());
        map.put("epoch", uRLDispatch.getEpoch());
        map.put("etag", uRLDispatch.getEtag());
        map.put("ttnet_origin_host", uRLDispatch.getTTNetOriginHost());
        return map;
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void ttDnsResolve(String str, int i, String str2, Map<String, String> map) {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().ttDnsResolve(this.mUrlRequestContextAdapter, this, str, i, str2, constructControlHeaders(map));
        }
    }

    private void onUrlDispatchComplete(final URLDispatch uRLDispatch, String str, String str2, String str3, String str4) throws InterruptedException {
        uRLDispatch.setResult(str, str2, str3, str4);
        uRLDispatch.resume(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetUrlRequestContext.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                uRLDispatch.done();
            }
        });
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void addClientOpaqueData(String[] strArr, byte[] bArr, byte[] bArr2, long j, long j2) {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().addClientOpaqueData(this.mUrlRequestContextAdapter, this, strArr, bArr, bArr2, j, j2);
        }
    }

    private void onPacketLossComputed(int i, double d, double d2, double d3, double d4) {
        synchronized (this.mNetworkQualityLock) {
            if (i != 0 && i != 1) {
                String str = LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error protocol from native. Protocol: ");
                sb.append(i);
                Log.e(str, StringBuilderCache.release(sb), new Object[0]);
                return;
            }
            this.mUpstreamPacketLossRate[i] = d;
            this.mUpstreamPacketLossRateVariance[i] = d2;
            this.mDownstreamPacketLossRate[i] = d3;
            this.mDownstreamPacketLossRateVariance[i] = d4;
            TTEventListener tTEventListener = this.mEventListener;
            if (tTEventListener != null) {
                tTEventListener.onPacketLossComputed(i, d, d2, d3, d4);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.impl.CronetEngineBase
    public TTWebsocketConnection createWebsocketConnection(TTWebsocketConnection.Callback callback, Executor executor, List<String> list, Map<String, String> map, Map<String, String> map2, boolean z) {
        return new CronetWebsocketConnection(this, callback, executor, list, map, map2, z);
    }

    private void onStoreIdcChanged(String str, String str2, String str3, String str4, String str5, String str6) {
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onStoreIdcChanged(str, str2, str3, str4, str5, str6);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void enableTTBizHttpDns(boolean z, String str, String str2, String str3, boolean z2, String str4) {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().enableTTBizHttpDns(this.mUrlRequestContextAdapter, this, z, str, str2, str3, z2, str4);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void notifyTNCConfigUpdated(String str, String str2, String str3, String str4, String str5, String str6) {
        synchronized (this.mLock) {
            CronetUrlRequestContextJni.get().parseTNCConfigFromSystemHTTPRequest(this.mUrlRequestContextAdapter, this, str, str2, str3, str4, str5, str6);
        }
    }

    @Override // com.ttnet.org.chromium.net.impl.CronetEngineBase
    public TTNetDiagnosisRequest createNetDiagnosisRequest(TTNetDiagnosisRequest.Callback callback, Executor executor, int i, List<String> list, int i2, int i3, int i4) {
        return new TTCronetNetExpRequest(this, callback, executor, i, list, i2, i3, i4);
    }

    private void onTTDnsResolveResult(String str, String str2, int i, int i2, int i3, String[] strArr, String str3) {
        String str4 = LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onTTDnsResolveResult, uuid: ");
        sb.append(str);
        sb.append(" host: ");
        sb.append(str2);
        sb.append(" ret: ");
        sb.append(i);
        sb.append(" ips: ");
        sb.append(strArr.length);
        Log.d(str4, StringBuilderCache.release(sb), new Object[0]);
        ArrayList arrayList = new ArrayList(strArr.length);
        Collections.addAll(arrayList, strArr);
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onTTDnsResolveResult(str, str2, i, i2, i3, arrayList, str3);
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void setZstdFuncAddr(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) throws Throwable {
        synchronized (this.mLock) {
            try {
                try {
                    checkHaveAdapter();
                    CronetUrlRequestContextJni.get().setZstdFuncAddr(this.mUrlRequestContextAdapter, this, j, j2, j3, j4, j5, j6, j7, j8);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.ExperimentalCronetEngine
    public void updateStoreRegionFromServer(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) throws Throwable {
        synchronized (this.mLock) {
            try {
                try {
                    CronetUrlRequestContextJni.get().updateStoreRegionFromServer(this.mUrlRequestContextAdapter, this, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.impl.CronetEngineBase
    public ExperimentalBidirectionalStream createBidirectionalStream(String str, BidirectionalStream.Callback callback, Executor executor, String str2, List<Map.Entry<String, String>> list, int i, boolean z, Collection<Object> collection, boolean z2, int i2, boolean z3, int i3, long j) throws Throwable {
        long j2 = j;
        if (j2 == -1) {
            j2 = this.mNetworkHandle;
        }
        synchronized (this.mLock) {
            try {
                try {
                    checkHaveAdapter();
                    return new CronetBidirectionalStream(this, str, i, callback, executor, str2, list, z, collection, z2, i2, z3, i3, j2);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.impl.CronetEngineBase
    public TTWebsocketConnection createWebsocketConnection(TTWebsocketConnection.Callback callback, Executor executor, List<String> list, int i, String str, long j, int i2, long j2, String str2, int i3, String str3, Map<String, String> map, Map<String, String> map2, boolean z) {
        return new CronetWebsocketConnection(this, callback, executor, list, i, str, j, i2, j2, str2, i3, str3, map, map2, z);
    }

    @Override // com.ttnet.org.chromium.net.impl.CronetEngineBase
    public UrlRequestBase createRequest(String str, UrlRequest.Callback callback, Executor executor, int i, Collection<Object> collection, boolean z, boolean z2, boolean z3, boolean z4, int i2, boolean z5, int i3, RequestFinishedInfo.Listener listener, int i4, long j) throws Throwable {
        long j2 = j;
        if (j2 == -1) {
            j2 = this.mNetworkHandle;
        }
        synchronized (this.mLock) {
            try {
                try {
                    checkHaveAdapter();
                    return new CronetUrlRequest(this, str, i, callback, executor, collection, z, z2, z3, z4, i2, z5, i3, listener, i4, j2);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    private void onContextInitCompleted(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, String str, String str2) {
        TTCronetInitTimingInfo.sNativeInitTimingJson = str;
        TTCronetInitTimingInfo.sABTest = str2;
        this.mInitCompleted.open();
        TTEventListener tTEventListener = this.mEventListener;
        if (tTEventListener != null) {
            tTEventListener.onContextInitCompleted(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16);
        }
    }

    private void handleApiResult(boolean z, String str, String str2, String str3, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, boolean z2, long j11, long j12, String str4, String str5, String str6, int i, int i2, String str7) {
        TTMonitorProvider tTMonitorProvider = this.mAppMonitorProvider;
        if (tTMonitorProvider != null) {
            tTMonitorProvider.handleApiResult(z, str, str2, str3, j, j2, j3, j4, j5, j6, j7, j8, j9, j10, z2, j11, j12, str4, str5, str6, i, i2, str7);
        }
    }
}
