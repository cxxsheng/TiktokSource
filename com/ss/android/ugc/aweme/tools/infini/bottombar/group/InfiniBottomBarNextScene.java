package com.ss.android.ugc.aweme.tools.infini.bottombar.group;

import X.AbstractViewOnClickListenerC1386620m4v;
import X.C05U6;
import X.C0RSX;
import X.C2268221DjV;
import X.C2276541Dwv;
import X.C761630TnS;
import X.C761640TnT;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsNewNavigationBar;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class InfiniBottomBarNextScene extends UIScene<C761630TnS, C761640TnT> {
    public View a;
    public View b;
    public DmtTextView c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 847));

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        AbstractViewOnClickListenerC1386620m4v abstractViewOnClickListenerC1386620m4v = (AbstractViewOnClickListenerC1386620m4v) this.d.getValue();
        if (!abstractViewOnClickListenerC1386620m4v.b) {
            abstractViewOnClickListenerC1386620m4v.c = true;
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        DmtTextView dmtTextView;
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.i3i);
        this.b = viewRequireViewById;
        if (viewRequireViewById != null) {
            viewRequireViewById.setClickable(true);
        }
        View view = this.b;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, (AbstractViewOnClickListenerC1386620m4v) this.d.getValue());
        }
        C05U6.LIZ(this.b);
        this.c = (DmtTextView) requireViewById(R.id.r_v_res_0x7f0a786e);
        String strInvoke = getUiActions().LIZIZ.invoke();
        if (strInvoke != null && strInvoke.length() != 0 && (dmtTextView = this.c) != null) {
            dmtTextView.setText(getUiActions().LIZIZ.invoke());
        }
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.group.InfiniBottomBarNextScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C761630TnS) obj).LIZIZ);
            }
        }), new ALambdaS913S0100000_29(this, 676));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.group.InfiniBottomBarNextScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C761630TnS) obj).LIZJ;
            }
        }), new ALambdaS913S0100000_29(this, 677));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.group.InfiniBottomBarNextScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C761630TnS) obj).LIZLLL);
            }
        }), new ALambdaS913S0100000_29(this, 678));
        Context sceneContext = getSceneContext();
        if (sceneContext != null && StudioCreateCameraSpecificationsRecord.LIZ()) {
            int i = C2276541Dwv.LIZ;
            if (StudioCreateCameraSpecificationsNewNavigationBar.LIZ()) {
                sceneContext = C2268221DjV.LIZIZ();
            }
            if (!C2276541Dwv.LIZLLL(sceneContext)) {
                ViewExtensionFunctionsKt.setMargin(getView(), -1, -1, -1, 0);
            }
        }
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera() && !StudioCreateCameraSpecificationsRecord.LIZ()) {
            C0RSX c0rsxLJJLIIIJLJLI = C2268221DjV.LIZ().LJJLIIIJLJLI();
            View view2 = getView();
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            c0rsxLJJLIIIJLJLI.zoomView(view2, false);
            ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = DuxUnitExtensionKt.dp2px(1);
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        container.setVisibility(0);
        this.a = container;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1d2b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
