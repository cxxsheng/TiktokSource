package com.ss.android.ugc.aweme.power.thermal;

import X.C1289540jYL;
import X.C1290030jZ8;
import X.C1757570vjE;
import X.C20036413Lb;
import X.C20064013Vr;
import X.C20064213Vt;
import X.C20064413Vv;
import X.C448001hz;
import X.HandlerC20064113Vs;
import X.InterfaceC20165613oZ;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.bytedance.unitm.api.IThermalStatusDetailListener;
import com.bytedance.unitm.api.IThermalStatusManager;
import com.bytedance.unitm.api.IThermalSurgeListener;
import com.bytedance.unitm.api.SimpleThermalMitigation;
import com.bytedance.unitm.api.ThermalStatus;
import com.bytedance.unitm.api.ThermalStatusConfig;
import com.bytedance.unitm.core.UniteThermal;
import com.bytedance.watson.assist.utils.DebugLog;
import com.douyin.janna.Janna;
import com.douyin.janna.api.CapabilityType;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdLowPowerServiceImpl;
import com.ss.android.ugc.aweme.commercialize.power.IFeedAdLowPowerService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.power.thermal.ThermalMitigation;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;

/* loaded from: classes36.dex */
public final class ThermalMitigation {
    public static volatile ThermalMitigation LJIILJJIL;
    public boolean LIZ;
    public final boolean LIZIZ;
    public C20064013Vr LIZJ;
    public C20064413Vv LIZLLL;
    public IThermalStatusManager LJ;
    public int LJFF;
    public HandlerC20064113Vs LJI;
    public Keva LJII;
    public int LJIIIIZZ;
    public final boolean LJIIIZ;
    public C20064213Vt LJIIJ;
    public C1757570vjE LJIIJJI;
    public C1757570vjE LJIIL;
    public C1757570vjE LJIILIIL;

    public static ThermalMitigation LIZIZ() {
        if (LJIILJJIL == null) {
            synchronized (ThermalMitigation.class) {
                if (LJIILJJIL == null) {
                    LJIILJJIL = new ThermalMitigation();
                }
            }
        }
        return LJIILJJIL;
    }

    public final boolean LIZLLL() {
        int i = this.LJIIIIZZ;
        if (C448001hz.LJFF == null) {
            C448001hz.LIZ();
        }
        if (i >= C448001hz.LIZLLL) {
            return true;
        }
        return false;
    }

