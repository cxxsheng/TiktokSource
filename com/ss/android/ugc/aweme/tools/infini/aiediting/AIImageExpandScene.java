package com.ss.android.ugc.aweme.tools.infini.aiediting;

import X.C0QS0;
import X.C1DRD;
import X.C2260261DSb;
import X.C2268221DjV;
import X.C683890QlM;
import X.C687670QrS;
import X.InterpolatorC699070RNm;
import Y.ACListenerS29S0200000_16;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.port.ViewZoomUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes9.dex */
public final class AIImageExpandScene extends UIScene<C683890QlM, C0QS0> {
    public ViewGroup a;
    public TextView b;
    public ProgressBar c;
    public View d;
    public C687670QrS e;
    public View f;

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        ViewGroup viewGroup;
        View view2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup2;
        ViewGroup.LayoutParams layoutParams2;
        Integer numValueOf;
        ProgressBar progressBar;
        ViewGroup.LayoutParams layoutParams3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context sceneContext = getSceneContext();
        Intrinsics.checkNotNull(sceneContext);
        View viewInflate = View.inflate(sceneContext, R.layout.__res_0x7f0d1f42, null);
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q3_);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.h6z);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.pyk);
        this.c = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.progress);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b5b);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.e8);
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
            float fFontScale = C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale();
            if (fFontScale > 1.0f) {
                View view3 = this.f;
                if (view3 instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) view3;
                } else {
                    viewGroup2 = null;
                }
                if (viewGroup2 != null) {
                    ViewZoomUtils.LIZ.LIZ(viewGroup2, 1.15f, true);
                }
                ProgressBar progressBar2 = this.c;
                if (progressBar2 != null && (layoutParams2 = progressBar2.getLayoutParams()) != null && (numValueOf = Integer.valueOf(layoutParams2.width)) != null && (progressBar = this.c) != null && (layoutParams3 = progressBar.getLayoutParams()) != null) {
                    layoutParams3.width = (int) (numValueOf.intValue() * 1.15f);
                }
            }
            if (fFontScale == 1.3f && (view2 = this.d) != null && (layoutParams = view2.getLayoutParams()) != null) {
                layoutParams.height = DuxUnitExtensionKt.dp2px(32);
            }
        }
        ValueAnimator duration = ValueAnimator.ofInt(1, 99).setDuration(12000L);
        duration.setRepeatCount(0);
        duration.addUpdateListener(new AUListenerS192S0100000_4(this, 182));
        duration.setInterpolator(new InterpolatorC699070RNm(0.46d, 0.0d, 0.18d));
        Context context = getSceneContext();
        Intrinsics.checkNotNull(context);
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LJIILLIIL = false;
        CreativeStyleDialogFactory creativeStyleDialogFactory = CreativeStyleDialogFactory.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        c1drd.LIZ.LJIL = 2002;
        C687670QrS c687670QrS = (C687670QrS) new C2260261DSb().LIZ(context, c1drd);
        this.e = c687670QrS;
        Dialog dialog = c687670QrS.LIZ;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.setDimAmount(0.0f);
            window.setLayout(-1, -1);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                viewGroup.addView(viewInflate, new WindowManager.LayoutParams());
            }
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aiediting.AIImageExpandScene.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C683890QlM) obj).LIZ);
            }
        }, null, new ALambdaS489S0200000_16(this, duration, 331), 2, null);
        View view4 = this.d;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS29S0200000_16(view4, this, 64));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1fb8, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
