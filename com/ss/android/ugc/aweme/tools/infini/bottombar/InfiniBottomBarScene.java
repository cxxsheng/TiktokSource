package com.ss.android.ugc.aweme.tools.infini.bottombar;

import X.AbstractViewOnClickListenerC1386620m4v;
import X.AbstractViewOnClickListenerC693200R0x;
import X.C05U6;
import X.C0RSX;
import X.C0RSY;
import X.C1473905j4;
import X.C2268221DjV;
import X.C2276541Dwv;
import X.C719500S4b;
import X.C756120TeZ;
import X.C763150Tpu;
import X.C763840Tr1;
import X.InterfaceC1386410m4a;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsNewNavigationBar;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarScene;
import com.ss.android.ugc.aweme.tools.infini.utils.EditLayoutViewIds;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public final class InfiniBottomBarScene extends UIScene<C763840Tr1, C756120TeZ> {
    public View a;
    public View b;
    public TextView c;
    public View d;
    public View e;
    public DmtTextView f;
    public boolean g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 846));

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        AbstractViewOnClickListenerC1386620m4v abstractViewOnClickListenerC1386620m4v = (AbstractViewOnClickListenerC1386620m4v) this.h.getValue();
        if (!abstractViewOnClickListenerC1386620m4v.b) {
            abstractViewOnClickListenerC1386620m4v.c = true;
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        DmtTextView dmtTextView;
        super.onActivityCreated(bundle);
        this.a = findViewById(R.id.b4z);
        Context sceneContext = getSceneContext();
        if (sceneContext != null && StudioCreateCameraSpecificationsRecord.LIZ()) {
            int i = C2276541Dwv.LIZ;
            if (StudioCreateCameraSpecificationsNewNavigationBar.LIZ()) {
                sceneContext = C2268221DjV.LIZIZ();
            }
            if (!C2276541Dwv.LIZLLL(sceneContext)) {
                ViewExtensionFunctionsKt.setMargin(this.a, -1, -1, -1, 0);
            }
        }
        View viewRequireViewById = requireViewById(R.id.lr1);
        this.b = viewRequireViewById;
        if (viewRequireViewById != null && viewRequireViewById.getVisibility() == 0) {
            viewRequireViewById.setAccessibilityTraversalAfter(R.id.vqr);
        }
        this.g = getUiStates().LIZ.LJI;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = PageSessionHandleDelay.DEFAULT;
        if (this.g) {
            longRef.element = 1000L;
        }
        View view = this.b;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC693200R0x(longRef, this) { // from class: X.0Tea
                public final /* synthetic */ InfiniBottomBarScene d;

                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final boolean LIZIZ() {
                    return !this.d.g;
                }

                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view2) {
                    this.d.getUiActions().LIZIZ.invoke();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(longRef.element);
                    this.d = this;
                }
            });
        }
        C05U6.LIZ(this.b);
        TextView textView = (TextView) requireViewById(R.id._22t_res_0x7f0abc95);
        this.c = textView;
        if (textView != null) {
            ViewCompat.setAccessibilityDelegate(textView, new AccessibilityDelegateCompat() { // from class: X.0LxC
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                }
            });
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            C1473905j4.LIZIZ(textView2);
        }
        this.d = requireViewById(R.id.ll_);
        getUiActions().LIZLLL.invoke(this.d);
        getUiActions().LJ.invoke(new ALambdaS859S0100000_28(this, 984));
        InterfaceC1386410m4a interfaceC1386410m4aLJ = C763150Tpu.LIZIZ.LJ();
        if (interfaceC1386410m4aLJ != null) {
            interfaceC1386410m4aLJ.LIZIZ(requireActivity(), getSceneContext(), this.b);
        }
        View viewRequireViewById2 = requireViewById(R.id.i3i);
        this.e = viewRequireViewById2;
        if (viewRequireViewById2 != null) {
            viewRequireViewById2.setClickable(true);
        }
        View view2 = this.e;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, (AbstractViewOnClickListenerC1386620m4v) this.h.getValue());
        }
        C05U6.LIZ(this.e);
        this.f = (DmtTextView) requireViewById(R.id.r_v_res_0x7f0a786e);
        String strInvoke = getUiActions().LIZJ.invoke();
        if (strInvoke != null && strInvoke.length() != 0 && (dmtTextView = this.f) != null) {
            dmtTextView.setText(getUiActions().LIZJ.invoke());
        }
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera() && !StudioCreateCameraSpecificationsRecord.LIZ()) {
            C0RSX c0rsxLJJLIIIJLJLI = C2268221DjV.LIZ().LJJLIIIJLJLI();
            View view3 = getView();
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
            c0rsxLJJLIIIJLJLI.zoomView(view3, false);
            ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = C719500S4b.LIZ(1);
        }
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C763840Tr1) obj).LIZIZ);
            }
        }), new ALambdaS913S0100000_29(this, 670));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C763840Tr1) obj).LIZJ);
            }
        }), new ALambdaS912S0100000_28(this, 606));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C763840Tr1) obj).LIZLLL;
            }
        }), new ALambdaS912S0100000_28(this, 607));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C763840Tr1) obj).LJ;
            }
        }), new ALambdaS912S0100000_28(this, 608));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C763840Tr1) obj).LJFF);
            }
        }), new ALambdaS912S0100000_28(this, 604));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C763840Tr1) obj).LJII;
            }
        }), new ALambdaS913S0100000_29(this, 669));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarScene$initObserver$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C763840Tr1) obj).LJIIIIZZ);
            }
        }), new ALambdaS912S0100000_28(this, 605));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        int iLIZ = EditLayoutViewIds.LIZ("scene_infini_edit_bottom_bar_new");
        if (C0RSY.LIZ(iLIZ, "SCEditRootScene")) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C0RSY.LIZIZ(activityRequireActivity, iLIZ, "SCEditRootScene");
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, EditLayoutViewIds.LIZ("scene_infini_edit_bottom_bar_new"), container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
