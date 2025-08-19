package com.bytedance.android.livesdk.utils;

import X.C1423250n20;
import X.C1429090nBQ;
import X.C2237351Cao;
import X.C914880Zo3;
import X.C929660aBt;
import X.C929670aBu;
import X.C944720aaB;
import X.InterfaceC1429110nBS;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.MdnsServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class MdnsServiceManager {
    public static final MdnsServiceManager LIZ = new MdnsServiceManager();
    public static final ConcurrentHashMap<String, Pair<Disposable, InterfaceC1429110nBS>> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C1429090nBQ> LIZJ = new ConcurrentHashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r15) {
        /*
            X.0818 r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: X.0818
                static {
                    /*
                        X.0818 r0 = new X.0818
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0818) X.0818.LIZ X.0818
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass0818.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "mdns trace 上报局域网ip"
                        java.lang.Boolean r1 = java.lang.Boolean.FALSE
                        java.lang.String r0 = "live_mdns_monitor_localip"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass0818.<init>():void");
                }
            }
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L11
            java.lang.String r0 = "setting disable"
            return r0
        L11:
            java.lang.String r6 = ""
            r5 = 0
            if (r15 == 0) goto L17
            goto L19
        L17:
            r4 = r5
            goto L1f
        L19:
            java.lang.String r0 = "connectivity"
            java.lang.Object r4 = r15.getSystemService(r0)     // Catch: java.lang.Throwable -> Lad
        L1f:
            boolean r0 = r4 instanceof android.net.ConnectivityManager     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto L26
            android.net.ConnectivityManager r4 = (android.net.ConnectivityManager) r4     // Catch: java.lang.Throwable -> Lad
            goto L27
        L26:
            r4 = r5
        L27:
            if (r4 == 0) goto Laa
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lad
            r0 = 29
            if (r1 < r0) goto Laa
            android.net.Network r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(r4)     // Catch: java.lang.Throwable -> Lad
            android.net.NetworkCapabilities r3 = r4.getNetworkCapabilities(r0)     // Catch: java.lang.Throwable -> Lad
            r2 = 0
            r1 = 1
            if (r3 == 0) goto L42
            boolean r0 = r3.hasTransport(r1)     // Catch: java.lang.Throwable -> Lad
            if (r0 != r1) goto L42
            goto L44
        L42:
            r0 = 0
            goto L45
        L44:
            r0 = 1
        L45:
            if (r0 != 0) goto L56
            if (r3 == 0) goto L51
            r0 = 5
            boolean r0 = r3.hasTransport(r0)     // Catch: java.lang.Throwable -> Lad
            if (r0 != r1) goto L51
            goto L53
        L51:
            r0 = 0
            goto L54
        L53:
            r0 = 1
        L54:
            if (r0 == 0) goto L57
        L56:
            r2 = 1
        L57:
            if (r2 == 0) goto La7
            android.net.Network r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(r4)     // Catch: java.lang.Throwable -> Lad
            android.net.LinkProperties r0 = r4.getLinkProperties(r0)     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto La6
            java.util.List r0 = r0.getLinkAddresses()     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto La6
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lad
            r7.<init>()     // Catch: java.lang.Throwable -> Lad
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> Lad
        L72:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto L8f
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> Lad
            r0 = r1
            android.net.LinkAddress r0 = (android.net.LinkAddress) r0     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto L8d
            java.net.InetAddress r0 = r0.getAddress()     // Catch: java.lang.Throwable -> Lad
        L85:
            boolean r0 = r0 instanceof java.net.Inet4Address     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto L72
            r7.add(r1)     // Catch: java.lang.Throwable -> Lad
            goto L72
        L8d:
            r0 = r5
            goto L85
        L8f:
            r8 = 0
            r11 = 0
            r0 = 10
            kotlin.jvm.internal.AFLambdaS363S0000000_10 r13 = kotlin.jvm.internal.AFLambdaS363S0000000_10.get$arr$(r0)     // Catch: java.lang.Throwable -> Lad
            kotlin.jvm.internal.AFLambdaS363S0000000_10 r13 = (kotlin.jvm.internal.AFLambdaS363S0000000_10) r13     // Catch: java.lang.Throwable -> Lad
            r14 = 31
            r9 = r8
            r10 = r8
            r12 = r8
            r15 = r8
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r7, r8, r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto La6
            return r0
        La6:
            return r6
        La7:
            java.lang.String r6 = "not wifi"
            return r6
        Laa:
            java.lang.String r6 = "VERSION.SDK_INT < Q"
            return r6
        Lad:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ut.mdn"
            java.lang.String r2 = "gwifilocip"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "MdnsServiceManager"
            com.bytedance.android.live.core.log.ALogger.e(r0, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.utils.MdnsServiceManager.LIZ(android.content.Context):java.lang.String");
    }

    public final synchronized boolean LIZLLL(Context context, String serviceType) {
        InterfaceC1429110nBS second;
        Disposable first;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        ConcurrentHashMap<String, Pair<Disposable, InterfaceC1429110nBS>> concurrentHashMap = LIZIZ;
        if (!concurrentHashMap.containsKey(serviceType)) {
            LIZIZ(context, serviceType);
            return false;
        }
        Pair<Disposable, InterfaceC1429110nBS> pair = concurrentHashMap.get(serviceType);
        if (pair != null && (first = pair.getFirst()) != null && (!first.isDisposed())) {
            first.dispose();
        }
        try {
            Pair<Disposable, InterfaceC1429110nBS> pair2 = concurrentHashMap.get(serviceType);
            if (pair2 != null && (second = pair2.getSecond()) != null) {
                second.LIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ut.mdn", "stodis6", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("MdnsServiceManager", th);
        }
        LIZIZ.remove(serviceType);
        LIZIZ(context, serviceType);
        ALogger.i("MdnsServiceManager", "stopDiscovery");
        return true;
    }

    public static void LIZIZ(Context context, String str) throws JSONException {
        String currentUserIdStr;
        String str2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        C1429090nBQ c1429090nBQ = LIZJ.get(str);
        if (c1429090nBQ != null) {
            C944720aaB c944720aaB = new C944720aaB("ttlive_anchor_prefix_discover_services", LiveTracingMonitor.EventModule.PREVIEW);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", c1429090nBQ.LIZIZ);
            jSONObject.put("code", c1429090nBQ.LIZJ);
            c944720aaB.LJIIJ(jSONObject);
            c944720aaB.LJIILIIL(c1429090nBQ.LIZ);
            c944720aaB.LIZ().LIZ();
            try {
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                    currentUserIdStr = "0";
                }
                int i = c1429090nBQ.LIZ;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            str2 = "resolve service success";
                        } else {
                            str2 = "discovery failed,statusCode = " + c1429090nBQ.LIZ;
                        }
                    } else {
                        str2 = "found service success";
                    }
                } else {
                    str2 = "start success";
                }
                String strLIZ = LIZ(context);
                ALogger.i("MdnsServiceManager", strLIZ);
                C929660aBt c929660aBtLIZ = C929670aBu.LIZ("ttlive_anchor_prefix_discover_services", "start_broadcast");
                c929660aBtLIZ.LJIIIZ = 0;
                c929660aBtLIZ.LJ = "webcast_client_broadcast";
                c929660aBtLIZ.LJIIJ = str2;
                c929660aBtLIZ.LJIIIIZZ = currentUserIdStr;
                C2237351Cao traceMeta = c929660aBtLIZ.LIZ();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("service_type", str);
                jSONObject2.put("status_code", c1429090nBQ.LIZ);
                jSONObject2.put("local", strLIZ);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("message", c1429090nBQ.LIZIZ);
                jSONObject3.put("code", c1429090nBQ.LIZJ);
                TraceMonitorConfig traceMonitorConfig = C914880Zo3.LIZ;
                Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
                TraceMonitor.LJI(traceMeta, jSONObject2, jSONObject3, null);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ut.mdn", "rtra1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LIZJ.remove(str);
            ALogger.i("MdnsServiceManager", "reportTrace");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0nBN, android.net.nsd.NsdManager$DiscoveryListener] */
    public static void LIZJ(final String serviceName, final String serviceType, Context context, long j, final C1423250n20 callback) throws JSONException {
        final NsdManager nsdManager;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ConcurrentHashMap<String, Pair<Disposable, InterfaceC1429110nBS>> concurrentHashMap = LIZIZ;
        if (concurrentHashMap.get(serviceType) != null) {
            LIZ.LIZLLL(context, serviceType);
        }
        ConcurrentHashMap<String, C1429090nBQ> concurrentHashMap2 = LIZJ;
        if (!concurrentHashMap2.containsKey(serviceType)) {
            concurrentHashMap2.put(serviceType, new C1429090nBQ());
        }
        Object systemService = context.getSystemService("servicediscovery");
        if ((systemService instanceof NsdManager) && (nsdManager = (NsdManager) systemService) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startDiscovery  manager = ");
            sb.append(nsdManager);
            ALogger.i("MdnsServiceManager", StringBuilderCache.release(sb));
            final ?? r1 = new NsdManager.DiscoveryListener() { // from class: X.0nBN
                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public final void onDiscoveryStopped(String str) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onDiscoveryStopped serviceType:");
                    sb2.append(str);
                    ALogger.e("MdnsServiceManager", StringBuilderCache.release(sb2));
                    callback.LIZJ(str);
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public final void onServiceLost(NsdServiceInfo nsdServiceInfo) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onServiceLost serviceInfo:");
                    sb2.append(nsdServiceInfo);
                    ALogger.e("MdnsServiceManager", StringBuilderCache.release(sb2));
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public final void onDiscoveryStarted(String str) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onDiscoveryStarted serviceType:");
                    sb2.append(str);
                    String strRelease = StringBuilderCache.release(sb2);
                    callback.LIZ(str);
                    ALogger.i("MdnsServiceManager", strRelease);
                    C1429090nBQ c1429090nBQ = MdnsServiceManager.LIZJ.get(str);
                    if (c1429090nBQ != null) {
                        c1429090nBQ.LIZ = 1;
                        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                        c1429090nBQ.LIZIZ = strRelease;
                    }
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public final void onServiceFound(NsdServiceInfo nsdServiceInfo) {
                    String serviceName2;
                    String serviceType2;
                    String serviceName3;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onServiceFound serviceInfo:");
                    if (nsdServiceInfo != null) {
                        serviceName2 = nsdServiceInfo.getServiceName();
                    } else {
                        serviceName2 = null;
                    }
                    sb2.append(serviceName2);
                    sb2.append(", ");
                    if (nsdServiceInfo != null) {
                        serviceType2 = nsdServiceInfo.getServiceType();
                    } else {
                        serviceType2 = null;
                    }
                    sb2.append(serviceType2);
                    final String strRelease = StringBuilderCache.release(sb2);
                    ALogger.i("MdnsServiceManager", strRelease);
                    C1429090nBQ c1429090nBQ = MdnsServiceManager.LIZJ.get(serviceType);
                    if (c1429090nBQ != null && c1429090nBQ.LIZ < 2) {
                        c1429090nBQ.LIZ = 2;
                        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                        c1429090nBQ.LIZIZ = strRelease;
                    }
                    if (nsdServiceInfo != null && (serviceName3 = nsdServiceInfo.getServiceName()) != null && StringsKt__StringsKt.contains$default((CharSequence) serviceName3, (CharSequence) serviceName, false, 2, (Object) null)) {
                        NsdManager nsdManager2 = nsdManager;
                        final InterfaceC1429080nBP interfaceC1429080nBP = callback;
                        final String str = serviceType;
                        nsdManager2.resolveService(nsdServiceInfo, new NsdManager.ResolveListener() { // from class: X.0nBO
                            @Override // android.net.nsd.NsdManager.ResolveListener
                            public final void onServiceResolved(NsdServiceInfo nsdServiceInfo2) {
                                String string;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onServiceResolved serviceInfo:");
                                if (nsdServiceInfo2 != null) {
                                    string = nsdServiceInfo2.toString();
                                } else {
                                    string = null;
                                }
                                sb3.append(string);
                                String strRelease2 = StringBuilderCache.release(sb3);
                                ALogger.i("MdnsServiceManager", strRelease2);
                                if (nsdServiceInfo2 != null) {
                                    InterfaceC1429080nBP interfaceC1429080nBP2 = interfaceC1429080nBP;
                                    String str2 = str;
                                    interfaceC1429080nBP2.LIZIZ(nsdServiceInfo2, null);
                                    C1429090nBQ c1429090nBQ2 = MdnsServiceManager.LIZJ.get(str2);
                                    if (c1429090nBQ2 != null) {
                                        c1429090nBQ2.LIZ = 3;
                                        Intrinsics.checkNotNullParameter(strRelease2, "<set-?>");
                                        c1429090nBQ2.LIZIZ = strRelease2;
                                    }
                                }
                            }

                            @Override // android.net.nsd.NsdManager.ResolveListener
                            public final void onResolveFailed(NsdServiceInfo nsdServiceInfo2, int i) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("ResolveFailed serviceInfo:");
                                sb3.append(nsdServiceInfo2);
                                sb3.append(" errorCode:");
                                sb3.append(i);
                                String strRelease2 = StringBuilderCache.release(sb3);
                                interfaceC1429080nBP.LIZIZ(nsdServiceInfo2, new C1423260n21(strRelease));
                                C1429090nBQ c1429090nBQ2 = MdnsServiceManager.LIZJ.get(str);
                                if (c1429090nBQ2 != null) {
                                    c1429090nBQ2.LIZJ = i;
                                    Intrinsics.checkNotNullParameter(strRelease2, "<set-?>");
                                    c1429090nBQ2.LIZIZ = strRelease2;
                                }
                                ALogger.e("MdnsServiceManager", strRelease2);
                            }
                        });
                    }
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public final void onStartDiscoveryFailed(String str, int i) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("StartDiscoveryFailed serviceType:");
                    sb2.append(str);
                    sb2.append(" errorCode:");
                    sb2.append(i);
                    String strRelease = StringBuilderCache.release(sb2);
                    callback.LIZLLL(strRelease);
                    C1429090nBQ c1429090nBQ = MdnsServiceManager.LIZJ.get(str);
                    if (c1429090nBQ != null) {
                        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                        c1429090nBQ.LIZIZ = strRelease;
                        c1429090nBQ.LIZ = i;
                    }
                    ALogger.e("MdnsServiceManager", strRelease);
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public final void onStopDiscoveryFailed(String str, int i) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("StopDiscoveryFailed serviceType:");
                    sb2.append(str);
                    sb2.append(" errorCode:");
                    sb2.append(i);
                    String strRelease = StringBuilderCache.release(sb2);
                    callback.LIZIZ(null, new C1423260n21(strRelease));
                    C1429090nBQ c1429090nBQ = MdnsServiceManager.LIZJ.get(str);
                    if (c1429090nBQ != null) {
                        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                        c1429090nBQ.LIZIZ = strRelease;
                        c1429090nBQ.LIZ = i;
                    }
                    ALogger.e("MdnsServiceManager", strRelease);
                }
            };
            try {
                nsdManager.discoverServices(serviceType, 1, r1);
                concurrentHashMap.put(serviceType, new Pair<>(Observable.timer(j, TimeUnit.MILLISECONDS).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(context, serviceType, 24), 562), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(334), 562)), new InterfaceC1429110nBS() { // from class: X.0nBR
                    @Override // X.InterfaceC1429110nBS
                    public final void LIZ() {
                        nsdManager.stopServiceDiscovery(r1);
                    }
                }));
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ut.mdn", "stdis6", "java/lang/Throwable", ProfileManager.VERSION);
                String message = th.getMessage();
                if (message == null) {
                    message = "invoke discoverServices exception";
                }
                callback.LIZLLL(message);
                C1429090nBQ c1429090nBQ = LIZJ.get(serviceType);
                if (c1429090nBQ != null) {
                    c1429090nBQ.LIZIZ = message;
                }
                LIZIZ(context, serviceType);
                ALogger.e("MdnsServiceManager", th);
                return;
            }
        }
        callback.LIZLLL("get nsdManager failed");
    }
}
