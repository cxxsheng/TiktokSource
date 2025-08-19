package com.ss.videoarch.strategy.strategy.nodeOptimizer;

import O.O;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.videoarch.strategy.INodeListener;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.dataCenter.strategyData.BaseTableOperate;
import com.ss.videoarch.strategy.dataCenter.strategyData.NodeTableOperate;
import com.ss.videoarch.strategy.dataCenter.strategyData.StrategySQLMonitorLog;
import com.ss.videoarch.strategy.dataCenter.strategyData.model.NodeCacheInfos;
import com.ss.videoarch.strategy.log.strategyMonitor.BaseLogInfo;
import com.ss.videoarch.strategy.log.strategyMonitor.BaseStrategyMonitor;
import com.ss.videoarch.strategy.network.LSNetworkManager;
import com.ss.videoarch.strategy.network.NetworkMonitorLoader;
import com.ss.videoarch.strategy.network.VeLSNetworkManagerImpl;
import com.ss.videoarch.strategy.strategy.networkStrategy.NetworkProber;
import com.ss.videoarch.strategy.strategy.smartStrategy.PredictFirstPlayTime;
import com.ss.videoarch.strategy.strategy.smartStrategy.TopNHostStrategy;
import com.ss.videoarch.strategy.utils.smartStrategy.PitayaWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class DnsOptimizer {
    public static volatile DnsOptimizer sInstance;
    public final int IPV6_PROBE_SUCCESS;
    public boolean mCompleteFirstLocalDns;
    public volatile OnParseDnsCompletionListener mCompletionListener;
    public long mCurLoopStartDnsTS;
    public int mCurrentNetworkType;
    public long mDelayUpdateTime;
    public DnsErrorMonitorLog mDnsErrorMonitor;
    public Set<String> mDoLocalDnsHosts;
    public long mDoPreDnsStartTime;
    public Map<String, Integer> mDomainParseType;
    public int mEnablePersistenceSave;
    public boolean mEnableTfoPreconnect;
    public int mFirstResponseCost;
    public Handler mHandler;
    public Handler mHandlerOfListener;
    public boolean mHasLocalDNSTimeout;
    public boolean mHasParseIpv6Address;
    public boolean mHasResetDNSResults;
    public int mHasResolvedCount;
    public boolean mHasSendFirstRequest;
    public int mHasSendToResolveCount;
    public boolean mHasUdpProbe;
    public Set<String> mHosts;
    public int mIPV6ProbeResult;
    public final List<ResolveTask> mInFlightTasks;
    public boolean mIsAlreadyDidOnMessage;
    public boolean mIsGetHotDomainsSuccess;
    public final ThreadPoolExecutor mListenThreadPool;
    public ReentrantLock mLock = new ReentrantLock();
    public NodeOptimizeLoopMonitorLog mLoopMonitor;
    public INodeListener mNodeListener;
    public int mPreDnsHasResolvedCount;
    public int mPreDnsHostCount;
    public NodeOptimizePreDnsMonitorLog mPreDnsMonitor;
    public Set<String> mPreHosts;
    public volatile OnDoPreconnectListener mPreconnListener;
    public final List<String> mPreconnResults;
    public int mPreconnectFlag;
    public String mRequestDomain;
    public long mRequestTimeOut;
    public int mResponseCost;
    public int mResponseStatusCode;
    public boolean mRetryFailStopSchedule;
    public boolean mRunning;
    public NodeOptimizeServiceMonitorLog mServiceMonitor;
    public boolean mTheFirstIntoUpdate;
    public final ThreadPoolExecutor mThreadPool;
    public int mUDPProbeResult;
    public boolean updateNodeCacheInfos;
    public static final Map<String, OptRecord> mOptResults = new ConcurrentHashMap();
    public static List<String> mHttpDnsDomainList = new ArrayList();
    public static HashMap<String, JSONObject> mNodeCacheInfos = new HashMap<>();

    public interface OnDoPreconnectListener {
        void onReadyDoPreConnect(String str, String str2);
    }

    public interface OnParseDnsCompletionListener {
        void onParseDnsComplete(String str);
    }

    public interface OnParseIPV6AddressListener {
        int onParseIPV6Address(String str);
    }

    private String addGetDomainInfosRequest() {
        return "\n    \"GetDomainInfosRequest\":{\n        \"Enabled\":true\n     }\n";
    }

    private native String nativeGetNodeOptimizerInfoByHostList(List<String> list);

    private native String nativeGetNodeOptimizerInfos(String str);

    private native String nativeGetPreferedIP(String str);

    private native void nativeResolveLocalDns(Set<String> set);

    public native void nativeStartIPRace(String str);

    public int getPreConnectFlag() {
        return this.mPreconnectFlag;
    }

    public static DnsOptimizer inst() {
        if (sInstance == null) {
            synchronized (DnsOptimizer.class) {
                if (sInstance == null) {
                    sInstance = new DnsOptimizer();
                }
            }
        }
        return sInstance;
    }

    public void stop() {
        if (!this.mRunning) {
            return;
        }
        this.mNodeListener = null;
        this.mInFlightTasks.clear();
        mOptResults.clear();
        this.mRunning = false;
    }

    public static class DnsListenThreadFactory implements ThreadFactory {
        public final String mPrefix;
        public final ThreadGroup mThreadGroup;
        public final AtomicInteger mThreadNumber;

        public DnsListenThreadFactory() {
            ThreadGroup threadGroup;
            this.mThreadNumber = new AtomicInteger(1);
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
            }
            this.mThreadGroup = threadGroup;
            this.mPrefix = "dns-optimizer-listen-";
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

    public static class DnsOptThreadFactory implements ThreadFactory {
        public final String mPrefix;
        public final ThreadGroup mThreadGroup;
        public final AtomicInteger mThreadNumber;

        public DnsOptThreadFactory() {
            ThreadGroup threadGroup;
            this.mThreadNumber = new AtomicInteger(1);
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
            }
            this.mThreadGroup = threadGroup;
            this.mPrefix = "dns-optimizer-";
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

    private boolean shouldResponseIpv6() {
        int i;
        if (!shouldRequestIpv6() || (i = this.mCurrentNetworkType) == 0 || i == -1) {
            return false;
        }
        if (i == 4) {
            if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mForbidUseIpv6InWiFi == 1) {
                return false;
            }
        } else if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mForbidUseIpv6InWWAN == 1) {
            return false;
        }
        return true;
    }

    public void resetResolveResults() {
        Set<String> set = this.mHosts;
        if (set != null && set.size() != 0) {
            Iterator<String> it = this.mHosts.iterator();
            while (it.hasNext()) {
                OptRecord optRecord = mOptResults.get(it.next());
                if (optRecord != null) {
                    optRecord.setRemoteLocalDnsResult(null);
                    optRecord.setLocalDnsResult(null);
                    optRecord.setHttpDnsResult(null);
                }
            }
            return;
        }
        mOptResults.clear();
    }

    public boolean shouldRequestIpv6() {
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableIPv6ProbeLoop == 1) {
            if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUseIpv6 != 1 || LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableIPV6Probe != 1 || this.mIPV6ProbeResult != 0) {
                return false;
            }
            return true;
        }
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUseIpv6 != 1) {
            return false;
        }
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableIPV6Probe != 0 && this.mIPV6ProbeResult != 0) {
            return false;
        }
        return true;
    }

    public DnsOptimizer() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DnsOptimizer_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mInFlightTasks = new LinkedList();
        this.mPreconnResults = new ArrayList();
        this.updateNodeCacheInfos = false;
        this.mRunning = false;
        this.mCompleteFirstLocalDns = false;
        this.mPreDnsHasResolvedCount = 0;
        this.mPreDnsHostCount = 0;
        this.mHasResolvedCount = 0;
        this.mHasSendToResolveCount = 0;
        this.mEnableTfoPreconnect = false;
        this.mPreconnectFlag = -1;
        this.mTheFirstIntoUpdate = false;
        this.mIsGetHotDomainsSuccess = true;
        this.mDelayUpdateTime = 0L;
        this.mEnablePersistenceSave = -1;
        this.mHasParseIpv6Address = false;
        this.mIPV6ProbeResult = -1;
        this.IPV6_PROBE_SUCCESS = 0;
        this.mHasUdpProbe = false;
        this.mUDPProbeResult = -1;
        this.mHasLocalDNSTimeout = false;
        this.mHasSendFirstRequest = false;
        this.mFirstResponseCost = -1;
        this.mResponseCost = -1;
        this.mResponseStatusCode = -1;
        this.mHasResetDNSResults = false;
        this.mRetryFailStopSchedule = false;
        this.mCurLoopStartDnsTS = 0L;
        this.mDoPreDnsStartTime = 0L;
        this.mCurrentNetworkType = NetworkMonitorLoader.inst().getNetworkType();
        this.mIsAlreadyDidOnMessage = true;
        this.mRequestTimeOut = 0L;
        this.mRequestDomain = "none";
        ThreadPoolExecutor threadPoolExecutorCustomThreadPool = LSNetworkManager.inst().customThreadPool();
        if (threadPoolExecutorCustomThreadPool == null) {
            TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(1, 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DnsOptThreadFactory());
            this.mThreadPool = transmitThreadPoolExecutor;
            if (LSSettings.inst().mEnableThreadTimeOut == 1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
            }
        } else {
            this.mThreadPool = threadPoolExecutorCustomThreadPool;
        }
        TransmitThreadPoolExecutor transmitThreadPoolExecutor2 = new TransmitThreadPoolExecutor(2, 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DnsListenThreadFactory());
        this.mListenThreadPool = transmitThreadPoolExecutor2;
        if (LSSettings.inst().mEnableThreadTimeOut == 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor2, true);
        }
        this.mLoopMonitor = new NodeOptimizeLoopMonitorLog();
        this.mServiceMonitor = new NodeOptimizeServiceMonitorLog();
        this.mDnsErrorMonitor = new DnsErrorMonitorLog();
        this.mPreDnsMonitor = new NodeOptimizePreDnsMonitorLog();
        if (LSSettings.inst().mGetHotDomains == 1) {
            this.mIsGetHotDomainsSuccess = false;
        }
    }

    public void setDoPreconnListener(OnDoPreconnectListener onDoPreconnectListener) {
        this.mPreconnListener = onDoPreconnectListener;
    }

    public void setHandler(Handler handler) {
        this.mHandler = handler;
    }

    public void setOnParseDnsCompletionListener(OnParseDnsCompletionListener onParseDnsCompletionListener) {
        this.mCompletionListener = onParseDnsCompletionListener;
    }

    private void doForceLocalDnsByHostList(final List<String> list) {
        this.mHandler.post(new Runnable() { // from class: com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                List list2 = list;
                if (list2 != null && list2.size() > 0) {
                    for (int i = 0; i < list.size(); i++) {
                        String str = (String) list.get(i);
                        Map<String, OptRecord> map = DnsOptimizer.mOptResults;
                        final OptRecord optRecord = map.get(str);
                        if (optRecord == null) {
                            optRecord = new OptRecord(str, 0);
                            map.put(str, optRecord);
                        }
                        final ResolveTask resolveTask = new ResolveTask(optRecord.host);
                        DnsOptimizer.this.mThreadPool.submit(new Runnable() { // from class: com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.2.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                List<String> listDoLocalResolveTask = resolveTask.doLocalResolveTask();
                                if (listDoLocalResolveTask != null && listDoLocalResolveTask.size() > 0) {
                                    if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUseNewOptRecordStruct == 1) {
                                        optRecord.setDnsResult(listDoLocalResolveTask, 3, DnsOptimizer.this.mCurrentNetworkType);
                                    }
                                    optRecord.setLocalDnsResult(listDoLocalResolveTask);
                                }
                            }
                        });
                    }
                }
            }
        });
    }

    public void startIPRace(final String str) {
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableIpRace != 1 || TextUtils.isEmpty(str)) {
            return;
        }
        this.mThreadPool.execute(new Runnable() { // from class: com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DnsOptimizer.this.nativeStartIPRace(str);
            }
        });
    }

    public void updateBlackIP(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("host") && jSONObject.has("ip")) {
                String strOptString = jSONObject.optString("host");
                String strOptString2 = jSONObject.optString("ip");
                OptRecord optRecord = mOptResults.get(strOptString);
                if (optRecord != null && strOptString2 != null) {
                    optRecord.updateBlackIPList(strOptString2);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.DnsOptimizer", "updateBlackIP", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void _doPreDnsOperate(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        this.mPreDnsHasResolvedCount = 0;
        this.mDoPreDnsStartTime = System.currentTimeMillis();
        if (jSONObject != null && jSONObject.has("host_name") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("host_name")) != null && jSONArrayOptJSONArray.length() > 0) {
            this.mPreDnsHostCount = jSONArrayOptJSONArray.length();
            this.mPreHosts = new HashSet();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                this.mPreHosts.add(strOptString);
                Map<String, OptRecord> map = mOptResults;
                final OptRecord optRecord = map.get(strOptString);
                if (optRecord == null) {
                    optRecord = new OptRecord(strOptString, 0);
                }
                map.put(strOptString, optRecord);
                final ResolveTask resolveTask = new ResolveTask(optRecord.host);
                this.mThreadPool.submit(new Runnable() { // from class: com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        List<String> listDoLocalResolveTask = resolveTask.doLocalResolveTask();
                        if (listDoLocalResolveTask != null && listDoLocalResolveTask.size() > 0) {
                            if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUseNewOptRecordStruct == 1) {
                                optRecord.setDnsResult(listDoLocalResolveTask, 3, DnsOptimizer.this.mCurrentNetworkType);
                            }
                            optRecord.setLocalDnsResult(listDoLocalResolveTask);
                        }
                        DnsOptimizer dnsOptimizer = DnsOptimizer.this;
                        int i2 = dnsOptimizer.mPreDnsHasResolvedCount + 1;
                        dnsOptimizer.mPreDnsHasResolvedCount = i2;
                        if (i2 == dnsOptimizer.mPreDnsHostCount) {
                            NodeOptimizePreDnsMonitorLog nodeOptimizePreDnsMonitorLog = dnsOptimizer.mPreDnsMonitor;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            DnsOptimizer dnsOptimizer2 = DnsOptimizer.this;
                            nodeOptimizePreDnsMonitorLog.mPreDnsCost = jCurrentTimeMillis - dnsOptimizer2.mDoPreDnsStartTime;
                            NodeOptimizePreDnsMonitorLog nodeOptimizePreDnsMonitorLog2 = dnsOptimizer2.mPreDnsMonitor;
                            nodeOptimizePreDnsMonitorLog2.mEnableTopN = 1;
                            nodeOptimizePreDnsMonitorLog2.mPreDnsHostSet = dnsOptimizer2.mPreHosts;
                            nodeOptimizePreDnsMonitorLog2.uploadMonitorLog();
                        }
                    }
                });
            }
            Iterator<String> it = this.mPreHosts.iterator();
            while (it.hasNext()) {
                startIPRace(it.next());
            }
        }
    }

    public JSONObject _getNodeOptimizerInfoByHostList(JSONArray jSONArray) throws JSONException {
        String str;
        String strLookup = null;
        if (jSONArray == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            OptRecord optRecord = mOptResults.get(strOptString);
            if (optRecord != null) {
                if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUseNewOptRecordStruct == 1) {
                    strLookup = optRecord.newLookUp(shouldRequestIpv6(), this.mCurrentNetworkType, -1);
                } else {
                    strLookup = optRecord.lookup(shouldRequestIpv6(), -1);
                }
                if (strLookup == null) {
                    arrayList.add(strOptString);
                }
            } else {
                arrayList.add(strOptString);
            }
            if (strLookup != null) {
                str = strLookup;
            } else {
                str = "none";
            }
            try {
                jSONObject.put(strOptString, str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.DnsOptimizer", "_getNodeOptimizerInfoByHostList", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            startIPRace(strOptString);
        }
        if (arrayList.size() > 0) {
            doForceLocalDnsByHostList(arrayList);
        }
        this.mServiceMonitor.mForceLocalDnsList = arrayList;
        return jSONObject;
    }

    public JSONObject addBasicMetrics(JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        try {
            jSONObject.put("StartStrategySDKCost", BaseLogInfo.inst().mSDKStartCostTime);
            jSONObject.put("LSSResponseCost", this.mResponseCost);
            jSONObject.put("FirstResponseCost", this.mFirstResponseCost);
            jSONObject.put("LSSResponseStatusCode", this.mResponseStatusCode);
            if (!this.mRunning && !LSSettings.inst().mEnableSelectNode) {
                jSONObject.put("HasSendFirstRequest", this.mHasSendFirstRequest);
                jSONObject.put("IsRemoteSorted", LSSettings.inst().mEnableSelectNode);
            }
            jSONObject.put("RequestId", LSSettings.inst().mRequestId);
            if (LSSettings.inst().mClientInfos == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LSSettings.inst().mClientInfos);
            }
            jSONObject.put("ClientInfo", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.DnsOptimizer", "addBasicMetrics", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public void doPreDnsOperate(JSONObject jSONObject) {
        if (LSSettings.inst().mEnableNativeDns == 1) {
            if (jSONObject != null && jSONObject.has("host_name")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("host_name");
                HashSet hashSet = new HashSet();
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        hashSet.add(jSONArrayOptJSONArray.optString(i));
                    }
                }
                if (!hashSet.isEmpty()) {
                    nativeResolveLocalDns(hashSet);
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        startIPRace((String) it.next());
                    }
                    return;
                }
                return;
            }
            return;
        }
        _doPreDnsOperate(jSONObject);
    }

    public JSONObject getNodeOptimizerInfoByHostList(JSONArray jSONArray) {
        if (LSSettings.inst().mEnableNativeDns == 1) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.optString(i));
            }
            String strNativeGetNodeOptimizerInfoByHostList = nativeGetNodeOptimizerInfoByHostList(arrayList);
            try {
                if (TextUtils.isEmpty(strNativeGetNodeOptimizerInfoByHostList)) {
                    return null;
                }
                return new JSONObject(strNativeGetNodeOptimizerInfoByHostList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.DnsOptimizer", "getNodeOptimizerInfoByHostList", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return _getNodeOptimizerInfoByHostList(jSONArray);
    }

    private void SortHosts(List<String> list) throws NumberFormatException {
        int i;
        String uidFeatureByKey = LSSettings.inst().getUidFeatureByKey("push_day_7d", "AnchorFeatureParam");
        if (uidFeatureByKey == null) {
            return;
        }
        int i2 = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mPreferParsingPushNodeByPushDaysIn7Days;
        int i3 = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mPreferParsingPullNodeByPushDaysIn7Days;
        try {
            i = Integer.parseInt(uidFeatureByKey);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.DnsOptimizer", "SortHosts", "java/lang/NumberFormatException", ProfileManager.VERSION);
            System.out.println(O.C("Failed to parse integer: ", e.getMessage()));
            i = -1;
        }
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnablePreferParsingPushNode == 1 && i >= i2) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (String str : list) {
                if (str.startsWith("push")) {
                    arrayList2.add(str);
                } else {
                    arrayList.add(str);
                }
            }
            arrayList2.addAll(arrayList);
            list = arrayList2;
        }
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnablePreferParsingPullNode == 1 && i < i3) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (String str2 : list) {
                if (str2.startsWith("push")) {
                    arrayList4.add(str2);
                } else {
                    arrayList3.add(str2);
                }
            }
            arrayList3.addAll(arrayList4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String addHttpDnsRequest(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r5 = 0
            java.lang.String r3 = "\""
            if (r7 != 0) goto L72
            java.lang.String r0 = "\"HTTPDNSRequest\":{\"Enabled\":true,\"DomainNames\":["
            r2.append(r0)
            java.util.concurrent.locks.ReentrantLock r0 = r6.mLock
            r0.lock()
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.List<java.lang.String> r0 = com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.mHttpDnsDomainList
            r1.<init>(r0)
            java.util.concurrent.locks.ReentrantLock r0 = r6.mLock
            r0.unlock()
            java.util.Iterator r4 = r1.iterator()
        L24:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r1 = r4.next()
            java.lang.String r1 = (java.lang.String) r1
            if (r5 == 0) goto L37
            java.lang.String r0 = ","
            r2.append(r0)
        L37:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L51
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r2.append(r0)
        L51:
            int r5 = r5 + 1
            goto L24
        L54:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "],\"IsNeedIPV6\":"
            r1.append(r0)
            boolean r0 = r6.shouldRequestIpv6()
            r1.append(r0)
            java.lang.String r0 = "}"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.append(r0)
            goto Le1
        L72:
            java.util.Map<java.lang.String, com.ss.videoarch.strategy.strategy.nodeOptimizer.OptRecord> r1 = com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.mOptResults
            java.lang.Object r0 = r1.get(r7)
            if (r0 == 0) goto Le1
            java.lang.Object r0 = r1.get(r7)
            com.ss.videoarch.strategy.strategy.nodeOptimizer.OptRecord r0 = (com.ss.videoarch.strategy.strategy.nodeOptimizer.OptRecord) r0
            int r0 = r0.parseType
            r4 = 1
            if (r0 != r4) goto Le1
            com.ss.videoarch.strategy.dataCenter.config.LSSettings r0 = com.ss.videoarch.strategy.dataCenter.config.LSSettings.inst()
            com.ss.videoarch.strategy.dataCenter.config.model.CommonConfigInfo r0 = r0.mCommonConfigInfo
            com.ss.videoarch.strategy.dataCenter.config.model.settingsmodel.LSStrategySDKSettings r0 = r0.mLSStrategySDKSettings
            int r1 = r0.mEnableDomainType
            r0 = 2
            if (r1 == r0) goto Lac
            r0 = 4
            java.lang.String r1 = r7.substring(r5, r0)
            com.ss.videoarch.strategy.dataCenter.config.LSSettings r0 = com.ss.videoarch.strategy.dataCenter.config.LSSettings.inst()
            com.ss.videoarch.strategy.dataCenter.config.model.CommonConfigInfo r0 = r0.mCommonConfigInfo
            com.ss.videoarch.strategy.dataCenter.config.model.settingsmodel.LSStrategySDKSettings r0 = r0.mLSStrategySDKSettings
            int r0 = r0.mEnableDomainType
            if (r0 != r4) goto Le6
            java.lang.String r0 = "pull"
        La6:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto Le1
        Lac:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "\"HTTPDNSRequest\":{\"Enabled\":true,\"IsNeedIPV6\":"
            r1.append(r0)
            boolean r0 = r6.shouldRequestIpv6()
            r1.append(r0)
            java.lang.String r0 = ",\"DomainNames\":["
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.append(r0)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r7)
            r0.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r2.append(r0)
            java.lang.String r0 = "]}"
            r2.append(r0)
        Le1:
            java.lang.String r0 = r2.toString()
            return r0
        Le6:
            java.lang.String r0 = "push"
            goto La6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.addHttpDnsRequest(java.lang.String):java.lang.String");
    }

    public JSONObject sendDnsRequestByHost(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObjectSendDnsRequestByHosts = VeLSNetworkManagerImpl.getInstance().sendDnsRequestByHosts(Collections.singletonList(str));
            if (jSONObjectSendDnsRequestByHosts == null) {
                return jSONObject;
            }
            if (jSONObjectSendDnsRequestByHosts.has("ResponseMetadata") && (jSONObjectOptJSONObject2 = jSONObjectSendDnsRequestByHosts.optJSONObject("ResponseMetadata")) != null && jSONObjectOptJSONObject2.has("RequestId")) {
                jSONObject.put("RequestId", jSONObjectOptJSONObject2.optString("RequestId"));
            }
            if (jSONObjectSendDnsRequestByHosts.has("Result") && (jSONObjectOptJSONObject = jSONObjectSendDnsRequestByHosts.optJSONObject("Result")) != null && jSONObjectOptJSONObject.has("NodeInfos")) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("NodeInfos");
                if (jSONObjectOptJSONObject3 != null && jSONObjectOptJSONObject3.has(str)) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObjectOptJSONObject3, str);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        if (jSONObject2 != null && jSONObject2.has("IP")) {
                            jSONArray2.put(jSONObject2.optString("IP"));
                        }
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("http_dns", jSONArray2);
                    jSONObject.put("EvaluatorSymbol", jSONObject3);
                }
                jSONObject.put("LSSResponseCost", (int) (System.currentTimeMillis() - jCurrentTimeMillis));
                return jSONObject;
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.DnsOptimizer", "sendDnsRequestByHost", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    private String addSelectNodeRequest(String str) {
        OptRecord optRecord;
        List<String> localDnsResult;
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            Set<String> set = this.mDoLocalDnsHosts;
            if (set != null && set.size() != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("\"SelectNodeRequest\":{\"Enabled\":true,\"IsNeedIPV6\":");
                sb2.append(shouldRequestIpv6());
                sb2.append(",\"IPs\":{");
                sb.append(StringBuilderCache.release(sb2));
                int i = 0;
                for (String str2 : this.mDoLocalDnsHosts) {
                    Map<String, OptRecord> map = mOptResults;
                    if (map != null && map.containsKey(str2) && (optRecord = map.get(str2)) != null && (localDnsResult = optRecord.getLocalDnsResult()) != null && localDnsResult.size() != 0) {
                        if (i != 0) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("\"");
                        sb3.append(optRecord.host);
                        sb3.append("\":[");
                        sb.append(StringBuilderCache.release(sb3));
                        for (int i2 = 0; i2 < localDnsResult.size(); i2++) {
                            if (i2 != 0) {
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("\"");
                            sb4.append(localDnsResult.get(i2));
                            sb4.append("\"");
                            sb.append(StringBuilderCache.release(sb4));
                        }
                        sb.append("]");
                        i++;
                    }
                }
                sb.append("}}");
            }
        } else {
            Map<String, OptRecord> map2 = mOptResults;
            if (map2 != null && map2.size() != 0) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("\"SelectNodeRequest\":{\"Enabled\":true,\"IsNeedIPV6\":");
                sb5.append(shouldRequestIpv6());
                sb5.append(",\"IPs\":{");
                sb.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("\"");
                sb6.append(str);
                sb6.append("\":[");
                sb.append(StringBuilderCache.release(sb6));
                OptRecord optRecord2 = map2.get(str);
                List<String> arrayList = new ArrayList<>();
                if ((optRecord2 == null || (arrayList = optRecord2.getLocalDnsResult()) != null) && arrayList.size() != 0) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (i3 != 0) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("\"");
                        sb7.append(arrayList.get(i3));
                        sb7.append("\"");
                        sb.append(StringBuilderCache.release(sb7));
                    }
                }
                sb.append("]}}");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r26v0, types: [com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.ss.videoarch.strategy.strategy.nodeOptimizer.OptRecord, java.lang.Object] */
    public void updateDnsResult(String str) {
        boolean z;
        long j;
        Set set;
        long j2;
        ?? optRecord;
        boolean z2;
        long j3;
        String strLookup;
        boolean z3 = false;
        ?? r1 = 1;
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mPerfOptNotExeFunc == 1) {
            z = true;
        } else {
            z = false;
        }
        this.mRunning = true;
        String strValueOf = String.valueOf(this.mCurrentNetworkType);
        if (this.mHosts == null || !this.mTheFirstIntoUpdate) {
            this.mHosts = LSSettings.inst().getDomainInfos();
            this.mDomainParseType = LSSettings.inst().getmDomainParseType();
            if (!z && LSSettings.inst().mPersistenceConfigInfo.mEnable == 1 && LSSettings.inst().mPersistenceConfigInfo.mNodeTableEnable == 1) {
                Set<String> set2 = this.mHosts;
                if (set2 != null && set2.size() != 0) {
                    NodeTableOperate.insertDomain(this.mHosts);
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Set<String> allDomain = NodeTableOperate.getAllDomain();
                    this.mHosts = allDomain;
                    StrategySQLMonitorLog strategySQLMonitorLog = NodeTableOperate.mNodeStrategySQLMonitor;
                    String str2 = NodeTableOperate.TABLE_NAME_NODE;
                    String str3 = BaseStrategyMonitor.MONITOR_QUERY_OPERATE;
                    if (allDomain.size() != 0) {
                        j = 1;
                    } else {
                        j = 0;
                    }
                    strategySQLMonitorLog.updateMonitorLogInfo(str2, str3, "DnsOptimizer", j, jCurrentTimeMillis, "Query domain");
                    NodeTableOperate.mNodeStrategySQLMonitor.uploadMonitorLog();
                }
            }
            this.mDoLocalDnsHosts = this.mHosts;
        }
        Set<String> set3 = this.mHosts;
        if (set3 != null && set3.size() != 0) {
            HashSet hashSet = new HashSet();
            if (str == null) {
                set = this.mHosts;
            } else {
                hashSet.add(str);
                set = hashSet;
            }
            if (LSSettings.inst().mGetHotDomains == 1) {
                set.addAll(LSSettings.inst().getNodeInfosDomain());
            }
            ArrayList arrayList = new ArrayList(set);
            if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnablePreferParsingPushNode == 1) {
                SortHosts(arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str4 = (String) it.next();
                OptRecord optRecord2 = mOptResults.get(str4);
                if (optRecord2 == null) {
                    if (this.mDomainParseType.get(str4) != null) {
                        optRecord = new OptRecord(str4, this.mDomainParseType.get(str4).intValue());
                    } else {
                        optRecord = new OptRecord(str4, z3 ? 1 : 0);
                    }
                } else {
                    optRecord = optRecord2;
                    if (this.mDomainParseType.get(str4) != null) {
                        optRecord2.setParseType(this.mDomainParseType.get(str4).intValue());
                        optRecord = optRecord2;
                    }
                }
                JSONArray nodeInfosByIP = LSSettings.inst().getNodeInfosByIP(str4);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mCheckIPValid == r1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (nodeInfosByIP != null) {
                    int i = 0;
                    while (i < nodeInfosByIP.length()) {
                        JSONObject jSONObjectOptJSONObject = nodeInfosByIP.optJSONObject(i);
                        if (jSONObjectOptJSONObject.has("IP")) {
                            String strOptString = jSONObjectOptJSONObject.optString("IP");
                            if ((!z2 || OptRecord.isValidIpv4Addr(strOptString, z3) || OptRecord.isValidIpv6Addr(strOptString, z3)) && jSONObjectOptJSONObject.has("DomainParseType")) {
                                if (jSONObjectOptJSONObject.optInt("DomainParseType") == 0) {
                                    arrayList4.add(strOptString);
                                } else {
                                    arrayList3.add(strOptString);
                                }
                            }
                        }
                        i++;
                        z3 = false;
                    }
                }
                if (arrayList3.size() > 0) {
                    if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUseNewOptRecordStruct == r1) {
                        optRecord.setDnsResult(arrayList3, r1, this.mCurrentNetworkType);
                    }
                    optRecord.setHttpDnsResult(arrayList3);
                }
                if (arrayList4.size() > 0) {
                    if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUseNewOptRecordStruct == r1) {
                        optRecord.setDnsResult(arrayList4, 2, this.mCurrentNetworkType);
                    }
                    optRecord.setRemoteLocalDnsResult(arrayList4);
                }
                optRecord.setSymbol(LSSettings.inst().mSymbol);
                if (!this.mIsAlreadyDidOnMessage && !this.mRequestDomain.equals("none") && TextUtils.equals(optRecord.host, this.mRequestDomain) && !optRecord.getAllResolveResults().isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject = new JSONObject().put("host", str4);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.DnsOptimizer", "updateDnsResult", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    final JSONObject nodeOptimizerInfos = getNodeOptimizerInfos(jSONObject, null);
                    Handler handler = this.mHandlerOfListener;
                    if (handler != null) {
                        QmiHandler.removeCallbacksAndMessages2(handler, null);
                        this.mHandlerOfListener.post(new Runnable() { // from class: com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.5
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                ThreadMethodProxy.quit(Looper.myLooper());
                                INodeListener iNodeListener = DnsOptimizer.this.mNodeListener;
                                if (iNodeListener != null) {
                                    iNodeListener.onMessage(nodeOptimizerInfos);
                                    DnsOptimizer dnsOptimizer = DnsOptimizer.this;
                                    dnsOptimizer.mRequestDomain = "none";
                                    dnsOptimizer.mIsAlreadyDidOnMessage = true;
                                }
                            }
                        });
                    }
                }
                mOptResults.put(str4, optRecord);
                if (LSSettings.inst().mEnableOpenPreconnect == r1) {
                    if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUseNewOptRecordStruct == r1) {
                        strLookup = optRecord.newLookUp(shouldRequestIpv6(), Integer.valueOf(strValueOf).intValue(), -1);
                    } else {
                        strLookup = optRecord.lookup(shouldRequestIpv6(), -1);
                    }
                    if (!TextUtils.isEmpty(strLookup) && this.mPreconnListener != null) {
                        this.mPreconnListener.onReadyDoPreConnect(str4, strLookup);
                    }
                }
                if (!z && LSSettings.inst().mPersistenceConfigInfo.mEnable == r1 && LSSettings.inst().mPersistenceConfigInfo.mNodeTableEnable == r1) {
                    if (!this.updateNodeCacheInfos) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        mNodeCacheInfos = NodeTableOperate.getAllData(null, null, null, null, null);
                        this.updateNodeCacheInfos = r1;
                        StrategySQLMonitorLog strategySQLMonitorLog2 = NodeTableOperate.mNodeStrategySQLMonitor;
                        String str5 = NodeTableOperate.TABLE_NAME_NODE;
                        String str6 = BaseStrategyMonitor.MONITOR_QUERY_OPERATE;
                        if (mNodeCacheInfos.size() > 0) {
                            j3 = 1;
                        } else {
                            j3 = 0;
                        }
                        strategySQLMonitorLog2.updateMonitorLogInfo(str5, str6, "DnsOptimizer", j3, jCurrentTimeMillis2, "Query all data");
                        NodeTableOperate.mNodeStrategySQLMonitor.uploadMonitorLog();
                    }
                    String string = optRecord.getAllResolveResults().toString();
                    String currentTimeFormat = BaseTableOperate.getCurrentTimeFormat();
                    JSONObject jSONObject2 = new JSONObject();
                    NodeCacheInfos nodeCacheInfos = new NodeCacheInfos();
                    if (string.length() > 2) {
                        nodeCacheInfos.mNodeIps = string.substring(1, string.length() - 1);
                        nodeCacheInfos.mNodeDomain = str4;
                        nodeCacheInfos.mNodeNetworkType = strValueOf;
                        nodeCacheInfos.mUpdateTime = currentTimeFormat;
                        if (mNodeCacheInfos.containsKey(str4)) {
                            jSONObject2 = mNodeCacheInfos.get(str4);
                        }
                        try {
                            jSONObject2.put(nodeCacheInfos.mNodeNetworkType, nodeCacheInfos);
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.vid8.str.str.nodeOptimizer.DnsOptimizer", "updateDnsResult", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        mNodeCacheInfos.put(str4, jSONObject2);
                        arrayList2.add(nodeCacheInfos);
                    }
                }
                z3 = false;
                r1 = 1;
            }
            if (!z) {
                NetworkProber.inst().initUdpProbe();
                if (LSSettings.inst().mPersistenceConfigInfo.mEnable == r1 && LSSettings.inst().mPersistenceConfigInfo.mNodeTableEnable == r1 && arrayList2.size() != 0 && LSSettings.inst().mPersistenceConfigInfo.mNodeUpdateLimit != 0 && LiveStrategyManager.inst().mReceiveMessage % LSSettings.inst().mPersistenceConfigInfo.mNodeUpdateLimit == 0) {
                    NodeTableOperate.mNodeStrategySQLMonitor.updateMonitorLogInfo(NodeTableOperate.TABLE_NAME_NODE, BaseStrategyMonitor.MONITOR_UPDATE_OPERATE, "DnsOptimizer", NodeTableOperate.replaceAllRecord(arrayList2), System.currentTimeMillis(), "Update ip result");
                    NodeTableOperate.mNodeStrategySQLMonitor.uploadMonitorLog();
                }
            }
            if (!this.mTheFirstIntoUpdate) {
                boolean z4 = true;
                if (this.mIsGetHotDomainsSuccess) {
                    this.mTheFirstIntoUpdate = r1;
                }
                this.mIsGetHotDomainsSuccess = r1;
                if (!z) {
                    if (PredictFirstPlayTime.inst().mIsFirst && LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUsePTY == r1 && PitayaWrapper.inst().getPtyInitResult()) {
                        PredictFirstPlayTime.inst().mIsFirst = false;
                    } else {
                        z4 = false;
                    }
                    JSONObject jSONObjectRunStrategy = PredictFirstPlayTime.inst().runStrategy();
                    PredictFirstPlayTime.inst().uploadPredictValue(jSONObjectRunStrategy);
                    if (z4) {
                        PredictFirstPlayTime.inst().saveDataToDB(-1L);
                    }
                    if (jSONObjectRunStrategy != null && jSONObjectRunStrategy.optInt("result", -1) != -1) {
                        j2 = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mDelayTimeForFirstDns;
                    } else {
                        j2 = 0;
                    }
                    this.mHandler.postDelayed(new Runnable() { // from class: com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            DnsOptimizer dnsOptimizer = DnsOptimizer.this;
                            dnsOptimizer.startLocalDns(dnsOptimizer.mCompletionListener, null);
                        }
                    }, j2);
                    return;
                }
                this.mHandler.postDelayed(new Runnable() { // from class: com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        DnsOptimizer dnsOptimizer = DnsOptimizer.this;
                        dnsOptimizer.startLocalDns(dnsOptimizer.mCompletionListener, null);
                    }
                }, LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mFirstDnsDelay * 1000);
                return;
            }
            return;
        }
        mOptResults.clear();
    }

    public int getIntValue(int i, int i2) {
        if (i != 0) {
            if (i != 1) {
                return i2;
            }
            return this.mUDPProbeResult;
        }
        return this.mIPV6ProbeResult;
    }

    public void startLocalDns(OnParseDnsCompletionListener onParseDnsCompletionListener, String str) {
        Set<String> set;
        if (LSSettings.inst().mEnableNativeDns == 1) {
            if (onParseDnsCompletionListener != null && (set = this.mHosts) != null) {
                nativeResolveLocalDns(set);
                onParseDnsCompletionListener.onParseDnsComplete(str);
                this.mCompleteFirstLocalDns = true;
                return;
            }
            return;
        }
        _startLocalDns(onParseDnsCompletionListener, str);
    }

    public JSONObject getNodeOptimizerInfos(JSONObject jSONObject, INodeListener iNodeListener) {
        if (jSONObject == null) {
            return null;
        }
        if (LSSettings.inst().mEnableNativeDns == 1) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                String strNativeGetNodeOptimizerInfos = nativeGetNodeOptimizerInfos(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                if (!TextUtils.isEmpty(strNativeGetNodeOptimizerInfos)) {
                    jSONObject2 = new JSONObject(strNativeGetNodeOptimizerInfos);
                }
                addBasicMetrics(jSONObject2);
                return jSONObject2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.DnsOptimizer", "getNodeOptimizerInfos", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return _getNodeOptimizerInfos(jSONObject, iNodeListener);
    }

    public List<String> getNodeListWithHostByKey(int i, String str) {
        int i2;
        OptRecord optRecord;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    i2 = 0;
                } else {
                    i2 = 10;
                }
            } else {
                i2 = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mRequiredIpv6IpCount;
            }
        } else {
            i2 = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mRequiredIpv4IpCount;
        }
        if (this.mRunning && LSSettings.inst().mEnableSelectNode && i2 > 0 && (optRecord = mOptResults.get(str)) != null) {
            if (i == 2) {
                return optRecord.getAllIPList();
            }
            if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableSupportIpOnlyMode != 1 || (i != 0 ? i != 1 || optRecord.mIpMode != 0 : optRecord.mIpMode != 1)) {
                i3 = i2;
            }
            if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUseNewOptRecordStruct == 1) {
                return optRecord.getIpListByKeyWithNetworkType(i, i3, this.mCurrentNetworkType);
            }
            return optRecord.getIpListByKey(i, i3);
        }
        return arrayList;
    }

    public void _startLocalDns(OnParseDnsCompletionListener onParseDnsCompletionListener, String str) throws NumberFormatException {
        Set<String> set;
        String str2;
        if (onParseDnsCompletionListener == null) {
            return;
        }
        if (str == null) {
            Map<String, OptRecord> map = mOptResults;
            if (map != null && map.size() != 0 && (set = this.mHosts) != null && set.size() != 0 && this.mDoLocalDnsHosts != null) {
                this.mHasSendToResolveCount = 0;
                this.mHasResolvedCount = 0;
                this.mCurLoopStartDnsTS = System.currentTimeMillis();
                NodeOptimizeLoopMonitorLog nodeOptimizeLoopMonitorLog = this.mLoopMonitor;
                nodeOptimizeLoopMonitorLog.mIndex++;
                nodeOptimizeLoopMonitorLog.mEnableLocalDnsTimeout = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mSendHttpDnsByLocalDnsTimeout;
                this.mLoopMonitor.mEnableForceRefresh = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableRefresh;
                this.mLoopMonitor.mEnableHttpDNS = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableHttpDns;
                this.mLoopMonitor.mHttpDNSType = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDomainType;
                this.mLoopMonitor.mEnableTopn = TopNHostStrategy.inst().mEnable;
                this.mLoopMonitor.mDoLocalDnsHostSet = this.mDoLocalDnsHosts;
                this.mDnsErrorMonitor.mEnableLocalDnsTimeout = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mSendHttpDnsByLocalDnsTimeout;
                this.mDnsErrorMonitor.mEnableForceRefresh = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableRefresh;
                this.mDnsErrorMonitor.mEnableHttpDNS = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableHttpDns;
                this.mDnsErrorMonitor.mHttpDNSType = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDomainType;
                this.mLock.lock();
                mHttpDnsDomainList.clear();
                this.mLock.unlock();
                Set<String> set2 = this.mHosts;
                if (set2 != null) {
                    for (String str3 : set2) {
                        OptRecord optRecord = mOptResults.get(str3);
                        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableHttpDns == 1 && optRecord != null && optRecord.parseType == 1) {
                            if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDomainType != 2) {
                                if (str3.length() >= 4) {
                                    String strSubstring = str3.substring(0, 4);
                                    if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDomainType == 1) {
                                        str2 = "pull";
                                    } else {
                                        str2 = "push";
                                    }
                                    if (TextUtils.equals(strSubstring, str2)) {
                                    }
                                }
                            }
                            this.mLock.lock();
                            mHttpDnsDomainList.add(optRecord.host);
                            this.mLock.unlock();
                        }
                    }
                }
                this.mHasLocalDNSTimeout = false;
                if (this.mDoLocalDnsHosts != null) {
                    ArrayList arrayList = new ArrayList(this.mDoLocalDnsHosts);
                    if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnablePreferParsingPushNode == 1) {
                        SortHosts(arrayList);
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        OptRecord optRecord2 = mOptResults.get(it.next());
                        if (optRecord2 != null) {
                            resolve(optRecord2, onParseDnsCompletionListener, str);
                        }
                    }
                }
                this.mHasResetDNSResults = false;
                return;
            }
            onParseDnsCompletionListener.onParseDnsComplete(str);
            return;
        }
        resolve(mOptResults.get(str), onParseDnsCompletionListener, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONObject _getNodeOptimizerInfos(org.json.JSONObject r30, com.ss.videoarch.strategy.INodeListener r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer._getNodeOptimizerInfos(org.json.JSONObject, com.ss.videoarch.strategy.INodeListener):org.json.JSONObject");
    }

    private void resolve(final OptRecord optRecord, final OnParseDnsCompletionListener onParseDnsCompletionListener, final String str) {
        if (!this.mRunning) {
            return;
        }
        final ResolveTask resolveTask = new ResolveTask(optRecord.host);
        synchronized (this.mInFlightTasks) {
            this.mInFlightTasks.add(resolveTask);
        }
        final Future<?> futureSubmit = this.mThreadPool.submit(new Runnable() { // from class: com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.8
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:102:0x0205  */
            /* JADX WARN: Removed duplicated region for block: B:104:0x0209  */
            /* JADX WARN: Removed duplicated region for block: B:139:0x01d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:84:0x01c2  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() throws java.lang.InterruptedException {
                /*
                    Method dump skipped, instructions count: 689
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.AnonymousClass8.run():void");
            }
        });
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableHttpDns == 1 && LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableListenerThread == 1) {
            this.mListenThreadPool.submit(new Runnable() { // from class: com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer.9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws ExecutionException, InterruptedException, TimeoutException {
                    try {
                        futureSubmit.get(LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mLocalDnsTimeOut, TimeUnit.MILLISECONDS);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.DnsOptimizer$9", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        futureSubmit.cancel(true);
                        DnsOptimizer dnsOptimizer = DnsOptimizer.this;
                        dnsOptimizer.mCompleteFirstLocalDns = true;
                        if (!dnsOptimizer.mHasLocalDNSTimeout) {
                            onParseDnsCompletionListener.onParseDnsComplete(str);
                        }
                        DnsOptimizer dnsOptimizer2 = DnsOptimizer.this;
                        dnsOptimizer2.mHasLocalDNSTimeout = true;
                        DnsErrorMonitorLog dnsErrorMonitorLog = dnsOptimizer2.mDnsErrorMonitor;
                        dnsErrorMonitorLog.mErrorInfo = "dns_time_out";
                        dnsErrorMonitorLog.mErrorDomain = optRecord.host;
                        dnsErrorMonitorLog.mCurIndex = dnsOptimizer2.mLoopMonitor.mIndex;
                        dnsErrorMonitorLog.mCurRequestId = LSSettings.inst().mRequestId;
                        DnsOptimizer.this.mDnsErrorMonitor.uploadMonitorLog();
                        DnsOptimizer dnsOptimizer3 = DnsOptimizer.this;
                        Set<String> set = dnsOptimizer3.mDoLocalDnsHosts;
                        if (set != null && dnsOptimizer3.mHasSendToResolveCount == set.size()) {
                            NodeOptimizeLoopMonitorLog nodeOptimizeLoopMonitorLog = DnsOptimizer.this.mLoopMonitor;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            DnsOptimizer dnsOptimizer4 = DnsOptimizer.this;
                            nodeOptimizeLoopMonitorLog.mCurTotalDnsCost = jCurrentTimeMillis - dnsOptimizer4.mCurLoopStartDnsTS;
                            NodeOptimizeLoopMonitorLog nodeOptimizeLoopMonitorLog2 = dnsOptimizer4.mLoopMonitor;
                            nodeOptimizeLoopMonitorLog2.mCurResolvedDomainCnt = dnsOptimizer4.mHasResolvedCount;
                            nodeOptimizeLoopMonitorLog2.mCurNeedResolveTotalDomainCnt = dnsOptimizer4.mDoLocalDnsHosts.size();
                            DnsOptimizer.this.mLoopMonitor.mCurRequestId = LSSettings.inst().mRequestId;
                            DnsOptimizer dnsOptimizer5 = DnsOptimizer.this;
                            NodeOptimizeLoopMonitorLog nodeOptimizeLoopMonitorLog3 = dnsOptimizer5.mLoopMonitor;
                            nodeOptimizeLoopMonitorLog3.mIsTimeout = dnsOptimizer5.mHasLocalDNSTimeout ? 1 : 0;
                            nodeOptimizeLoopMonitorLog3.uploadMonitorLog();
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        }
    }

    public String addNodeOptimizerRequestBody(boolean z, boolean z2, String str) {
        String strAddHttpDnsRequest;
        String strAddSelectNodeRequest;
        String strAddHttpDnsRequest2;
        if (TextUtils.equals(str, null)) {
            if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableHttpDns != 1 || !z || (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mSendHttpDnsByLocalDnsTimeout == 1 && (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mSendHttpDnsByLocalDnsTimeout != 1 || !this.mHasLocalDNSTimeout))) {
                strAddHttpDnsRequest2 = "";
            } else {
                strAddHttpDnsRequest2 = addHttpDnsRequest(null);
            }
            if (!LSSettings.inst().mEnableSelectNode || !z2) {
                strAddSelectNodeRequest = "";
            } else {
                strAddSelectNodeRequest = addSelectNodeRequest(null);
            }
            if (!strAddSelectNodeRequest.equals("")) {
                if (!strAddHttpDnsRequest2.equals("")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strAddSelectNodeRequest);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(strAddHttpDnsRequest2);
                    return StringBuilderCache.release(sb);
                }
            } else {
                return strAddHttpDnsRequest2;
            }
        } else {
            if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableHttpDns != 1) {
                strAddHttpDnsRequest = "";
            } else {
                strAddHttpDnsRequest = addHttpDnsRequest(str);
            }
            if (!LSSettings.inst().mEnableSelectNode) {
                strAddSelectNodeRequest = "";
            } else {
                strAddSelectNodeRequest = addSelectNodeRequest(str);
            }
            if (strAddSelectNodeRequest.equals("")) {
                return strAddHttpDnsRequest;
            }
            if (!strAddHttpDnsRequest.equals("")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strAddSelectNodeRequest);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(strAddHttpDnsRequest);
                return StringBuilderCache.release(sb2);
            }
        }
        return strAddSelectNodeRequest;
    }
}
