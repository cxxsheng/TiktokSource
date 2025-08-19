package com.ss.android.ugc.aweme.teen.smartscan.view;

import X.C0RNL;
import X.C0RNM;
import X.C0RNQ;
import X.C0XNL;
import X.C427150GiE;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.api.ITeenCreationService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class TeenSmartScanGuideView extends ConstraintLayout {
    public Map<Integer, View> a;
    public String b;
    public final C0RNQ c;
    public final Animator d;
    public final Animator e;
    public final Animator f;
    public final C0RNL g;
    public final Animator h;
    public final C0RNM i;
    public Function0<Unit> j;
    public Function0<Unit> k;
    public boolean l;

    public final void E1() {
        ArrayList<Animator.AnimatorListener> listeners = this.f.getListeners();
        if (listeners == null || !listeners.contains(this.g)) {
            TimonTransmit.android_animation_Animator_addListener(this.f, this.g);
        }
        this.f.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.c);
        this.d.end();
        this.e.end();
        this.f.removeAllListeners();
        this.f.end();
        this.h.removeAllListeners();
        this.h.end();
        super.onDetachedFromWindow();
    }

    private final Animator getFocusAnimator() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(D1(R.id.itv), (Property<View, Float>) View.SCALE_X, 1.0f, 1.0f, 1.04f, 0.96f, 1.0f);
        objectAnimatorOfFloat.setDuration(830L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(D1(R.id.itv), (Property<View, Float>) View.SCALE_Y, 1.0f, 1.0f, 1.04f, 0.96f, 1.0f);
        objectAnimatorOfFloat2.setDuration(830L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(D1(R.id.itv), (Property<View, Float>) View.ALPHA, 1.0f, 0.6f, 1.0f);
        objectAnimatorOfFloat3.setDuration(440L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(D1(R.id.mh9), (Property<View, Float>) View.TRANSLATION_Y, 0.0f, 0.0f);
        objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat4.setDuration(2700L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.setStartDelay(300L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(animatorSet, objectAnimatorOfFloat4);
        return animatorSet2;
    }

    private final Animator getScanningAnimator() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(D1(R.id.mh9), (Property<View, Float>) View.TRANSLATION_Y, 0.0f, C427150GiE.LIZ(583.0d));
        objectAnimatorOfFloat.setDuration(1500L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(D1(R.id.mh9), (Property<View, Float>) View.ALPHA, 0.2f, 1.0f);
        objectAnimatorOfFloat2.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(D1(R.id.mh9), (Property<View, Float>) View.ALPHA, 1.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(880L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(D1(R.id.mh9), (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(320L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setInterpolator(new LinearInterpolator());
        animatorSet2.playTogether(objectAnimatorOfFloat, animatorSet);
        return animatorSet2;
    }

    public final void setCloseAction(Function0<Unit> closeAction) {
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        this.j = closeAction;
    }

    public final void setScanAction(Function0<Unit> scanAction) {
        Intrinsics.checkNotNullParameter(scanAction, "scanAction");
        this.k = scanAction;
    }

    public final void setTip(int i) {
        ((TextView) D1(R.id._1k4_res_0x7f0ab37d)).setText(i);
    }

    public final void setTopMargin(int i) {
        ViewGroup.LayoutParams layoutParams = D1(R.id.mgy).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(D1(R.id.mgy), marginLayoutParams);
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sma34.v.TeenSmartScanGuideView", "com_ss_android_ugc_aweme_teen_smartscan_view_TeenSmartScanGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setBottomMargin(int i) {
        ViewGroup.LayoutParams layoutParams = D1(R.id.n_b).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(D1(R.id.n_b), marginLayoutParams);
        ViewGroup.LayoutParams layoutParams2 = D1(R.id._1k4_res_0x7f0ab37d).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.bottomMargin = i + C427150GiE.LIZ(112.0d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(D1(R.id._1k4_res_0x7f0ab37d), marginLayoutParams2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeenSmartScanGuideView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0RNL] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0RNM] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0RNQ] */
    public TeenSmartScanGuideView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        View.inflate(context, R.layout.__res_0x7f0d2126, this);
        this.c = new Runnable() { // from class: X.0RNQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C759160TjT.LIZ(this.a.D1(R.id._1iq_res_0x7f0ab31e));
            }
        };
        ServiceManagerExt.loadService(Reflection.getOrCreateKotlinClass(ITeenCreationService.class)).addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0RNP
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
            public final void onSuccess(Object obj, String str) {
                this.LIZ.b = ((ITeenCreationService) obj).getRecognitionGridFilePath();
            }
        }).requireByUser("");
        View buttonView = D1(R.id.mh8);
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(buttonView, (Property<View, Float>) View.SCALE_X, 1.3f, 0.85f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(buttonView, (Property<View, Float>) View.SCALE_Y, 1.3f, 0.85f, 1.0f);
        objectAnimatorOfFloat2.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(buttonView, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(110L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        this.d = animatorSet;
        View buttonView2 = D1(R.id.mh8);
        Intrinsics.checkNotNullParameter(buttonView2, "buttonView");
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(buttonView2, (Property<View, Float>) View.SCALE_X, 1.0f, 0.85f, 1.3f);
        objectAnimatorOfFloat4.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(buttonView2, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.85f, 1.3f);
        objectAnimatorOfFloat5.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(buttonView2, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat6.setStartDelay(190L);
        objectAnimatorOfFloat6.setDuration(110L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setInterpolator(new LinearInterpolator());
        animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
        this.e = animatorSet2;
        this.f = getFocusAnimator();
        this.g = new AnimatorListenerAdapter() { // from class: X.0RNL
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.f.start();
            }
        };
        this.h = getScanningAnimator();
        this.i = new AnimatorListenerAdapter() { // from class: X.0RNM
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.h.start();
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.mgy), new ACListenerS40S0100000_2(this, MessageConstant.MessageType.MESSAGE_STAT));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.mh8), new ACListenerS40S0100000_2(this, 4197));
    }
}
