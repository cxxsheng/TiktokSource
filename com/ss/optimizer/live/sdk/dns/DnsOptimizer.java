package com.ss.optimizer.live.sdk.dns;

import X.AbstractCallableC434830Guc;
import X.C0H10;
import X.C0H11;
import X.C0H12;
import X.C0H19;
import X.C0H1A;
import X.C0H1B;
import X.C0H1D;
import X.C0H1G;
import X.C0H1I;
import X.C409910FvW;
import X.C434840Gud;
import X.C434850Gue;
import X.InterfaceC437270GyY;
import Y.AComparatorS795S0100000_10;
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
import android.util.Pair;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.optimizer.live.sdk.base.LiveSDKManager;
import com.ss.optimizer.live.sdk.dns.DnsOptimizer;
import com.ss.optimizer.live.sdk.dns.NativeConnect;
import com.ss.optimizer.live.sdk.dns.strategy.PlayerParamConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class DnsOptimizer implements IDns {
    public static final Map<String, C0H10> mOptResults;
    public final Context context;
    public InterfaceC437270GyY mAppInfoBundle;
    public boolean mEnableLocalDns;
    public boolean mEnablePing;
    public boolean mEnableTfoPreconnect;
    public Set<String> mHosts;
    public final List<Callable<?>> mInFlightTasks;
    public final Map<String, C0H10> mLastOptRecords;
    public boolean mNodeSortEnabled;
    public final List<String> mPreconnResults;
    public int mPreconnectFlag;
    public int mResolveCount;
    public boolean mRunning;
    public C0H1A mSettingsListener;
    public long mTTLMs;
    public final BroadcastReceiver networkReceiver;
    public final ThreadPoolExecutor threadPool;
    public final Handler uiHandler;

    @Override // com.ss.optimizer.live.sdk.dns.IDns
    public int getPreConnectFlag() {
        return this.mPreconnectFlag;
    }

    static {
        C434840Gud.LIZ = false;
        mOptResults = new RenamedArrayMap();
    }

    private void stopInternal() {
        QmiHandler.removeMessages2(this.uiHandler, 1024);
        this.mInFlightTasks.clear();
        mOptResults.clear();
    }

    public void start() {
        this.mRunning = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.context, this.networkReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        LiveSDKManager.inst().settingsApi().LIZ();
    }

    public void startInternal() {
        Map<String, C0H10> map;
        if (this.mEnableLocalDns && (map = mOptResults) != null) {
            if (map.size() == 0) {
                submit(new C0H1I(), new C0H1D<C0H12>() { // from class: X.0H16
                    @Override // X.C0H1D
                    public final void call(C0H12 c0h12) {
                        this.LIZ.updateDnsResult(c0h12);
                        QmiHandler.removeMessages2(this.LIZ.uiHandler, 1024);
                        DnsOptimizer dnsOptimizer = this.LIZ;
                        dnsOptimizer.uiHandler.sendEmptyMessageDelayed(1024, dnsOptimizer.mTTLMs);
                    }
                });
                return;
            }
            this.mResolveCount = 0;
            Iterator<C0H10> it = map.values().iterator();
            while (it.hasNext()) {
                resolve(it.next());
            }
        }
    }

    public void stop() {
        if (!this.mRunning) {
            return;
        }
        if (this.mSettingsListener != null) {
            C0H1G c0h1g = LiveSDKManager.inst().settingsApi();
            ((HashSet) c0h1g.LIZ).remove(this.mSettingsListener);
            this.mSettingsListener = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.context, this.networkReceiver);
        stopInternal();
        this.mRunning = false;
    }

    public static String createLocalDnsPostResult() {
        Map<String, C0H10> map = mOptResults;
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("{ \"IpMap\":{");
        Iterator<C0H10> it = map.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            C434850Gue c434850Gue = it.next().LIZLLL;
            if (c434850Gue != null) {
                if (i != 0) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append(c434850Gue.toString());
                i++;
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public void resetResolveResults() {
        Set<String> set = this.mHosts;
        if (set != null && set.size() != 0) {
            Iterator<String> it = this.mHosts.iterator();
            while (it.hasNext()) {
                C0H10 c0h10 = mOptResults.get(it.next());
                if (c0h10 != null) {
                    c0h10.LJ.lock();
                    c0h10.LIZLLL = null;
                    c0h10.LJ.unlock();
                    c0h10.LIZ();
                    c0h10.LJ.lock();
                    c0h10.LIZJ = null;
                    c0h10.LJ.unlock();
                    c0h10.LIZ();
                }
            }
            return;
        }
        mOptResults.clear();
    }

    private void preConnect(final List<String> list) {
        final List<String> list2 = this.mPreconnResults;
        submit(new Callable<List<String>>(list, list2) { // from class: X.0Guf
            public final List<String> a;
            public final List<String> b;

            @Override // java.util.concurrent.Callable
            public final List<String> call() {
                ArrayList arrayList = new ArrayList();
                NativeConnect nativeConnect = new NativeConnect();
                for (String str : this.a) {
                    if (this.b.isEmpty() || !this.b.contains(str)) {
                        int iConnect = nativeConnect.connect(str, "8080");
                        if (iConnect == -1) {
                            if (C434840Gud.LIZ) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("preconnect fails, ip= ");
                                sb.append(str);
                                StringBuilderCache.release(sb);
                            }
                        } else if (iConnect == 0) {
                            arrayList.add(str);
                            if (C434840Gud.LIZ) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("put ip: ");
                                sb2.append(str);
                                sb2.append(" into preconnresult");
                                StringBuilderCache.release(sb2);
                            }
                        }
                    }
                }
                return arrayList;
            }

            {
                this.a = list;
                this.b = list2;
            }
        }, new C0H1D<List<String>>() { // from class: X.0H17
            @Override // X.C0H1D
            public final void call(List<String> list3) {
                this.LIZ.mPreconnResults.addAll(list3);
            }
        });
    }

    private void resolve(C0H10 c0h10) {
        final String str = c0h10.LIZ;
        submit(new AbstractCallableC434830Guc(str) { // from class: X.0Gub
            public static String LIZ(InetAddress inetAddress) {
                if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                    return inetAddress.getHostAddress();
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                    return inetAddress.getHostAddress();
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                extraInfo.setHashTokenValue(-1473350809);
                extraInfo.psm = 1;
                Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return (String) resultPreInvoke.getReturnValue();
                }
                String hostAddress = inetAddress.getHostAddress();
                heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
                return hostAddress;
            }

            @Override // java.util.concurrent.Callable
            public final C434850Gue call() throws UnknownHostException {
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(this.a);
                    ArrayList arrayList = new ArrayList();
                    if (allByName != null && allByName.length > 0) {
                        for (InetAddress inetAddress : allByName) {
                            String strLIZ = LIZ(inetAddress);
                            if (AbstractCallableC434830Guc.b == null) {
                                AbstractCallableC434830Guc.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)$");
                            }
                            if (!TextUtils.isEmpty(strLIZ) && strLIZ.length() >= 7 && strLIZ.length() <= 15 && AbstractCallableC434830Guc.b.matcher(strLIZ).matches()) {
                                arrayList.add(strLIZ);
                            }
                        }
                    }
                    if (C434840Gud.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("succeed, host= ");
                        sb.append(this.a);
                        sb.append(", ips= ");
                        sb.append(arrayList);
                        StringBuilderCache.release(sb);
                    }
                    return new C434850Gue(this.a, arrayList);
                } catch (UnknownHostException e) {
                    CatcherTrace.reportThrowable(e, "c.s.optimizer.l.sd.dn.LocalResolveTask", "cal", "java/net/UnknownHostException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    if (C434840Gud.LIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("failed, host= ");
                        sb2.append(this.a);
                        StringBuilderCache.release(sb2);
                    }
                    return new C434850Gue(this.a, null);
                }
            }
        }, new C0H11(this, c0h10));
    }

    @Override // com.ss.optimizer.live.sdk.dns.IDns
    public boolean isRemoteSorted(String str) {
        if (!this.mRunning) {
            return false;
        }
        return this.mNodeSortEnabled;
    }

    public void start(C0H12 c0h12) {
        if (c0h12 != null && this.mRunning) {
            updateDnsResult(c0h12);
            if (!this.mNodeSortEnabled) {
                return;
            }
            startInternal();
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
            CatcherTrace.reportThrowable(e, "c.s.optimizer.l.sd.dn.DnsOptimizer", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.optimizer.live.sdk.dns.IDns
    public List<String> getAllDnsResult(String str) {
        if (!this.mRunning) {
            return null;
        }
        C0H10 c0h10 = mOptResults.get(str);
        if (c0h10 != null) {
            return c0h10.LIZIZ();
        }
        C0H10 c0h102 = this.mLastOptRecords.get(str);
        if (c0h102 == null) {
            return null;
        }
        return c0h102.LIZIZ();
    }

    @Override // com.ss.optimizer.live.sdk.dns.IDns
    public List<String> getPostResults(String str) {
        if (!this.mRunning) {
            return null;
        }
        C0H10 c0h10 = mOptResults.get(str);
        if (c0h10 != null) {
            return c0h10.LIZJ();
        }
        C0H10 c0h102 = this.mLastOptRecords.get(str);
        if (c0h102 == null) {
            return null;
        }
        return c0h102.LIZJ();
    }

    public void ping(final C0H10 c0h10) {
        List<String> listUnmodifiableList = Collections.unmodifiableList(c0h10.LJFF);
        if (listUnmodifiableList.isEmpty()) {
            return;
        }
        for (final String str : listUnmodifiableList) {
            submit(new Callable<C409910FvW>(str) { // from class: X.0H4y
                public static Pattern b;
                public final String a;

                /* JADX WARN: Removed duplicated region for block: B:64:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:70:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C409910FvW call() throws java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 239
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC439450H4y.call():java.lang.Object");
                }

                {
                    this.a = str;
                    if (b == null) {
                        b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".*?icmp_seq=(\\d+).*?ttl=(\\d+).*?time=([\\d^\\.]+|[1-9]\\d*\\.\\d*|0\\.\\d*[1-9]\\d*).*?ms");
                    }
                }
            }, new C0H1D<C409910FvW>() { // from class: X.0H15
                @Override // X.C0H1D
                public final void call(C409910FvW c409910FvW) {
                    C409910FvW c409910FvW2 = c409910FvW;
                    C0H10 c0h102 = c0h10;
                    c0h102.LJI.put(c409910FvW2.LIZ, c409910FvW2);
                    if (c0h102.LJI.size() == ((ArrayList) c0h102.LJFF).size()) {
                        ArrayList arrayList = new ArrayList(c0h102.LJFF);
                        Collections.sort(arrayList, new AComparatorS795S0100000_10(c0h102, 0));
                        ((ArrayList) c0h102.LJII).clear();
                        if (arrayList.size() <= 3) {
                            ((ArrayList) c0h102.LJII).addAll(arrayList);
                            return;
                        }
                        ((ArrayList) c0h102.LJII).addAll(arrayList.subList(0, 3));
                    }
                }
            });
        }
    }

    @Override // com.ss.optimizer.live.sdk.dns.IDns
    public String lookup(String str) {
        C0H10 c0h10;
        String strLIZLLL = null;
        if (this.mRunning && this.mNodeSortEnabled) {
            C0H10 c0h102 = mOptResults.get(str);
            if ((c0h102 == null || (strLIZLLL = c0h102.LIZLLL()) == null) && (c0h10 = this.mLastOptRecords.get(str)) != null) {
                strLIZLLL = c0h10.LIZLLL();
            }
            if (this.mEnableTfoPreconnect) {
                if (!this.mPreconnResults.isEmpty() && !TextUtils.isEmpty(strLIZLLL) && this.mPreconnResults.contains(strLIZLLL)) {
                    this.mPreconnectFlag = 1;
                } else {
                    this.mPreconnectFlag = 0;
                    return strLIZLLL;
                }
            }
        }
        return strLIZLLL;
    }

    public DnsOptimizer(Context context) {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0H13
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    if (message != null && message.what == 1024) {
                        DnsOptimizer dnsOptimizer = this.r;
                        if (dnsOptimizer.mEnableLocalDns) {
                            dnsOptimizer.startInternal();
                        } else {
                            LiveSDKManager.inst().settingsApi().LIZ();
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "DnsOptimizer_<init>_uiHandler");
        this.uiHandler = transmitHandler;
        this.networkReceiver = new BroadcastReceiver() { // from class: X.0Gz3
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context2, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context2, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                if (!isInitialStickyBroadcast() && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                    if (!DnsOptimizer.isNetworkAvailable(context2)) {
                        QmiHandler.removeMessages2(this.LIZ.uiHandler, 1024);
                        this.LIZ.resetResolveResults();
                    } else {
                        QmiHandler.removeMessages2(this.LIZ.uiHandler, 1024);
                        this.LIZ.resetResolveResults();
                        this.LIZ.startInternal();
                    }
                }
            }
        };
        this.mLastOptRecords = new RenamedArrayMap();
        this.mInFlightTasks = new LinkedList();
        this.mPreconnResults = new ArrayList();
        this.mRunning = false;
        this.mTTLMs = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.mNodeSortEnabled = true;
        this.mEnablePing = false;
        this.mEnableLocalDns = true;
        this.mResolveCount = 0;
        this.mEnableTfoPreconnect = false;
        this.mPreconnectFlag = -1;
        this.context = context;
        this.mSettingsListener = new C0H1A() { // from class: X.0H18
            @Override // X.C0H1A
            public final void LIZ(C0H12 c0h12) {
                this.LIZ.start(c0h12);
            }
        };
        C0H1G c0h1g = LiveSDKManager.inst().settingsApi();
        ((HashSet) c0h1g.LIZ).add(this.mSettingsListener);
        ThreadPoolExecutor threadPoolExecutorCustomThreadPool = LiveSDKManager.inst().customThreadPool();
        if (threadPoolExecutorCustomThreadPool == null) {
            TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(1, 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0GwL
                public final ThreadGroup a;
                public final AtomicInteger b = new AtomicInteger(1);
                public final String c;

                {
                    ThreadGroup threadGroup;
                    SecurityManager securityManager = System.getSecurityManager();
                    if (securityManager != null) {
                        threadGroup = securityManager.getThreadGroup();
                    } else {
                        threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
                    }
                    this.a = threadGroup;
                    this.c = "dns-optimizer-";
                }

                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    ThreadGroup threadGroup = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.c);
                    sb.append(this.b.getAndIncrement());
                    TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb), 0L);
                    if (transmitThread.isDaemon()) {
                        transmitThread.setDaemon(false);
                    }
                    if (transmitThread.getPriority() != 1) {
                        ThreadMethodProxy.setPriority(transmitThread, 1);
                    }
                    return transmitThread;
                }
            });
            this.threadPool = transmitThreadPoolExecutor;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
        } else {
            this.threadPool = threadPoolExecutorCustomThreadPool;
        }
        boolean zEnableTfoPreconnect = LiveSDKManager.inst().enableTfoPreconnect();
        this.mEnableTfoPreconnect = zEnableTfoPreconnect;
        if (zEnableTfoPreconnect) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("vctfo");
        }
    }

    public void setAppInfoBundle(InterfaceC437270GyY interfaceC437270GyY) {
        int[] iArr;
        this.mAppInfoBundle = interfaceC437270GyY;
        PlayerParamConfig.LIZ().LIZ = this.mAppInfoBundle;
        PlayerParamConfig playerParamConfigLIZ = PlayerParamConfig.LIZ();
        InterfaceC437270GyY interfaceC437270GyY2 = playerParamConfigLIZ.LIZ;
        if (interfaceC437270GyY2 != null) {
            playerParamConfigLIZ.LJFF = ((Integer) interfaceC437270GyY2.getAppInfoForKey("min_start_play_buffer", 600)).intValue();
            playerParamConfigLIZ.LJI = ((Integer) playerParamConfigLIZ.LIZ.getAppInfoForKey("max_start_play_buffer", 1000)).intValue();
            playerParamConfigLIZ.LJII = ((Double) playerParamConfigLIZ.LIZ.getAppInfoForKey("attenuation_coefficient", Double.valueOf(0.1d))).doubleValue();
            playerParamConfigLIZ.LJIIIIZZ = ((Integer) playerParamConfigLIZ.LIZ.getAppInfoForKey("attenuation_time_offset", 1000)).intValue();
        }
        double dCbrt = 0.0d;
        int i = 0;
        double dCbrt2 = 0.0d;
        while (true) {
            if (i >= playerParamConfigLIZ.LIZLLL.length) {
                break;
            }
            dCbrt2 += Math.cbrt(8 - r1[i]);
            i++;
        }
        int i2 = playerParamConfigLIZ.LJI;
        int i3 = playerParamConfigLIZ.LJFF;
        int i4 = i2 - i3;
        int i5 = 1;
        while (true) {
            iArr = playerParamConfigLIZ.LIZLLL;
            if (i5 >= iArr.length) {
                break;
            }
            dCbrt += Math.cbrt(8 - iArr[i5]);
            int i6 = (int) (playerParamConfigLIZ.LJFF + ((dCbrt / dCbrt2) * i4));
            playerParamConfigLIZ.LJ.put(Integer.valueOf(playerParamConfigLIZ.LIZLLL[i5 - 1]), new Pair(Integer.valueOf(i3), Integer.valueOf(i6)));
            i5++;
            i3 = i6;
        }
        if (i5 == iArr.length) {
            playerParamConfigLIZ.LJ.put(Integer.valueOf(playerParamConfigLIZ.LIZLLL[i5 - 1]), new Pair(Integer.valueOf(i3), Integer.valueOf(playerParamConfigLIZ.LJI)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateDnsResult(X.C0H12 r9) {
        /*
            r8 = this;
            if (r9 != 0) goto L3
            return
        L3:
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            int r0 = r9.LIZ
            if (r0 != 0) goto L36
            org.json.JSONObject r0 = r9.LIZIZ
            if (r0 == 0) goto L36
            int r0 = r0.length()
            if (r0 <= 0) goto L36
            org.json.JSONObject r0 = r9.LIZIZ
            java.util.Iterator r2 = r0.keys()
        L1c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L1c
            java.lang.String r0 = ""
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1c
            r5.add(r1)
            goto L1c
        L36:
            r8.mHosts = r5
            int r0 = r9.LIZLLL
            int r0 = r0 * 1000
            long r3 = (long) r0
            r1 = 300000(0x493e0, double:1.482197E-318)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L47
            r3 = 300000(0x493e0, double:1.482197E-318)
        L47:
            r8.mTTLMs = r3
            boolean r0 = r9.LJ
            r8.mNodeSortEnabled = r0
            boolean r0 = r9.LJFF
            r8.mEnableLocalDns = r0
            int r0 = r5.size()
            if (r0 != 0) goto L5d
            java.util.Map<java.lang.String, X.0H10> r0 = com.ss.optimizer.live.sdk.dns.DnsOptimizer.mOptResults
            r0.clear()
            return
        L5d:
            java.util.Set<java.lang.String> r0 = r8.mHosts
            java.util.Iterator r7 = r0.iterator()
        L63:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lef
            java.lang.Object r6 = r7.next()
            java.lang.String r6 = (java.lang.String) r6
            java.util.Map<java.lang.String, X.0H10> r0 = com.ss.optimizer.live.sdk.dns.DnsOptimizer.mOptResults
            java.lang.Object r5 = r0.get(r6)
            X.0H10 r5 = (X.C0H10) r5
            if (r5 != 0) goto L7e
            X.0H10 r5 = new X.0H10
            r5.<init>(r6)
        L7e:
            int r0 = r9.LIZ
            if (r0 != 0) goto Lc0
            org.json.JSONObject r0 = r9.LIZIZ
            if (r0 == 0) goto Lc0
            int r0 = r0.length()
            if (r0 <= 0) goto Lc0
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: org.json.JSONException -> Lb0
            r3.<init>()     // Catch: org.json.JSONException -> Lb0
            org.json.JSONObject r0 = r9.LIZIZ     // Catch: org.json.JSONException -> Lb0
            boolean r0 = r0.has(r6)     // Catch: org.json.JSONException -> Lb0
            if (r0 == 0) goto Lc0
            org.json.JSONObject r0 = r9.LIZIZ     // Catch: org.json.JSONException -> Lb0
            org.json.JSONArray r2 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONArray(r0, r6)     // Catch: org.json.JSONException -> Lb0
            r1 = 0
        La0:
            int r0 = r2.length()     // Catch: org.json.JSONException -> Lb0
            if (r1 >= r0) goto Lc1
            java.lang.String r0 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getString(r2, r1)     // Catch: org.json.JSONException -> Lb0
            r3.add(r0)     // Catch: org.json.JSONException -> Lb0
            int r1 = r1 + 1
            goto La0
        Lb0:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.optimizer.l.sd.ba.mo.LiveSettings"
            java.lang.String r0 = "getIPSetByDomain"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Lc0:
            r3 = 0
        Lc1:
            X.0Gue r1 = new X.0Gue
            r1.<init>(r6, r3)
            java.util.concurrent.locks.ReentrantLock r0 = r5.LJ
            r0.lock()
            r5.LIZJ = r1
            java.util.concurrent.locks.ReentrantLock r0 = r5.LJ
            r0.unlock()
            r5.LIZ()
            java.lang.String r0 = r9.LIZJ
            r5.LJIIIIZZ = r0
            java.util.Map<java.lang.String, X.0H10> r0 = com.ss.optimizer.live.sdk.dns.DnsOptimizer.mOptResults
            r0.put(r6, r5)
            boolean r0 = r8.mEnableTfoPreconnect
            if (r0 == 0) goto L63
            if (r3 == 0) goto L63
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L63
            r8.preConnect(r3)
            goto L63
        Lef:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.optimizer.live.sdk.dns.DnsOptimizer.updateDnsResult(X.0H12):void");
    }

    @Override // com.ss.optimizer.live.sdk.dns.IDns
    public <T> T getAppInfo(String str, T t2) {
        if (this.mAppInfoBundle == null) {
            return t2;
        }
        str.getClass();
        if (!str.equals("TTNet_NQE_INFO")) {
            return t2;
        }
        return (T) this.mAppInfoBundle.getAppInfoForKey(str, t2);
    }

    public <T> void submit(Callable<T> callable, C0H1D<T> c0h1d) {
        if (!this.mRunning) {
            return;
        }
        synchronized (this.mInFlightTasks) {
            this.mInFlightTasks.add(callable);
        }
        this.threadPool.submit(new C0H1B(this, callable, c0h1d));
    }

    @Override // com.ss.optimizer.live.sdk.dns.IDns
    public String getEvaluatorSymbol(String str, String str2) {
        C434850Gue c434850Gue;
        List<String> list;
        List<String> list2;
        if (!this.mRunning) {
            return null;
        }
        C0H10 c0h10 = mOptResults.get(str);
        if (c0h10 != null) {
            C434850Gue c434850Gue2 = c0h10.LIZJ;
            if (c434850Gue2 == null || (list2 = c434850Gue2.LIZIZ) == null) {
                return null;
            }
            if (!((ArrayList) list2).contains(str2)) {
                return "local_dns";
            }
            return c0h10.LJIIIIZZ;
        }
        C0H10 c0h102 = this.mLastOptRecords.get(str);
        if (c0h102 == null || (c434850Gue = c0h102.LIZJ) == null || (list = c434850Gue.LIZIZ) == null) {
            return null;
        }
        if (!((ArrayList) list).contains(str2)) {
            return "local_dns";
        }
        return c0h102.LJIIIIZZ;
    }

    @Override // com.ss.optimizer.live.sdk.dns.IDns
    public void stopPlaySession(String str, int i, int i2) {
        PlayerParamConfig playerParamConfigLIZ = PlayerParamConfig.LIZ();
        playerParamConfigLIZ.getClass();
        C0H19 c0h19 = new C0H19();
        c0h19.LIZ = i;
        c0h19.LIZIZ = i2;
        c0h19.LIZJ = System.currentTimeMillis();
        playerParamConfigLIZ.LIZIZ = str;
        ((HashMap) playerParamConfigLIZ.LIZJ).put(str, c0h19);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.optimizer.live.sdk.dns.IDns
    public <T> T getPlayConfig(String str, T t2, int i, int i2) {
        JSONObject jSONObject;
        double dExp;
        String str2;
        C0H19 c0h19;
        int i3 = i2;
        int i4 = i;
        PlayerParamConfig playerParamConfigLIZ = PlayerParamConfig.LIZ();
        playerParamConfigLIZ.getClass();
        if (str != null) {
            int i5 = 7;
            JSONObject jSONObject2 = null;
            if (!str.equals("net_effective_connection_type_strategy")) {
                if (str.equals("live_start_play_buffer_thres") && t2.getClass() == Long.class) {
                    long jLongValue = ((Long) t2).longValue();
                    InterfaceC437270GyY interfaceC437270GyY = playerParamConfigLIZ.LIZ;
                    if (interfaceC437270GyY != null) {
                        String str3 = (String) interfaceC437270GyY.getAppInfoForKey("TTNet_NQE_INFO", "");
                        if (str3.length() != 0) {
                            try {
                                jSONObject2 = new JSONObject(str3);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.optimizer.l.sd.dn.str.PlayerParamConfig", "getStartPlayBuffer", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            if (jSONObject2 != null) {
                                int iOptInt = jSONObject2.optInt("net_effective_connection_type");
                                if (iOptInt != 1) {
                                    i5 = iOptInt;
                                }
                                Pair pair = playerParamConfigLIZ.LJ.get(Integer.valueOf(i5));
                                if (pair != null) {
                                    if (i3 == 0 && (str2 = playerParamConfigLIZ.LIZIZ) != null && (c0h19 = (C0H19) ((LinkedHashMap) playerParamConfigLIZ.LIZJ).get(str2)) != null) {
                                        i4 = c0h19.LIZ;
                                        i3 = c0h19.LIZIZ;
                                        dExp = 1.0d / Math.exp((playerParamConfigLIZ.LJII * (System.currentTimeMillis() - c0h19.LIZJ)) / playerParamConfigLIZ.LJIIIIZZ);
                                    } else {
                                        dExp = 1.0d;
                                    }
                                    int i6 = (int) ((i3 * 0.41935483870967744d) + (i4 * 0.5806451612903226d));
                                    int iIntValue = ((Integer) pair.second).intValue() - ((Integer) pair.first).intValue();
                                    if (i6 < 20) {
                                        iIntValue = (int) (((1.0d / (Math.exp(-i6) + 1.0d)) - 0.5d) * 2.0d * iIntValue);
                                    }
                                    jLongValue = ((Integer) pair.first).intValue() + ((int) (dExp * iIntValue));
                                }
                            }
                        }
                    }
                    return (T) Long.valueOf(jLongValue);
                }
            } else if (t2.getClass() == JSONObject.class) {
                JSONObject jSONObject3 = (JSONObject) t2;
                InterfaceC437270GyY interfaceC437270GyY2 = playerParamConfigLIZ.LIZ;
                if (interfaceC437270GyY2 != null) {
                    String str4 = (String) interfaceC437270GyY2.getAppInfoForKey("TTNet_NQE_INFO", "");
                    if (str4.length() != 0) {
                        try {
                            jSONObject = new JSONObject(str4);
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.optimizer.l.sd.dn.str.PlayerParamConfig", "getNetConnectionTypeStrategy", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            jSONObject = null;
                        }
                        if (jSONObject != null) {
                            int iOptInt2 = jSONObject.optInt("net_effective_connection_type");
                            if (iOptInt2 != 1) {
                                i5 = iOptInt2;
                            }
                            if (jSONObject3.has(String.valueOf(i5))) {
                                try {
                                    return (T) JSONObjectProtectorUtils.getJSONObject(jSONObject3, String.valueOf(i5));
                                } catch (JSONException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.optimizer.l.sd.dn.str.PlayerParamConfig", "getNetConnectionTypeStrategy", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                }
                            }
                        }
                    }
                }
                return null;
            }
        }
        return t2;
    }
}
