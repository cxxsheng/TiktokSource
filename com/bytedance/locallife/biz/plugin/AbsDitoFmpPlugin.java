package com.bytedance.locallife.biz.plugin;

import X.C1906330zbA;
import X.C1906380zbF;
import X.C1906610zbc;
import X.C1906740zbp;
import X.C1907580zdB;
import X.C1909570zgO;
import X.C1916040zqp;
import X.InterfaceC1914350zo6;
import X.InterfaceC1915860zqX;
import Y.AObjectS174S0100000_37;
import Y.AObjectS21S0100100_37;
import Y.AObserverS253S0100000_23;
import Y.AObserverS267S0100000_37;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffCalMode;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import com.bytedance.locallife.cube.view.CubeLynxTagView;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.data.FmpType;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfFmpPlugin;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS61S0100100_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class AbsDitoFmpPlugin extends AbsDitoLifeCyclePlugin {
    public static boolean n = true;
    public PoiChainDurationMonitor d;
    public C1907580zdB e;
    public String f;
    public String g;
    public int h;
    public int j;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7966m;
    public final AObjectS174S0100000_37 i = new AObjectS174S0100000_37(this, 14);
    public final AObjectS174S0100000_37 k = new AObjectS174S0100000_37(this, 15);
    public final Map<String, Long> l = new LinkedHashMap();

    public abstract DiffCalMode LJIJJLI();

    public abstract FmpCallback LJJ();

    public abstract Map<String, String> LJJI(long j, long j2);

    public abstract boolean LJJIII(C1909570zgO c1909570zgO);

    public Map<String, String> LJIJJ() {
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, String> LJIL() {
        return MapsKt__MapsKt.emptyMap();
    }

    public void LJJII() {
        LJ().LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 0));
        LJ().LJJ().observeForever(new AObserverS267S0100000_37(this, 1));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public void LJII() {
        super.LJII();
        LJJII();
        LJ().LJJIII().observeForever(new AObserverS267S0100000_37(this, 3));
        LJ().LJJIIJ().observeForever(new AObjectS21S0100100_37(this, 0));
        LJ().LJJII().observeForever(new AObjectS21S0100100_37(this, 1));
        LJ().LJJIJIL().observeForever(new AObjectS21S0100100_37(this, 2));
        LJ().LJII().observeForever(new AObserverS267S0100000_37(this, 4));
        LJ().LJJJJZI(1, "dito_fmp_is_retry").observeForever(new AObserverS253S0100000_23(this, 1));
        LJ().LJJJJZI(1, "dito_fmp_update_fmp_complete").observeForever(new AObserverS267S0100000_37(this, 5));
        LJ().LJJJJZI(2, "dito_fmp_request_biz_data").observeForever(new AObserverS253S0100000_23(this, 2));
        LJ().LJJJJZI(1, "dito_fmp_update_public_prop").observeForever(new AObserverS267S0100000_37(this, 6));
        LJ().LJJJJZI(1, "dito_fmp_biz_code").observeForever(new AObserverS253S0100000_23(this, 0));
        LJ().LJJJJZI(1, "dito_fmp_router_mode").observeForever(new AObserverS267S0100000_37(this, 2));
        LJ().LJJLJ(1, "component_cube_load_start").observeForever(this.i);
        LJ().LJJLJ(1, "component_cube_first_screen").observeForever(this.k);
        LJ().LJIIJ().observeForever(new AObserverS267S0100000_37(this, 9));
        LJ().LJIIIIZZ().observeForever(new AObserverS267S0100000_37(this, 10));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1907580zdB c1907580zdB = this.e;
        if (c1907580zdB != null) {
            c1907580zdB.LIZLLL();
        }
    }

    public boolean LJIJI(FmpCallback fmpCallback) {
        if (LJ().LJJIJ().getValue() != null) {
            if (fmpCallback == null || fmpCallback.canStartCalculate()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIZILJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (!this.f7966m) {
            this.f7966m = true;
            final PoiChainDurationMonitor poiChainDurationMonitor = this.d;
            if (poiChainDurationMonitor != null) {
                DitoFragment ditoFragmentLJFF = LJFF();
                if (ditoFragmentLJFF != null && ditoFragmentLJFF.isFragmentFinishing()) {
                    C1906330zbA.LIZJ(poiChainDurationMonitor, ProfileManager.VERSION, LJIJJ());
                    return;
                }
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "AbsDitoFmpPlugin_mobBounce");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0zWe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ProcessLifecycleOwner.Companion.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                            C1906330zbA.LIZJ(poiChainDurationMonitor, "2", this.LJIJJ());
                        } else {
                            C1906330zbA.LIZJ(poiChainDurationMonitor, "0", this.LJIJJ());
                        }
                    }
                }, 700L);
            }
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public void LJIIIZ(C1906380zbF lifeData) {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        boolean z2;
        View view;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (lifeData.LIZ == null && !Intrinsics.areEqual(LJI().A.get("ignore_fmp"), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null) {
            Window window = ditoFragmentLJFF.getWindow();
            if (window != null) {
                if (ditoFragmentLJFF.getView() != null && ((view = ditoFragmentLJFF.getView()) == null || view.getParent() == null || !(ditoFragmentLJFF.getView() instanceof ViewGroup))) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = ditoFragmentLJFF.requireView();
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                }
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "if (it.view != null && (…iew\n                    }");
                final FmpCallback fmpCallbackLJJ = LJJ();
                if (!z) {
                    C1907580zdB c1907580zdB = this.e;
                    if (c1907580zdB != null) {
                        c1907580zdB.LIZLLL();
                    }
                    this.e = null;
                } else {
                    InterfaceC1914350zo6 interfaceC1914350zo6LJJJIL = HostServiceUtilsKt.LJJJIL();
                    if (interfaceC1914350zo6LJJJIL != null) {
                        interfaceC1914350zo6LJJJIL.getFmpDebugView();
                    }
                    String str = LJI().d;
                    long j = LJI().LJIILIIL().LIZIZ;
                    DiffCalMode diffCalModeLJIJJLI = LJIJJLI();
                    if (HostServiceUtilsKt.LJIJJ().LIZ("dito_fmp_include_fresco_image_load_state", 0) == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C1907580zdB c1907580zdB2 = new C1907580zdB(str, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, window, j, 0.0f, true, diffCalModeLJIJJLI, z2, 368);
                    HostServiceUtilsKt.LJJJIL().LIZJ();
                    c1907580zdB2.LIZIZ(new FmpCallback() { // from class: com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin$initFmp$2$1
                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean canStartCalculate() {
                            return this.LIZ.LJIJI(fmpCallbackLJJ);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final String getViewGroupName(View view2) {
                            BaseDitoView baseDitoView;
                            BaseDitoModel model;
                            Intrinsics.checkNotNullParameter(view2, "view");
                            if (!(view2 instanceof BaseDitoView) || (baseDitoView = (BaseDitoView) view2) == null || (model = baseDitoView.getModel()) == null) {
                                return null;
                            }
                            return model.LIZIZ.LIZIZ;
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean isViewValid(View view2) {
                            Intrinsics.checkNotNullParameter(view2, "view");
                            if (view2 instanceof CubeLynxTagView) {
                                return false;
                            }
                            FmpCallback fmpCallback = fmpCallbackLJJ;
                            if (fmpCallback != null) {
                                return fmpCallback.isViewValid(view2);
                            }
                            return true;
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean needCalculateCardFmp(View targetCard) {
                            Intrinsics.checkNotNullParameter(targetCard, "targetCard");
                            AbsDitoFmpPlugin absDitoFmpPlugin = this.LIZ;
                            absDitoFmpPlugin.getClass();
                            if (absDitoFmpPlugin instanceof PoiPerfFmpPlugin) {
                                FmpCallback fmpCallback = fmpCallbackLJJ;
                                if (fmpCallback == null) {
                                    return false;
                                }
                                return fmpCallback.needCalculateCardFmp(targetCard);
                            }
                            Dito dito = Dito.LIZ;
                            InterfaceC1915860zqX interfaceC1915860zqX = (InterfaceC1915860zqX) Dito.LIZ().LIZ(InterfaceC1915860zqX.class);
                            if (interfaceC1915860zqX != null && interfaceC1915860zqX.enable()) {
                                return targetCard instanceof BaseDitoView;
                            }
                            return FmpCallback.DefaultImpls.needCalculateCardFmp(this, targetCard);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onFmpResult(FmpCallback.Type type, long j2, long j3, FmpCallback.Metrics metrics) {
                            FmpType fmpType;
                            long j4;
                            Bundle arguments;
                            Intrinsics.checkNotNullParameter(type, "type");
                            Intrinsics.checkNotNullParameter(metrics, "metrics");
                            HostServiceUtilsKt.LJJIJL().I6();
                            AbsDitoFmpPlugin absDitoFmpPlugin = this.LIZ;
                            PoiChainDurationMonitor poiChainDurationMonitor = absDitoFmpPlugin.d;
                            if (poiChainDurationMonitor != null) {
                                C1906330zbA.LJI(poiChainDurationMonitor, j3, true, type.ordinal(), metrics.LIZ, metrics.LIZIZ, new ALambdaS61S0100100_37(absDitoFmpPlugin, j3, 4));
                            }
                            FmpCallback fmpCallback = fmpCallbackLJJ;
                            if (fmpCallback != null) {
                                fmpCallback.onFmpResult(type, j2, j3, metrics);
                            }
                            DitoFragment ditoFragmentLJFF2 = this.LIZ.LJFF();
                            if (ditoFragmentLJFF2 != null) {
                                int i = C1906740zbp.LIZ[type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i == 3) {
                                            fmpType = FmpType.Touch;
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } else {
                                        fmpType = FmpType.Timeout;
                                    }
                                } else {
                                    fmpType = FmpType.Normal;
                                }
                                DitoFragment ditoFragmentLJFF3 = this.LIZ.LJFF();
                                if (ditoFragmentLJFF3 != null && (arguments = ditoFragmentLJFF3.getArguments()) != null) {
                                    j4 = arguments.getLong("launch_timestamps");
                                } else {
                                    j4 = 0;
                                }
                                ditoFragmentLJFF2.rW(new C1916040zqp(fmpType, j3, false, j2, j4, 4));
                            }
                            AbsDitoFmpPlugin absDitoFmpPlugin2 = this.LIZ;
                            absDitoFmpPlugin2.LJ().LJJLJ(1, "component_cube_load_start").removeObserver(absDitoFmpPlugin2.i);
                            absDitoFmpPlugin2.LJ().LJJLJ(1, "component_cube_first_screen").removeObserver(absDitoFmpPlugin2.k);
                            this.LIZ.getClass();
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCardStateChange(View view2, boolean z3, boolean z4, long j2, long j3) {
                            BaseDitoView baseDitoView;
                            Intrinsics.checkNotNullParameter(view2, "view");
                            if ((view2 instanceof BaseDitoView) && (baseDitoView = (BaseDitoView) view2) != null) {
                                this.LIZ.LJI().g.LJJLJ(1, "card_fmp_result").setValue(new C1906610zbc(baseDitoView, z3, z4, j2, j3));
                            }
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCalculateLayoutChange(long j2, long j3, int i, int i2, int i3, int i4, float f, float f2, boolean z3) {
                            FmpCallback fmpCallback = fmpCallbackLJJ;
                            if (fmpCallback != null) {
                                fmpCallback.onCalculateLayoutChange(j2, j3, i, i2, i3, i4, f, f2, z3);
                            }
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCalculateLayoutChange(long j2, long j3, byte[] widthResult, byte[] heightResult, int i, int i2, int i3, int i4, float f, float f2, boolean z3, DiffResult diffResult) {
                            Intrinsics.checkNotNullParameter(widthResult, "widthResult");
                            Intrinsics.checkNotNullParameter(heightResult, "heightResult");
                            this.LIZ.getClass();
                            FmpCallback fmpCallback = fmpCallbackLJJ;
                            if (fmpCallback != null) {
                                fmpCallback.onCalculateLayoutChange(j2, j3, widthResult, heightResult, i, i2, i3, i4, f, f2, z3, diffResult);
                            }
                        }
                    });
                    this.e = c1907580zdB2;
                }
            }
            C1907580zdB c1907580zdB3 = this.e;
            if (c1907580zdB3 != null) {
                c1907580zdB3.LIZJ();
            }
        }
    }
}