    public ThermalMitigation() {
        if (C20036413Lb.LJFF == null) {
            C20036413Lb.LJFF = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "thermal_mitigation_debug_enable", 31744, false));
        }
        this.LIZIZ = C20036413Lb.LJFF.booleanValue();
        this.LJFF = -1;
        this.LJIIIIZZ = 0;
        if (C20036413Lb.LJ == null) {
            C20036413Lb.LJ = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "thermal_mitigation_applog_enable", 31744, false));
        }
        this.LJIIIZ = C20036413Lb.LJ.booleanValue();
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
    }

    public static void LJ(int i) {
        IPowerThermalTransmitter powerThermalTransmitter = ISimPlayerService.CC.get().getPowerThermalTransmitter();
        if (powerThermalTransmitter != null) {
            powerThermalTransmitter.LJIIIIZZ(i);
        }
    }

    public static void LJFF(int i) {
        IFeedAdLowPowerService iFeedAdLowPowerServiceLIZJ = FeedAdLowPowerServiceImpl.LIZJ();
        if (iFeedAdLowPowerServiceLIZJ != null) {
            iFeedAdLowPowerServiceLIZJ.onThermalStatusChanged(i);
        }
    }

    public static void LJII(C20064213Vt c20064213Vt) {
        if (c20064213Vt == null) {
            return;
        }
        C1289540jYL c1289540jYL = new C1289540jYL();
        c1289540jYL.LIZ(Integer.valueOf(c20064213Vt.LIZ), MiPushCommandMessage.KEY_REASON);
        c1289540jYL.LIZIZ(Scene.SCENE_SERVICE, c20064213Vt.LIZIZ);
        c1289540jYL.LIZ(Float.valueOf(c20064213Vt.LIZJ), "base_temp");
        c1289540jYL.LIZ(Float.valueOf(c20064213Vt.LIZLLL), "temp");
        c1289540jYL.LIZ(Integer.valueOf(c20064213Vt.LJ), "duration");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_thermal_mitigation", c1289540jYL.LIZJ(), "com.ss.android.ugc.aweme.power.thermal.ThermalMitigation", "com.ss.android.ugc.aweme.power.thermal.ThermalMitigation", "sendAppLog", "(Lcom/ss/android/ugc/aweme/power/thermal/ThermalMitigation$MitigationInfo;)V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.13Vr] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.13Vv] */
    public final void LIZJ(final Looper looper) {
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.13Vs
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    if (message.what == 1) {
                        ThermalMitigation thermalMitigation = this.r;
                        thermalMitigation.LJI(2, thermalMitigation.LJFF);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ThermalMitigation_init_mHandler");
        this.LJI = (HandlerC20064113Vs) transmitHandler;
        this.LIZJ = new SimpleThermalMitigation() { // from class: X.13Vr
            @Override // com.bytedance.unitm.api.SimpleThermalMitigation, com.bytedance.unitm.api.IThermalMitigation
            public final String getDescription() {
                return "aweme_power";
            }

            @Override // com.bytedance.unitm.api.SimpleThermalMitigation, com.bytedance.unitm.api.IThermalMitigation
            public final void handleThermalStatusDecrease(ThermalStatus thermalStatus) {
                super.handleThermalStatusDecrease(thermalStatus);
                if (thermalStatus != null) {
                    this.LIZ.LJI(1, thermalStatus.status);
                    ThermalMitigation thermalMitigation = this.LIZ;
                    int i = thermalStatus.status;
                    thermalMitigation.LJFF = i;
                    ThermalMitigation.LJ(i);
                    ThermalMitigation.LJFF(this.LIZ.LJFF);
                }
            }

            @Override // com.bytedance.unitm.api.SimpleThermalMitigation, com.bytedance.unitm.api.IThermalMitigation
            public final void handleThermalStatusIncrease(ThermalStatus thermalStatus) {
                super.handleThermalStatusIncrease(thermalStatus);
                if (thermalStatus != null) {
                    if (!this.LIZ.LIZLLL()) {
                        int i = thermalStatus.status;
                        if (C448001hz.LJFF == null) {
                            C448001hz.LIZ();
                        }
                        if (i >= C448001hz.LIZJ) {
                            ThermalMitigation thermalMitigation = this.LIZ;
                            int i2 = thermalMitigation.LJIIIIZZ + 1;
                            if (thermalMitigation.LJII == null) {
                                thermalMitigation.LJII = Keva.getRepo("thermal_mitigation");
                            }
                            Keva keva = thermalMitigation.LJII;
                            if (keva != null) {
                                keva.storeInt("high_count_2", i2);
                                thermalMitigation.LJIIIIZZ = i2;
                            }
                        }
                    }
                    this.LIZ.LIZ(1, thermalStatus.status);
                    ThermalMitigation thermalMitigation2 = this.LIZ;
                    int i3 = thermalStatus.status;
                    thermalMitigation2.LJFF = i3;
                    ThermalMitigation.LJ(i3);
                    ThermalMitigation.LJFF(this.LIZ.LJFF);
                }
            }
        };
        this.LIZLLL = new IThermalSurgeListener() { // from class: X.13Vv
            @Override // com.bytedance.unitm.api.IThermalSurgeListener
            public final void onThermalSurge(float f, float f2, long j) {
                if (f > 34.0f) {
                    ThermalMitigation thermalMitigation = this.LIZ;
                    thermalMitigation.LIZ(0, thermalMitigation.LJFF);
                }
            }
        };
        if (this.LJII == null) {
            this.LJII = Keva.getRepo("thermal_mitigation");
        }
        Keva keva = this.LJII;
        if (keva != null) {
            this.LJIIIIZZ = keva.getInt("high_count_2", 0);
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        UniteThermal.getInstance(appContextManager.getApplicationContext()).registerThermalMitigation(this.LIZJ);
        IThermalStatusManager thermalStatusManager = UniteThermal.getInstance(appContextManager.getApplicationContext()).getThermalStatusManager();
        this.LJ = thermalStatusManager;
        if (thermalStatusManager != null) {
            if (C20036413Lb.LJI == null) {
                C20036413Lb.LJI = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "thermal_mitigation_oem_enable", 31744, false));
            }
            if (C20036413Lb.LJI.booleanValue()) {
                ThermalStatusConfig thermalStatusConfig = new ThermalStatusConfig();
                thermalStatusConfig.enableStatusSourceOem = true;
                this.LJ.updateConfig(thermalStatusConfig);
                this.LJ.addThermalStatusDetailListener(new IThermalStatusDetailListener() { // from class: X.13Vu
                    public int LIZ = -1;

                    @Override // com.bytedance.unitm.api.IThermalStatusDetailListener
                    public final String getDescription() {
                        return "thermal_mitigation";
                    }

                    @Override // com.bytedance.unitm.api.IThermalStatusDetailListener
                    public final void onThermalStatusChanged(ThermalStatus thermalStatus) {
                        int i;
                        int i2;
                        if (thermalStatus != null && (i = this.LIZ) != (i2 = thermalStatus.oemStatus)) {
                            if (i2 > i) {
                                this.LIZIZ.LIZ(1, i2);
                                ThermalMitigation thermalMitigation = this.LIZIZ;
                                int i3 = thermalStatus.oemStatus;
                                thermalMitigation.getClass();
                                ThermalMitigation.LJ(i3);
                                ThermalMitigation thermalMitigation2 = this.LIZIZ;
                                int i4 = thermalStatus.oemStatus;
                                thermalMitigation2.getClass();
                                ThermalMitigation.LJFF(i4);
                            } else if (i2 < i) {
                                this.LIZIZ.LJI(1, i2);
                                ThermalMitigation thermalMitigation3 = this.LIZIZ;
                                int i5 = thermalStatus.oemStatus;
                                thermalMitigation3.getClass();
                                ThermalMitigation.LJ(i5);
                                ThermalMitigation thermalMitigation4 = this.LIZIZ;
                                int i6 = thermalStatus.oemStatus;
                                thermalMitigation4.getClass();
                                ThermalMitigation.LJFF(i6);
                            }
                            this.LIZ = thermalStatus.oemStatus;
                        }
                    }
                });
                C1290030jZ8.LIZ.LIZLLL(new InterfaceC20165613oZ() { // from class: X.13Vw
                    @Override // X.InterfaceC20165613oZ
                    public void onEvent(C20037413Ll c20037413Ll) {
                    }
                }, new ArrayList<Integer>() { // from class: com.ss.android.ugc.aweme.power.thermal.ThermalMitigation.1
                    {
                        add(13);
                        add(10);
                    }
                });
            }
            if (C448001hz.LJFF == null) {
                C448001hz.LIZ();
            }
            float f = C448001hz.LIZ;
            if (C448001hz.LJFF == null) {
                C448001hz.LIZ();
            }
            this.LJ.addThermalSurgeListener(this.LIZLLL, f, C448001hz.LIZIZ * 1000);
            this.LJFF = this.LJ.getCurrentThermalStatus();
            if (!LIZLLL()) {
                int i = this.LJFF;
                if (C448001hz.LJFF == null) {
                    C448001hz.LIZ();
                }
                if (i >= C448001hz.LIZJ) {
                    int i2 = this.LJIIIIZZ + 1;
                    if (this.LJII == null) {
                        this.LJII = Keva.getRepo("thermal_mitigation");
                    }
                    Keva keva2 = this.LJII;
                    if (keva2 != null) {
                        keva2.storeInt("high_count_2", i2);
                        this.LJIIIIZZ = i2;
                    }
                }
            }
            LIZ(1, this.LJFF);
            LJ(this.LJFF);
            LJFF(this.LJFF);
        }
        if (this.LIZIZ) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.ss.android.ugc.aweme.action.thermal");
            Context applicationContext = appContextManager.getApplicationContext();
            if (applicationContext != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(applicationContext, new BroadcastReceiver() { // from class: X.13L8
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public final void LIZ(Intent intent) {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        Float fValueOf = Float.valueOf(intent.getFloatExtra("temp", 0.0f));
                        IThermalStatusManager iThermalStatusManager = this.LIZ.LJ;
                        if (iThermalStatusManager != null) {
                            iThermalStatusManager.setDebugTemp(fValueOf.floatValue());
                        }
                        C20038213Lt.LIZ().LIZIZ(0L, new Runnable() { // from class: X.13mG
                            @Override // java.lang.Runnable
                            public final void run() {
                                Janna janna = C1290030jZ8.LIZ;
                                if (janna != null && !janna.LIZ) {
                                    janna.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
                                }
                                C20156413n5 c20156413n5LJFF = null;
                                if (janna != null) {
                                    if (!janna.LIZ) {
                                        C1282260jMb.LIZ("", "getPowerStats, janna not init");
                                    } else {
                                        C20164113oK c20164113oK = janna.LIZIZ;
                                        AbstractC20163113oA abstractC20163113oA = c20164113oK.LIZIZ;
                                        if (abstractC20163113oA == null) {
                                            C1282260jMb.LIZ("PlatformAdapter", "getPowerStats, process null");
                                        } else if (!abstractC20163113oA.LJI(CapabilityType.GET_POWER_STATS)) {
                                            C1282260jMb.LIZ("PlatformAdapter", "getPowerStats, not has this capability");
                                        } else {
                                            c20156413n5LJFF = c20164113oK.LIZIZ.LJFF(null, null, 610000L);
                                        }
                                    }
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("getPowerDetail, last duration:");
                                sb.append(610000L);
                                sb.append(",stats:");
                                sb.append(c20156413n5LJFF);
                                DebugLog.LIZLLL("POWER_Utils", StringBuilderCache.release(sb));
                            }
                        });
                    }
                }, intentFilter);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e A[Catch: all -> 0x0072, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x0009, B:8:0x000c, B:10:0x0013, B:11:0x001c, B:13:0x0022, B:16:0x002e, B:18:0x0032, B:20:0x0037, B:22:0x003b, B:23:0x003e, B:26:0x0044, B:32:0x004e, B:33:0x0058, B:35:0x005e, B:36:0x0062), top: B:43:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e A[Catch: all -> 0x0072, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x0009, B:8:0x000c, B:10:0x0013, B:11:0x001c, B:13:0x0022, B:16:0x002e, B:18:0x0032, B:20:0x0037, B:22:0x003b, B:23:0x003e, B:26:0x0044, B:32:0x004e, B:33:0x0058, B:35:0x005e, B:36:0x0062), top: B:43:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJI(int r6, int r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            r3 = 2
            r4 = 0
            if (r7 > r3) goto L2b
            X.0vjE r0 = r5.LJIILIIL     // Catch: java.lang.Throwable -> L72
            if (r0 == 0) goto Lc
            r0.LIZ(r4)     // Catch: java.lang.Throwable -> L72
        Lc:
            boolean r0 = X.C13LY.LIZJ()     // Catch: java.lang.Throwable -> L72
            r2 = 4
            if (r0 == 0) goto L1c
            com.ss.android.ugc.aweme.power.degrade.DegradeManager r1 = com.ss.android.ugc.aweme.power.degrade.DegradeManager.LIZLLL()     // Catch: java.lang.Throwable -> L72
            r0 = 8
            r1.LIZIZ(r0, r2, r4)     // Catch: java.lang.Throwable -> L72
        L1c:
            boolean r0 = X.C13LY.LIZLLL()     // Catch: java.lang.Throwable -> L72
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.power.degrade.DegradeManager r1 = com.ss.android.ugc.aweme.power.degrade.DegradeManager.LIZLLL()     // Catch: java.lang.Throwable -> L72
            r0 = 9
            r1.LIZIZ(r0, r2, r4)     // Catch: java.lang.Throwable -> L72
        L2b:
            r1 = 1
            if (r7 > r1) goto L3e
            X.0vjE r0 = r5.LJIIL     // Catch: java.lang.Throwable -> L72
            if (r0 == 0) goto L35
            r0.LIZ(r4)     // Catch: java.lang.Throwable -> L72
        L35:
            if (r7 > 0) goto L3e
            X.0vjE r0 = r5.LJIIJJI     // Catch: java.lang.Throwable -> L72
            if (r0 == 0) goto L3e
            r0.LIZ(r4)     // Catch: java.lang.Throwable -> L72
        L3e:
            X.13Vt r4 = r5.LJIIJ     // Catch: java.lang.Throwable -> L72
            if (r4 == 0) goto L70
            if (r6 != r1) goto L4a
            int r0 = r4.LJI     // Catch: java.lang.Throwable -> L72
            if (r7 <= r0) goto L4e
            monitor-exit(r5)
            return
        L4a:
            if (r6 != r3) goto L4e
            r0 = -1
            goto L58
        L4e:
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L72
            X.13Vt r0 = r5.LJIIJ     // Catch: java.lang.Throwable -> L72
            long r0 = r0.LJFF     // Catch: java.lang.Throwable -> L72
            long r2 = r2 - r0
            int r0 = (int) r2     // Catch: java.lang.Throwable -> L72
        L58:
            r4.LJ = r0     // Catch: java.lang.Throwable -> L72
            com.bytedance.unitm.api.IThermalStatusManager r0 = r5.LJ     // Catch: java.lang.Throwable -> L72
            if (r0 == 0) goto L6d
            float r1 = r0.getCurrentBatteryTemp()     // Catch: java.lang.Throwable -> L72
        L62:
            X.13Vt r0 = r5.LJIIJ     // Catch: java.lang.Throwable -> L72
            r0.LIZLLL = r1     // Catch: java.lang.Throwable -> L72
            LJII(r0)     // Catch: java.lang.Throwable -> L72
            r0 = 0
            r5.LJIIJ = r0     // Catch: java.lang.Throwable -> L72
            goto L70
        L6d:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L62
        L70:
            monitor-exit(r5)
            return
        L72:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.power.thermal.ThermalMitigation.LJI(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0090 A[Catch: all -> 0x00ee, TryCatch #0 {, blocks: (B:3:0x0001, B:10:0x000e, B:12:0x0012, B:14:0x0016, B:16:0x001a, B:21:0x0026, B:23:0x003c, B:25:0x0040, B:26:0x0043, B:28:0x004b, B:30:0x0053, B:31:0x0058, B:32:0x0060, B:34:0x0065, B:35:0x0077, B:45:0x008c, B:47:0x0090, B:48:0x009b, B:50:0x00a2, B:52:0x00a7, B:53:0x00b2, B:55:0x00b9, B:57:0x00be, B:58:0x00c9, B:60:0x00d4, B:61:0x00dd, B:63:0x00e3), top: B:69:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a2 A[Catch: all -> 0x00ee, TryCatch #0 {, blocks: (B:3:0x0001, B:10:0x000e, B:12:0x0012, B:14:0x0016, B:16:0x001a, B:21:0x0026, B:23:0x003c, B:25:0x0040, B:26:0x0043, B:28:0x004b, B:30:0x0053, B:31:0x0058, B:32:0x0060, B:34:0x0065, B:35:0x0077, B:45:0x008c, B:47:0x0090, B:48:0x009b, B:50:0x00a2, B:52:0x00a7, B:53:0x00b2, B:55:0x00b9, B:57:0x00be, B:58:0x00c9, B:60:0x00d4, B:61:0x00dd, B:63:0x00e3), top: B:69:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZ(int r7, int r8) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.power.thermal.ThermalMitigation.LIZ(int, int):void");
    }
}
