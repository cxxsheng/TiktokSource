package com.ss.android.ugc.aweme.simkit;

import X.C01VX;
import X.C0I2A;
import X.C0W6Y;
import X.C1238730iEO;
import X.C1241740iJF;
import X.C13CK;
import X.C13J7;
import X.C13MF;
import X.C13NR;
import X.C13O4;
import X.C13OS;
import X.C13OV;
import X.C13OX;
import X.C13PD;
import X.C13U1;
import X.C13U5;
import X.C13U7;
import X.C13U9;
import X.C13UA;
import X.C13UG;
import X.C13YI;
import X.C13ZU;
import X.C1675980tbd;
import X.C1678230tfG;
import X.C20040813Mt;
import X.C20048813Pv;
import X.C20059413Tx;
import X.C20059513Ty;
import X.C20078413aV;
import X.C20110113fc;
import X.C464150I1y;
import X.InterfaceC1324570kSq;
import X.InterfaceC1662260tFV;
import X.InterfaceC1664220tIf;
import X.InterfaceC1664770tJY;
import X.InterfaceC20040613Mr;
import X.InterfaceC20042713Nm;
import X.InterfaceC20056613Sv;
import X.InterfaceC20059313Tw;
import X.InterfaceC20076613aD;
import Y.ARunnableS163S0000000_40;
import Y.ARunnableS376S0100000_40;
import android.app.Application;
import android.content.Context;
import android.hardware.SensorManager;
import android.util.Pair;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.entry.api.sensor.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.audio.SimAudioFocusManager;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.simkit.SimKitService;
import com.ss.android.ugc.aweme.simkit.api.IDimensionBitrateCurveConfig;
import com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig;
import com.ss.android.ugc.aweme.simkit.config.SimPlayerConfigWrapper;
import com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig;
import com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfigWrapper;
import com.ss.android.ugc.aweme.simkit.config.speed.DefaultSpeedConfig;
import com.ss.android.ugc.aweme.simkit.impl.sharpen.SharpenStrategy;
import com.ss.android.ugc.aweme.simkit.model.bitrateselect.RateSettingsResponse;
import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator;
import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculatorConfig;
import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedPredictorService;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.config.ISimPlayerConfig;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.config.DefaultGlobalConfig;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingService;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class SimKitService implements InterfaceC20056613Sv {
    public static InterfaceC1664770tJY mSimRadar;
    public ISimKitConfig mConfig;
    public ISpeedCalculator speedCalculator;
    public volatile C13OV videoBitrateSelectorFactory;
    public final AtomicBoolean mIsInit = new AtomicBoolean(false);
    public C13O4 bitrateManager = new C13O4() { // from class: X.13OF
        @Override // X.C13O4
        public final C13O1 LIZJ(SimVideoUrlModel simVideoUrlModel, boolean z, int i) {
            return C13OR.LIZ.LJFF(i, null, ManualResolution.Manual_Auto, simVideoUrlModel, z, false);
        }

        @Override // X.C13O4
        public final C13OG LIZIZ(SimVideoUrlModel simVideoUrlModel, C13OM c13om, boolean z, ManualResolution manualResolution) {
            C13OQ c13oq = C13OR.LIZ;
            c13oq.getClass();
            SimBitRate simBitRate = null;
            if (simVideoUrlModel != null && c13om != null) {
                C13OG c13og = new C13OG();
                C13O1 c13o1LJFF = c13oq.LJFF(1, c13om, manualResolution, simVideoUrlModel, z, true);
                if (c13o1LJFF != null) {
                    Iterator<SimBitRate> it = simVideoUrlModel.getDashBitRate().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        SimBitRate next = it.next();
                        if (C13OB.LJII(next, c13o1LJFF)) {
                            simBitRate = next;
                            break;
                        }
                    }
                    Pair<IResolution, String> pairLIZIZ = c13om.LIZIZ(simBitRate);
                    if (pairLIZIZ != null) {
                        c13og.LJ = (IResolution) pairLIZIZ.first;
                        c13og.LJFF = (String) pairLIZIZ.second;
                    }
                    c13og.LJIIIZ = c13o1LJFF.g;
                    c13og.LJIIJ = c13o1LJFF.h;
                    c13og.LJIIJJI = c13o1LJFF.i;
                    c13og.LJIIL = c13o1LJFF.j;
                    c13og.LJIILIIL = c13o1LJFF.f4087m;
                    c13og.LJIILJJIL = c13o1LJFF.n;
                    c13og.LJIILL = c13o1LJFF.o;
                    c13og.LJIILLIIL = c13o1LJFF.p;
                    c13og.LIZ = simBitRate;
                    c13og.LJIJ = true;
                    C13OB.LJIIJ(c13og, simVideoUrlModel, c13om, true);
                    return c13og;
                }
            }
            return null;
        }

        @Override // X.C13O4
        public final C13OG LIZ(SimVideoUrlModel simVideoUrlModel, C13OM c13om, boolean z, ManualResolution manualResolution, int i) {
            SimBitRate next;
            List<SimAudioBitrate> audioBitrate;
            C13OQ c13oq = C13OR.LIZ;
            if (simVideoUrlModel != null) {
                c13oq.getClass();
                if (PlayerSettingCenter.enableDashNewBitrateSelectAsMp4((long) simVideoUrlModel.getDuration())) {
                    List<SimBitRate> dashBitRate = simVideoUrlModel.getDashBitRate();
                    if (dashBitRate != null && !dashBitRate.isEmpty()) {
                        C13OG c13og = new C13OG();
                        SimBitRate simBitRateLJFF = c13oq.LJFF(i, c13om, manualResolution, simVideoUrlModel, z, true);
                        if (simBitRateLJFF != null || (simBitRateLJFF = dashBitRate.get(0)) != null) {
                            Iterator<SimBitRate> it = simVideoUrlModel.getDashBitRate().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (C13OB.LJII(next, simBitRateLJFF)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            Pair<IResolution, String> pairLIZIZ = c13om.LIZIZ(next);
                            if (pairLIZIZ != null) {
                                c13og.LJ = (IResolution) pairLIZIZ.first;
                                c13og.LJFF = (String) pairLIZIZ.second;
                            }
                            if (simBitRateLJFF instanceof C13O1) {
                                C13O1 c13o1 = (C13O1) simBitRateLJFF;
                                c13og.LJIIIZ = c13o1.g;
                                c13og.LJIIJ = c13o1.h;
                                c13og.LJIIJJI = c13o1.i;
                                c13og.LJIIL = c13o1.j;
                                c13og.LJIILIIL = c13o1.f4087m;
                                c13og.LJIILJJIL = c13o1.n;
                                c13og.LJIILL = c13o1.o;
                                c13og.LJIILLIIL = c13o1.p;
                                if (c13o1.y != null && (audioBitrate = simVideoUrlModel.getAudioBitrate()) != null && !audioBitrate.isEmpty()) {
                                    Iterator<SimAudioBitrate> it2 = audioBitrate.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        SimAudioBitrate next2 = it2.next();
                                        if (next2 != null && next2.getBitRate() == c13o1.y.getBitRate()) {
                                            c13og.LIZIZ = next2;
                                            break;
                                        }
                                    }
                                }
                            }
                            c13og.LIZ = next;
                            c13og.LJIJ = true;
                            C13OB.LJIIJ(c13og, simVideoUrlModel, c13om, true);
                        }
                        return c13og;
                    }
                    return C13OB.LJI(simVideoUrlModel, c13om, z);
                }
            }
            c13oq.getClass();
            return C13OB.LJI(simVideoUrlModel, c13om, z);
        }
    };
    public C13PD mLegacy = new C13PD() { // from class: X.13PF
        /* JADX WARN: Type inference failed for: r0v0, types: [X.13PE] */
        @Override // X.C13PD
        public final C13PE LIZ() {
            return new C13PA() { // from class: X.13PE
            };
        }
    };

    public static /* synthetic */ boolean lambda$semisugar$checkInit$0(IVideoPreloadManager iVideoPreloadManager) {
        iVideoPreloadManager.LJII();
        return true;
    }

    @Override // X.InterfaceC20059313Tw
    public C13O4 getBitrateManager() {
        return this.bitrateManager;
    }

    @Override // X.InterfaceC20059313Tw
    public int getBitrateQuality() {
        return C13OX.LIZ;
    }

    @Override // X.InterfaceC20059313Tw
    public C13PD getLegacy() {
        return this.mLegacy;
    }

    @Override // X.InterfaceC20059313Tw
    public InterfaceC1664770tJY getSimRadar() {
        return mSimRadar;
    }

    public InterfaceC20040613Mr getSuperResolutionStrategy() {
        return C20040813Mt.LIZ;
    }

    public static InterfaceC20059313Tw INSTANCE() {
        return C01VX.LIZ();
    }

    @Override // X.InterfaceC20059313Tw
    public InterfaceC1324570kSq createSimKit() {
        return new InterfaceC1324570kSq() { // from class: X.13U8
        };
    }

    @Override // X.InterfaceC20059313Tw
    public InterfaceC1664220tIf getPreLoader() {
        int i = C20059513Ty.LJIILIIL;
        return C13U5.LIZ;
    }

    @Override // X.InterfaceC20059313Tw
    public InterfaceC1662260tFV createPlayer() {
        return createPlayer(new C1675980tbd());
    }

    @Override // X.InterfaceC20059313Tw
    public boolean getAutoAudioFocus() {
        return getConfig().getPlayerGlobalConfig().getAutoAudioFocus();
    }

    @Override // X.InterfaceC20059313Tw
    public ISimKitConfig getConfig() {
        ISimKitConfig iSimKitConfig = this.mConfig;
        if (iSimKitConfig == null) {
            return (ISimKitConfig) InjectedConfigManager.getConfig(ISimKitConfig.class);
        }
        return iSimKitConfig;
    }

    public double getRealtimeSpeedInBps() {
        return C13U1.LIZ().LJIIZILJ().LJJLIIIJLLLLLLLZ();
    }

    public C13NR getSharpenStrategy() {
        return SharpenStrategy.LJIIJ.getValue();
    }

    @Override // X.InterfaceC20059313Tw
    public C0W6Y getSimAudioFocusManager() {
        return SimAudioFocusManager.LJIIJ.getValue();
    }

    @Override // X.InterfaceC20059313Tw
    public int getSpeedInKBps() {
        return getSpeedCalculator().getSpeedInKBps();
    }

    public long getTotalDownloadBytes() {
        return C13U1.LIZ().LJIIZILJ().LJJLIIIJ();
    }

    public static void lambda$semisugar$init$0() {
        synchronized (C13U1.LIZ) {
            IVideoPreloadManager iVideoPreloadManagerLIZ = C13J7.LIZ();
            C13U1.LIZIZ = iVideoPreloadManagerLIZ;
            Map<String, String> map = C13U1.LIZJ;
            if (map != null) {
                iVideoPreloadManagerLIZ.LJIILLIIL(map);
            }
        }
    }

    @Override // X.InterfaceC20059313Tw
    public synchronized ISpeedCalculator getSpeedCalculator() {
        if (this.speedCalculator == null) {
            initSpeedCalculator(C01VX.LIZ().getConfig());
        }
        return this.speedCalculator;
    }

    public SimKitService() {
        mSimRadar = new C13YI();
    }

    @Override // X.InterfaceC20059313Tw
    public void initInWorkThread() {
        if (this.mConfig == null) {
            this.mConfig = (ISimKitConfig) InjectedConfigManager.getConfig(ISimKitConfig.class);
        }
        ISimPlayerService.CC.get().setOutputLogListener(new ISimPlayerService.OutputLogListener() { // from class: X.13Tz
            @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService.OutputLogListener
            public final void onLog(String str) {
                try {
                    this.LIZ.getConfig().getALog().d(str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sim2.SimKitService$3", "onLog", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
        if (!this.mConfig.getSimPlayerExperiment().enableLazyInitMdl()) {
            ArrayList<Runnable> arrayList = Cbof.LIZ;
            IVideoPreloadManager iVideoPreloadManagerLIZ = C13J7.LIZ();
            Objects.requireNonNull(iVideoPreloadManagerLIZ);
            Cbof.LIZIZ(C1238730iEO.LIZ(new ARunnableS376S0100000_40(iVideoPreloadManagerLIZ, 30), "TASK_PRELOAD_MANAGER_SERVICE_INIT"));
        }
        C13U7.LIZ = new C13UA() { // from class: X.13U4
            @Override // X.C13UA
            public final void d(String str) {
                SimKitService.lambda$initInWorkThread$0("VideoCachePreloader", str);
            }
        };
        if (this.mConfig.getSimPlayerExperiment().PlayeAbEnableCustomizeThreadPoolExp() == 1) {
            ISimPlayerService.CC.get().setIOExecutor(C20059413Tx.LIZLLL);
        }
        ArrayList<Runnable> arrayList2 = Cbof.LIZ;
        Cbof.LIZIZ(C1238730iEO.LIZ(new Runnable() { // from class: X.13UF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Application application;
                if (PlayerSettingCenter.INSTANCE.getConfigChangeSizeOpt() && (application = C20059413Tx.LIZ) != null) {
                    application.registerComponentCallbacks(new ComponentCallbacksC20119413h7());
                }
            }
        }, "TASK_CONFIG_CHANGE_SIZE_ENABLE"));
        PlayerLog.LIZ = this.mConfig.getAppConfig().isDebug();
        this.mConfig.getAppConfig().isDebug();
    }

    @Override // X.InterfaceC20056613Sv
    public PlayRequest convertToPlayRequest(InterfaceC20076613aD interfaceC20076613aD) {
        return C13ZU.LIZ(interfaceC20076613aD, null);
    }

    public InterfaceC1662260tFV createPlayer(C1675980tbd c1675980tbd) {
        return new C20078413aV(c1675980tbd);
    }

    @Override // X.InterfaceC20059313Tw
    public void setBitrateQuality(int i) {
        C13OX.LIZ = i;
        TTVideoEngine.businessEvent(1006, i);
    }

    @Override // X.InterfaceC20059313Tw
    public void setAutoAudioFocus(boolean z) {
        getConfig().getPlayerGlobalConfig().setAutoAudioFocus(z);
    }

    @Override // X.InterfaceC20059313Tw
    public void addGlobalPlayListener(OnUIPlayListener onUIPlayListener) {
        ((C1678230tfG) getConfig().getSimPlayerConfig().getGlobalPlayListener()).LJFF(onUIPlayListener);
    }

    @Override // X.InterfaceC20059313Tw
    public void removeGlobalPlayListener(OnUIPlayListener onUIPlayListener) {
        ((C1678230tfG) getConfig().getSimPlayerConfig().getGlobalPlayListener()).LJI(onUIPlayListener);
    }

    private void initSpeedCalculator(ISimKitConfig iSimKitConfig) {
        ISpeedPredictorService iSpeedPredictorService;
        ISpeedCalculatorConfig speedCalculatorConfig = iSimKitConfig.getSpeedCalculatorConfig();
        if (speedCalculatorConfig != null && (iSpeedPredictorService = ISpeedPredictorService.CC.get(speedCalculatorConfig.getCalculatorType())) != null) {
            ISpeedCalculator iSpeedCalculatorBuild = iSpeedPredictorService.build();
            this.speedCalculator = iSpeedCalculatorBuild;
            if (iSpeedCalculatorBuild != null) {
                iSpeedCalculatorBuild.LIZLLL(speedCalculatorConfig);
            }
        }
        if (this.speedCalculator == null) {
            C13CK c13ck = new C13CK();
            this.speedCalculator = c13ck;
            c13ck.LIZLLL(new DefaultSpeedConfig());
        }
        C13U9.LIZ = this.speedCalculator;
    }

    @Override // X.InterfaceC20056613Sv
    public InterfaceC20042713Nm createVideoBitrateSelector(C13OS c13os) {
        if (this.videoBitrateSelectorFactory == null) {
            IDimensionBitrateCurveConfig dimensionBitrateCurveConfig = C01VX.LIZ().getConfig().getDimensionBitrateCurveConfig();
            if (dimensionBitrateCurveConfig != null && dimensionBitrateCurveConfig.enable()) {
                this.videoBitrateSelectorFactory = new C13OV() { // from class: X.13OI
                    public InterfaceC20042713Nm LIZ;
                    public C13OE LIZIZ;
                    public int LIZJ = C13OX.LIZ;

                    public final void LIZJ() {
                        RateSettingsResponse rateSettingsResponseLIZ = C13OT.LIZ.LIZ();
                        int i = C13OX.LIZ;
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    LIZIZ(rateSettingsResponseLIZ.getAutoBitrateSet());
                                } else {
                                    this.LIZ = new C20043013Np(rateSettingsResponseLIZ.getLowQltyCurv(), rateSettingsResponseLIZ.getAdaptiveGearGroup());
                                }
                            } else {
                                this.LIZ = new C20042613Nl();
                            }
                        } else {
                            LIZIZ(rateSettingsResponseLIZ.getHighBitrateCurve());
                        }
                        this.LIZJ = C13OX.LIZ;
                    }

                    @Override // X.C13OV
                    public final synchronized InterfaceC20042713Nm LIZ(C13OS c13os2) {
                        if (C13OT.LIZ.LIZ() == null) {
                            return null;
                        }
                        if (c13os2 != null && c13os2.LIZ == 1) {
                            if (this.LIZIZ == null) {
                                this.LIZIZ = new C13OE();
                            }
                            return this.LIZIZ;
                        }
                        if (this.LIZ == null || this.LIZJ != C13OX.LIZ) {
                            LIZJ();
                        }
                        return this.LIZ;
                    }

                    public final void LIZIZ(C13OK c13ok) {
                        RateSettingsResponse rateSettingsResponseLIZ = C13OT.LIZ.LIZ();
                        if (Config.getInstance().getBitrateSelectMode() == 1) {
                            C20043813Nx c20043813Nx = new C20043813Nx(rateSettingsResponseLIZ.getAdaptiveGearGroup());
                            c20043813Nx.LIZIZ = rateSettingsResponseLIZ.getGearSet();
                            c20043813Nx.LIZJ = rateSettingsResponseLIZ.getBandwidthSet();
                            c20043813Nx.LIZLLL = c13ok;
                            this.LIZ = c20043813Nx.LIZ();
                            return;
                        }
                        C20043713Nw c20043713Nw = new C20043713Nw(rateSettingsResponseLIZ.getAdaptiveGearGroup());
                        c20043713Nw.LIZIZ = rateSettingsResponseLIZ.getGearSet();
                        c20043713Nw.LIZJ = rateSettingsResponseLIZ.getBandwidthSet();
                        c20043713Nw.LIZLLL = c13ok;
                        this.LIZ = new C13OD(c20043713Nw.LIZ(), c13ok);
                    }
                };
            } else {
                this.videoBitrateSelectorFactory = new C13OV() { // from class: X.13OJ
                    public InterfaceC20042713Nm LIZ;
                    public int LIZIZ = C13OX.LIZ;
                    public C13OE LIZJ;

                    public final void LIZJ() {
                        RateSettingsResponse rateSettingsResponseLIZ = C13OT.LIZ.LIZ();
                        int i = C13OX.LIZ;
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    LIZIZ(rateSettingsResponseLIZ.getAutoBitrateSet());
                                } else {
                                    this.LIZ = new C20043013Np(rateSettingsResponseLIZ.getLowQltyCurv(), rateSettingsResponseLIZ.getAdaptiveGearGroup());
                                }
                            } else {
                                this.LIZ = new C20042613Nl();
                            }
                        } else {
                            LIZIZ(rateSettingsResponseLIZ.getHighBitrateCurve());
                        }
                        this.LIZIZ = C13OX.LIZ;
                    }

                    @Override // X.C13OV
                    public final synchronized InterfaceC20042713Nm LIZ(C13OS c13os2) {
                        if (C13OT.LIZ.LIZ() == null) {
                            return null;
                        }
                        if (c13os2 != null && c13os2.LIZ == 1) {
                            if (this.LIZJ == null) {
                                this.LIZJ = new C13OE();
                            }
                            return this.LIZJ;
                        }
                        if (this.LIZ == null || this.LIZIZ != C13OX.LIZ) {
                            LIZJ();
                        }
                        return this.LIZ;
                    }

                    public final void LIZIZ(C13OK c13ok) {
                        RateSettingsResponse rateSettingsResponseLIZ = C13OT.LIZ.LIZ();
                        if (Config.getInstance().getBitrateSelectMode() == 1) {
                            C20043813Nx c20043813Nx = new C20043813Nx(rateSettingsResponseLIZ.getAdaptiveGearGroup());
                            c20043813Nx.LIZIZ = rateSettingsResponseLIZ.getGearSet();
                            c20043813Nx.LIZJ = rateSettingsResponseLIZ.getBandwidthSet();
                            c20043813Nx.LIZLLL = c13ok;
                            this.LIZ = c20043813Nx.LIZ();
                            return;
                        }
                        C20043713Nw c20043713Nw = new C20043713Nw(rateSettingsResponseLIZ.getAdaptiveGearGroup()) { // from class: X.13Ny
                            @Override // X.C20043713Nw
                            public final InterfaceC20042713Nm LIZ() {
                                C20043713Nw c20043713Nw2 = new C20043713Nw(this.LIZ);
                                c20043713Nw2.LIZIZ = this.LIZIZ;
                                c20043713Nw2.LIZJ = this.LIZJ;
                                c20043713Nw2.LIZLLL = this.LIZLLL;
                                C20043113Nq c20043113Nq = new C20043113Nq(this.LIZ, c20043713Nw2.LIZ()) { // from class: X.13Nv
                                    public final InterfaceC20042713Nm LJFF;
                                    public final Map<Integer, InterfaceC20042713Nm> LJI;

                                    public static int LJFF(InterfaceC20043313Ns interfaceC20043313Ns) {
                                        int iHashCode;
                                        int iHashCode2;
                                        int iHashCode3;
                                        int iHashCode4;
                                        if (interfaceC20043313Ns == null) {
                                            return -1;
                                        }
                                        Double dValueOf = Double.valueOf(interfaceC20043313Ns.LIZJ());
                                        Double dValueOf2 = Double.valueOf(interfaceC20043313Ns.LIZLLL());
                                        Double dValueOf3 = Double.valueOf(interfaceC20043313Ns.LJ());
                                        Double dValueOf4 = Double.valueOf(interfaceC20043313Ns.LIZIZ());
                                        Double dValueOf5 = Double.valueOf(interfaceC20043313Ns.getMinBitrate());
                                        int iHashCode5 = 0;
                                        if (dValueOf == null) {
                                            iHashCode = 0;
                                        } else {
                                            iHashCode = dValueOf.hashCode();
                                        }
                                        if (dValueOf2 == null) {
                                            iHashCode2 = 0;
                                        } else {
                                            iHashCode2 = dValueOf2.hashCode();
                                        }
                                        if (dValueOf3 == null) {
                                            iHashCode3 = 0;
                                        } else {
                                            iHashCode3 = dValueOf3.hashCode();
                                        }
                                        if (dValueOf4 == null) {
                                            iHashCode4 = 0;
                                        } else {
                                            iHashCode4 = dValueOf4.hashCode();
                                        }
                                        if (dValueOf5 != null) {
                                            iHashCode5 = dValueOf5.hashCode();
                                        }
                                        return ((((((((iHashCode + 31) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5;
                                    }

                                    {
                                        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                                        this.LJI = concurrentHashMap;
                                        this.LJFF = interfaceC20042713Nm;
                                        concurrentHashMap.put(Integer.valueOf(LJFF(this.LIZLLL)), interfaceC20042713Nm);
                                    }

                                    @Override // X.C20043113Nq, X.InterfaceC20042713Nm
                                    public final C13NP LIZIZ(List<? extends C13NO> list, Map<String, Object> map) {
                                        Object obj = map.get("KEY_AUTO_BITRATE_SET");
                                        if (obj instanceof InterfaceC20043313Ns) {
                                            InterfaceC20043313Ns interfaceC20043313Ns = (InterfaceC20043313Ns) obj;
                                            InterfaceC20042713Nm interfaceC20042713NmLIZ = (InterfaceC20042713Nm) ((ConcurrentHashMap) this.LJI).get(Integer.valueOf(LJFF(interfaceC20043313Ns)));
                                            if (interfaceC20042713NmLIZ == null) {
                                                C20043713Nw c20043713Nw3 = new C20043713Nw(this.LIZ);
                                                c20043713Nw3.LIZLLL = interfaceC20043313Ns;
                                                c20043713Nw3.LIZJ = this.LIZJ;
                                                c20043713Nw3.LIZIZ = this.LIZIZ;
                                                interfaceC20042713NmLIZ = c20043713Nw3.LIZ();
                                                ((ConcurrentHashMap) this.LJI).put(Integer.valueOf(LJFF(interfaceC20043313Ns)), interfaceC20042713NmLIZ);
                                            }
                                            return interfaceC20042713NmLIZ.LIZIZ(list, map);
                                        }
                                        return this.LJFF.LIZIZ(list, map);
                                    }
                                };
                                c20043113Nq.LIZIZ = this.LIZIZ;
                                c20043113Nq.LIZJ = this.LIZJ;
                                c20043113Nq.LIZLLL = this.LIZLLL;
                                return c20043113Nq;
                            }
                        };
                        c20043713Nw.LIZIZ = rateSettingsResponseLIZ.getGearSet();
                        c20043713Nw.LIZJ = rateSettingsResponseLIZ.getBandwidthSet();
                        c20043713Nw.LIZLLL = c13ok;
                        this.LIZ = c20043713Nw.LIZ();
                    }
                };
            }
        }
        return this.videoBitrateSelectorFactory.LIZ(c13os);
    }

    @Override // X.InterfaceC20059313Tw
    public void updateAppState(boolean z) {
        C13MF.LIZLLL = z;
        if (z) {
            C13MF.LIZ = false;
            Application application = C20059413Tx.LIZ;
            if (application != null) {
                try {
                    Object systemService = application.getSystemService("sensor");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
                    SensorEntry.Companion.unregisterListener((SensorManager) systemService, C13MF.LIZIZ, C20059413Tx.LJFF(false));
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.ut.bri1", "unregligsen1", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    PlayerLog.LIZ(e.getMessage());
                }
            }
        } else {
            C13MF.LIZLLL();
        }
        C13J7.LIZ().updateAppState(z);
        C20110113fc.LIZ().updateAppState(z);
    }

    public static /* synthetic */ void lambda$initInWorkThread$0(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<PreloadModule>");
        sb.append(str);
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC20059313Tw
    public void init(Context context, ISimKitConfig iSimKitConfig) {
        if (this.mIsInit.getAndSet(true)) {
            return;
        }
        Application application = C20059413Tx.LIZ;
        C20059413Tx c20059413Tx = C464150I1y.LIZ;
        Application application2 = (Application) context.getApplicationContext();
        c20059413Tx.getClass();
        if (C20059413Tx.LIZ == null) {
            DefaultGlobalConfig.LIZ = application2;
            C20059413Tx.LIZ = application2;
            application2.registerActivityLifecycleCallbacks(C0I2A.a);
        }
        this.mConfig = iSimKitConfig;
        C20059413Tx.LJFF = iSimKitConfig.getAppConfig();
        C20059413Tx.LJI = iSimKitConfig.getMonitor();
        C20059413Tx.LJII = iSimKitConfig.getEvent();
        C20059413Tx.LJIIIIZZ = iSimKitConfig.getALog();
        C20059413Tx.LJIIIZ = iSimKitConfig.getFeedbackController();
        C20059413Tx.LJIIJJI = iSimKitConfig.getRadarTransmitter();
        SimPlayerConfigCenter simPlayerConfigCenterInstance = SimPlayerConfigCenter.instance();
        simPlayerConfigCenterInstance.LIZ = iSimKitConfig.getSimPlayerExperiment();
        ISimPlayerConfig config = iSimKitConfig.getSimPlayerConfig();
        Intrinsics.checkNotNullParameter(config, "config");
        if (!(config instanceof SimPlayerConfig)) {
            config = new SimPlayerConfigWrapper(config);
        }
        simPlayerConfigCenterInstance.LIZIZ = config;
        PlayerSettingService.init(iSimKitConfig.PlayerSettingService(), iSimKitConfig.getAppConfig().isDebug());
        C20048813Pv c20048813Pv = C1241740iJF.LIZ;
        IVideoPreloadConfig config2 = iSimKitConfig.getVideoPreloaderManagerConfig();
        Intrinsics.checkNotNullParameter(config2, "config");
        if (!(config2 instanceof SimPreloaderConfig)) {
            config2 = new SimPreloaderConfigWrapper(config2);
        }
        c20048813Pv.getClass();
        C20048813Pv.LIZ = config2;
        ArrayList<Runnable> arrayList = Cbof.LIZ;
        Cbof.LIZIZ(C1238730iEO.LIZ(new ARunnableS163S0000000_40(11), "TASK_PRELOAD_MANAGER_SERVICE_INIT"));
        Config.getInstance().setConfig(iSimKitConfig.getPlayerGlobalConfig());
        C13UG.LIZIZ = iSimKitConfig.getSimReporterConfig();
        C20059413Tx.LIZLLL.submit(new Runnable() { // from class: X.13U3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.initInWorkThread();
            }
        });
    }
}
