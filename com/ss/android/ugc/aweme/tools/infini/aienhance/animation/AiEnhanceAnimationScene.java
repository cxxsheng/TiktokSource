package com.ss.android.ugc.aweme.tools.infini.aienhance.animation;

import X.C1374750llm;
import X.C1374760lln;
import X.C1374790llq;
import X.C1DRD;
import X.C2260261DSb;
import X.C2260271DSc;
import X.C687670QrS;
import X.InterfaceC428000Gjb;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.infini.aienhance.view.SwipeAnimationImageView;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class AiEnhanceAnimationScene extends UIScene<C1374760lln, C1374750llm> {
    public InterfaceC428000Gjb a;
    public TextView b;
    public TextView c;
    public TextView d;
    public C1374790llq e;

    public final SwipeAnimationImageView LLJJIJIIJIL() {
        SwipeAnimationImageView swipeAnimationImageViewInvoke;
        if (((Boolean) getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.animation.AiEnhanceAnimationScene$getAnimateView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1374760lln) obj).LJIIJ);
            }
        }).getValue()).booleanValue() && (swipeAnimationImageViewInvoke = getUiActions().LIZIZ.invoke()) != null) {
            return swipeAnimationImageViewInvoke;
        }
        return (SwipeAnimationImageView) findViewById(R.id.mjr);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context sceneContext = getSceneContext();
        Intrinsics.checkNotNull(sceneContext);
        View viewInflate = View.inflate(sceneContext, R.layout.__res_0x7f0d1ede, null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.phn);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.pyk);
        ProgressBar progressBar = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.progress);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b5b);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1_8_res_0x7f0ab7c0);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1_9_res_0x7f0ab7c1);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1___res_0x7f0ab7c2);
        Intrinsics.checkNotNull(textView);
        this.e = new C1374790llq(progressBar, textView, textView2);
        Context context = getSceneContext();
        Intrinsics.checkNotNull(context);
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LJIILLIIL = false;
        c2260271DSc.LJIILL = false;
        CreativeStyleDialogFactory creativeStyleDialogFactory = CreativeStyleDialogFactory.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        c1drd.LIZ.LJIL = 2002;
        C687670QrS c687670QrS = (C687670QrS) new C2260261DSb().LIZ(context, c1drd);
        Intrinsics.checkNotNullParameter(c687670QrS, "<set-?>");
        this.a = c687670QrS;
        Window window = c687670QrS.LIZIZ().getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.__res_0x7f06059f);
            window.setDimAmount(0.0f);
            window.setLayout(-1, -1);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                viewGroup.addView(viewInflate, new WindowManager.LayoutParams());
            }
            window.getAttributes().windowAnimations = R.style.__res_0x7f12048d;
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.animation.AiEnhanceAnimationScene$initView$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1374760lln) obj).LIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 640), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.animation.AiEnhanceAnimationScene$initView$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374760lln) obj).LIZLLL;
            }
        }, null, new ALambdaS913S0100000_29(this, 641), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.animation.AiEnhanceAnimationScene$initView$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374760lln) obj).LIZJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 642), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.animation.AiEnhanceAnimationScene$initSwipeAnimation$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374760lln) obj).LJFF;
            }
        }, null, new ALambdaS913S0100000_29(this, 636), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.animation.AiEnhanceAnimationScene$initSwipeAnimation$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374760lln) obj).LJIIIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 637), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.animation.AiEnhanceAnimationScene$initSwipeAnimation$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374760lln) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 638), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.animation.AiEnhanceAnimationScene$initSwipeAnimation$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374760lln) obj).LJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 639), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.animation.AiEnhanceAnimationScene$initSwipeAnimation$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374760lln) obj).LJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 635), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2db9, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
