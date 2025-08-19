package com.ss.android.ugc.aweme.mix.videodetail;

import X.C094Z;
import X.C0BAA;
import X.C0XNL;
import X.C1214150hak;
import Y.ACListenerS43S0100000_6;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class CompilationTabView extends LinearLayout {
    public final DuxTextView a;
    public final DuxTextView b;
    public final DuxTextView c;
    public final DuxTextView d;
    public int e;
    public int f;
    public int g;
    public C0BAA h;
    public final Animator i;
    public final Animator j;

    public final int getCurrentTab() {
        return this.g;
    }

    public final void LIZIZ() {
        int i = this.g;
        if (i == 0) {
            this.i.cancel();
            this.a.setTextColor(this.e);
            this.j.setDuration(200L).start();
            this.c.setTextColor(this.f);
            return;
        }
        if (i != 1) {
            return;
        }
        this.j.cancel();
        this.a.setTextColor(this.f);
        this.i.setDuration(200L).start();
        this.c.setTextColor(this.e);
    }

    public final void setTabChangeListener(C0BAA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.vid20.CompilationTabView", "com_ss_android_ugc_aweme_mix_videodetail_CompilationTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i, int i2) {
        if (this.g != i) {
            this.g = i;
            LIZIZ();
            C0BAA c0baa = this.h;
            if (c0baa != null) {
                c0baa.LIZ(this.g, i2);
            }
        }
    }

    public CompilationTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060095);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060098);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0a21, this);
        Intrinsics.checkNotNull(viewInflate);
        DuxTextView duxTextView = (DuxTextView) C1214150hak.LJ(R.id.ztm, viewInflate);
        this.a = duxTextView;
        DuxTextView duxTextView2 = (DuxTextView) C1214150hak.LJ(R.id.ztp, viewInflate);
        this.b = duxTextView2;
        DuxTextView duxTextView3 = (DuxTextView) C1214150hak.LJ(R.id.zu8, viewInflate);
        this.c = duxTextView3;
        DuxTextView duxTextView4 = (DuxTextView) C1214150hak.LJ(R.id.zu9, viewInflate);
        this.d = duxTextView4;
        C094Z.LIZLLL(duxTextView, 15.0f, 1.15f, 1.3f);
        C094Z.LIZLLL(duxTextView3, 15.0f, 1.15f, 1.3f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS43S0100000_6(this, 529));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS43S0100000_6(this, 530));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxTextView2, "translationX", 0.0f, TypedValue.applyDimension(1, 69, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0BAi
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.d.setVisibility(0);
                this.a.b.setVisibility(8);
                this.a.b.setTranslationX(0.0f);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "apply(...)");
        this.i = objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(duxTextView4, "translationX", 0.0f, (-1) * TypedValue.applyDimension(1, 54, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0BAj
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.b.setVisibility(0);
                this.a.d.setVisibility(8);
                this.a.d.setTranslationX(0.0f);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "apply(...)");
        this.j = objectAnimatorOfFloat2;
    }
}
