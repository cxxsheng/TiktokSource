package com.ss.android.ugc.aweme.player.dasp;

import X.AbstractC200020137v;
import X.AnonymousClass1385;
import X.C0INL;
import X.C1238730iEO;
import X.C138D;
import X.C200017137s;
import X.C438010Gzk;
import Y.AConsumerS127S0100000_40;
import android.os.Build;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.google.gson.JsonObject;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.block.BlockCheckServiceImpl;
import com.ss.android.ugc.aweme.player.dasp.signal.DaspBackgroundSignal;
import com.ss.android.ugc.aweme.player.dasp.system.SystemMemoryHelper;
import com.ss.android.ugc.aweme.pythia.PythiaPerfLevel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.dasp.DaspMLFeatureCenter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.DaspSignalConfig;
import com.ss.android.ugc.playerkit.exp.model.SampleSignal;
import com.ss.android.ugc.playerkit.exp.model.SolariaSignal;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.utils.ScreenUtils;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DaspSignalMonitor {
    public static boolean LIZIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(749));
    public static final ConcurrentHashMap<String, List<String>> LIZJ = new ConcurrentHashMap<>();

    /* JADX WARN: Type inference failed for: r1v17, types: [X.137u] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.137t] */
    public static void LIZ() {
        Lazy lazy = LIZ;
        boolean z = false;
        if (!((DaspSignalConfig) lazy.getValue()).getEnable()) {
            SimRadar.warnScan("DASP", "[DASP-SL] Monitor Disable", new Object[0]);
            return;
        }
        if (LIZIZ) {
            SimRadar.warnScan("DASP", "[DASP-SL] Monitor Repeated Start", new Object[0]);
            return;
        }
        LIZIZ = true;
        Lazy<DaspSignalConfig> lazy2 = DaspSampleSignal.LJ;
        if (lazy2.getValue().getProbeInterval() <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[DASP-SL] Sample Signal Manager Exception | probeInterval illegal : ");
            sb.append(lazy2.getValue().getProbeInterval());
            SimRadar.warnScan("DASP", StringBuilderCache.release(sb), new Object[0]);
        } else {
            final SampleSignal sampleSignalLIZJ = C200017137s.LIZJ("dynamic_score_main");
            if (sampleSignalLIZJ != null) {
                new DaspSampleSignal(sampleSignalLIZJ) { // from class: X.137P
                    public final C137O LJIIIIZZ;

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZ() {
                        return "dynamic_score_main";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZLLL() {
                        return "float";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final void LIZIZ() {
                        C137O observer = this.LJIIIIZZ;
                        Intrinsics.checkNotNullParameter(observer, "observer");
                        AnonymousClass1373.LIZJ(C1017470cTW.LIZIZ);
                        C1017470cTW.LIZ.add(observer);
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LJ() {
                        float fLIZIZ;
                        InterfaceC1013140cMX interfaceC1013140cMX;
                        InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
                        if (interfaceC1279060jHRLIZ != null && (interfaceC1013140cMX = ((C987680bhT) interfaceC1279060jHRLIZ).LIZ) != null) {
                            fLIZIZ = interfaceC1013140cMX.LIZIZ();
                        } else {
                            fLIZIZ = -1.0f;
                        }
                        return String.valueOf(fLIZIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.137O] */
                    {
                        super(sampleSignalLIZJ);
                        Intrinsics.checkNotNullParameter(sampleSignalLIZJ, "config");
                        this.LJIIIIZZ = new InterfaceC1017490cTY() { // from class: X.137O
                            @Override // X.InterfaceC1017490cTY
                            public final void onUpdate(float f) {
                                C137P c137p = this.LIZ;
                                String v = String.valueOf(f);
                                c137p.getClass();
                                Intrinsics.checkNotNullParameter(v, "v");
                                c137p.LIZLLL = c137p.LIZJ;
                                c137p.LIZJ = v;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[DASP-SL] DynamicScoreSignal update | ");
                                sb2.append(f);
                                SimRadar.keyScan("DASP", StringBuilderCache.release(sb2), new Object[0]);
                            }
                        };
                    }
                }.LIZJ();
            }
            final SampleSignal sampleSignalLIZJ2 = C200017137s.LIZJ("cpu_usage");
            if (sampleSignalLIZJ2 != null) {
                new DaspSampleSignal(sampleSignalLIZJ2) { // from class: X.136n
                    public final C199982136j LJIIIIZZ;

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZ() {
                        return "cpu_usage";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZLLL() {
                        return "float";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final void LIZIZ() {
                        C199978136f.LIZJ(AppContextManager.INSTANCE.getApplicationContext()).LIZ(this.LJIIIIZZ);
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LJ() {
                        float fLIZ;
                        InterfaceC199987136o interfaceC199987136o = C548780LXl.LIZ;
                        InterfaceC199987136o interfaceC199987136o2 = C548780LXl.LIZ;
                        if (interfaceC199987136o2 != null) {
                            interfaceC199987136o2.refresh();
                        }
                        InterfaceC199987136o interfaceC199987136o3 = C548780LXl.LIZ;
                        if (interfaceC199987136o3 != null) {
                            fLIZ = interfaceC199987136o3.LIZ();
                        } else {
                            fLIZ = -1.0f;
                        }
                        return String.valueOf(fLIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.136j] */
                    {
                        super(sampleSignalLIZJ2);
                        Intrinsics.checkNotNullParameter(sampleSignalLIZJ2, "config");
                        this.LJIIIIZZ = new InterfaceC199983136k() { // from class: X.136j
                            @Override // X.InterfaceC199983136k
                            public final C199975136c getConfig() {
                                C136X c136x = new C136X(60000, false);
                                c136x.LIZJ = true;
                                c136x.LJ = true;
                                c136x.LJII = true;
                                c136x.LJI = true;
                                C199975136c c199975136cLIZ = c136x.LIZ();
                                Intrinsics.checkNotNullExpressionValue(c199975136cLIZ, "build(...)");
                                return c199975136cLIZ;
                            }

                            @Override // X.InterfaceC199983136k
                            public final void LIZ(C199979136g c199979136g) {
                                float f;
                                Float fValueOf;
                                C199986136n c199986136n = this.LIZ;
                                if (c199979136g != null) {
                                    f = c199979136g.LIZJ;
                                } else {
                                    f = 0.0f;
                                }
                                String v = String.valueOf(f);
                                c199986136n.getClass();
                                Intrinsics.checkNotNullParameter(v, "v");
                                c199986136n.LIZLLL = c199986136n.LIZJ;
                                c199986136n.LIZJ = v;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[DASP-SL] CpuUsageSignal update | ");
                                if (c199979136g != null) {
                                    fValueOf = Float.valueOf(c199979136g.LIZJ);
                                } else {
                                    fValueOf = null;
                                }
                                sb2.append(fValueOf);
                                SimRadar.keyScan("DASP", StringBuilderCache.release(sb2), new Object[0]);
                            }
                        };
                    }
                }.LIZJ();
            }
            final SampleSignal sampleSignalLIZJ3 = C200017137s.LIZJ("power_mode");
            if (sampleSignalLIZJ3 != null) {
                new DaspSampleSignal(sampleSignalLIZJ3) { // from class: X.137z
                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZ() {
                        return "power_mode";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final void LIZIZ() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZLLL() {
                        return "int";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LJ() {
                        return String.valueOf(C13KH.LJIILIIL().LIZIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(sampleSignalLIZJ3);
                        Intrinsics.checkNotNullParameter(sampleSignalLIZJ3, "config");
                    }
                }.LIZJ();
            }
            final SampleSignal sampleSignalLIZJ4 = C200017137s.LIZJ("thermal_status");
            if (sampleSignalLIZJ4 != null) {
                new DaspSampleSignal(sampleSignalLIZJ4) { // from class: X.1380
                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZ() {
                        return "thermal_status";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final void LIZIZ() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZLLL() {
                        return "int";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LJ() {
                        return String.valueOf(C13KH.LJIILIIL().LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(sampleSignalLIZJ4);
                        Intrinsics.checkNotNullParameter(sampleSignalLIZJ4, "config");
                    }
                }.LIZJ();
            }
            final SampleSignal sampleSignalLIZJ5 = C200017137s.LIZJ("battery_level");
            if (sampleSignalLIZJ5 != null) {
                new DaspSampleSignal(sampleSignalLIZJ5) { // from class: X.137y
                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZ() {
                        return "battery_level";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final void LIZIZ() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZLLL() {
                        return "int";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LJ() {
                        return String.valueOf(C13KH.LJIILIIL().LIZJ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(sampleSignalLIZJ5);
                        Intrinsics.checkNotNullParameter(sampleSignalLIZJ5, "config");
                    }
                }.LIZJ();
            }
            final SampleSignal sampleSignalLIZJ6 = C200017137s.LIZJ("memory_usage");
            if (sampleSignalLIZJ6 != null) {
                new DaspSampleSignal(sampleSignalLIZJ6) { // from class: X.136t
                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZ() {
                        return "memory_usage";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final void LIZIZ() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZLLL() {
                        return "float";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LJ() {
                        float fFloatValue;
                        Lazy lazy3 = SystemMemoryHelper.LIZ;
                        long jFreeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
                        long jMaxMemory = Runtime.getRuntime().maxMemory();
                        if (jFreeMemory > 0) {
                            fFloatValue = new BigDecimal(jFreeMemory).divide(new BigDecimal(jMaxMemory), 2, 4).floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        return String.valueOf(fFloatValue);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(sampleSignalLIZJ6);
                        Intrinsics.checkNotNullParameter(sampleSignalLIZJ6, "config");
                    }
                }.LIZJ();
            }
            final SampleSignal sampleSignalLIZJ7 = C200017137s.LIZJ("general_pref_instant");
            if (sampleSignalLIZJ7 != null) {
                new DaspSampleSignal(sampleSignalLIZJ7) { // from class: X.137S
                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZ() {
                        return "general_pref_instant";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final void LIZIZ() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZLLL() {
                        return "float";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LJ() {
                        return String.valueOf(C1017470cTW.LIZ(PythiaPerfLevel.INSTANT));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(sampleSignalLIZJ7);
                        Intrinsics.checkNotNullParameter(sampleSignalLIZJ7, "config");
                    }
                }.LIZJ();
            }
            final SampleSignal sampleSignalLIZJ8 = C200017137s.LIZJ("general_pref_recent");
            if (sampleSignalLIZJ8 != null) {
                new DaspSampleSignal(sampleSignalLIZJ8) { // from class: X.137U
                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZ() {
                        return "general_pref_recent";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final void LIZIZ() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZLLL() {
                        return "float";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LJ() {
                        return String.valueOf(C1017470cTW.LIZ(PythiaPerfLevel.RECENT));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(sampleSignalLIZJ8);
                        Intrinsics.checkNotNullParameter(sampleSignalLIZJ8, "config");
                    }
                }.LIZJ();
            }
            final SampleSignal sampleSignalLIZJ9 = C200017137s.LIZJ("general_pref_stable");
            if (sampleSignalLIZJ9 != null) {
                new DaspSampleSignal(sampleSignalLIZJ9) { // from class: X.137W
                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZ() {
                        return "general_pref_stable";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final void LIZIZ() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZLLL() {
                        return "float";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LJ() {
                        return String.valueOf(C1017470cTW.LIZ(PythiaPerfLevel.STABLE));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(sampleSignalLIZJ9);
                        Intrinsics.checkNotNullParameter(sampleSignalLIZJ9, "config");
                    }
                }.LIZJ();
            }
            final SampleSignal sampleSignalLIZJ10 = C200017137s.LIZJ("sps_cpu_score_for_sw");
            if (sampleSignalLIZJ10 != null) {
                new DaspSampleSignal(sampleSignalLIZJ10) { // from class: X.1389
                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZ() {
                        return "sps_cpu_score_for_sw";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final void LIZIZ() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZLLL() {
                        return "float";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LJ() {
                        return String.valueOf(C138A.LIZIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(sampleSignalLIZJ10);
                        Intrinsics.checkNotNullParameter(sampleSignalLIZJ10, "config");
                        AnonymousClass1387.LIZ();
                    }
                }.LIZJ();
            }
            final SampleSignal sampleSignalLIZJ11 = C200017137s.LIZJ("sps_battery_score_for_sw");
            if (sampleSignalLIZJ11 != null) {
                new DaspSampleSignal(sampleSignalLIZJ11) { // from class: X.1386
                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZ() {
                        return "sps_battery_score_for_sw";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final void LIZIZ() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LIZLLL() {
                        return "float";
                    }

                    @Override // com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal
                    public final String LJ() {
                        return String.valueOf(C138A.LIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(sampleSignalLIZJ11);
                        Intrinsics.checkNotNullParameter(sampleSignalLIZJ11, "config");
                        AnonymousClass1387.LIZ();
                    }
                }.LIZJ();
            }
            if (DaspSampleSignal.LJFF.getValue().isEmpty()) {
                SimRadar.warnScan("DASP", "[DASP-SL] Sample Empty", new Object[0]);
            } else {
                SimRadar.keyScan("DASP", "[DASP-SL] Sample Start", new Object[0]);
                AnonymousClass1385.LIZ();
                AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(105), 67));
            }
        }
        if (C200017137s.LIZ("background")) {
            new DaspBackgroundSignal().LIZJ();
        }
        if (C200017137s.LIZ("network")) {
            new C138D() { // from class: X.13CB
                public final C13CC LIZIZ = new NetworkStateManager.NetworkStateChangeListener() { // from class: X.13CC
                    @Override // com.ss.android.ugc.aweme.base.utils.NetworkStateManager.NetworkStateChangeListener
                    public final void onChange(NetworkUtils.NetworkType networkType) {
                        C13CB c13cb = this.a;
                        String strValueOf = String.valueOf(networkType.getValue());
                        c13cb.getClass();
                        C138D.LIZ("network", "int", strValueOf);
                    }
                };

                @Override // X.C138D
                public final void LIZIZ() {
                    NetworkStateManager.getInstance().registerChangeListener(this.LIZIZ);
                }
            }.LIZJ();
        }
        if (C200017137s.LIZ("mute")) {
            new C438010Gzk().LIZJ();
        }
        if (C200017137s.LIZ("ui_block")) {
            new C138D() { // from class: X.138J
                public final C138H LIZIZ = new InterfaceC1268560j0V() { // from class: X.138H
                    @Override // X.InterfaceC1268560j0V
                    public final void LJJIL(C1263970it6 profile) {
                        Intrinsics.checkNotNullParameter(profile, "profile");
                        if (profile.LIZ != 2) {
                            getClass();
                            C138D.LIZ("ui_block", "bool", "true");
                            MainThreadExecutor mainThreadExecutor = MainThreadExecutor.INSTANCE;
                            final C138J c138j = this.a;
                            mainThreadExecutor.LIZ(2000L, new Runnable() { // from class: X.138G
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    getClass();
                                    C138D.LIZ("ui_block", "bool", "false");
                                }
                            });
                        }
                    }
                };

                @Override // X.C138D
                public final void LIZIZ() {
                    BlockCheckServiceImpl.LJI().LJ(this.LIZIZ);
                }
            }.LIZJ();
        }
        if (C200017137s.LIZ("anr_level")) {
            new C138D() { // from class: X.13CE
                public final C13CD LIZIZ = new AnrListener() { // from class: X.13CD
                    @Override // com.bytedance.sysoptimizer.anr.AnrListener
                    public final void onAnrChange(boolean z2, int i, AnrManager.AnrReason anrReason) {
                        if (z2) {
                            C13CE c13ce = this.a;
                            String strValueOf = String.valueOf(i);
                            c13ce.getClass();
                            C138D.LIZ("anr_level", "int", strValueOf);
                            return;
                        }
                        getClass();
                        C138D.LIZ("anr_level", "int", "0");
                    }
                };

                @Override // X.C138D
                public final void LIZIZ() {
                    AnrManager.getInstance().registerListener(this.LIZIZ);
                }
            }.LIZJ();
        }
        final ?? r2 = new AbstractC200020137v() { // from class: X.137t
        };
        ArrayList<Runnable> arrayList = Cbof.LIZ;
        Cbof.LIZIZ(C1238730iEO.LIZ(new Runnable() { // from class: X.13NS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                getClass();
                JsonObject jsonObject = new JsonObject();
                jsonObject.add("app_cold_boot_finish", C200017137s.LIZIZ("bool", "true"));
                new C459410HtA();
                String strLIZLLL = C459410HtA.LIZLLL();
                if (strLIZLLL != null) {
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = strLIZLLL.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    jsonObject.add("host_abi", C200017137s.LIZIZ("str", lowerCase));
                }
                String str = Build.MODEL;
                if (str != null) {
                    Locale ROOT2 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                    String lowerCase2 = str.toLowerCase(ROOT2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    jsonObject.add("device_model", C200017137s.LIZIZ("str", lowerCase2));
                }
                String str2 = Build.BRAND;
                if (str2 != null) {
                    Locale ROOT3 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT3, "ROOT");
                    String lowerCase3 = str2.toLowerCase(ROOT3);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    jsonObject.add("device_brand", C200017137s.LIZIZ("str", lowerCase3));
                }
                jsonObject.add("os_version", C200017137s.LIZIZ("int", String.valueOf(Build.VERSION.SDK_INT)));
                int iLIZ = ScreenUtils.LIZ(C20059413Tx.LIZ);
                jsonObject.add("screen_width", C200017137s.LIZIZ("int", String.valueOf(iLIZ)));
                float f = iLIZ;
                int screenHeight = ScreenUtils.getScreenHeight(C20059413Tx.LIZ);
                jsonObject.add("screen_height", C200017137s.LIZIZ("int", String.valueOf(screenHeight)));
                float f2 = screenHeight;
                if (f > 0.0f && f2 > 0.0f) {
                    jsonObject.add("screen_wh_ratio", C200017137s.LIZIZ("float", String.valueOf(f / f2)));
                }
                C13J7.LIZ().LJIIIZ(jsonObject.toString());
            }
        }, "TASK_DASP_SIGNAL_APP_LIFECYCLE_START"));
        HashMap<String, HashMap<String, SolariaSignal>> solariaSignals = ((DaspSignalConfig) lazy.getValue()).getSolariaSignals();
        if (solariaSignals == null || solariaSignals.isEmpty()) {
            z = true;
        }
        if (z) {
            final ?? r1 = new AbstractC200020137v() { // from class: X.137u
            };
            Cbof.LIZIZ(C1238730iEO.LIZ(new Runnable() { // from class: X.137q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    getClass();
                    JsonObject jsonObject = new JsonObject();
                    PortraitCenterService.LJIIJ.getClass();
                    ConcurrentHashMap<String, String> concurrentHashMapLJIIIZ = C19929112rW.LIZ().LJIIIZ("client.dasp_user_portrait_v1");
                    if (concurrentHashMapLJIIIZ != null) {
                        for (Map.Entry<String, String> entry : concurrentHashMapLJIIIZ.entrySet()) {
                            String value = entry.getValue();
                            if (value != null) {
                                jsonObject.add(entry.getKey(), C200017137s.LIZIZ("int", value));
                            }
                        }
                    }
                    C13J7.LIZ().LJIIIZ(jsonObject.toString());
                }
            }, "TASK_DASP_SIGNAL_PORTRAIT_START"));
        } else {
            Cbof.LIZIZ(C1238730iEO.LIZ(new Runnable() { // from class: X.137r
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JsonObject jsonObject = new JsonObject();
                    HashMap<String, HashMap<String, SolariaSignal>> solariaSignals2 = PlayerSettingCenter.INSTANCE.getDASP_SIGNAL_INPUT_CONFIG().getSolariaSignals();
                    if (solariaSignals2 != null) {
                        for (Map.Entry<String, HashMap<String, SolariaSignal>> entry : solariaSignals2.entrySet()) {
                            String key = entry.getKey();
                            HashMap<String, SolariaSignal> value = entry.getValue();
                            PortraitCenterService.LJIIJ.getClass();
                            ConcurrentHashMap<String, String> concurrentHashMapLJIIIZ = C19929112rW.LIZ().LJIIIZ(key);
                            if (concurrentHashMapLJIIIZ != null) {
                                for (Map.Entry<String, SolariaSignal> entry2 : value.entrySet()) {
                                    String str = concurrentHashMapLJIIIZ.get(entry2.getKey());
                                    if (str != null) {
                                        String type = entry2.getValue().getType();
                                        if (type == null) {
                                            type = "unknown";
                                        }
                                        jsonObject.add(entry2.getKey(), C200017137s.LIZIZ(type, str));
                                    }
                                }
                            }
                        }
                    }
                    String string = jsonObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[DASP-SL] Solaria Start : ");
                    sb2.append(string);
                    SimRadar.keyScan("DASP", StringBuilderCache.release(sb2), new Object[0]);
                    C13J7.LIZ().LJIIIZ(string);
                }
            }, "TASK_DASP_SIGNAL_PORTRAIT_START"));
        }
        HashMap<String, ArrayList<String>> mlFeatureSignals = ((DaspSignalConfig) lazy.getValue()).getMlFeatureSignals();
        if (mlFeatureSignals != null) {
            for (Map.Entry<String, ArrayList<String>> entry : mlFeatureSignals.entrySet()) {
                Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
                Map.Entry<String, ArrayList<String>> entry2 = entry;
                ArrayList<String> value = entry2.getValue();
                if (value != null) {
                    LIZJ.put(entry2.getKey(), value);
                }
            }
            C0INL c0inl = DaspMLFeatureCenter.LIZ;
            DaspMLFeatureCenter.LIZ = new C0INL() { // from class: X.12tr
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Removed duplicated region for block: B:87:0x01e5  */
                @Override // X.C0INL
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> LIZ(java.lang.String r23) {
                    /*
                        Method dump skipped, instructions count: 610
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19943612tr.LIZ(java.lang.String):java.util.concurrent.ConcurrentHashMap");
                }
            };
        }
    }
}
