package com.dispatchersdk.httpdns;

import X.C0WHT;
import X.C1A3F;
import X.C1A3G;
import X.C1A3H;
import X.C1A3I;
import X.C1A3J;
import X.C1A3P;
import X.C1A3Q;
import X.C445060HQn;
import X.HandlerC435730Gw4;
import X.InterfaceC435740Gw5;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.dispatchersdk.httpdns.DnsRecord;
import com.dispatchersdk.httpdns.DnsResult;
import com.dispatchersdk.httpdns.HostResolveJob;
import com.dispatchersdk.httpdns.HttpDns;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class HttpDns implements InterfaceC435740Gw5 {
    public static HandlerC435730Gw4 mHttpDnsCollectResultHandler;
    public static HandlerThread mHttpDnsCollectResultHandlerThread;
    public static volatile HttpDns mInstance;
    public static String mSdkVersion;
    public volatile C1A3H mHttpDnsDepend;
    public volatile String mHttpDnsDomain;
    public Handler mMainThreadHandler;
    public static String TAG = "HttpDns";
    public static ExecutorService mThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(6);
    public AtomicBoolean mEnableHttpDns = new AtomicBoolean(true);
    public AtomicBoolean mIsHttpDnsPrefer = new AtomicBoolean(true);
    public ConcurrentSkipListSet<String> mHardCodeIps = new ConcurrentSkipListSet<>();
    public ConcurrentSkipListSet<String> mPreResolveHosts = new ConcurrentSkipListSet<>();
    public AtomicInteger mLocalDnsCacheTTL = new AtomicInteger(30);
    public AtomicInteger mHttpDnsPreferInterval = new AtomicInteger(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    public AtomicInteger mHttpDnsRefreshStaleCacheInterval = new AtomicInteger(60);
    public AtomicInteger mEnableCompareLocalDnsHttpDns = new AtomicInteger(0);
    public AtomicInteger mHttpDnsTimeout = new AtomicInteger(5);
    public AtomicInteger mLocalDnsTimeout = new AtomicInteger(5);
    public final C1A3J mHostResolveManager = new C1A3J();
    public boolean mHasSetHttpDnsDepend = false;

    public void detectIpv6Reachable() {
        submitIpv6Detect();
    }

    public ConcurrentSkipListSet<String> getHardCodeIps() {
        return this.mHardCodeIps;
    }

    public C1A3H getHttpDnsDepend() {
        return this.mHttpDnsDepend;
    }

    public String getHttpDnsDomain() {
        return this.mHttpDnsDomain;
    }

    public AtomicInteger getHttpDnsPreferInterval() {
        return this.mHttpDnsPreferInterval;
    }

    public AtomicInteger getHttpDnsRefreshStaleCacheInterval() {
        return this.mHttpDnsRefreshStaleCacheInterval;
    }

    public AtomicInteger getLocalDnsCacheTTL() {
        return this.mLocalDnsCacheTTL;
    }

    public AtomicBoolean isHttpDnsPrefer() {
        return this.mIsHttpDnsPrefer;
    }

    private void submitIpv6Detect() {
        try {
            mThreadPool.submit(new Callable<Void>() { // from class: X.0HSr
                /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Void call() throws java.net.SocketException {
                    /*
                        r5 = this;
                        java.util.concurrent.atomic.AtomicBoolean r4 = X.C434670GuM.LIZ
                        java.net.DatagramSocket r3 = new java.net.DatagramSocket     // Catch: java.io.IOException -> L2d
                        r3.<init>()     // Catch: java.io.IOException -> L2d
                        java.net.InetSocketAddress r2 = new java.net.InetSocketAddress     // Catch: java.io.IOException -> L2d
                        java.lang.String r1 = "2001:4860:4860::8888"
                        r0 = 53
                        r2.<init>(r1, r0)     // Catch: java.io.IOException -> L2d
                        r3.connect(r2)     // Catch: java.io.IOException -> L2d
                        java.net.InetAddress r1 = r3.getLocalAddress()     // Catch: java.io.IOException -> L2d
                        boolean r0 = r1 instanceof java.net.Inet6Address     // Catch: java.io.IOException -> L2d
                        if (r0 == 0) goto L2d
                        boolean r0 = r1.isLinkLocalAddress()     // Catch: java.io.IOException -> L2d
                        r2 = r0 ^ 1
                        java.lang.String r1 = X.C434670GuM.LIZ(r1)     // Catch: java.io.IOException -> L2d
                        java.lang.String r0 = "2001:0000"
                        boolean r0 = r1.startsWith(r0)     // Catch: java.io.IOException -> L2d
                        if (r0 == 0) goto L2e
                    L2d:
                        r2 = 0
                    L2e:
                        r4.set(r2)
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC445620HSr.call():java.lang.Object");
                }
            });
        } catch (RejectedExecutionException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static HttpDns getService() {
        if (mInstance == null) {
            synchronized (HttpDns.class) {
                if (mInstance == null) {
                    mInstance = new HttpDns();
                }
            }
        }
        return mInstance;
    }

    public HttpDns() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1A3K
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                super.handleMessage(message);
                if (message != null && (message.obj instanceof HttpDns)) {
                    Bundle data = message.getData();
                    data.getSerializable("callback_dnsresult_key");
                    HostResolveJob hostResolveJob = (HostResolveJob) data.getSerializable("callback_dnsresult_job_key");
                    if (hostResolveJob == null) {
                        String str = HttpDns.TAG;
                        return;
                    }
                    if (message.what != 1) {
                        return;
                    }
                    String str2 = HttpDns.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("callback dns result for host ");
                    sb.append(hostResolveJob.getHost());
                    sb.append(" in thread ");
                    sb.append(ThreadMethodProxy.currentThread().getName());
                    StringBuilderCache.release(sb);
                    throw null;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "HttpDns_<init>_mMainThreadHandler");
        this.mMainThreadHandler = transmitHandler;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("HTTPDNS-COLLECTRESULT");
        mHttpDnsCollectResultHandlerThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = mHttpDnsCollectResultHandlerThread.getLooper();
        TransmitHandler transmitHandler2 = new TransmitHandler(looper, this) { // from class: X.0Gw4
            public final WeakReference<InterfaceC435740Gw5> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    InterfaceC435740Gw5 interfaceC435740Gw5 = this.r.get();
                    if (interfaceC435740Gw5 != null && message != null) {
                        interfaceC435740Gw5.handleMsg(message);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                this.r = new WeakReference<>(this);
            }
        };
        QmiHandler.setName2(transmitHandler2, "HttpDns_<init>_mHttpDnsCollectResultHandler");
        mHttpDnsCollectResultHandler = (HandlerC435730Gw4) transmitHandler2;
        mSdkVersion = "0.1.4-douyin";
    }

    private boolean inValidConfigure(String str) {
        if (!this.mHasSetHttpDnsDepend || !this.mEnableHttpDns.get() || !C0WHT.LIZ(str)) {
            return true;
        }
        return false;
    }

    public void batchRefreshHttpDnsStaleCache(List<String> list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("batchRefreshHttpDnsStaleCache for host ");
        sb.append(list);
        StringBuilderCache.release(sb);
        submitHttpDnsResolve(list, DnsRecord.CacheStaleReason.REFRESH_BATCH, false);
    }

    public void removeHttpDnsCache(String str) {
        if (C0WHT.LIZ(str) && !this.mHostResolveManager.LJ(str)) {
            this.mHostResolveManager.LJI(str);
        }
    }

    public void removeLocalDnsStaleCache(String str) {
        C1A3J c1a3j;
        DnsRecord dnsRecordLIZLLL;
        if (C0WHT.LIZ(str) && (dnsRecordLIZLLL = (c1a3j = this.mHostResolveManager).LIZLLL(str)) != null) {
            QmiHandler.removeMessages2(dnsRecordLIZLLL.LJFF, 1);
            ((ConcurrentHashMap) c1a3j.LIZIZ).remove(str);
        }
    }

    private void submitHttpDnsTaskForLocalDnsPreferReq(HostResolveJob hostResolveJob) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(hostResolveJob.getHost());
        submitHttpDnsResolve(arrayList, DnsRecord.CacheStaleReason.CACHE_UNSET, false);
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        messageObtain.obj = this;
        Bundle bundle = new Bundle();
        bundle.putSerializable("dns_timeout_job_key", hostResolveJob);
        messageObtain.setData(bundle);
        mHttpDnsCollectResultHandler.sendMessageDelayed(messageObtain, this.mHttpDnsTimeout.get() * 1000);
    }

    public void addHttpDnsStaleCacheHost(String str) {
        C1A3J c1a3j = this.mHostResolveManager;
        c1a3j.LJI.add(str);
        if (c1a3j.LJI.size() >= 10) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(c1a3j.LJI);
            getService().batchRefreshHttpDnsStaleCache(arrayList);
        }
    }

    public List<String> getHttpDnsResultListBlock(String str) throws ExecutionException, InterruptedException, TimeoutException {
        ((C1A3G) getService().getHttpDnsDepend()).LIZ.LIZ.getClass();
        DnsResult httpDnsResultForHostSyncBlock = getHttpDnsResultForHostSyncBlock(str);
        ArrayList arrayList = new ArrayList();
        if (httpDnsResultForHostSyncBlock == null) {
            return arrayList;
        }
        if (httpDnsResultForHostSyncBlock.ipv6List.size() > 0) {
            arrayList.addAll(httpDnsResultForHostSyncBlock.ipv6List);
        }
        if (httpDnsResultForHostSyncBlock.ipv4List.size() > 0) {
            arrayList.addAll(httpDnsResultForHostSyncBlock.ipv4List);
        }
        return arrayList;
    }

    public void refreshHttpDnsCache(String str) {
        if (C0WHT.LIZ(str) && !this.mHostResolveManager.LJ(str) && this.mIsHttpDnsPrefer.get()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            submitHttpDnsResolve(arrayList, DnsRecord.CacheStaleReason.CACHE_STALE_EXPIRED, false);
        }
    }

    private DnsResult getHttpDnsResultForLocalDnsPreferRequest(String str) throws ExecutionException, InterruptedException, TimeoutException {
        Future<Void> futureSubmitHttpDnsResolve;
        if (this.mHostResolveManager.LJ(str)) {
            futureSubmitHttpDnsResolve = this.mHostResolveManager.LIZJ(str);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            futureSubmitHttpDnsResolve = submitHttpDnsResolve(arrayList, DnsRecord.CacheStaleReason.CACHE_UNSET, true);
        }
        DnsResult dnsResultLookupHttpDnsCache = null;
        if (futureSubmitHttpDnsResolve == null) {
            return null;
        }
        if (futureSubmitHttpDnsResolve.isDone()) {
            DnsResult dnsResultLookupHttpDnsCache2 = lookupHttpDnsCache(str, true);
            if (dnsResultLookupHttpDnsCache2 != null) {
                return dnsResultLookupHttpDnsCache2;
            }
        } else {
            try {
                futureSubmitHttpDnsResolve.get(this.mHttpDnsTimeout.get() * 1000, TimeUnit.MILLISECONDS);
                dnsResultLookupHttpDnsCache = lookupHttpDnsCache(str, true);
                return dnsResultLookupHttpDnsCache;
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            }
        }
        return dnsResultLookupHttpDnsCache;
    }

    private synchronized Future<Void> submitLocalDnsResolve(final String str) {
        Future<Void> futureSubmit = null;
        if (this.mHostResolveManager.LJFF(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("localdns is resolving for host : ");
            sb.append(str);
            StringBuilderCache.release(sb);
            C1A3J c1a3j = this.mHostResolveManager;
            if (((ConcurrentHashMap) c1a3j.LIZLLL).containsKey(str)) {
                futureSubmit = (Future) ((ConcurrentHashMap) c1a3j.LIZLLL).get(str);
            }
            return futureSubmit;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("submit localdns resolve host : ");
        sb2.append(str);
        StringBuilderCache.release(sb2);
        try {
            ExecutorService executorService = mThreadPool;
            final C1A3J c1a3j2 = this.mHostResolveManager;
            final HandlerC435730Gw4 handlerC435730Gw4 = mHttpDnsCollectResultHandler;
            futureSubmit = executorService.submit(new Callable<Void>(str, c1a3j2, handlerC435730Gw4) { // from class: X.1A3F
                public final String a;
                public final C1A3J b;
                public final HandlerC435730Gw4 c;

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
                    extraInfo.setHashTokenValue(-288752998);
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
                public final Void call() throws JSONException, UnknownHostException {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        for (InetAddress inetAddress : InetAddress.getAllByName(this.a)) {
                            if (inetAddress instanceof Inet4Address) {
                                arrayList.add(LIZ(inetAddress));
                            } else if (inetAddress instanceof Inet6Address) {
                                arrayList2.add(LIZ(inetAddress));
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("local dns server returned a invalid address: ");
                                sb3.append(LIZ(inetAddress));
                                StringBuilderCache.release(sb3);
                            }
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("local dns resolved success for host: ");
                        sb4.append(this.a);
                        StringBuilderCache.release(sb4);
                        if (arrayList.size() > 0 || arrayList2.size() > 0) {
                            DnsRecord dnsRecord = new DnsRecord(this.a, System.currentTimeMillis(), arrayList, arrayList2, HttpDns.getService().getLocalDnsCacheTTL().get());
                            C1A3J c1a3j3 = this.b;
                            String str2 = this.a;
                            DnsRecord dnsRecordLIZLLL = c1a3j3.LIZLLL(str2);
                            if (dnsRecordLIZLLL != null) {
                                QmiHandler.removeMessages2(dnsRecordLIZLLL.LJFF, 1);
                            }
                            Message messageObtain = Message.obtain();
                            messageObtain.obj = dnsRecord;
                            messageObtain.what = 1;
                            dnsRecord.LJFF.sendMessageDelayed(messageObtain, HttpDns.getService().getLocalDnsCacheTTL().get() * 1000);
                            ((ConcurrentHashMap) c1a3j3.LIZIZ).put(str2, dnsRecord);
                        }
                    } catch (UnknownHostException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (!HttpDns.getService().isHttpDnsPrefer().get()) {
                        Message messageObtain2 = Message.obtain();
                        messageObtain2.obj = this;
                        messageObtain2.what = 1;
                        Bundle bundle = new Bundle();
                        bundle.putString("localdns_completed_host", this.a);
                        messageObtain2.setData(bundle);
                        sendMessage(messageObtain2);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("send message to collect result handler for host : ");
                        sb5.append(this.a);
                        StringBuilderCache.release(sb5);
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("host", this.a);
                            if (arrayList.size() == 0 && arrayList2.size() == 0) {
                                jSONObject.put("status", "failed");
                                jSONObject.put("result", "");
                            } else {
                                jSONObject.put("status", "succeed");
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.addAll(arrayList2);
                                arrayList3.addAll(arrayList);
                                jSONObject.put("result", arrayList3);
                            }
                            jSONObject.put("rtt", jCurrentTimeMillis2);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("localdns", jSONObject);
                            new JSONObject().put("dispatchersdk", jSONObject2);
                            ((C1A3G) HttpDns.getService().getHttpDnsDepend()).LIZ.LIZ.getClass();
                        } catch (JSONException e2) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                    ((ConcurrentHashMap) this.b.LIZLLL).remove(this.a);
                    return null;
                }

                {
                    this.a = str;
                    this.b = c1a3j2;
                    this.c = handlerC435730Gw4;
                }
            });
            ((ConcurrentHashMap) this.mHostResolveManager.LIZLLL).put(str, futureSubmit);
        } catch (RejectedExecutionException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return futureSubmit;
    }

    public synchronized void doHttpDnsPreload(DnsRecord.CacheStaleReason cacheStaleReason) {
        ConcurrentSkipListSet<String> concurrentSkipListSet = this.mPreResolveHosts;
        if (concurrentSkipListSet != null && concurrentSkipListSet.size() != 0 && this.mPreResolveHosts.size() <= 10) {
            Iterator<String> it = this.mPreResolveHosts.iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                String next = it.next();
                if (!this.mHostResolveManager.LJ(next)) {
                    arrayList.add(next);
                }
            }
            if (arrayList.size() == 0) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("httpdns batch preload for : ");
            sb.append(arrayList);
            StringBuilderCache.release(sb);
            submitHttpDnsResolve(arrayList, cacheStaleReason, false);
        }
    }

    public DnsResult getHttpDnsResultForHostSyncNonBlock(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHttpDnsResultForHostSyncNonBlock for host : ");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (inValidConfigure(str)) {
            return null;
        }
        if (isHttpDnsPrefer().get()) {
            DnsResult dnsResultLookupHttpDnsCache = lookupHttpDnsCache(str, false);
            if (dnsResultLookupHttpDnsCache != null) {
                return dnsResultLookupHttpDnsCache;
            }
            if (!this.mHostResolveManager.LJ(str)) {
                synchronized (this) {
                    if (!this.mHostResolveManager.LJ(str)) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str);
                        submitHttpDnsResolve(arrayList, DnsRecord.CacheStaleReason.CACHE_UNSET, false);
                    }
                }
            }
            return lookupLocalDnsCache(str, false);
        }
        DnsResult dnsResultLookupLocalDnsCache = lookupLocalDnsCache(str, false);
        if (dnsResultLookupLocalDnsCache != null) {
            return dnsResultLookupLocalDnsCache;
        }
        if (!this.mHostResolveManager.LJFF(str)) {
            synchronized (this) {
                if (!this.mHostResolveManager.LJFF(str)) {
                    submitLocalDnsResolve(str);
                }
            }
        }
        return lookupHttpDnsCache(str, false);
    }

    public void setHttpDnsHardCodeIps(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            this.mHardCodeIps.clear();
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    this.mHardCodeIps.add(strOptString);
                }
            }
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(((C1A3G) this.mHttpDnsDepend).LIZ(), "dispatchersdk_httpdns_hardcodeips", 0).edit();
            editorEdit.putString("httpdns_hardcodeips", String.valueOf(jSONArray));
            editorEdit.apply();
        }
    }

    public DnsResult getHttpDnsResultForHostSyncBlock(String str) throws ExecutionException, InterruptedException, TimeoutException {
        Future<Void> futureSubmitLocalDnsResolve;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHttpDnsResultForHostSyncBlock for host : ");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (inValidConfigure(str)) {
            return null;
        }
        if (this.mIsHttpDnsPrefer.get()) {
            DnsResult dnsResultLookupHttpDnsCache = lookupHttpDnsCache(str, false);
            if (dnsResultLookupHttpDnsCache != null) {
                return dnsResultLookupHttpDnsCache;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(0, Boolean.FALSE);
            return getDnsResultInHttpDnsPreferTime(submitHttpDnsAndLocalDnsResolve(str, arrayList, true), str, ((Boolean) arrayList.get(0)).booleanValue());
        }
        DnsResult dnsResultLookupLocalDnsCache = lookupLocalDnsCache(str, false);
        if (dnsResultLookupLocalDnsCache != null) {
            return dnsResultLookupLocalDnsCache;
        }
        if (this.mHostResolveManager.LJFF(str)) {
            C1A3J c1a3j = this.mHostResolveManager;
            if (((ConcurrentHashMap) c1a3j.LIZLLL).containsKey(str)) {
                futureSubmitLocalDnsResolve = (Future) ((ConcurrentHashMap) c1a3j.LIZLLL).get(str);
            }
            return getHttpDnsResultForLocalDnsPreferRequest(str);
        }
        futureSubmitLocalDnsResolve = submitLocalDnsResolve(str);
        if (futureSubmitLocalDnsResolve != null) {
            if (futureSubmitLocalDnsResolve.isDone()) {
                DnsResult dnsResultLookupLocalDnsCache2 = lookupLocalDnsCache(str, true);
                if (dnsResultLookupLocalDnsCache2 == null) {
                    return getHttpDnsResultForLocalDnsPreferRequest(str);
                }
                return dnsResultLookupLocalDnsCache2;
            }
            try {
                futureSubmitLocalDnsResolve.get(this.mLocalDnsTimeout.get() * 1000, TimeUnit.MILLISECONDS);
                DnsResult dnsResultLookupLocalDnsCache3 = lookupLocalDnsCache(str, true);
                if (dnsResultLookupLocalDnsCache3 != null) {
                    return dnsResultLookupLocalDnsCache3;
                }
                return getHttpDnsResultForLocalDnsPreferRequest(str);
            } catch (InterruptedException unused) {
                return getHttpDnsResultForLocalDnsPreferRequest(str);
            } catch (ExecutionException unused2) {
                return getHttpDnsResultForLocalDnsPreferRequest(str);
            } catch (TimeoutException unused3) {
                return getHttpDnsResultForLocalDnsPreferRequest(str);
            }
        }
        return getHttpDnsResultForLocalDnsPreferRequest(str);
    }

    public void onServerConfigChanged(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        boolean z;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("enable_dispatchsdk_httpdns", -1);
        boolean z2 = false;
        if (iOptInt >= 0) {
            AtomicBoolean atomicBoolean = this.mEnableHttpDns;
            if (iOptInt == 1) {
                z = true;
            } else {
                z = false;
            }
            atomicBoolean.set(z);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("dispatch_sdk_httpdns");
        if (jSONObjectOptJSONObject2 == null) {
            return;
        }
        String strOptString = jSONObjectOptJSONObject2.optString("httpdns_domain");
        if (!TextUtils.isEmpty(strOptString)) {
            this.mHttpDnsDomain = strOptString;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("ttnet_tt_http_dns_preload_batch_host");
        if (jSONArrayOptJSONArray != null) {
            this.mPreResolveHosts.clear();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString2 = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString2)) {
                    this.mPreResolveHosts.add(strOptString2);
                }
            }
        }
        int iOptInt2 = jSONObjectOptJSONObject2.optInt("localdns_cache_ttl", -1);
        if (iOptInt2 >= 0) {
            this.mLocalDnsCacheTTL.set(iOptInt2);
        }
        int iOptInt3 = jSONObjectOptJSONObject2.optInt("httpdns_prefer_time_ms", -1);
        if (iOptInt3 >= 0) {
            this.mHttpDnsPreferInterval.set(iOptInt3);
        }
        int iOptInt4 = jSONObjectOptJSONObject2.optInt("httpdns_stale_cache_interval", -1);
        if (iOptInt4 >= 0) {
            this.mHttpDnsRefreshStaleCacheInterval.set(iOptInt4);
        }
        int iOptInt5 = jSONObjectOptJSONObject2.optInt("enable_compare_localdns_httpdns", -1);
        if (iOptInt5 >= 0) {
            this.mEnableCompareLocalDnsHttpDns.set(iOptInt5);
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("httpdns_hardcode_ips");
        if (jSONArrayOptJSONArray2 != null) {
            this.mHardCodeIps.clear();
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                String strOptString3 = jSONArrayOptJSONArray2.optString(i2);
                if (!TextUtils.isEmpty(strOptString3)) {
                    this.mHardCodeIps.add(strOptString3);
                }
            }
        }
        int iOptInt6 = jSONObjectOptJSONObject2.optInt("ttnet_http_dns_prefer", -1);
        if (iOptInt6 >= 0) {
            AtomicBoolean atomicBoolean2 = this.mIsHttpDnsPrefer;
            if (iOptInt6 == 1) {
                z2 = true;
            }
            atomicBoolean2.set(z2);
        }
        int iOptInt7 = jSONObjectOptJSONObject2.optInt("ttnet_http_dns_timeout", -1);
        if (iOptInt7 >= 0) {
            this.mHttpDnsTimeout.set(iOptInt7);
        }
        int iOptInt8 = jSONObjectOptJSONObject2.optInt("ttnet_local_dns_time_out", -1);
        if (iOptInt8 >= 0) {
            this.mLocalDnsTimeout.set(iOptInt8);
        }
    }

    public void setHttpDnsDepend(C1A3H c1a3h) {
        Application application;
        if (this.mHasSetHttpDnsDepend) {
            return;
        }
        if (c1a3h != null) {
            C1A3G c1a3g = (C1A3G) c1a3h;
            if (c1a3g.LIZ() != null) {
                c1a3g.LIZ.LIZ.getClass();
                if (!TextUtils.isEmpty("dig.bdurl.net")) {
                    c1a3g.LIZ.LIZ.getClass();
                    c1a3g.LIZ.LIZ.getClass();
                    if (String.valueOf(AppContextManager.INSTANCE.getAppId()) != null) {
                        c1a3g.LIZ.LIZ.getClass();
                        this.mHttpDnsDepend = c1a3h;
                        if (TextUtils.isEmpty(this.mHttpDnsDomain)) {
                            c1a3g.LIZ.LIZ.getClass();
                            this.mHttpDnsDomain = "dig.bdurl.net";
                        }
                        this.mHasSetHttpDnsDepend = true;
                        detectIpv6Reachable();
                        C1A3J c1a3j = this.mHostResolveManager;
                        Context contextLIZ = ((C1A3G) this.mHttpDnsDepend).LIZ();
                        c1a3j.getClass();
                        if (contextLIZ != null) {
                            IntentFilter intentFilter = new IntentFilter();
                            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(contextLIZ, c1a3j.LJIIJ, intentFilter);
                        }
                        C1A3J c1a3j2 = this.mHostResolveManager;
                        Context contextLIZ2 = ((C1A3G) this.mHttpDnsDepend).LIZ();
                        c1a3j2.getClass();
                        if ((contextLIZ2 instanceof Application) && (application = (Application) contextLIZ2) != null) {
                            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.1A3E
                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityCreated(Activity activity, Bundle bundle) {
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityDestroyed(Activity activity) {
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityPaused(Activity activity) {
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityStarted(Activity activity) {
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityStopped(Activity activity) {
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public final void onActivityResumed(Activity activity) {
                                    HttpDns.getService().detectIpv6Reachable();
                                }
                            });
                        }
                        ((C1A3G) this.mHttpDnsDepend).LIZ.LIZ.getClass();
                        C445060HQn.LIZ = 6;
                        if (this.mPreResolveHosts.size() < 1) {
                            ((C1A3G) this.mHttpDnsDepend).LIZ.LIZ.getClass();
                            ((C1A3G) this.mHttpDnsDepend).LIZ.LIZ.getClass();
                        } else {
                            doHttpDnsPreload(DnsRecord.CacheStaleReason.PRELOAD_BATCH);
                        }
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 5;
                        messageObtain.obj = this;
                        mHttpDnsCollectResultHandler.sendMessage(messageObtain);
                        return;
                    }
                }
            }
        }
        this.mHttpDnsDepend = null;
        throw new IllegalArgumentException("you must set correct httpdns depend");
    }

    @Override // X.InterfaceC435740Gw5
    public void handleMsg(Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (!(obj instanceof HttpDns) && !(obj instanceof C1A3I) && !(obj instanceof C1A3F)) {
                return;
            }
            try {
                if ((obj instanceof HttpDns) && message.what == 2) {
                    HostResolveJob hostResolveJob = (HostResolveJob) message.getData().getSerializable("httpdns_timeout_job_key");
                    if (hostResolveJob == null || !this.mHostResolveManager.LJIIIZ(hostResolveJob)) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("httpdns request not return in httpdns prefer time for host : ");
                    sb.append(hostResolveJob.getHost());
                    StringBuilderCache.release(sb);
                    callbackDnsResultInMainthread(hostResolveJob, lookupLocalDnsCache(hostResolveJob.getHost(), hostResolveJob.isLocalDnsExpired()));
                    this.mHostResolveManager.LJII(hostResolveJob);
                    return;
                }
                if ((obj instanceof C1A3I) && message.what == 3) {
                    ArrayList<String> stringArrayList = message.getData().getStringArrayList("httpdns_completed_hosts");
                    if (stringArrayList != null) {
                        Iterator<String> it = stringArrayList.iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            if (((ConcurrentHashMap) this.mHostResolveManager.LJ).containsKey(next)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("httpdns returned in httpdns prefer time for host : ");
                                sb2.append(stringArrayList);
                                StringBuilderCache.release(sb2);
                                Iterator it2 = ((ConcurrentSkipListSet) ((ConcurrentHashMap) this.mHostResolveManager.LJ).get(next)).iterator();
                                while (it2.hasNext()) {
                                    HostResolveJob hostResolveJob2 = (HostResolveJob) it2.next();
                                    DnsResult dnsResultLookupHttpDnsCache = lookupHttpDnsCache(next, true);
                                    if (getService().isHttpDnsPrefer().get() && dnsResultLookupHttpDnsCache == null) {
                                        dnsResultLookupHttpDnsCache = lookupLocalDnsCache(next, hostResolveJob2.isLocalDnsExpired());
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("httpdns request is returned in prefer time for ");
                                    sb3.append(next);
                                    StringBuilderCache.release(sb3);
                                    callbackDnsResultInMainthread(hostResolveJob2, dnsResultLookupHttpDnsCache);
                                    this.mHostResolveManager.LJII(hostResolveJob2);
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                if ((obj instanceof C1A3F) && message.what == 1) {
                    String string = message.getData().getString("localdns_completed_host");
                    if (string == null || !((ConcurrentHashMap) this.mHostResolveManager.LJFF).containsKey(string)) {
                        return;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("localdns returned in localdns timeout for host : ");
                    sb4.append(string);
                    StringBuilderCache.release(sb4);
                    Iterator it3 = ((ConcurrentSkipListSet) ((ConcurrentHashMap) this.mHostResolveManager.LJFF).get(string)).iterator();
                    while (it3.hasNext()) {
                        HostResolveJob hostResolveJob3 = (HostResolveJob) it3.next();
                        DnsResult dnsResultLookupLocalDnsCache = lookupLocalDnsCache(string, true);
                        if (dnsResultLookupLocalDnsCache == null) {
                            DnsResult dnsResultLookupHttpDnsCache2 = lookupHttpDnsCache(string, false);
                            if (dnsResultLookupHttpDnsCache2 == null) {
                                submitHttpDnsTaskForLocalDnsPreferReq(hostResolveJob3);
                                this.mHostResolveManager.LIZ(hostResolveJob3.getHost(), hostResolveJob3);
                            } else {
                                callbackDnsResultInMainthread(hostResolveJob3, dnsResultLookupHttpDnsCache2);
                            }
                        } else {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("localdns request is returned in timeout for ");
                            sb5.append(string);
                            StringBuilderCache.release(sb5);
                            callbackDnsResultInMainthread(hostResolveJob3, dnsResultLookupLocalDnsCache);
                        }
                        this.mHostResolveManager.LJIIIIZZ(hostResolveJob3);
                    }
                    return;
                }
                if ((obj instanceof HttpDns) && message.what == 3) {
                    HostResolveJob hostResolveJob4 = (HostResolveJob) message.getData().getSerializable("dns_timeout_job_key");
                    if (hostResolveJob4 != null) {
                        C1A3J c1a3j = this.mHostResolveManager;
                        if (!((ConcurrentHashMap) c1a3j.LJFF).containsKey(hostResolveJob4.getHost())) {
                            return;
                        }
                        if (!((ConcurrentSkipListSet) ((ConcurrentHashMap) c1a3j.LJFF).get(hostResolveJob4.getHost())).contains(hostResolveJob4)) {
                            return;
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("local request not return in localdns timeout for host : ");
                        sb6.append(hostResolveJob4.getHost());
                        StringBuilderCache.release(sb6);
                        DnsResult dnsResultLookupHttpDnsCache3 = lookupHttpDnsCache(hostResolveJob4.getHost(), false);
                        if (dnsResultLookupHttpDnsCache3 != null) {
                            callbackDnsResultInMainthread(hostResolveJob4, dnsResultLookupHttpDnsCache3);
                        } else {
                            if (!this.mHostResolveManager.LJ(hostResolveJob4.getHost())) {
                                submitHttpDnsTaskForLocalDnsPreferReq(hostResolveJob4);
                            }
                            this.mHostResolveManager.LIZ(hostResolveJob4.getHost(), hostResolveJob4);
                        }
                        this.mHostResolveManager.LJIIIIZZ(hostResolveJob4);
                        return;
                    }
                    return;
                }
                if ((obj instanceof HttpDns) && message.what == 4) {
                    HostResolveJob hostResolveJob5 = (HostResolveJob) message.getData().getSerializable("dns_timeout_job_key");
                    if (hostResolveJob5 == null || !this.mHostResolveManager.LJIIIZ(hostResolveJob5)) {
                        return;
                    }
                    callbackDnsResultInMainthread(hostResolveJob5, null);
                    this.mHostResolveManager.LJII(hostResolveJob5);
                    return;
                }
                if ((obj instanceof HttpDns) && message.what == 5) {
                    String string2 = KevaSpAopHook.getSharedPreferences(((C1A3G) this.mHttpDnsDepend).LIZ(), "dispatchersdk_httpdns_hardcodeips", 0).getString("httpdns_hardcodeips", "");
                    if (!TextUtils.isEmpty(string2)) {
                        try {
                            JSONArray jSONArray = new JSONArray(string2);
                            for (int i = 0; i < jSONArray.length(); i++) {
                                String strOptString = jSONArray.optString(i);
                                if (!TextUtils.isEmpty(strOptString)) {
                                    this.mHardCodeIps.add(strOptString);
                                }
                            }
                            return;
                        } catch (JSONException unused) {
                            return;
                        }
                    }
                    ConcurrentSkipListSet<String> concurrentSkipListSet = this.mHardCodeIps;
                    ((C1A3P) ((C1A3G) this.mHttpDnsDepend).LIZ.LIZ).getClass();
                    concurrentSkipListSet.addAll(Arrays.asList("34.102.215.99"));
                    return;
                }
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("HTTPDNS-CollectResult handler thread receive a unknown message : ");
                sb7.append(message);
                StringBuilderCache.release(sb7);
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    private void callbackDnsResultInMainthread(HostResolveJob hostResolveJob, DnsResult dnsResult) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doDnsResultCallback for host ");
        sb.append(hostResolveJob.getHost());
        StringBuilderCache.release(sb);
        Message messageObtain = Message.obtain();
        messageObtain.obj = this;
        messageObtain.what = 1;
        Bundle bundle = new Bundle();
        bundle.putSerializable("callback_dnsresult_job_key", hostResolveJob);
        bundle.putSerializable("callback_dnsresult_key", dnsResult);
        messageObtain.setData(bundle);
        this.mMainThreadHandler.sendMessage(messageObtain);
    }

    private DnsResult lookupLocalDnsCache(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lookup localdns cache for host ");
        sb.append(str);
        StringBuilderCache.release(sb);
        DnsResult dnsResult = new DnsResult();
        DnsRecord dnsRecordLIZLLL = this.mHostResolveManager.LIZLLL(str);
        if (dnsRecordLIZLLL == null) {
            return null;
        }
        dnsResult.ipv4List = dnsRecordLIZLLL.LIZIZ;
        dnsResult.ipv6List = dnsRecordLIZLLL.LIZJ;
        if (z) {
            dnsResult.source = DnsResult.Source.LOCALDNS_REQUEST;
            return dnsResult;
        }
        dnsResult.source = DnsResult.Source.LOCALDNS_CACHE;
        return dnsResult;
    }

    private DnsResult lookupHttpDnsCache(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("look up httpdns cache for host ");
        sb.append(str);
        StringBuilderCache.release(sb);
        DnsRecord dnsRecordLIZIZ = this.mHostResolveManager.LIZIZ(str);
        if (dnsRecordLIZIZ == null) {
            return null;
        }
        DnsResult dnsResult = new DnsResult();
        dnsResult.ipv4List = dnsRecordLIZIZ.LIZIZ;
        dnsResult.ipv6List = dnsRecordLIZIZ.LIZJ;
        if (z) {
            if ((dnsRecordLIZIZ.LIZLLL * 1000) + dnsRecordLIZIZ.LJ <= System.currentTimeMillis()) {
                return null;
            }
            dnsResult.source = DnsResult.Source.HTTPDNS_REQUEST;
            return dnsResult;
        }
        if ((dnsRecordLIZIZ.LIZLLL * 1000) + dnsRecordLIZIZ.LJ > System.currentTimeMillis()) {
            dnsResult.source = DnsResult.Source.HTTPDNS_CACHE;
            return dnsResult;
        }
        dnsResult.source = DnsResult.Source.HTTPDNS_STALE_CACHE;
        return dnsResult;
    }

    public DnsResult getHttpDnsResultForHostAsync(String str, C1A3Q c1a3q) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HttpDns::getHttpDnsResultForHostAsync for host ");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (inValidConfigure(str)) {
            return null;
        }
        if (isHttpDnsPrefer().get()) {
            DnsResult dnsResultLookupHttpDnsCache = lookupHttpDnsCache(str, false);
            if (dnsResultLookupHttpDnsCache != null) {
                return dnsResultLookupHttpDnsCache;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(0, Boolean.FALSE);
            submitHttpDnsAndLocalDnsResolve(str, arrayList, false);
            HostResolveJob hostResolveJob = new HostResolveJob(str, c1a3q, ((Boolean) arrayList.get(0)).booleanValue());
            this.mHostResolveManager.LIZ(str, hostResolveJob);
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            messageObtain.obj = this;
            Bundle bundle = new Bundle();
            bundle.putSerializable("httpdns_timeout_job_key", hostResolveJob);
            messageObtain.setData(bundle);
            mHttpDnsCollectResultHandler.sendMessageDelayed(messageObtain, this.mHttpDnsPreferInterval.get());
            return null;
        }
        DnsResult dnsResultLookupLocalDnsCache = lookupLocalDnsCache(str, false);
        if (dnsResultLookupLocalDnsCache != null) {
            return dnsResultLookupLocalDnsCache;
        }
        if (!this.mHostResolveManager.LJFF(str)) {
            submitLocalDnsResolve(str);
        }
        HostResolveJob hostResolveJob2 = new HostResolveJob(str, c1a3q, true);
        C1A3J c1a3j = this.mHostResolveManager;
        synchronized (c1a3j) {
            if (((ConcurrentHashMap) c1a3j.LJFF).containsKey(str)) {
                ((ConcurrentSkipListSet) ((ConcurrentHashMap) c1a3j.LJFF).get(str)).add(hostResolveJob2);
            } else {
                ConcurrentSkipListSet concurrentSkipListSet = new ConcurrentSkipListSet();
                concurrentSkipListSet.add(hostResolveJob2);
                ((ConcurrentHashMap) c1a3j.LJFF).put(str, concurrentSkipListSet);
            }
        }
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = 3;
        messageObtain2.obj = this;
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("dns_timeout_job_key", hostResolveJob2);
        messageObtain2.setData(bundle2);
        mHttpDnsCollectResultHandler.sendMessageDelayed(messageObtain2, this.mLocalDnsTimeout.get() * 1000);
        return null;
    }

    private DnsResult getDnsResultInHttpDnsPreferTime(Future<Void> future, String str, boolean z) throws ExecutionException, InterruptedException, TimeoutException {
        try {
            if (future == null) {
                return lookupLocalDnsCache(str, z);
            }
            if (future.isDone()) {
                DnsResult dnsResultLookupHttpDnsCache = lookupHttpDnsCache(str, true);
                if (dnsResultLookupHttpDnsCache == null) {
                    return lookupLocalDnsCache(str, z);
                }
                return dnsResultLookupHttpDnsCache;
            }
            future.get(getService().getHttpDnsPreferInterval().get(), TimeUnit.MILLISECONDS);
            DnsResult dnsResultLookupHttpDnsCache2 = lookupHttpDnsCache(str, true);
            if (dnsResultLookupHttpDnsCache2 == null) {
                return lookupLocalDnsCache(str, z);
            }
            return dnsResultLookupHttpDnsCache2;
        } catch (InterruptedException unused) {
            return lookupLocalDnsCache(str, z);
        } catch (ExecutionException unused2) {
            return lookupLocalDnsCache(str, z);
        } catch (TimeoutException unused3) {
            return lookupLocalDnsCache(str, z);
        }
    }

    private Future<Void> submitHttpDnsAndLocalDnsResolve(String str, List<Boolean> list, boolean z) {
        Future<Void> futureSubmitHttpDnsResolve;
        DnsRecord dnsRecordLIZLLL = this.mHostResolveManager.LIZLLL(str);
        if (dnsRecordLIZLLL == null || dnsRecordLIZLLL.LJ + (dnsRecordLIZLLL.LIZLLL * 1000) <= System.currentTimeMillis() + this.mHttpDnsPreferInterval.get()) {
            list.set(0, Boolean.TRUE);
            if (!this.mHostResolveManager.LJFF(str)) {
                submitLocalDnsResolve(str);
            }
        }
        if (this.mHostResolveManager.LJ(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("httpdns is resolving for host ");
            sb.append(str);
            StringBuilderCache.release(sb);
            return this.mHostResolveManager.LIZJ(str);
        }
        synchronized (this) {
            if (this.mHostResolveManager.LJ(str)) {
                futureSubmitHttpDnsResolve = this.mHostResolveManager.LIZJ(str);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                futureSubmitHttpDnsResolve = submitHttpDnsResolve(arrayList, DnsRecord.CacheStaleReason.CACHE_UNSET, z);
            }
        }
        return futureSubmitHttpDnsResolve;
    }

    public synchronized Future<Void> submitHttpDnsResolve(List<String> list, final DnsRecord.CacheStaleReason cacheStaleReason, boolean z) {
        Future<Void> futureSubmit = null;
        if (list != null) {
            if (list.size() != 0) {
                for (int i = 0; i < list.size(); i++) {
                    if (this.mHostResolveManager.LJ(list.get(i))) {
                        if (z && list.size() == 1 && i == 0) {
                            futureSubmit = this.mHostResolveManager.LIZJ(list.get(i));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("sync block request for ");
                            sb.append(list.get(i));
                            sb.append(" is resolving");
                            StringBuilderCache.release(sb);
                        }
                        list.remove(list.get(i));
                    }
                }
                if (list.size() == 0) {
                    return futureSubmit;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("submit httpdns resolve for host : ");
                sb2.append(list);
                StringBuilderCache.release(sb2);
                try {
                    ExecutorService executorService = mThreadPool;
                    final String strLIZIZ = C0WHT.LIZIZ(list);
                    final String str = mSdkVersion;
                    final C1A3J c1a3j = this.mHostResolveManager;
                    final HandlerC435730Gw4 handlerC435730Gw4 = mHttpDnsCollectResultHandler;
                    futureSubmit = executorService.submit(new Callable<Void>(strLIZIZ, str, c1a3j, cacheStaleReason, handlerC435730Gw4) { // from class: X.1A3I
                        public final String a;
                        public final C1A3J b;
                        public final String c;
                        public final DnsRecord.CacheStaleReason f;
                        public final HandlerC435730Gw4 h;
                        public final List<String> d = new ArrayList();
                        public final List<String> e = new ArrayList();
                        public int g = 0;

                        /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
                        /* JADX WARN: Removed duplicated region for block: B:35:0x00d4 A[EDGE_INSN: B:35:0x00d4->B:27:0x00d4 BREAK  A[LOOP:2: B:15:0x007e->B:40:0x007e], SYNTHETIC] */
                        @Override // java.util.concurrent.Callable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Void call() throws java.lang.Throwable {
                            /*
                                Method dump skipped, instructions count: 296
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1A3I.call():java.lang.Object");
                        }

                        public final void LIZJ(String str2) {
                            try {
                                if (TextUtils.isEmpty(str2)) {
                                    return;
                                }
                                JSONObject jSONObject = new JSONObject(str2);
                                if (((ArrayList) this.d).size() > 1) {
                                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dns");
                                    if (jSONArrayOptJSONArray == null) {
                                        return;
                                    }
                                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                        LIZLLL(jSONArrayOptJSONArray.optJSONObject(i2));
                                    }
                                } else {
                                    LIZLLL(jSONObject);
                                }
                                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("httpdns_backup_ip");
                                if (jSONArrayOptJSONArray2 != null) {
                                    HttpDns.getService().setHttpDnsHardCodeIps(jSONArrayOptJSONArray2);
                                }
                            } catch (JSONException unused) {
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:52:0x0158  */
                        /* JADX WARN: Removed duplicated region for block: B:56:0x0162 A[Catch: IOException -> 0x0166, TRY_LEAVE, TryCatch #8 {IOException -> 0x0166, blocks: (B:54:0x015d, B:56:0x0162), top: B:91:0x015d }] */
                        /* JADX WARN: Removed duplicated region for block: B:62:0x016d  */
                        /* JADX WARN: Removed duplicated region for block: B:66:0x0177 A[Catch: IOException -> 0x017b, TRY_LEAVE, TryCatch #12 {IOException -> 0x017b, blocks: (B:64:0x0172, B:66:0x0177), top: B:93:0x0172 }] */
                        /* JADX WARN: Removed duplicated region for block: B:74:0x0198 A[Catch: JSONException -> 0x01d1, TRY_ENTER, TryCatch #6 {JSONException -> 0x01d1, blocks: (B:71:0x0185, B:74:0x0198, B:76:0x01a1, B:75:0x019e), top: B:89:0x0185 }] */
                        /* JADX WARN: Removed duplicated region for block: B:75:0x019e A[Catch: JSONException -> 0x01d1, TryCatch #6 {JSONException -> 0x01d1, blocks: (B:71:0x0185, B:74:0x0198, B:76:0x01a1, B:75:0x019e), top: B:89:0x0185 }] */
                        /* JADX WARN: Removed duplicated region for block: B:91:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:93:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.String LIZ(java.lang.String r12) throws java.lang.Throwable {
                            /*
                                Method dump skipped, instructions count: 470
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1A3I.LIZ(java.lang.String):java.lang.String");
                        }

                        public final void LIZLLL(JSONObject jSONObject) {
                            if (jSONObject == null) {
                                return;
                            }
                            String strOptString = jSONObject.optString("host");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("parseSingleHostHttpDnsResponse for host ");
                            sb3.append(strOptString);
                            StringBuilderCache.release(sb3);
                            int iOptInt = jSONObject.optInt("ttl");
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            if (jSONArrayOptJSONArray != null) {
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                    String strOptString2 = jSONArrayOptJSONArray.optString(i2);
                                    if (C434710GuQ.LIZIZ(strOptString2)) {
                                        arrayList2.add(strOptString2);
                                    } else if (C434710GuQ.LIZ(strOptString2)) {
                                        arrayList.add(strOptString2);
                                    } else {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("httpdns server returned a invalid address: ");
                                        sb4.append(strOptString2);
                                        StringBuilderCache.release(sb4);
                                    }
                                }
                            }
                            if (((ArrayList) this.d).contains(strOptString)) {
                                if (arrayList.size() > 0 || arrayList2.size() > 0) {
                                    DnsRecord dnsRecord = new DnsRecord(strOptString, System.currentTimeMillis(), arrayList, arrayList2, iOptInt);
                                    C1A3J c1a3j2 = this.b;
                                    DnsRecord dnsRecordLIZIZ = c1a3j2.LIZIZ(strOptString);
                                    if (dnsRecordLIZIZ != null) {
                                        if (HttpDns.getService().isHttpDnsPrefer().get()) {
                                            QmiHandler.removeMessages2(dnsRecordLIZIZ.LJFF, 0);
                                            QmiHandler.removeMessages2(dnsRecordLIZIZ.LJFF, 2);
                                        } else {
                                            QmiHandler.removeMessages2(dnsRecordLIZIZ.LJFF, 3);
                                        }
                                    }
                                    if (HttpDns.getService().isHttpDnsPrefer().get()) {
                                        Message messageObtain = Message.obtain();
                                        messageObtain.obj = dnsRecord;
                                        messageObtain.what = 2;
                                        dnsRecord.LJFF.sendMessageDelayed(messageObtain, dnsRecord.LIZLLL * 1000);
                                        Message messageObtain2 = Message.obtain();
                                        messageObtain2.obj = dnsRecord;
                                        messageObtain2.what = 0;
                                        dnsRecord.LJFF.sendMessageDelayed(messageObtain2, (dnsRecord.LIZLLL * 1000) + (HttpDns.getService().getHttpDnsRefreshStaleCacheInterval().get() * 1000));
                                    } else {
                                        Message messageObtain3 = Message.obtain();
                                        messageObtain3.obj = dnsRecord;
                                        messageObtain3.what = 3;
                                        dnsRecord.LJFF.sendMessageDelayed(messageObtain3, dnsRecord.LIZLLL * 1000);
                                    }
                                    synchronized (c1a3j2.LIZ.LIZJ()) {
                                        c1a3j2.LIZ.LIZLLL(strOptString, dnsRecord);
                                    }
                                    ((ConcurrentHashMap) this.b.LIZJ).remove(strOptString);
                                    ((ArrayList) this.d).remove(strOptString);
                                }
                            }
                        }

                        {
                            this.c = strLIZIZ;
                            this.a = str;
                            this.b = c1a3j;
                            this.f = cacheStaleReason;
                            this.h = handlerC435730Gw4;
                        }
                    });
                    for (String str2 : list) {
                        ((ConcurrentHashMap) this.mHostResolveManager.LIZJ).put(str2, futureSubmit);
                        if (this.mIsHttpDnsPrefer.get()) {
                            C1A3J c1a3j2 = this.mHostResolveManager;
                            if (c1a3j2.LJI.contains(str2)) {
                                c1a3j2.LJI.remove(str2);
                            }
                        }
                    }
                } catch (RejectedExecutionException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("submit httpdns resolve for host : ");
                    sb3.append(list);
                    sb3.append(" was rejected");
                    StringBuilderCache.release(sb3);
                }
                return futureSubmit;
            }
        }
        return null;
    }
}
