package com.bytedance.android.shopping.store.tabkit;

import X.AbstractC603760NfP;
import X.C1886380z4z;
import X.C337620D5h;
import X.C357840Dtj;
import X.C601510Nbm;
import X.C601520Nbn;
import X.C601560Nbr;
import X.C603250Nea;
import X.C603310Neg;
import X.C603390Neo;
import X.C603580Nf7;
import X.C603590Nf8;
import X.C603720NfL;
import X.C603830NfW;
import X.C603840NfX;
import X.C604030Nfq;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.adapter.api.browser.IExternalJsBridgeMethodInjectorAdapter;
import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.android.shopping.store.tabkit.bridge.TabKitBridge;
import com.bytedance.android.shopping.store.tabkit.view.MixTabLayout;
import com.bytedance.android.shopping.store.tabkit.view.RightItemView;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ExtensionsKt {
    public static final List<ECTabLayout.Tab> LJIIIZ(ECTabLayout eCTabLayout) {
        Intrinsics.checkNotNullParameter(eCTabLayout, "<this>");
        ArrayList arrayList = new ArrayList();
        int tabCount = eCTabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            ECTabLayout.Tab tabAt = eCTabLayout.getTabAt(i);
            if (tabAt != null) {
                arrayList.add(tabAt);
            }
        }
        return arrayList;
    }

    public static final boolean LJIIJ(C603390Neo c603390Neo) {
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(c603390Neo, "<this>");
        C603310Neg c603310NegLJFF = c603390Neo.LJFF();
        if (c603310NegLJFF == null || (numLIZJ = c603310NegLJFF.LIZJ()) == null || numLIZJ.intValue() != 2) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJJI(View view) {
        View view2;
        if (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if ((parent instanceof View) && (view2 = (View) parent) != null && view2.getVisibility() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIIL(C603390Neo c603390Neo) {
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(c603390Neo, "<this>");
        C603310Neg c603310NegLJFF = c603390Neo.LJFF();
        if (c603310NegLJFF != null && (numLIZJ = c603310NegLJFF.LIZJ()) != null && numLIZJ.intValue() == 3) {
            return true;
        }
        return false;
    }

    public static final void LJIILJJIL(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(view, 348);
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            aLambdaS898S0100000_14.invoke(parent);
        }
    }

    public static final List<C601510Nbm> LJII(ECTabLayout eCTabLayout) {
        Intrinsics.checkNotNullParameter(eCTabLayout, "<this>");
        List<ECTabLayout.Tab> listLJIIIZ = LJIIIZ(eCTabLayout);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIZ, 10));
        Iterator it = ((ArrayList) listLJIIIZ).iterator();
        while (it.hasNext()) {
            View customView = ((ECTabLayout.Tab) it.next()).getCustomView();
            Intrinsics.checkNotNull(customView, "null cannot be cast to non-null type com.bytedance.android.shopping.store.tabkit.view.BaseTabItemView");
            arrayList.add(customView);
        }
        return arrayList;
    }

    public static final String LJIIIIZZ(C603390Neo c603390Neo) {
        String strLIZIZ;
        C601520Nbn c601520NbnLIZ;
        Intrinsics.checkNotNullParameter(c603390Neo, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_hybrid_tab_red_dot_show_");
        sb.append(c603390Neo.LJIILIIL());
        sb.append('_');
        C601560Nbr c601560NbrLJIILJJIL = c603390Neo.LJIILJJIL();
        if (c601560NbrLJIILJJIL != null && (c601520NbnLIZ = c601560NbrLJIILJJIL.LIZ()) != null) {
            strLIZIZ = c601520NbnLIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static final void LJIJI(C603830NfW c603830NfW, ECDraweeView eCDraweeView) {
        String strLIZJ;
        if (c603830NfW != null && (strLIZJ = c603830NfW.LIZJ()) != null && C337620D5h.LIZJ(strLIZJ) && eCDraweeView != null) {
            ECColorUtils.INSTANCE.getClass();
            eCDraweeView.setColorFilter(ECColorUtils.LIZ(strLIZJ, -1));
        }
    }

    public static final void LJIJJ(ECTabLayout eCTabLayout, boolean z) {
        Intrinsics.checkNotNullParameter(eCTabLayout, "<this>");
        Iterator it = ((ArrayList) LJII(eCTabLayout)).iterator();
        while (it.hasNext()) {
            ((C601510Nbm) it.next()).setFullScreenState(z);
        }
    }

    public static final void LIZJ(C603830NfW c603830NfW, ECDraweeView iconView) {
        int iLIZIZ;
        Integer numLJ;
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        int iLIZIZ2 = 0;
        if (c603830NfW != null && (numLJ = c603830NfW.LJ()) != null) {
            iLIZIZ = C357840Dtj.LIZIZ(numLJ);
        } else {
            iLIZIZ = 0;
            if (c603830NfW != null) {
            }
            LIZIZ(iLIZIZ2, iLIZIZ, iconView);
        }
        Integer numLIZLLL = c603830NfW.LIZLLL();
        if (numLIZLLL != null) {
            iLIZIZ2 = C357840Dtj.LIZIZ(numLIZLLL);
        }
        LIZIZ(iLIZIZ2, iLIZIZ, iconView);
    }

    public static final C603720NfL LIZLLL(C603720NfL c603720NfL, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(c603720NfL, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        C603720NfL c603720NfL2 = new C603720NfL();
        c603720NfL2.LIZJ(c603720NfL.LIZ());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        Map<String, String> mapLIZIZ = c603720NfL.LIZIZ();
        if (mapLIZIZ != null) {
            linkedHashMap.putAll(mapLIZIZ);
        }
        c603720NfL2.LIZLLL(MapsKt__MapsKt.toMap(linkedHashMap));
        return c603720NfL2;
    }

    public static final void LJFF(GenericDraweeView draweeView, int i) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        sb.append(draweeView.getContext().getPackageName());
        sb.append('/');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(strRelease);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(draweeView.getController());
        draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public static final void LJI(GenericDraweeView draweeView, ECUrlModel eCUrlModel) {
        String uri;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        String str = null;
        if (eCUrlModel != null) {
            uri = eCUrlModel.getUri();
        } else {
            uri = null;
        }
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(uri);
        if (strTakeIfNotEmpty == null) {
            if (eCUrlModel != null && (urlList = eCUrlModel.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.first((List) urlList);
            }
            strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str);
            if (strTakeIfNotEmpty == null) {
                return;
            }
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(strTakeIfNotEmpty);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(draweeView.getController());
        draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public static final C603580Nf7 LJIILL(C603590Nf8 c603590Nf8, C603250Nea c603250Nea) {
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        Intrinsics.checkNotNullParameter(c603590Nf8, "<this>");
        if (c603250Nea != null && (mutableLiveData = c603250Nea.a) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 0) {
            return c603590Nf8.LIZLLL();
        }
        return c603590Nf8.LJIIIIZZ();
    }

    public static final void LJIILLIIL(MixTabLayout mixTabLayout, Integer num) {
        Intrinsics.checkNotNullParameter(mixTabLayout, "<this>");
        if (num != null) {
            if (num.intValue() == 2) {
                com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.gone(mixTabLayout);
                return;
            } else if (num.intValue() == 1) {
                com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(mixTabLayout);
                return;
            }
        }
        com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.visible(mixTabLayout);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.android.ec.core.event.BaseMetricsEvent, com.bytedance.android.shopping.store.tabkit.ExtensionsKt$toBaseMetricEvent2$3] */
    public static final ExtensionsKt$toBaseMetricEvent2$3 LJIJ(C603720NfL c603720NfL, C603390Neo c603390Neo) {
        C603840NfX c603840NfXLIZ;
        Map<String, String> mapLIZIZ;
        Intrinsics.checkNotNullParameter(c603720NfL, "<this>");
        final String strLIZ = c603720NfL.LIZ();
        if (strLIZ == null) {
            return null;
        }
        ?? r1 = new BaseMetricsEvent2(strLIZ) { // from class: com.bytedance.android.shopping.store.tabkit.ExtensionsKt$toBaseMetricEvent2$3
        };
        Map<String, String> mapLIZIZ2 = c603720NfL.LIZIZ();
        if (mapLIZIZ2 != null) {
            r1.appendParam(mapLIZIZ2);
        }
        C604030Nfq c604030NfqLIZ = c603390Neo.LIZ();
        if (c604030NfqLIZ != null && (c603840NfXLIZ = c604030NfqLIZ.LIZ()) != null && (mapLIZIZ = c603840NfXLIZ.LIZIZ()) != null) {
            r1.appendParam(mapLIZIZ);
        }
        Map<String, String> mapLJII = c603390Neo.LJII();
        if (mapLJII != null) {
            r1.appendParam(mapLJII);
        }
        return r1;
    }

    public static final void LJ(ImageHelper imageHelper, GenericDraweeView draweeView, ECUrlModel eCUrlModel) {
        Intrinsics.checkNotNullParameter(imageHelper, "<this>");
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        ImageHelper.LIZIZ(draweeView, eCUrlModel, new C1886380z4z("redundancy", "redundancy", "redundancy"), null, null, null, null);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.android.ec.core.event.BaseMetricsEvent, com.bytedance.android.shopping.store.tabkit.ExtensionsKt$toBaseMetricEvent2$1] */
    public static final ExtensionsKt$toBaseMetricEvent2$1 LJIIZILJ(C603720NfL c603720NfL, C603390Neo c603390Neo, C603840NfX c603840NfX) {
        Map<String, String> mapLJII;
        Map<String, String> mapLIZIZ;
        Intrinsics.checkNotNullParameter(c603720NfL, "<this>");
        final String strLIZ = c603720NfL.LIZ();
        if (strLIZ == null) {
            return null;
        }
        ?? r1 = new BaseMetricsEvent2(strLIZ) { // from class: com.bytedance.android.shopping.store.tabkit.ExtensionsKt$toBaseMetricEvent2$1
        };
        Map<String, String> mapLIZIZ2 = c603720NfL.LIZIZ();
        if (mapLIZIZ2 != null) {
            r1.appendParam(mapLIZIZ2);
        }
        if (c603840NfX != null && (mapLIZIZ = c603840NfX.LIZIZ()) != null) {
            r1.appendParam(mapLIZIZ);
        }
        if (c603390Neo != null && (mapLJII = c603390Neo.LJII()) != null) {
            r1.appendParam(mapLJII);
        }
        return r1;
    }

    public static final void LIZIZ(int i, int i2, ECDraweeView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        if (i2 == 0) {
            if (i == 0) {
                ViewGroup.LayoutParams layoutParams = iconView.getLayoutParams();
                layoutParams.height = C357840Dtj.LIZIZ(24);
                layoutParams.width = C357840Dtj.LIZIZ(24);
                iconView.setAdjustMode(0);
                return;
            }
        } else if (i2 > 0 && i > 0) {
            ViewGroup.LayoutParams layoutParams2 = iconView.getLayoutParams();
            layoutParams2.height = i;
            layoutParams2.width = i2;
            iconView.setAdjustMode(0);
            return;
        }
        if (i == 0 && i2 > 0) {
            iconView.getLayoutParams().width = i2;
            iconView.getLayoutParams().height = -2;
            iconView.setAdjustMode(2);
        } else {
            if (i2 != 0 || i <= 0) {
                return;
            }
            iconView.getLayoutParams().height = i;
            iconView.getLayoutParams().width = -2;
            iconView.setAdjustMode(1);
        }
    }

    public static final void LIZ(final View view, Integer num, final View view2, final RightItemView rightItemView) {
        final FrameLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view != null) {
            layoutParams2 = view.getLayoutParams();
        }
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            if (num != null) {
                if (num.intValue() != 1 && num.intValue() != 0) {
                    if (num.intValue() == 3) {
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Bco
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewGroup.MarginLayoutParams marginLayoutParams;
                                layoutParams.gravity = 5;
                                View view3 = rightItemView;
                                int i = 0;
                                if (view3 != null && ExtensionsKt.LJIIJJI(view3)) {
                                    Ref.IntRef intRef3 = intRef2;
                                    int width = rightItemView.getWidth();
                                    ViewGroup.LayoutParams layoutParams3 = rightItemView.getLayoutParams();
                                    if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                                        i = marginLayoutParams.rightMargin;
                                    }
                                    intRef3.element = width + i;
                                }
                                FrameLayout.LayoutParams layoutParams4 = layoutParams;
                                layoutParams4.setMargins(intRef.element, layoutParams4.topMargin, intRef2.element, layoutParams4.bottomMargin);
                                view.requestLayout();
                            }
                        });
                        return;
                    } else {
                        if (num.intValue() != 2) {
                            return;
                        }
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Bcp
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewGroup.MarginLayoutParams marginLayoutParams;
                                View view3 = view2;
                                int i = 0;
                                if (view3 != null && ExtensionsKt.LJIIJJI(view3)) {
                                    Ref.IntRef intRef3 = intRef;
                                    int width = view2.getWidth();
                                    ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                                    if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                                        i = marginLayoutParams.leftMargin;
                                    }
                                    intRef3.element = width + i;
                                }
                                FrameLayout.LayoutParams layoutParams4 = layoutParams;
                                layoutParams4.gravity = 3;
                                layoutParams4.setMargins(intRef.element, layoutParams4.topMargin, intRef2.element, layoutParams4.bottomMargin);
                                view.requestLayout();
                            }
                        });
                        return;
                    }
                }
                layoutParams.gravity = 1;
                layoutParams.setMargins(intRef.element, layoutParams.topMargin, intRef2.element, layoutParams.bottomMargin);
                view.requestLayout();
            }
        }
    }

    public static final void LJIILIIL(IECLiveHybridComponent iECLiveHybridComponent, final TabKitBridge bridge, final C603390Neo tab, boolean z) {
        Intrinsics.checkNotNullParameter(iECLiveHybridComponent, "<this>");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (z) {
            Iterator it = ((ArrayList) bridge.LIZJ.getValue()).iterator();
            while (it.hasNext()) {
                final Function1 function1 = (Function1) it.next();
                iECLiveHybridComponent.registerMethod(((ECBaseBridgeMethod) function1.invoke(tab)).getName(), new BaseStatefulMethod.Provider() { // from class: X.0NfG
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        IExternalJsBridgeMethodInjectorAdapter iExternalJsBridgeMethodInjectorAdapter = bridge.LIZLLL;
                        if (iExternalJsBridgeMethodInjectorAdapter != null) {
                            return iExternalJsBridgeMethodInjectorAdapter.liveBridgeMethodAdapter(function1.invoke(tab));
                        }
                        return null;
                    }
                });
            }
            return;
        }
        Iterator<Function1<C603390Neo, AbstractC603760NfP>> it2 = bridge.LIZIZ.iterator();
        while (it2.hasNext()) {
            final Function1<C603390Neo, AbstractC603760NfP> next = it2.next();
            iECLiveHybridComponent.registerMethod(next.invoke(tab).getName(), new BaseStatefulMethod.Provider() { // from class: X.0NfH
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    IExternalJsBridgeMethodInjectorAdapter iExternalJsBridgeMethodInjectorAdapter = bridge.LIZLLL;
                    if (iExternalJsBridgeMethodInjectorAdapter != null) {
                        return iExternalJsBridgeMethodInjectorAdapter.liveBridgeMethodAdapter(next.invoke(tab));
                    }
                    return null;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIJJLI(com.bytedance.android.ui.base.widget.tablayout.ECTabLayout r13, X.C603580Nf7 r14, boolean r15, com.bytedance.android.shopping.store.tabkit.view.MixTabLayout r16, android.view.View r17, com.bytedance.android.shopping.store.tabkit.view.RightItemView r18) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.tabkit.ExtensionsKt.LJIJJLI(com.bytedance.android.ui.base.widget.tablayout.ECTabLayout, X.0Nf7, boolean, com.bytedance.android.shopping.store.tabkit.view.MixTabLayout, android.view.View, com.bytedance.android.shopping.store.tabkit.view.RightItemView):void");
    }
}
