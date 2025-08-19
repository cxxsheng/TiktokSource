package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.done;

import X.C1237704m4;
import X.C680850QgS;
import Y.ACListenerS16S0200000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes9.dex */
public final class AIGCCameraDoneScene extends UIScene<C680850QgS, C1237704m4> {
    public FrameLayout a;
    public SmartImageView b;
    public SmartImageView c;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.adc);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.a = (FrameLayout) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.ac9);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.b = (SmartImageView) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id.ac8);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewRequireViewById3;
        this.c = smartImageView;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishBtn");
            smartImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS16S0200000_2(smartImageView, this, 939));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.done.AIGCCameraDoneScene.onActivityCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C680850QgS) obj).LIZIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 386), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.done.AIGCCameraDoneScene.onActivityCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C680850QgS) obj).LIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 387), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d7a, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
