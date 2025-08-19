package com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar;

import X.C0T81;
import X.C1258204pN;
import X.C1386500m4j;
import X.C1395560mJL;
import X.C427150GiE;
import X.C679090Qdc;
import X.C759160TjT;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishLayoutViewIds;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS97S0201000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class ActionBarScene extends UIScene<C1395560mJL, C1258204pN> {
    public static final /* synthetic */ int c = 0;
    public View a;
    public View b;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        View viewInflate;
        View viewFindViewById;
        ViewStub viewStub;
        View viewInflate2;
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.r___res_0x7f0a78d3);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.a = viewRequireViewById;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireViewById, R.id.bkv);
        textView.setText(getUiStates().getState().LJ);
        String str = getUiStates().getState().LJ;
        if (str == null || str.length() <= 0) {
            str = "返回";
        }
        textView.setContentDescription(str.concat("，按钮"));
        Intrinsics.checkNotNull(textView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(textView, this, 1073));
        View view = this.a;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalButtons");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c2n);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 1074));
        if (getUiStates().getState().LIZIZ) {
            C759160TjT.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        if (getUiStates().getState().LIZJ && (viewStub = (ViewStub) findViewById(R.id.u6o)) != null && (viewInflate2 = viewStub.inflate()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.drv);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && getUiStates().getState().LIZIZ) {
                C679090Qdc.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, null, null, 0, null);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate2, new ACListenerS16S0200000_2(viewInflate2, this, 1075));
        }
        if (getUiStates().getState().LIZLLL && (viewFindViewById = findViewById(R.id._214_res_0x7f0abc78)) != null) {
            viewFindViewById.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, this, 1076));
        }
        if (Intrinsics.areEqual(getUiStates().getState().LJIIIZ, "social_publish")) {
            viewInflate = ((ViewStub) requireViewById(R.id._44__res_0x7f0ac997)).inflate();
            LLJJIJIIJIL((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._21z_res_0x7f0abc73), getUiStates().getState().LJIIJ);
            Intrinsics.checkNotNull(viewInflate);
        } else {
            switch (C0T81.LIZ[getUiStates().getState().LIZ.ordinal()]) {
                case 1:
                    viewInflate = ((ViewStub) requireViewById(R.id._446_res_0x7f0ac991)).inflate();
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._21z_res_0x7f0abc73);
                    Drawable drawable = requireActivity().getResources().getDrawable(R.drawable.__res_0x7f0827a8);
                    drawable.setBounds(0, 0, C427150GiE.LIZ(16.0d), C427150GiE.LIZ(16.0d));
                    textView2.setCompoundDrawables(drawable, null, null, null);
                    Intrinsics.checkNotNull(viewInflate);
                    break;
                case 2:
                    viewInflate = ((ViewStub) requireViewById(R.id._449_res_0x7f0ac994)).inflate();
                    TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._21z_res_0x7f0abc73);
                    Drawable drawable2 = requireActivity().getResources().getDrawable(R.drawable.__res_0x7f0827a8);
                    drawable2.setBounds(0, 0, C427150GiE.LIZ(16.0d), C427150GiE.LIZ(16.0d));
                    textView3.setCompoundDrawables(drawable2, null, null, null);
                    Intrinsics.checkNotNull(viewInflate);
                    break;
                case 3:
                    viewInflate = ((ViewStub) requireViewById(R.id._448_res_0x7f0ac993)).inflate();
                    TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._21z_res_0x7f0abc73);
                    Drawable drawable3 = requireActivity().getResources().getDrawable(R.drawable.__res_0x7f0827a8);
                    drawable3.setBounds(0, 0, C427150GiE.LIZ(16.0d), C427150GiE.LIZ(16.0d));
                    textView4.setCompoundDrawables(drawable3, null, null, null);
                    Intrinsics.checkNotNull(viewInflate);
                    break;
                case 4:
                    viewInflate = ((ViewStub) requireViewById(R.id._44__res_0x7f0ac995)).inflate();
                    Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                    break;
                case 5:
                    viewInflate = ((ViewStub) requireViewById(R.id._44__res_0x7f0ac996)).inflate();
                    Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                    break;
                case 6:
                    viewInflate = ((ViewStub) requireViewById(R.id._447_res_0x7f0ac992)).inflate();
                    Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        this.b = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingButtons");
            viewInflate = null;
        }
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c2e);
        Intrinsics.checkNotNull(textView5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS16S0200000_2(textView5, this, 1077));
        textView5.setText("完成");
        View view2 = this.b;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingButtons");
            view2 = null;
        }
        TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._21z_res_0x7f0abc73);
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS16S0200000_2(textView6, this, 1078));
        }
        if (getUiStates().getState().LJIIIIZZ && textView6 != null) {
            C679090Qdc.LIZIZ(textView6);
        }
        textView5.setTextSize(17.0f);
        if (textView6 != null) {
            textView6.setTextSize(16.0f);
            textView6.setCompoundDrawables(null, null, null, null);
        }
        if (getUiStates().getState().LJFF) {
            requireView().setBackground(null);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar.ActionBarScene$initEvents$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1395560mJL) obj).LJI);
            }
        }, null, new ALambdaS913S0100000_29(this, 530), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar.ActionBarScene$initEvents$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1395560mJL) obj).LJIIJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 531), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar.ActionBarScene$initEvents$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1395560mJL) obj).LJIIJJI);
            }
        }, null, new ALambdaS913S0100000_29(this, 532), 2, null);
    }

    public final void LLJJIJIIJIL(TextView textView, boolean z) {
        if (!Intrinsics.areEqual(getUiStates().getState().LJIIIZ, "social_publish") || textView == null) {
            return;
        }
        textView.setText(BrandService.INSTANCE.getString("发{social_brand}"));
        textView.setTextSize(16.0f);
        if (z) {
            textView.setBackground(ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f085198));
        } else {
            textView.setBackground(ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f085197));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        int iLIZ = PublishLayoutViewIds.LIZ("scene_publish_action_bar");
        if (C1386500m4j.LIZ(iLIZ, "ActionBarScene")) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C1386500m4j.LIZIZ(iLIZ, activityRequireActivity, "ActionBarScene", new ALambdaS97S0201000_1(inflater, iLIZ, container, 2));
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, iLIZ, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
