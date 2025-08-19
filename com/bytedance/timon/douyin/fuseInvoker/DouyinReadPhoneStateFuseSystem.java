package com.bytedance.timon.douyin.fuseInvoker;

import X.C0ITF;
import X.C1243720iMR;
import X.C1245210iOq;
import X.C1246130iQK;
import X.C2176641A0l;
import X.C833220Wfd;
import X.C833280Wfj;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Handler;
import android.telephony.PhoneStateListener;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.fuseInvoker.DouyinReadPhoneStateFuseSystem;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.TMEnv;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DouyinReadPhoneStateFuseSystem implements TimonSystem {
    public final Context LIZ;
    public final List<Integer> LIZIZ;

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "ReadPhoneStateFuse";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    /* loaded from: classes41.dex */
    public static final class NetworkTypeProxy {
        public static TelephonyManager LIZ;
        public static C2176641A0l LIZIZ;
        public static final AtomicInteger LIZJ = new AtomicInteger(-1);
        public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
        public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(294));
        public static volatile int LJFF = -1;

        public static void LIZ(TelephonyManager telephonyManager, PhoneStateListener phoneStateListener, int i) {
            if (HeliosOptimize.shouldSkip(100913, telephonyManager)) {
                telephonyManager.listen(phoneStateListener, i);
                return;
            }
            Object[] objArr = {phoneStateListener, Integer.valueOf(i)};
            if (HeliosOptimize.shouldSkip(100913, telephonyManager, objArr)) {
                telephonyManager.listen(phoneStateListener, i);
                return;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/PhoneStateListener;I)V");
            extraInfo.setHashTokenValue(-888765890);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100913, "android/telephony/TelephonyManager", "listen", telephonyManager, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
            telephonyManager.listen(phoneStateListener, i);
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [X.1A0l] */
        public static void LIZIZ(int i) {
            TelephonyManager telephonyManagerCreateForSubscriptionId;
            TelephonyManager telephonyManager = LIZ;
            if (telephonyManager != null) {
                telephonyManagerCreateForSubscriptionId = telephonyManager.createForSubscriptionId(i);
            } else {
                telephonyManagerCreateForSubscriptionId = null;
            }
            LIZ = telephonyManagerCreateForSubscriptionId;
            LJFF = i;
            C2176641A0l c2176641A0l = LIZIZ;
            if (c2176641A0l != null) {
                TelephonyManager telephonyManager2 = LIZ;
                if (telephonyManager2 != null) {
                    LIZ(telephonyManager2, c2176641A0l, 0);
                }
            } else {
                LIZIZ = new PhoneStateListener() { // from class: X.1A0l
                    @Override // android.telephony.PhoneStateListener
                    public final void onDataConnectionStateChanged(int i2, int i3) {
                        super.onDataConnectionStateChanged(i2, i3);
                        TelephonyManager telephonyManager3 = DouyinReadPhoneStateFuseSystem.NetworkTypeProxy.LIZ;
                        DouyinReadPhoneStateFuseSystem.NetworkTypeProxy.LIZJ.set(i3);
                    }
                };
            }
            TelephonyManager telephonyManager3 = LIZ;
            if (telephonyManager3 != null) {
                LIZ(telephonyManager3, LIZIZ, 64);
            }
        }

        public static void LIZJ(Context context) {
            C1243720iMR.LJ("network_type_proxy", "initialize: ");
            LJFF = -1;
            Object systemService = context.getSystemService("phone");
            if (systemService != null) {
                LIZ = (TelephonyManager) systemService;
                LIZIZ(SubscriptionManager.getDefaultDataSubscriptionId());
                Object systemService2 = context.getSystemService("connectivity");
                if (systemService2 != null) {
                    NetworkRequest.Builder builder = new NetworkRequest.Builder();
                    builder.addCapability(12).addTransportType(0);
                    ((ConnectivityManager) systemService2).registerNetworkCallback(builder.build(), new ConnectivityManager.NetworkCallback() { // from class: X.1A0k
                        public AsyncContext _async_context;

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onAvailable(Network network) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                LIZ(network);
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onLost(Network network) {
                            super.onLost(network);
                            TelephonyManager telephonyManager = DouyinReadPhoneStateFuseSystem.NetworkTypeProxy.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onLost: ");
                            sb.append(network);
                            C1243720iMR.LIZ("network_type_proxy", StringBuilderCache.release(sb));
                            DouyinReadPhoneStateFuseSystem.NetworkTypeProxy.LIZJ.set(-1);
                        }

                        public final void LIZ(Network network) {
                            super.onAvailable(network);
                            TelephonyManager telephonyManager = DouyinReadPhoneStateFuseSystem.NetworkTypeProxy.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onAvailable: ");
                            sb.append(network);
                            C1243720iMR.LIZ("network_type_proxy", StringBuilderCache.release(sb));
                            int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
                            if (defaultDataSubscriptionId != DouyinReadPhoneStateFuseSystem.NetworkTypeProxy.LJFF) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onAvailable: defaultDataSub ");
                                sb2.append(DouyinReadPhoneStateFuseSystem.NetworkTypeProxy.LJFF);
                                sb2.append("-->");
                                sb2.append(defaultDataSubscriptionId);
                                C1243720iMR.LJ("network_type_proxy", StringBuilderCache.release(sb2));
                                DouyinReadPhoneStateFuseSystem.NetworkTypeProxy.LIZIZ(defaultDataSubscriptionId);
                            }
                        }
                    });
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
            }
            throw new TypeCastException("null cannot be cast to non-null type android.telephony.TelephonyManager");
        }
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        int iLIZ;
        Object objFirstOrNull;
        if (!TMEnv.LJIL) {
            return true;
        }
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C833280Wfj.class);
            Object objFirstOrNull2 = null;
            if (!(c0itfLIZIZ instanceof C833280Wfj)) {
                c0itfLIZIZ = null;
            }
            C833280Wfj c833280Wfj = (C833280Wfj) c0itfLIZIZ;
            if (c833280Wfj != null) {
                iLIZ = c833280Wfj.a;
            } else {
                iLIZ = c1246130iQK.LIZ();
            }
            int i = 0;
            if (iLIZ != 102600 && iLIZ != 102601) {
                if (iLIZ != 102607 && iLIZ != 102608) {
                    if (this.LIZIZ.contains(Integer.valueOf(iLIZ))) {
                        timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(null, true, true));
                        timonEntity.LIZ(C833220Wfd.class, new C833220Wfd("ReadPhoneStateFuse"));
                        return false;
                    }
                    if ((iLIZ != 102043 && iLIZ != 102044) || Build.VERSION.SDK_INT < 24) {
                        return true;
                    }
                    TelephonyManager telephonyManager = NetworkTypeProxy.LIZ;
                    final Context context = this.LIZ;
                    if (context != null && !NetworkTypeProxy.LIZLLL.getAndSet(true)) {
                        ((Handler) NetworkTypeProxy.LJ.getValue()).post(new Runnable() { // from class: X.0Wfq
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    TelephonyManager telephonyManager2 = DouyinReadPhoneStateFuseSystem.NetworkTypeProxy.LIZ;
                                    DouyinReadPhoneStateFuseSystem.NetworkTypeProxy.LIZJ(context);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.tim.dou.fuseInvoker.DouyinReadPhoneStateFuseSystem$NetworkTypeProxy$initialize$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    TelephonyManager telephonyManager3 = DouyinReadPhoneStateFuseSystem.NetworkTypeProxy.LIZ;
                                    C1243720iMR.LIZLLL("network_type_proxy", "initialize: exception, fallback", e);
                                }
                            }
                        });
                    }
                    timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(Integer.valueOf(NetworkTypeProxy.LIZJ.get()), true, true));
                    timonEntity.LIZ(C833220Wfd.class, new C833220Wfd("ReadPhoneStateFuse"));
                    return false;
                }
                Object[] objArr = c1246130iQK.f;
                if (objArr != null) {
                    objFirstOrNull2 = ArraysKt___ArraysKt.firstOrNull(objArr);
                }
                if (!(objFirstOrNull2 instanceof String) || objFirstOrNull2 == null || !Intrinsics.areEqual(objFirstOrNull2, "android.permission.READ_PHONE_STATE")) {
                    return true;
                }
                timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(0, true, true));
                timonEntity.LIZ(C833220Wfd.class, new C833220Wfd("ReadPhoneStateFuse"));
                return false;
            }
            Object[] objArr2 = c1246130iQK.f;
            if (objArr2 != null) {
                objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(objArr2);
            } else {
                objFirstOrNull = null;
            }
            if (objFirstOrNull instanceof String[]) {
                objFirstOrNull2 = objFirstOrNull;
            }
            String[] strArr = (String[]) objFirstOrNull2;
            if (strArr != null) {
                int length = strArr.length;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    if (Intrinsics.areEqual(strArr[i], "android.permission.READ_PHONE_STATE")) {
                        strArr[i2] = "";
                        timonEntity.LIZ(C833220Wfd.class, new C833220Wfd("ReadPhoneStateFuse"));
                    }
                    i++;
                    i2 = i3;
                }
            }
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }

    public DouyinReadPhoneStateFuseSystem(Context context, List<Integer> list) {
        this.LIZ = context;
        this.LIZIZ = list;
    }
}
