package com.ss.android.ugc.aweme.translation.ui;

import X.C0XNL;
import X.C1362860lSb;
import X.InterfaceC1377705Kq;
import X.InterfaceC1377805Kr;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.translation.ui.TranslationStatusView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class TranslationStatusView extends FrameLayout {
    public DmtTextView a;
    public LinearLayout b;
    public DmtTextView c;
    public ImageView d;
    public DmtTextView e;
    public int f;
    public ObjectAnimator g;

    public InterfaceC1377705Kq getmUploadMobListener() {
        return null;
    }

    public void setOnTranslationViewClickListener(InterfaceC1377805Kr interfaceC1377805Kr) {
    }

    public void setmUploadMobListener(InterfaceC1377705Kq interfaceC1377705Kq) {
    }

    public int getStatus() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g.cancel();
    }

    public final DmtTextView LIZ() {
        DmtTextView dmtTextView = new DmtTextView(getContext());
        dmtTextView.setTextSize(13.0f);
        dmtTextView.getPaint().setFakeBoldText(true);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.ConstTextInverse));
        return dmtTextView;
    }

    public void setLoadingDrawable(int i) {
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    public final View LIZIZ(int i) {
        DmtTextView dmtTextView = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return this.c;
                }
                return dmtTextView;
            }
            return this.b;
        }
        return dmtTextView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra57.ui.TranslationStatusView", "com_ss_android_ugc_aweme_translation_ui_TranslationStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setStatusWithoutAnim(int i) {
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        View viewLIZIZ = LIZIZ(i2);
        View viewLIZIZ2 = LIZIZ(i);
        if (viewLIZIZ != null) {
            viewLIZIZ.setVisibility(8);
        }
        if (viewLIZIZ2 != null) {
            viewLIZIZ2.setVisibility(0);
            viewLIZIZ2.setAlpha(1.0f);
        }
        this.f = i;
    }

    public void setTextColor(int i) {
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), i));
        }
        DmtTextView dmtTextView2 = this.a;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), i));
        }
        DmtTextView dmtTextView3 = this.c;
        if (dmtTextView3 != null) {
            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), i));
        }
    }

    public void setStatus(int i) {
        int i2 = this.f;
        if (i2 == i) {
            return;
        }
        final View viewLIZIZ = LIZIZ(i2);
        final View viewLIZIZ2 = LIZIZ(i);
        ObjectAnimator duration = ObjectAnimator.ofFloat(viewLIZIZ, "alpha", 0.0f).setDuration(150L);
        duration.setInterpolator(new LinearInterpolator());
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(viewLIZIZ2, "alpha", 0.0f, 1.0f).setDuration(150L);
        duration2.setInterpolator(new LinearInterpolator());
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.05Kp
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                View view = viewLIZIZ;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = viewLIZIZ2;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                TranslationStatusView translationStatusView = this.c;
                ObjectAnimator objectAnimator = translationStatusView.g;
                if (objectAnimator != null) {
                    if (viewLIZIZ == translationStatusView.b) {
                        objectAnimator.cancel();
                    }
                    View view3 = viewLIZIZ2;
                    TranslationStatusView translationStatusView2 = this.c;
                    if (view3 == translationStatusView2.b) {
                        translationStatusView2.g.start();
                    }
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(duration, duration2);
        animatorSet.start();
        this.f = i;
    }

    public TranslationStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        DmtTextView dmtTextViewLIZ = LIZ();
        this.a = dmtTextViewLIZ;
        dmtTextViewLIZ.setText(R.string.__res_0x7f117a60);
        DmtTextView dmtTextView = this.a;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
        this.a.setGravity(16);
        C1362860lSb.LIZJ(this.a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS40S0100000_2(this, 4351));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.b = linearLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        this.b.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        imageView.setImageResource(R.drawable.__res_0x7f080ec4);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.d, "rotation", 0.0f, 360.0f).setDuration(800L);
        this.g = duration;
        duration.setInterpolator(new LinearInterpolator());
        this.g.setRepeatCount(-1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams2);
        this.b.addView(this.d);
        DmtTextView dmtTextViewLIZ2 = LIZ();
        this.e = dmtTextViewLIZ2;
        dmtTextViewLIZ2.setText(R.string.__res_0x7f11076f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = (int) UIUtils.dip2Px(getContext(), 6.0f);
        layoutParams3.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams3);
        this.b.addView(this.e);
        DmtTextView dmtTextViewLIZ3 = LIZ();
        this.c = dmtTextViewLIZ3;
        dmtTextViewLIZ3.setText(R.string.__res_0x7f117a5e);
        DmtTextView dmtTextView2 = this.c;
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams4.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, layoutParams4);
        this.c.setGravity(16);
        C1362860lSb.LIZJ(this.c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS40S0100000_2(this, 4352));
        this.f = 0;
        DmtTextView dmtTextView3 = this.a;
        if (dmtTextView3 != null) {
            dmtTextView3.setAlpha(1.0f);
            this.a.setVisibility(0);
        }
        this.b.setVisibility(8);
        DmtTextView dmtTextView4 = this.c;
        if (dmtTextView4 != null) {
            dmtTextView4.setVisibility(8);
        }
        addView(this.c);
        addView(this.b);
        addView(this.a);
    }
}
