package com.ss.android.ugc.aweme.tools.infini.progressbar;

import X.AbstractC677700QbN;
import X.C1373110lj8;
import X.C1373270ljO;
import X.C1373440ljf;
import X.InterfaceC1373450ljg;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.tools.seekbar.CustomEventConstraintLayout;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class InfiniPlayControlScene extends UIScene<C1373270ljO, C1373110lj8> {
    public ToolsCustomizedUISeekBar a;
    public RelativeLayout b;
    public RelativeLayout c;
    public RelativeLayout d;
    public TextView e;
    public TextView f;
    public ImageView g;

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.a;
        if (toolsCustomizedUISeekBar != null) {
            toolsCustomizedUISeekBar.setOnSeekBarChangeListener(new AbstractC677700QbN() { // from class: X.0ljB
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                    C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "tlogi UnifyEditorCropPreviewScene-onStartTrackingTouch: ");
                    this.a.getUiActions().LIZ.invoke(Boolean.TRUE);
                }

                @Override // X.AbstractC677700QbN
                public final void LIZ(float f) {
                    this.a.getUiActions().LIZIZ.invoke(Integer.valueOf((int) (f * this.a.getUiStates().getState().LJI)));
                }

                @Override // X.AbstractC677700QbN
                public final void LIZIZ(SeekBar seekBar, boolean z) {
                    this.a.getUiActions().LIZ.invoke(Boolean.FALSE);
                }
            });
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlScene.onViewCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373270ljO) obj).LJI);
            }
        }, null, new ALambdaS913S0100000_29(this, 962), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlScene.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373270ljO) obj).LJIIJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 963), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlScene.onViewCreated.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373270ljO) obj).LJFF);
            }
        }, null, new ALambdaS913S0100000_29(this, 964), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlScene.onViewCreated.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373270ljO) obj).LJII;
            }
        }, null, new ALambdaS913S0100000_29(this, 965), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlScene.onViewCreated.10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373270ljO) obj).LJIIIIZZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 957), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlScene.onViewCreated.12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373270ljO) obj).LJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 958), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlScene.onViewCreated.14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373270ljO) obj).LIZJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 959), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlScene.onViewCreated.16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373270ljO) obj).LIZIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 960), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlScene.onViewCreated.18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373270ljO) obj).LIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 961), 2, null);
        ImageView imageView = this.g;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 4280));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        CustomEventConstraintLayout customEventConstraintLayout;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1d2e, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = (ToolsCustomizedUISeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.progress_bar);
        this.a = toolsCustomizedUISeekBar;
        if (toolsCustomizedUISeekBar != null) {
            toolsCustomizedUISeekBar.setRestrictDyWhenDrag(false);
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = this.a;
        if (toolsCustomizedUISeekBar2 != null) {
            toolsCustomizedUISeekBar2.setRestrictSlop(false);
        }
        this.b = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.q3_);
        this.c = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u2p);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.d8r);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._03a_res_0x7f0ab016);
        this.d = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0i9_res_0x7f0aacd9);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.mof);
        this.g = imageView2;
        if (imageView2 != null) {
            LayoutParamsExtKt.setLayoutMarginRight(imageView2, UnitUtils.dp2px(8.0d));
        }
        ImageView imageView3 = this.g;
        if (imageView3 != null) {
            LayoutParamsExtKt.setLayoutMarginBottom(imageView3, UnitUtils.dp2px(24.0d));
        }
        if (QuickSwitchEditMultiMaterial.LIZ() && (imageView = this.g) != null) {
            LayoutParamsExtKt.setLayoutMarginBottom(imageView, UnitUtils.dp2px(18.0d));
        }
        if ((this.a instanceof InterfaceC1373450ljg) && getActivity() != null) {
            ToolsCustomizedUISeekBar toolsCustomizedUISeekBar3 = this.a;
            if (toolsCustomizedUISeekBar3 != null) {
                toolsCustomizedUISeekBar3.setExpandBounding(new Rect(0, 0, 0, getUiStates().getState().LJIIJ));
            }
            Activity activity = getActivity();
            if (activity != null && (customEventConstraintLayout = (CustomEventConstraintLayout) activity.findViewById(R.id.hgs)) != null) {
                Activity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2);
                ToolsCustomizedUISeekBar toolsCustomizedUISeekBar4 = this.a;
                Intrinsics.checkNotNull(toolsCustomizedUISeekBar4);
                customEventConstraintLayout.setTouchDelegate(new C1373440ljf(activity2, toolsCustomizedUISeekBar4));
            }
        }
        return viewGroup;
    }
}
