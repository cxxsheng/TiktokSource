package com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui;

import X.AbstractC693060R0j;
import Y.ACListenerS66S0100000_29;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransState;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class DraftTransQRCodeScene extends AbstractC693060R0j {
    public float b;
    public int c;
    public ConstraintLayout d;
    public ImageView e;
    public View f;
    public ImageView g;
    public View h;
    public TextView i;
    public ObjectAnimator j;

    @Override // X.AbstractC693060R0j
    public final void initListener() {
        View view = this.f;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMask");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS66S0100000_29(this, 57));
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        ObjectAnimator objectAnimator = this.j;
        if (objectAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animator");
            objectAnimator = null;
        }
        objectAnimator.cancel();
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        LLJJL(true);
        LLJJIJIIJIL().Fl1(this.c);
    }

    @Override // X.AbstractC693060R0j
    public final void LLJJIJIL() {
        Context contextRequireSceneContext = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        this.b = UIUtils.dip2Px(contextRequireSceneContext, 12.0f);
        Context contextRequireSceneContext2 = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
        this.c = (int) UIUtils.dip2Px(contextRequireSceneContext2, 225.0f);
        View view = this.h;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vShadow");
            view = null;
        }
        ViewCompat.setElevation(view, this.b);
        DraftTransManager.LIZ().LJI("click_start_transfer");
    }

    @Override // X.AbstractC693060R0j
    public final void LLJJJ() {
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL = LLJJIJIIJIL();
        DraftTransQRCodeScene$observeViewModel$1 draftTransQRCodeScene$observeViewModel$1 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransQRCodeScene$observeViewModel$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getGetIpError();
            }
        };
        SubscriptionConfig subscriptionConfig = new SubscriptionConfig();
        subscriptionConfig.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL, draftTransQRCodeScene$observeViewModel$1, subscriptionConfig, new ALambdaS966S0100000_29(this, 60));
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL2 = LLJJIJIIJIL();
        DraftTransQRCodeScene$observeViewModel$4 draftTransQRCodeScene$observeViewModel$4 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransQRCodeScene$observeViewModel$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getGetSecUidError();
            }
        };
        SubscriptionConfig subscriptionConfig2 = new SubscriptionConfig();
        subscriptionConfig2.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL2, draftTransQRCodeScene$observeViewModel$4, subscriptionConfig2, new ALambdaS966S0100000_29(this, 61));
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL3 = LLJJIJIIJIL();
        DraftTransQRCodeScene$observeViewModel$7 draftTransQRCodeScene$observeViewModel$7 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransQRCodeScene$observeViewModel$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getGenSecretKeyError();
            }
        };
        SubscriptionConfig subscriptionConfig3 = new SubscriptionConfig();
        subscriptionConfig3.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL3, draftTransQRCodeScene$observeViewModel$7, subscriptionConfig3, new ALambdaS966S0100000_29(this, 62));
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL4 = LLJJIJIIJIL();
        DraftTransQRCodeScene$observeViewModel$10 draftTransQRCodeScene$observeViewModel$10 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransQRCodeScene$observeViewModel$10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getQrCodeContentEncryptError();
            }
        };
        SubscriptionConfig subscriptionConfig4 = new SubscriptionConfig();
        subscriptionConfig4.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL4, draftTransQRCodeScene$observeViewModel$10, subscriptionConfig4, new ALambdaS966S0100000_29(this, 55));
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL5 = LLJJIJIIJIL();
        DraftTransQRCodeScene$observeViewModel$13 draftTransQRCodeScene$observeViewModel$13 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransQRCodeScene$observeViewModel$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getStartSocketServerError();
            }
        };
        SubscriptionConfig subscriptionConfig5 = new SubscriptionConfig();
        subscriptionConfig5.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL5, draftTransQRCodeScene$observeViewModel$13, subscriptionConfig5, new ALambdaS966S0100000_29(this, 56));
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL6 = LLJJIJIIJIL();
        DraftTransQRCodeScene$observeViewModel$16 draftTransQRCodeScene$observeViewModel$16 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransQRCodeScene$observeViewModel$16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getGenQrCodeError();
            }
        };
        SubscriptionConfig subscriptionConfig6 = new SubscriptionConfig();
        subscriptionConfig6.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL6, draftTransQRCodeScene$observeViewModel$16, subscriptionConfig6, new ALambdaS966S0100000_29(this, 57));
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL7 = LLJJIJIIJIL();
        DraftTransQRCodeScene$observeViewModel$19 draftTransQRCodeScene$observeViewModel$19 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransQRCodeScene$observeViewModel$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getUpdateQrCode();
            }
        };
        SubscriptionConfig subscriptionConfig7 = new SubscriptionConfig();
        subscriptionConfig7.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL7, draftTransQRCodeScene$observeViewModel$19, subscriptionConfig7, new ALambdaS966S0100000_29(this, 58));
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL8 = LLJJIJIIJIL();
        DraftTransQRCodeScene$observeViewModel$22 draftTransQRCodeScene$observeViewModel$22 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransQRCodeScene$observeViewModel$22
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getQrCodeTimeout();
            }
        };
        SubscriptionConfig subscriptionConfig8 = new SubscriptionConfig();
        subscriptionConfig8.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL8, draftTransQRCodeScene$observeViewModel$22, subscriptionConfig8, new ALambdaS966S0100000_29(this, 59));
    }

    public final void LLJJL(boolean z) {
        ObjectAnimator objectAnimator = null;
        if (z) {
            LLJJJIL(0);
            ObjectAnimator objectAnimator2 = this.j;
            if (objectAnimator2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animator");
            } else {
                objectAnimator = objectAnimator2;
            }
            objectAnimator.start();
            return;
        }
        LLJJJIL(4);
        ObjectAnimator objectAnimator3 = this.j;
        if (objectAnimator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animator");
        } else {
            objectAnimator = objectAnimator3;
        }
        objectAnimator.cancel();
    }

    public final void LLJJJIL(int i) {
        ConstraintSet constraintSet = new ConstraintSet();
        ConstraintLayout constraintLayout = this.d;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clRoot");
            constraintLayout = null;
        }
        constraintSet.clone(constraintLayout);
        View view = this.f;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMask");
            view = null;
        }
        constraintSet.LJIIZILJ(view.getId(), i);
        ImageView imageView = this.g;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRefresh");
            imageView = null;
        }
        constraintSet.LJIIZILJ(imageView.getId(), i);
        ConstraintLayout constraintLayout3 = this.d;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clRoot");
        } else {
            constraintLayout2 = constraintLayout3;
        }
        constraintSet.applyTo(constraintLayout2);
    }

    public final void LLJLIL(Bitmap bitmap) {
        LLJJL(false);
        TextView textView = null;
        if (bitmap != null) {
            ImageView imageView = this.e;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivQrCode");
                imageView = null;
            }
            imageView.setBackgroundResource(R.drawable.__res_0x7f080b27);
            ImageView imageView2 = this.e;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivQrCode");
                imageView2 = null;
            }
            imageView2.setImageBitmap(bitmap);
            LLJJJIL(4);
            TextView textView2 = this.i;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPrompt");
            } else {
                textView = textView2;
            }
            textView.setText(R.string.__res_0x7f112055);
            return;
        }
        ImageView imageView3 = this.e;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivQrCode");
            imageView3 = null;
        }
        imageView3.setBackgroundResource(android.R.color.transparent);
        ImageView imageView4 = this.e;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivQrCode");
            imageView4 = null;
        }
        imageView4.setImageResource(0);
        LLJJJIL(0);
        View view = this.f;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMask");
            view = null;
        }
        view.setBackgroundResource(R.drawable.__res_0x7f080b28);
        TextView textView3 = this.i;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPrompt");
        } else {
            textView = textView3;
        }
        textView.setText(R.string.__res_0x7f112062);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.doq);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.d = (ConstraintLayout) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.mwm);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.e = (ImageView) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id._36__res_0x7f0ac39b);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.f = viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.mwn);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.g = (ImageView) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id._37a_res_0x7f0ac39c);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.h = viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id._17q_res_0x7f0ab70d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.i = (TextView) viewRequireViewById6;
        ImageView imageView = this.g;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRefresh");
            imageView = null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(imageView, "rotation", 0.0f, 360.0f).setDuration(500L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        this.j = duration;
        duration.setRepeatCount(-1);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2db0, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
