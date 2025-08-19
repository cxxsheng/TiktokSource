package com.ss.android.ugc.aweme.dito.plugin;

import X.C1906320zb9;
import X.C1906430zbK;
import X.C1906750zbq;
import X.C1906780zbt;
import X.C1906790zbu;
import X.C1907590zdC;
import X.C1909560zgN;
import X.C2401111IsM;
import X.C508910Jqo;
import X.InterfaceC1915970zqi;
import X.InterfaceC1917900ztp;
import Y.AObjectS174S0100000_37;
import Y.AObjectS21S0100100_37;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.data.FmpType;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffCalMode;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.locallife.aweme.groupon.struct.RSState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor;
import com.ss.android.ugc.aweme.poi.service.IPoiDebugService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS61S0100100_37;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class AbsDitoFmpPlugin extends AbsDitoLifeCyclePlugin {
    public static boolean n = true;
    public PoiChainDurationMonitor d;
    public C1907590zdC e;
    public String f;
    public String g;
    public int h;
    public int j;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9564m;
    public final AObjectS174S0100000_37 i = new AObjectS174S0100000_37(this, 54);
    public final AObjectS174S0100000_37 k = new AObjectS174S0100000_37(this, 55);
    public final Map<String, Long> l = new LinkedHashMap();

    public FmpCallback LJIIZILJ() {
        return null;
    }

    public Map<String, String> LJIJ(long j, long j2) {
        return null;
    }

    public boolean LJIJJ(C1909560zgN componentLifeData) {
        Intrinsics.checkNotNullParameter(componentLifeData, "componentLifeData");
        return false;
    }

    public DiffCalMode LJIILLIIL() {
        return DiffCalMode.CLOSE;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public void LJFF() {
        super.LJFF();
        LIZ().LJJIJIIJI().observeForever(new C508910Jqo(new ALambdaS921S0100000_37(this, 342)));
        LIZ().LJJ().observeForever(new C508910Jqo(new ALambdaS921S0100000_37(this, 343)));
        LIZ().LJJIII().observeForever(new C508910Jqo(new ALambdaS921S0100000_37(this, 346)));
        LIZ().LJJIIJ().observeForever(new AObjectS21S0100100_37(this, 4));
        LIZ().LJJII().observeForever(new AObjectS21S0100100_37(this, 5));
        LIZ().LJJIJIL().observeForever(new AObjectS21S0100100_37(this, 6));
        LIZ().LJII().observeForever(new C508910Jqo(new ALambdaS921S0100000_37(this, 347)));
        LIZ().LJJJJZ(1, "dito_fmp_is_retry").observeForever(new C508910Jqo(new ALambdaS907S0100000_23(this, 360)));
        LIZ().LJJJJZ(1, "dito_fmp_update_fmp_complete").observeForever(new C508910Jqo(new ALambdaS921S0100000_37(this, 348)));
        LIZ().LJJJJZ(2, "dito_fmp_request_biz_data").observeForever(new C508910Jqo(new ALambdaS921S0100000_37(this, 349)));
        LIZ().LJJJJZ(1, "dito_fmp_update_public_prop").observeForever(new C508910Jqo(new ALambdaS921S0100000_37(this, 350)));
        LIZ().LJJJJZ(1, "dito_fmp_biz_code").observeForever(new C508910Jqo(new ALambdaS921S0100000_37(this, 344)));
        LIZ().LJJJJZ(1, "dito_fmp_router_mode").observeForever(new C508910Jqo(new ALambdaS921S0100000_37(this, 345)));
        LIZ().LJJLIL(1, "component_cube_load_start").observeForever(this.i);
        LIZ().LJJLIL(1, "component_cube_first_screen").observeForever(this.k);
        LIZ().LJIIJ().observeForever(new C508910Jqo(new ALambdaS921S0100000_37(this, 351)));
        LIZ().LJIIIIZZ().observeForever(new C508910Jqo(new ALambdaS921S0100000_37(this, 352)));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJJI(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1907590zdC c1907590zdC = this.e;
        if (c1907590zdC != null) {
            c1907590zdC.LIZJ();
        }
    }

    public boolean LJIILL(FmpCallback fmpCallback) {
        if (LIZ().LJJIJ().getValue() != null) {
            if (fmpCallback == null || fmpCallback.canStartCalculate()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void LJIJI(View findDecorView) {
        Intrinsics.checkNotNullParameter(findDecorView, "findDecorView");
        IPoiDebugService iPoiDebugService = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class);
        if (iPoiDebugService != null) {
            iPoiDebugService.getFmpDebugView();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (!this.f9564m) {
            this.f9564m = true;
            final PoiChainDurationMonitor poiChainDurationMonitor = this.d;
            if (poiChainDurationMonitor != null) {
                DitoFragment ditoFragmentLIZIZ = LIZIZ();
                if (ditoFragmentLIZIZ != null && ditoFragmentLIZIZ.isFragmentFinishing()) {
                    C1906320zb9.LIZIZ(poiChainDurationMonitor, ProfileManager.VERSION);
                    return;
                }
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "AbsDitoFmpPlugin_mobBounce");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0zWc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ProcessLifecycleOwner.Companion.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                            C1906320zb9.LIZIZ(poiChainDurationMonitor, "2");
                        } else {
                            C1906320zb9.LIZIZ(poiChainDurationMonitor, "0");
                        }
                    }
                }, 700L);
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public void LJI(C1906430zbK lifeData) {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        boolean z2;
        View view;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (lifeData.LIZ == null && !Intrinsics.areEqual(LJ().z.get("ignore_fmp"), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null) {
            Window window = ditoFragmentLIZIZ.getWindow();
            if (window != null) {
                if (ditoFragmentLIZIZ.getView() != null && ((view = ditoFragmentLIZIZ.getView()) == null || view.getParent() == null || !(ditoFragmentLIZIZ.getView() instanceof ViewGroup))) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = ditoFragmentLIZIZ.requireView();
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                final FmpCallback fmpCallbackLJIIZILJ = LJIIZILJ();
                if (!z) {
                    C1907590zdC c1907590zdC = this.e;
                    if (c1907590zdC != null) {
                        c1907590zdC.LIZJ();
                    }
                    this.e = null;
                } else {
                    LJIJI(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                    String str = LJ().d;
                    long j = LJ().LJIIL().LIZIZ;
                    DiffCalMode diffCalModeLJIILLIIL = LJIILLIIL();
                    if (ABManager.getInstance().getIntValue(true, "dito_fmp_include_fresco_image_load_state", 31744, 0) == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C1907590zdC c1907590zdC2 = new C1907590zdC(str, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, window, j, 0, 0.0f, true, diffCalModeLJIILLIIL, z2, 368);
                    c1907590zdC2.LIZ(new FmpCallback() { // from class: com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin$initFmp$1$1
                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean canStartCalculate() {
                            return this.LIZ.LJIILL(fmpCallbackLJIIZILJ);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean isViewValid(View view2) {
                            Intrinsics.checkNotNullParameter(view2, "view");
                            FmpCallback fmpCallback = fmpCallbackLJIIZILJ;
                            if (fmpCallback != null) {
                                return fmpCallback.isViewValid(view2);
                            }
                            return true;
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
                        public final boolean needCalculateCardFmp(View targetCard) {
                            Intrinsics.checkNotNullParameter(targetCard, "targetCard");
                            Dito dito = Dito.LIZ;
                            InterfaceC1915970zqi interfaceC1915970zqi = (InterfaceC1915970zqi) Dito.LIZ().LIZ(InterfaceC1915970zqi.class);
                            if (interfaceC1915970zqi != null && interfaceC1915970zqi.enable()) {
                                return targetCard instanceof BaseDitoView;
                            }
                            return FmpCallback.DefaultImpls.needCalculateCardFmp(this, targetCard);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onFmpResult(FmpCallback.Type type, long j2, long j3, FmpCallback.Metrics metrics) {
                            FmpType fmpType;
                            INearbyService iNearbyService;
                            boolean z3;
                            Intrinsics.checkNotNullParameter(type, "type");
                            Intrinsics.checkNotNullParameter(metrics, "metrics");
                            InterfaceC1917900ztp interfaceC1917900ztpLLJLL = C2401111IsM.LIZIZ.LLJLL();
                            ServiceManager serviceManager = ServiceManager.get();
                            if (serviceManager != null && (iNearbyService = (INearbyService) serviceManager.getService(INearbyService.class)) != null) {
                                RSState rSState = RSState.SUBPAGE_FMP_END;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("type_");
                                sb.append(type);
                                sb.append("_ability_");
                                if (interfaceC1917900ztpLLJLL != null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                sb.append(z3);
                                iNearbyService.LJIJJ(rSState, StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
                            }
                            if (interfaceC1917900ztpLLJLL != null) {
                                interfaceC1917900ztpLLJLL.I6();
                            }
                            AbsDitoFmpPlugin absDitoFmpPlugin = this.LIZ;
                            PoiChainDurationMonitor poiChainDurationMonitor = absDitoFmpPlugin.d;
                            if (poiChainDurationMonitor != null) {
                                C1906320zb9.LJI(poiChainDurationMonitor, j3, true, type.ordinal(), metrics.LIZ, metrics.LIZIZ, new ALambdaS61S0100100_37(absDitoFmpPlugin, j3, 5));
                            }
                            FmpCallback fmpCallback = fmpCallbackLJIIZILJ;
                            if (fmpCallback != null) {
                                fmpCallback.onFmpResult(type, j2, j3, metrics);
                            }
                            DitoFragment ditoFragmentLIZIZ2 = this.LIZ.LIZIZ();
                            if (ditoFragmentLIZIZ2 != null) {
                                int i = C1906750zbq.LIZ[type.ordinal()];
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
                                ditoFragmentLIZIZ2.mW(new C1906790zbu(fmpType, j3, false, j2, 4));
                            }
                            AbsDitoFmpPlugin absDitoFmpPlugin2 = this.LIZ;
                            absDitoFmpPlugin2.LIZ().LJJLIL(1, "component_cube_load_start").removeObserver(absDitoFmpPlugin2.i);
                            absDitoFmpPlugin2.LIZ().LJJLIL(1, "component_cube_first_screen").removeObserver(absDitoFmpPlugin2.k);
                            this.LIZ.getClass();
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCardStateChange(View view2, boolean z3, boolean z4, long j2, long j3) {
                            BaseDitoView baseDitoView;
                            Intrinsics.checkNotNullParameter(view2, "view");
                            if ((view2 instanceof BaseDitoView) && (baseDitoView = (BaseDitoView) view2) != null) {
                                this.LIZ.LJ().g.LJJLIL(1, "card_fmp_result").setValue(new C1906780zbt(baseDitoView, z3, z4, j3));
                            }
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCalculateLayoutChange(long j2, long j3, int i, int i2, int i3, int i4, float f, float f2, boolean z3) {
                            FmpCallback fmpCallback = fmpCallbackLJIIZILJ;
                            if (fmpCallback != null) {
                                fmpCallback.onCalculateLayoutChange(j2, j3, i, i2, i3, i4, f, f2, z3);
                            }
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCalculateLayoutChange(long j2, long j3, byte[] widthResult, byte[] heightResult, int i, int i2, int i3, int i4, float f, float f2, boolean z3, DiffResult diffResult) {
                            Intrinsics.checkNotNullParameter(widthResult, "widthResult");
                            Intrinsics.checkNotNullParameter(heightResult, "heightResult");
                            this.LIZ.getClass();
                            FmpCallback fmpCallback = fmpCallbackLJIIZILJ;
                            if (fmpCallback != null) {
                                fmpCallback.onCalculateLayoutChange(j2, j3, widthResult, heightResult, i, i2, i3, i4, f, f2, z3, diffResult);
                            }
                        }
                    });
                    this.e = c1907590zdC2;
                }
            }
            C1907590zdC c1907590zdC3 = this.e;
            if (c1907590zdC3 != null) {
                c1907590zdC3.LIZIZ();
            }
        }
    }
}
