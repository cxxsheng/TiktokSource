package com.bytedance.ies.ugc.aweme.dito;

import X.C1908530zei;
import X.C1909870zgs;
import X.C1910070zhC;
import X.C1EBG;
import X.C855903Fy;
import X.DialogInterfaceOnCancelListenerC1334350kic;
import X.InterfaceC1917760ztb;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSettings;
import com.bytedance.ies.ugc.aweme.dito.config.DitoQualityParamPlugin;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoAppObservePlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoBtmPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoBtmV2Plugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoChunkDispatchPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoComponentStaticsPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoContainerSizeChangePlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoCubeListenerPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoDebugPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoEventPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoExceptionPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoFpsPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoImagePrefetchPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoLocatePlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoLynxModelDataOptimizePlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoLynxPrefetchPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoMobPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoPresetSizePlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoStickPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoStickSpaceViewPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoTopShadowPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoVirtualRefreshPagePlugin;
import com.bytedance.ies.ugc.aweme.dito.provider.DitoActionProvider;
import com.bytedance.ies.ugc.aweme.dito.provider.DitoBaseViewProvider;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.poi.service.IPoiDebugService;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class DefaultDitoFragment extends DitoFragment implements InterfaceC1917760ztb {
    @Override // X.InterfaceC1917760ztb
    public final boolean Yu(DitoFragment targetFra, C1908530zei c1908530zei) {
        Intrinsics.checkNotNullParameter(targetFra, "targetFra");
        return false;
    }

    @Override // X.InterfaceC1917760ztb
    public final void b0(int i, String str, Throwable th) {
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/dito/DefaultDitoFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DefaultDitoFragment";
    }

    @Override // X.InterfaceC1917760ztb
    public final void q1(Uri.Builder schema, Bundle args) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.N = null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public void jW(Map<String, Function1<Map<String, ? extends Object>, Fragment>> pageProvider) {
        Intrinsics.checkNotNullParameter(pageProvider, "pageProvider");
        pageProvider.put("dito_general_lynx", new ALambdaS907S0100000_23(this, 17));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        DialogInterfaceOnCancelListenerC1334350kic dialogInterfaceOnCancelListenerC1334350kic;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof DialogInterfaceOnCancelListenerC1334350kic) && (dialogInterfaceOnCancelListenerC1334350kic = (DialogInterfaceOnCancelListenerC1334350kic) parentFragment) != null) {
            this.N = dialogInterfaceOnCancelListenerC1334350kic;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void uV(C1909870zgs ditoParams) {
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        super.uV(ditoParams);
        ditoParams.LJIILLIIL = new C1910070zhC(AwemeDitoSettings.LIZ().getDitoDecorationEnable(), AwemeDitoSettings.LIZ().getDitoFixGroupMarginError(), AwemeDitoSettings.LIZ().getDitoFixUpdateDataIllegalState());
        IPoiDebugService iPoiDebugService = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class);
        ditoParams.LIZLLL.add(new DitoQualityParamPlugin());
        ditoParams.LIZLLL.add(new DitoExceptionPlugin());
        ditoParams.LIZLLL.add(new DitoEventPlugin());
        ditoParams.LIZLLL.add(new DitoFpsPlugin());
        ditoParams.LIZLLL.add(new DitoPresetSizePlugin());
        ditoParams.LIZLLL.add(new DitoBtmPlugin());
        ditoParams.LIZLLL.add(new DitoBtmV2Plugin());
        ditoParams.LIZLLL.add(new DitoChunkDispatchPlugin());
        ditoParams.LIZLLL.add(new DitoLocatePlugin());
        ditoParams.LIZLLL.add(new DitoLynxPrefetchPlugin());
        ditoParams.LIZLLL.add(new DitoAppObservePlugin());
        ditoParams.LIZLLL.add(new DitoVirtualRefreshPagePlugin(this));
        if (iPoiDebugService.isDitoDebugOpen()) {
            ditoParams.LIZLLL.add(new DitoDebugPlugin());
        }
        ditoParams.LIZLLL.add(new DitoTopShadowPlugin());
        ditoParams.LIZLLL.add(new DitoContainerSizeChangePlugin());
        ditoParams.LIZLLL.add(new DitoStickSpaceViewPlugin(((Boolean) AwemeDitoSettings.LIZIZ.getValue()).booleanValue()));
        ditoParams.LIZLLL.add(new DitoCubeListenerPlugin());
        ditoParams.LIZLLL.add(new DitoStickPlugin());
        ditoParams.LIZLLL.add(new DitoImagePrefetchPlugin());
        ditoParams.LIZLLL.add(new DitoMobPlugin());
        ditoParams.LIZLLL.add(new DitoLynxModelDataOptimizePlugin());
        if (AwemeDitoSettings.LIZ().getDitoComponentStatsSwitch()) {
            ditoParams.LIZLLL.add(new DitoComponentStaticsPlugin());
        }
        ditoParams.LIZJ.add(new DitoBaseViewProvider());
        ditoParams.LJII.add(new DitoActionProvider(cW()));
    }

    @Override // X.InterfaceC1917760ztb
    public final void fN(DitoFragment targetFra, boolean z) {
        Intrinsics.checkNotNullParameter(targetFra, "targetFra");
        boolean z2 = targetFra instanceof DefaultDitoFragment;
    }

    @Override // X.InterfaceC1917760ztb
    public final void hk(DitoFragment targetFra, int i) {
        Intrinsics.checkNotNullParameter(targetFra, "targetFra");
        boolean z = targetFra instanceof DefaultDitoFragment;
    }

    @Override // X.InterfaceC1917760ztb
    public final boolean zE(DitoFragment oldFra, final DitoFragment targetFra, int i, final Function0<Unit> onTargetReady) {
        int i2;
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentTransaction fragmentTransactionBeginTransaction2;
        Intrinsics.checkNotNullParameter(oldFra, "oldFra");
        Intrinsics.checkNotNullParameter(targetFra, "targetFra");
        Intrinsics.checkNotNullParameter(onTargetReady, "onTargetReady");
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = targetFra.dW();
        if ((abstractInteractBehaviorDW instanceof CustomBottomBehavior) && abstractInteractBehaviorDW != null) {
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW2 = oldFra.dW();
            if (abstractInteractBehaviorDW2 != null) {
                i2 = abstractInteractBehaviorDW2.c;
            } else {
                i2 = 4;
            }
            if (i2 < 6 && i2 != 1) {
                View view = targetFra.getView();
                if (view != null) {
                    view.setAlpha(0.0f);
                }
                View view2 = targetFra.getView();
                if (view2 != null) {
                    view2.setVisibility(4);
                }
                targetFra.OV().LJJLIIIJILLIZJL().observe(targetFra, new C855903Fy(new ALambdaS501S0200000_28(targetFra, (DitoFragment) onTargetReady, (Function0<Unit>) 5)));
                FragmentManager fragmentManager = getFragmentManager();
                if (fragmentManager != null && (fragmentTransactionBeginTransaction2 = fragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction2.show(targetFra);
                    fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
                    return true;
                }
                throw new IllegalArgumentException("fragment not attached");
            }
            View view3 = targetFra.getView();
            if (view3 != null) {
                view3.setAlpha(0.0f);
            }
            View view4 = targetFra.getView();
            if (view4 != null) {
                view4.setVisibility(4);
            }
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW3 = targetFra.dW();
            if (abstractInteractBehaviorDW3 != null) {
                abstractInteractBehaviorDW3.LJFF(new C1EBG() { // from class: X.0zkp
                    @Override // X.C1EBG
                    public final void LIZIZ(int i3) {
                    }

                    @Override // X.C1EBG
                    public final void LIZLLL(int i3, View bottomSheet) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    }

                    @Override // X.C1EBG
                    public final void LJ() {
                    }

                    @Override // X.C1EBG
                    public final void LJFF() {
                    }

                    @Override // X.C1EBG
                    public final void LIZ(int i3) {
                        AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW4 = targetFra.dW();
                        if (abstractInteractBehaviorDW4 != null) {
                            abstractInteractBehaviorDW4.setState(6);
                        }
                    }

                    @Override // X.C1EBG
                    public final void LJI(View bottomSheet, int i3) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        if (i3 >= 6) {
                            DitoFragment ditoFragment = targetFra;
                            Intrinsics.checkNotNullParameter(ditoFragment, "<this>");
                            View view5 = ditoFragment.getView();
                            if (view5 != null) {
                                view5.setAlpha(1.0f);
                            }
                            View view6 = ditoFragment.getView();
                            if (view6 != null) {
                                view6.setVisibility(0);
                            }
                            AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW4 = targetFra.dW();
                            if (abstractInteractBehaviorDW4 != null) {
                                abstractInteractBehaviorDW4.i.remove(this);
                            }
                            onTargetReady.invoke();
                        }
                    }
                });
            }
            FragmentManager fragmentManager2 = getFragmentManager();
            if (fragmentManager2 != null && (fragmentTransactionBeginTransaction = fragmentManager2.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.show(targetFra);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return true;
            }
            throw new IllegalArgumentException("fragment not attached");
        }
        return false;
    }
}
