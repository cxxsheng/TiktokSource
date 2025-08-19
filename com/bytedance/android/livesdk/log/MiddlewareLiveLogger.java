package com.bytedance.android.livesdk.log;

import X.C1606010rmm;
import X.C1621630sBy;
import X.C2177131A2i;
import X.C2359231HGs;
import X.C2359241HGt;
import X.C935280aKx;
import X.C935600aLT;
import X.InterfaceC2359281HGx;
import Y.AConsumerS138S0100000_51;
import Y.AConsumerS198S0000000_51;
import Y.AOSubscribeS786S0100000_51;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class MiddlewareLiveLogger implements ILiveLogger {
    public static final TokenCert LIZLLL = TokenCert.with("bpea-livelogger_get_network_type");
    public static String LJ = "0";
    public static volatile MiddlewareLiveLogger LJFF;
    public static ExecutorService LJI;
    public ILoggerLifeManagerService LIZ = (ILoggerLifeManagerService) ServiceManager.getService(ILoggerLifeManagerService.class);
    public Disposable LIZIZ = Observable.create(new AOSubscribeS786S0100000_51(this, 3)).observeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51(this, 24), new AConsumerS198S0000000_51(1));
    public ObservableEmitter<C2359231HGs> LIZJ;

    public static boolean enableAsyncReport() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final Map<Object, InterfaceC2359281HGx> getSendLogFilter() {
        ILoggerLifeManagerService iLoggerLifeManagerService = this.LIZ;
        if (iLoggerLifeManagerService == null) {
            return null;
        }
        return iLoggerLifeManagerService.getSendLogFilter();
    }

    public static MiddlewareLiveLogger inst() {
        MiddlewareLiveLogger middlewareLiveLogger;
        if (LJFF == null) {
            synchronized (ILiveLogger.class) {
                if (LJFF == null) {
                    LJFF = new MiddlewareLiveLogger();
                }
                middlewareLiveLogger = LJFF;
            }
            return middlewareLiveLogger;
        }
        return LJFF;
    }

    public static String LIZ() {
        NetworkUtils.NetworkType networkType;
        Integer networkType2;
        TokenCert tokenCert = LIZLLL;
        int[] iArr = C2177131A2i.LIZ;
        Context contextLJI = C1621630sBy.LJI();
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) contextLJI.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                if (1 == type) {
                    networkType = NetworkUtils.NetworkType.WIFI;
                } else if (type != 0 || (networkType2 = TelephonyManagerEntry.getNetworkType((TelephonyManager) contextLJI.getSystemService("phone"), tokenCert)) == null) {
                    networkType = NetworkUtils.NetworkType.MOBILE;
                } else {
                    switch (networkType2.intValue()) {
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            networkType = NetworkUtils.NetworkType.MOBILE_3G;
                            break;
                        case 4:
                        case 7:
                        case 11:
                        default:
                            networkType = NetworkUtils.NetworkType.MOBILE;
                            break;
                        case 13:
                            networkType = NetworkUtils.NetworkType.MOBILE_4G;
                            break;
                    }
                }
            } else {
                networkType = NetworkUtils.NetworkType.NONE;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.log.mid2", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
            networkType = NetworkUtils.NetworkType.MOBILE;
        }
        int i = iArr[networkType.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            if (i != 5) {
                return "none";
            }
            return "wifi";
        }
        if (C1606010rmm.LIZIZ.config().LJJLIIIJLLLLLLLZ().LIZIZ()) {
            return "free_card";
        }
        return "limited_data";
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public InterfaceC2359281HGx removeSendLogFilter(Object obj) {
        ILoggerLifeManagerService iLoggerLifeManagerService = this.LIZ;
        if (iLoggerLifeManagerService == null) {
            return null;
        }
        InterfaceC2359281HGx interfaceC2359281HGxRemoveSendLogFilter = iLoggerLifeManagerService.removeSendLogFilter(obj);
        if (interfaceC2359281HGxRemoveSendLogFilter != null) {
            interfaceC2359281HGxRemoveSendLogFilter.A1();
        }
        return interfaceC2359281HGxRemoveSendLogFilter;
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public void sendLog(String str) {
        sendLog(str, null, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public final void sendFeedClickLog(int i) {
        HashMap map = new HashMap();
        if (i == 1) {
            map.put("action_type", "click");
        } else {
            map.put("action_type", "show");
        }
        inst().sendLog("livesdk_more_anchor_live_take_button", map, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public ILiveLogFilter getFilter(Class cls) {
        ILoggerLifeManagerService iLoggerLifeManagerService = this.LIZ;
        if (iLoggerLifeManagerService != null && iLoggerLifeManagerService.getMap() != null && this.LIZ.getMap().containsKey(cls)) {
            return this.LIZ.getMap().get(cls);
        }
        ILoggerLifeManagerService iLoggerLifeManagerService2 = this.LIZ;
        if (iLoggerLifeManagerService2 != null && iLoggerLifeManagerService2.getFakeTempMap() != null && this.LIZ.getFakeTempMap().containsKey(cls)) {
            return this.LIZ.getFakeTempMap().get(cls);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public <T> void register(Class<? extends T> cls, ILiveLogFilter<? extends T> iLiveLogFilter) {
        ILoggerLifeManagerService iLoggerLifeManagerService = this.LIZ;
        if (iLoggerLifeManagerService != null) {
            iLoggerLifeManagerService.register(cls, iLiveLogFilter);
        }
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public void sendLog(String str, Object... objArr) {
        sendLog(str, null, objArr);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public boolean addSendLogFilter(Object obj, InterfaceC2359281HGx interfaceC2359281HGx) {
        ILoggerLifeManagerService iLoggerLifeManagerService = this.LIZ;
        if (iLoggerLifeManagerService == null) {
            return false;
        }
        return iLoggerLifeManagerService.addSendLogFilter(obj, interfaceC2359281HGx);
    }

    public final void LIZIZ(String str, Map<String, String> map) {
        if (!StringUtils.isEmpty(str) && this.LIZ != null) {
            try {
                map = LiveLoggerHelper.INSTANCE.handleLog(str, map);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.log.mid2", "lint1", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.LIZ.onSendAppLog(str, map);
            this.LIZ.afterSendAppLog(str, map);
        }
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public void sendLogAsync(String str, Map<String, String> map, Object... objArr) {
        sendLogWithPrefixCheck(str, true, true, map, objArr);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public void sendLogNoPrefix(String str, Map<String, String> map, Object... objArr) {
        sendLogWithPrefixCheck(str, false, false, map, objArr);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public void sendLog(String str, Map<String, String> map, Object... objArr) {
        boolean z;
        if (map != null && map.containsKey("escape_prefix_check")) {
            z = true;
            map.remove("escape_prefix_check");
        } else {
            z = false;
        }
        sendLogWithPrefixCheck(str, !z, false, map, objArr);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public void sendLogTotallyAsync(final String str, final Map<String, String> map, final Object... objArr) {
        C935280aKx c935280aKx = C935280aKx.LIZ;
        Runnable runnable = new Runnable() { // from class: X.1HGu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.d.LIZJ(str, true, false, map, objArr);
            }
        };
        final C2359241HGt c2359241HGt = new C2359241HGt(this, str, map, objArr);
        Intrinsics.checkNotNullParameter(c935280aKx, "<this>");
        if (C935600aLT.LIZ.getValue().getEnable()) {
            C935280aKx.LIZ(runnable, "MiddlewareLiveLogger");
            return;
        }
        if (LJI == null) {
            LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        }
        ExecutorService executorService = LJI;
        if (executorService != null) {
            executorService.submit(new Runnable() { // from class: X.1HGr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2359241HGt c2359241HGt2 = c2359241HGt;
                    c2359241HGt2.LIZLLL.LIZJ(c2359241HGt2.LIZ, true, false, c2359241HGt2.LIZIZ, c2359241HGt2.LIZJ);
                }
            });
        } else {
            LIZJ(str, true, false, map, objArr);
        }
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public void sendLogWithPrefixCheck(String str, boolean z, Map<String, String> map, Object... objArr) {
        sendLogWithPrefixCheck(str, z, false, map, objArr);
    }

    @Override // com.bytedance.android.livesdk.log.ILiveLogger
    public void sendLogWithPrefixCheck(String str, boolean z, boolean z2, Map<String, String> map, Object... objArr) {
        LIZJ(str, z, z2, map, objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r7, boolean r8, boolean r9, java.util.Map<java.lang.String, java.lang.String> r10, java.lang.Object... r11) {
        /*
            r6 = this;
            java.lang.String r2 = "getValue(...)"
            com.bytedance.android.livesdk.log.ILoggerLifeManagerService r0 = r6.LIZ
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.String r3 = r0.onChangeEventName(r8, r7)
            kotlin.Lazy<com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.LiveAppLoggerConfig> r1 = com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.LiveAppLoggerConfig.LIZJ     // Catch: java.lang.Exception -> L42
            java.lang.Object r0 = r1.getValue()     // Catch: java.lang.Exception -> L42
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.Exception -> L42
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.LiveAppLoggerConfig r0 = (com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.LiveAppLoggerConfig) r0     // Catch: java.lang.Exception -> L42
            boolean r0 = r0.LIZ()     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r1.getValue()     // Catch: java.lang.Exception -> L42
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.Exception -> L42
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.LiveAppLoggerConfig r0 = (com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.LiveAppLoggerConfig) r0     // Catch: java.lang.Exception -> L42
            java.util.Set r1 = r0.LIZIZ()     // Catch: java.lang.Exception -> L42
            if (r1 == 0) goto L39
            int r0 = r1.size()     // Catch: java.lang.Exception -> L42
            if (r0 <= 0) goto L39
            boolean r0 = r1.contains(r3)     // Catch: java.lang.Exception -> L42
            r0 = r0 ^ 1
            if (r0 == 0) goto L4e
        L39:
            com.bytedance.android.livesdk.log.ILoggerLifeManagerService r0 = r6.LIZ
            boolean r0 = r0.needDropEventBySampling(r3)
            if (r0 == 0) goto L4e
            return
        L42:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.log.mid2"
            java.lang.String r0 = "needEnablePreDropSamplingEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
        L4e:
            kotlin.Lazy r0 = com.bytedance.android.livesdk.ability.LiveLoggerScheduleAtomicAbility.LIZ
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = com.bytedance.android.livesdk.ability.LiveLoggerScheduleAtomicAbility.LIZIZ
            if (r0 == 0) goto L68
            kotlin.Lazy r0 = com.bytedance.android.livesdk.ability.LiveLoggerScheduleAtomicAbility.LIZ
            java.lang.Object r0 = r0.getValue()
            java.util.HashSet r0 = (java.util.HashSet) r0
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L68
            return
        L68:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            com.bytedance.android.livesdk.log.ILoggerLifeManagerService r0 = r6.LIZ
            r0.beforeExecuteLogFilter(r2)
            com.bytedance.android.livesdk.log.ILoggerLifeManagerService r0 = r6.LIZ
            r0.onExecuteLogFilter(r10, r2, r11)
            com.bytedance.android.livesdk.log.ILoggerLifeManagerService r0 = r6.LIZ
            r0.afterExecuteLogFilter()
            com.bytedance.android.livesdk.log.ILoggerLifeManagerService r0 = r6.LIZ
            r0.beforeSendAppLog(r3, r2)
            if (r9 == 0) goto L94
            io.reactivex.ObservableEmitter<X.1HGs> r1 = r6.LIZJ
            if (r1 == 0) goto L90
            X.1HGs r0 = new X.1HGs
            r0.<init>(r3, r2)
            r1.onNext(r0)
            return
        L90:
            r6.LIZIZ(r3, r2)
            return
        L94:
            r6.LIZIZ(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.log.MiddlewareLiveLogger.LIZJ(java.lang.String, boolean, boolean, java.util.Map, java.lang.Object[]):void");
    }
}
