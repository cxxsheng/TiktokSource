package com.bytedance.locallife.dito.common;

import X.C1908520zeh;
import X.C1909880zgt;
import X.C1910080zhD;
import X.C1912680zlP;
import X.C1913300zmP;
import X.C1914690zoe;
import X.C1EB4;
import X.DialogInterfaceOnCancelListenerC1334380kif;
import X.InterfaceC1906730zbo;
import X.InterfaceC1917770ztc;
import X.InterfaceC320040CZr;
import Y.AObserverS396S0200000_29;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.plugin.DitoAppObservePlugin;
import com.bytedance.locallife.dito.common.plugin.DitoBtmPlugin;
import com.bytedance.locallife.dito.common.plugin.DitoBtmV2Plugin;
import com.bytedance.locallife.dito.common.plugin.DitoChunkDispatchPlugin;
import com.bytedance.locallife.dito.common.plugin.DitoContainerSizeChangePlugin;
import com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin;
import com.bytedance.locallife.dito.common.plugin.DitoEventPlugin;
import com.bytedance.locallife.dito.common.plugin.DitoFpsPlugin;
import com.bytedance.locallife.dito.common.plugin.DitoImagePrefetchPlugin;
import com.bytedance.locallife.dito.common.plugin.DitoLocatePlugin;
import com.bytedance.locallife.dito.common.plugin.DitoLynxModelDataOptimizePlugin;
import com.bytedance.locallife.dito.common.plugin.DitoLynxPrefetchPlugin;
import com.bytedance.locallife.dito.common.plugin.DitoMobPlugin;
import com.bytedance.locallife.dito.common.plugin.DitoQualityParamPlugin;
import com.bytedance.locallife.dito.common.plugin.DitoTopShadowPlugin;
import com.bytedance.locallife.dito.common.plugin.DitoVirtualRefreshPagePlugin;
import com.bytedance.locallife.dito.common.provider.DitoActionProvider;
import com.bytedance.locallife.dito.common.provider.DitoBaseViewProvider;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.dito.plugin.DitoComponentStaticsPlugin;
import com.bytedance.locallife.dito.plugin.DitoExceptionPlugin;
import com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin;
import com.bytedance.locallife.dito.plugin.DitoStickPlugin;
import com.bytedance.locallife.dito.plugin.DitoStickSpaceViewPlugin;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class DefaultDitoFragment extends DitoFragment implements InterfaceC1917770ztc, InterfaceC320040CZr {
    public boolean U;
    public boolean V;
    public boolean W;

    @Override // X.InterfaceC1917770ztc
    public final boolean aR(DitoFragment targetFra, C1908520zeh c1908520zeh) {
        Intrinsics.checkNotNullParameter(targetFra, "targetFra");
        return false;
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/locallife/dito/common/DefaultDitoFragment";
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DefaultDitoFragment";
    }

    @Override // X.InterfaceC1917770ztc
    public void q1(Uri.Builder schema, Bundle args) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.M = null;
    }

    @Override // X.InterfaceC320040CZr
    public final Map<String, Object> getPageInfo() {
        String pageKey;
        DitoPage ditoPage;
        DitoPageInfo pageInfo;
        DitoPage ditoPage2;
        DitoPageInfo pageInfo2;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, eW().LJIILLIIL());
        C1914690zoe c1914690zoe = eW().E;
        String id = null;
        if (c1914690zoe != null && (ditoPage2 = c1914690zoe.LIZ) != null && (pageInfo2 = ditoPage2.getPageInfo()) != null) {
            pageKey = pageInfo2.getPageKey();
        } else {
            pageKey = null;
        }
        pairArr[1] = TuplesKt.to("pageKey", pageKey);
        C1914690zoe c1914690zoe2 = eW().E;
        if (c1914690zoe2 != null && (ditoPage = c1914690zoe2.LIZ) != null && (pageInfo = ditoPage.getPageInfo()) != null) {
            id = pageInfo.getId();
        }
        pairArr[2] = TuplesKt.to("pageInstanceId", id);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void mW(Map<String, Function1<Map<String, ? extends Object>, Fragment>> pageProvider) {
        Intrinsics.checkNotNullParameter(pageProvider, "pageProvider");
        pageProvider.put("dito_general_lynx", new ALambdaS921S0100000_37(this, ReportExperiment.MASK_REPORT));
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        DialogInterfaceOnCancelListenerC1334380kif dialogInterfaceOnCancelListenerC1334380kif;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof DialogInterfaceOnCancelListenerC1334380kif) && (dialogInterfaceOnCancelListenerC1334380kif = (DialogInterfaceOnCancelListenerC1334380kif) parentFragment) != null) {
            this.M = dialogInterfaceOnCancelListenerC1334380kif;
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void vV(C1909880zgt ditoParams) {
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        super.vV(ditoParams);
        ditoParams.LJIILLIIL = new C1910080zhD(DitoCommonSettings.LIZ().getDitoDecorationEnable(), DitoCommonSettings.LIZ().getDitoFixGroupMarginError(), DitoCommonSettings.LIZ().getDitoFixUpdateDataIllegalState());
        ditoParams.LIZLLL.add(new DitoQualityParamPlugin());
        ditoParams.LIZLLL.add(new DitoExceptionPlugin());
        ditoParams.LIZLLL.add(new DitoEventPlugin());
        ditoParams.LIZLLL.add(new DitoFpsPlugin());
        ditoParams.LIZLLL.add(new DitoPresetSizePlugin());
        ditoParams.LIZLLL.add(new DitoBtmPlugin());
        ditoParams.LIZLLL.add(new DitoBtmV2Plugin());
        ditoParams.LIZLLL.add(new DitoChunkDispatchPlugin());
        ditoParams.LIZLLL.add(new DitoLocatePlugin());
        ditoParams.LIZLLL.add(new DitoLynxModelDataOptimizePlugin());
        ditoParams.LIZLLL.add(new DitoLynxPrefetchPlugin());
        ditoParams.LIZLLL.add(new DitoAppObservePlugin());
        ditoParams.LIZLLL.add(new DitoVirtualRefreshPagePlugin(this));
        Dito dito = Dito.LIZ;
        InterfaceC1906730zbo interfaceC1906730zboLJFF = C1912680zlP.LJFF();
        if (interfaceC1906730zboLJFF != null) {
            ((C1913300zmP) interfaceC1906730zboLJFF).LIZIZ();
        }
        InterfaceC1906730zbo interfaceC1906730zboLJFF2 = C1912680zlP.LJFF();
        if (interfaceC1906730zboLJFF2 != null) {
            ((C1913300zmP) interfaceC1906730zboLJFF2).LIZ();
        }
        ditoParams.LIZLLL.add(new DitoTopShadowPlugin());
        ditoParams.LIZLLL.add(new DitoContainerSizeChangePlugin());
        ditoParams.LIZLLL.add(new DitoStickSpaceViewPlugin(((Boolean) DitoCommonSettings.LJFF.getValue()).booleanValue()));
        ditoParams.LIZLLL.add(new DitoCubeListenerPlugin());
        ditoParams.LIZLLL.add(new DitoStickPlugin());
        ditoParams.LIZLLL.add(new DitoImagePrefetchPlugin());
        ditoParams.LIZLLL.add(new DitoMobPlugin());
        if (DitoCommonSettings.LIZ().getDitoComponentStatsSwitch()) {
            ditoParams.LIZLLL.add(new DitoComponentStaticsPlugin());
        }
        ditoParams.LIZJ.add(new DitoBaseViewProvider());
        ditoParams.LJII.add(new DitoActionProvider(eW()));
    }

    @Override // X.InterfaceC1917770ztc
    public final void et(DitoFragment targetFra, int i) {
        DefaultDitoFragment defaultDitoFragment;
        Intrinsics.checkNotNullParameter(targetFra, "targetFra");
        this.U = true;
        if ((targetFra instanceof DefaultDitoFragment) && (defaultDitoFragment = (DefaultDitoFragment) targetFra) != null) {
            defaultDitoFragment.V = true;
        }
    }

    @Override // X.InterfaceC1917770ztc
    public final void fV(DitoFragment targetFra, boolean z) {
        DefaultDitoFragment defaultDitoFragment;
        Intrinsics.checkNotNullParameter(targetFra, "targetFra");
        boolean z2 = targetFra instanceof DefaultDitoFragment;
        if (z2) {
            DefaultDitoFragment defaultDitoFragment2 = (DefaultDitoFragment) targetFra;
            if (defaultDitoFragment2 != null) {
                defaultDitoFragment2.V = false;
            }
            if (z2 && (defaultDitoFragment = (DefaultDitoFragment) targetFra) != null) {
                defaultDitoFragment.W = true;
            }
        }
    }

    @Override // X.InterfaceC1917770ztc
    public final void b0(int i, String str, Throwable th) {
        this.U = false;
    }

    @Override // X.InterfaceC1917770ztc
    public final boolean Me(DitoFragment oldFra, final DitoFragment targetFra, int i, final Function0<Unit> onTargetReady) {
        int i2;
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentTransaction fragmentTransactionBeginTransaction2;
        Intrinsics.checkNotNullParameter(oldFra, "oldFra");
        Intrinsics.checkNotNullParameter(targetFra, "targetFra");
        Intrinsics.checkNotNullParameter(onTargetReady, "onTargetReady");
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = targetFra.gW();
        if ((abstractInteractBehaviorGW instanceof CustomBottomBehavior) && abstractInteractBehaviorGW != null) {
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW2 = oldFra.gW();
            if (abstractInteractBehaviorGW2 != null) {
                i2 = abstractInteractBehaviorGW2.c;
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
                targetFra.PV().LJJLIIIJJI().observe(targetFra, new AObserverS396S0200000_29(targetFra, onTargetReady, 0));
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
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW3 = targetFra.gW();
            if (abstractInteractBehaviorGW3 != null) {
                abstractInteractBehaviorGW3.LJFF(new C1EB4() { // from class: X.0zkq
                    @Override // X.C1EB4
                    public final void LIZIZ(int i3) {
                    }

                    @Override // X.C1EB4
                    public final void LJ(int i3, View bottomSheet) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    }

                    @Override // X.C1EB4
                    public final void LJFF() {
                    }

                    @Override // X.C1EB4
                    public final void LJI() {
                    }

                    @Override // X.C1EB4
                    public final void LIZ(int i3) {
                        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW4 = targetFra.gW();
                        if (abstractInteractBehaviorGW4 != null) {
                            abstractInteractBehaviorGW4.setState(6);
                        }
                    }

                    @Override // X.C1EB4
                    public final void LJII(View bottomSheet, int i3) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        if (i3 >= 6) {
                            C1361720lQl.LIZ(targetFra);
                            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW4 = targetFra.gW();
                            if (abstractInteractBehaviorGW4 != null) {
                                abstractInteractBehaviorGW4.i.remove(this);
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
