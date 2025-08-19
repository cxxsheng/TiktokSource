package com.ss.android.ugc.aweme.ug_common.capsule;

import X.C0XNL;
import X.C1127350fKk;
import X.C1132900fTh;
import X.C1135130fXI;
import X.C1135450fXo;
import X.C537801wT;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.interpolator.EaseCubicInterpolator;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import com.ss.android.ugc.aweme.ug_common.fromat_text.FormatTextView;
import com.ss.android.ugc.aweme.ug_common.lottie.RemoteLottieView;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class PendantCapsuleView extends FrameLayout {
    public static final C1135450fXo Companion = new Object() { // from class: X.0fXo
    };
    public ViewGroup capsuleContainerView;
    public View centerClickAreaView;
    public RemoteLottieView coinAnimationView;
    public ViewGroup contentContainerView;
    public boolean hasInit;
    public float pendantSizeScale;
    public C1127350fKk showingCapsuleData;
    public FormatTextView textView;

    public boolean com_ss_android_ugc_aweme_ug_common_capsule_PendantCapsuleView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_ug_common_capsule_PendantCapsuleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final float getPendantSizeScale() {
        return this.pendantSizeScale;
    }

    public final void playCoinCollectAnimation() {
        C1132900fTh c1132900fTh;
        C1127350fKk c1127350fKk = this.showingCapsuleData;
        if (c1127350fKk != null) {
            C1132900fTh c1132900fTh2 = c1127350fKk.LIZJ;
            if (c1132900fTh2 != null) {
                if (c1132900fTh2.LJI == null) {
                    if (c1127350fKk == null) {
                        return;
                    }
                    c1132900fTh = c1127350fKk.LIZIZ;
                    if (c1132900fTh != null) {
                        return;
                    } else {
                        return;
                    }
                }
            } else {
                c1132900fTh = c1127350fKk.LIZIZ;
                if (c1132900fTh != null || c1132900fTh.LJI == null) {
                    return;
                }
            }
            RemoteLottieView remoteLottieView = this.coinAnimationView;
            if (remoteLottieView != null) {
                remoteLottieView.setVisibility(0);
            }
            ALog.i("PendantCapsuleView", "1playCoinCollectAnimation");
            RemoteLottieView remoteLottieView2 = this.coinAnimationView;
            if (remoteLottieView2 != null) {
                remoteLottieView2.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.03jp
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ALog.i("PendantCapsuleView", "onAnimationCancel");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ALog.i("PendantCapsuleView", "onAnimationEnd");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ALog.i("PendantCapsuleView", "onAnimationRepeat");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ALog.i("PendantCapsuleView", "onAnimationStart");
                    }
                });
            }
            RemoteLottieView remoteLottieView3 = this.coinAnimationView;
            if (remoteLottieView3 != null) {
                remoteLottieView3.playAnimation();
            }
        }
    }

    public final void tryInit() throws Throwable {
        if (!this.hasInit) {
            this.hasInit = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d43dd, this, true);
            this.capsuleContainerView = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s9y);
            this.centerClickAreaView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c2x);
            this.contentContainerView = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c2y);
            this.coinAnimationView = (RemoteLottieView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p8v);
            this.textView = (FormatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c23);
            ViewGroup viewGroup = this.capsuleContainerView;
            if (viewGroup != null) {
                viewGroup.setVisibility(4);
            }
            View view = this.centerClickAreaView;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new DebounceOnClickListener() { // from class: X.0fXh
                    {
                        super(1000L);
                    }

                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view2) {
                        View.OnClickListener onClickListener;
                        C1127350fKk c1127350fKk = this.a.showingCapsuleData;
                        if (c1127350fKk != null && (onClickListener = c1127350fKk.LJIILIIL) != null) {
                            onClickListener.onClick(view2);
                        }
                    }
                });
            }
            ViewGroup viewGroup2 = this.contentContainerView;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new DebounceOnClickListener() { // from class: X.0fXi
                    {
                        super(1000L);
                    }

                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view2) {
                        View.OnClickListener onClickListener;
                        C1127350fKk c1127350fKk = this.a.showingCapsuleData;
                        if (c1127350fKk != null && (onClickListener = c1127350fKk.LJIIL) != null) {
                            onClickListener.onClick(view2);
                        }
                    }
                });
            }
        }
    }

    public final void showCapsuleWithAnim() {
        ViewGroup viewGroup = this.contentContainerView;
        if (viewGroup != null) {
            viewGroup.setScaleX(0.6f);
        }
        ViewGroup viewGroup2 = this.contentContainerView;
        if (viewGroup2 != null) {
            viewGroup2.setScaleY(0.6f);
        }
        ViewGroup viewGroup3 = this.contentContainerView;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(0.0f);
        }
        ViewGroup viewGroup4 = this.capsuleContainerView;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(0);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.contentContainerView, "scaleX", 0.6f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.contentContainerView, "scaleY", 0.6f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.contentContainerView, "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new EaseCubicInterpolator() { // from class: X.0fco
            {
                PointF pointF = this.mControlPoint1;
                pointF.x = 0.3f;
                pointF.y = 1.3f;
                PointF pointF2 = this.mControlPoint2;
                pointF2.x = 0.3f;
                pointF2.y = 1.0f;
            }
        });
        animatorSet.start();
    }

    public final void updateBackground(C1127350fKk c1127350fKk) {
        C1135130fXI c1135130fXI;
        if (c1127350fKk == null || (c1135130fXI = c1127350fKk.LIZ) == null) {
            c1135130fXI = C1135130fXI.LJI;
        }
        c1135130fXI.LIZ(this.contentContainerView);
    }

    public final void setPendantSizeScale(float f) {
        if (f != this.pendantSizeScale) {
            this.pendantSizeScale = f;
            if (this.hasInit) {
                showCapsule(this.showingCapsuleData, false);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PendantCapsuleView(Context context) {
        this(context, null, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void hideCapsuleWithAnim(final Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.contentContainerView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0fXL
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                UIUtils.setViewVisibility(this.a.capsuleContainerView, 8);
                this.a.showingCapsuleData = null;
                Animator.AnimatorListener animatorListener2 = animatorListener;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationEnd(animation);
                }
            }
        });
        objectAnimatorOfFloat.start();
    }

    public final void updateClickArea(C1127350fKk c1127350fKk) {
        View.OnClickListener onClickListener = null;
        if (c1127350fKk != null) {
            onClickListener = c1127350fKk.LJIILIIL;
        }
        boolean z = false;
        if (onClickListener == null) {
            View view = this.centerClickAreaView;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            View view2 = this.centerClickAreaView;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        ViewGroup viewGroup = this.contentContainerView;
        if (viewGroup != null) {
            if (c1127350fKk != null && c1127350fKk.LJIIL != null) {
                z = true;
            }
            viewGroup.setClickable(z);
        }
    }

    public final void updateLayout(C1127350fKk c1127350fKk) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        int i;
        int i2;
        int iRoundToInt;
        int i3;
        int i4;
        int i5;
        int iRoundToInt2;
        int iRoundToInt3;
        int iRoundToInt4 = -2;
        if (c1127350fKk != null && c1127350fKk.LJI > 0) {
            ViewGroup viewGroup = this.contentContainerView;
            if (viewGroup != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0fXd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int paddingEnd;
                        ViewGroup viewGroup2 = this.a.contentContainerView;
                        if (viewGroup2 != null) {
                            int paddingStart = viewGroup2.getPaddingStart();
                            ViewGroup viewGroup3 = this.a.contentContainerView;
                            if (viewGroup3 != null) {
                                paddingEnd = viewGroup3.getPaddingEnd();
                            } else {
                                paddingEnd = 0;
                            }
                            viewGroup2.setPadding(paddingStart, 0, paddingEnd, 0);
                        }
                    }
                });
            }
            FormatTextView formatTextView = this.textView;
            if (formatTextView != null) {
                TimonTransmit.android_view_View_post(formatTextView, new Runnable() { // from class: X.0fXP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.LayoutParams layoutParams3;
                        FormatTextView formatTextView2 = this.a.textView;
                        FrameLayout.LayoutParams layoutParams4 = null;
                        if (formatTextView2 != null) {
                            layoutParams3 = formatTextView2.getLayoutParams();
                        } else {
                            layoutParams3 = null;
                        }
                        PendantCapsuleView pendantCapsuleView = this.a;
                        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams4 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                            layoutParams4.gravity = 17;
                        }
                        FormatTextView formatTextView3 = pendantCapsuleView.textView;
                        if (formatTextView3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(formatTextView3, layoutParams4);
                        }
                    }
                });
            }
        }
        ViewGroup viewGroup2 = this.contentContainerView;
        FrameLayout.LayoutParams layoutParams3 = null;
        if (viewGroup2 != null) {
            layoutParams = viewGroup2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams3 = (FrameLayout.LayoutParams) layoutParams;
        }
        if (layoutParams3 != null) {
            if (c1127350fKk != null) {
                i3 = c1127350fKk.LJ;
            } else {
                i3 = 36;
            }
            layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (c1127350fKk != null) {
                i4 = c1127350fKk.LJFF;
                i5 = c1127350fKk.LJI;
            } else {
                i4 = -2;
                i5 = -2;
            }
            if (i4 > 0) {
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt2 = -2;
            }
            layoutParams3.width = iRoundToInt2;
            if (i5 > 0) {
                iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt3 = -2;
            }
            layoutParams3.height = iRoundToInt3;
            ViewGroup viewGroup3 = this.contentContainerView;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, layoutParams3);
            }
        }
        ViewGroup viewGroup4 = this.capsuleContainerView;
        if (viewGroup4 != null && (layoutParams2 = viewGroup4.getLayoutParams()) != null) {
            if (c1127350fKk != null) {
                i = c1127350fKk.LJIIJ;
                i2 = c1127350fKk.LJIIJJI;
            } else {
                i = 72;
                i2 = -2;
            }
            if (i > 0) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = -2;
            }
            layoutParams2.width = iRoundToInt;
            if (i2 > 0) {
                iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            layoutParams2.height = iRoundToInt4;
            ViewGroup viewGroup5 = this.capsuleContainerView;
            if (viewGroup5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup5, layoutParams2);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PendantCapsuleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void hideCapsule(Animator.AnimatorListener animatorListener, boolean z) {
        if (z) {
            hideCapsuleWithAnim(animatorListener);
        } else {
            UIUtils.setViewVisibility(this.capsuleContainerView, 8);
            this.showingCapsuleData = null;
        }
    }

    public final void showCapsule(final C1127350fKk c1127350fKk, final boolean z) {
        C1132900fTh c1132900fTh;
        if (c1127350fKk != null && (c1132900fTh = c1127350fKk.LIZIZ) != null && c1132900fTh.LIZ()) {
            C537801wT.LIZIZ(new Runnable() { // from class: X.0fXJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    boolean z2;
                    this.a.tryInit();
                    PendantCapsuleView pendantCapsuleView = this.a;
                    pendantCapsuleView.showingCapsuleData = c1127350fKk;
                    ViewGroup viewGroup = pendantCapsuleView.capsuleContainerView;
                    if (viewGroup != null && viewGroup.getVisibility() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        this.a.showCapsuleWithAnim();
                    } else {
                        ViewGroup viewGroup2 = this.a.capsuleContainerView;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(0);
                        }
                        ViewGroup viewGroup3 = this.a.contentContainerView;
                        if (viewGroup3 != null) {
                            viewGroup3.setAlpha(1.0f);
                        }
                    }
                    this.a.updateLayout(c1127350fKk);
                    this.a.updateBackground(c1127350fKk);
                    this.a.updateClickArea(c1127350fKk);
                    if (c1127350fKk.LJIIJJI <= 0) {
                        FormatTextView formatTextView = this.a.textView;
                        if (formatTextView != null) {
                            formatTextView.setFontScale(1.0f);
                        }
                    } else {
                        PendantCapsuleView pendantCapsuleView2 = this.a;
                        FormatTextView formatTextView2 = pendantCapsuleView2.textView;
                        if (formatTextView2 != null) {
                            formatTextView2.setFontScale(pendantCapsuleView2.getPendantSizeScale());
                        }
                    }
                    if (z) {
                        FormatTextView formatTextView3 = this.a.textView;
                        if (formatTextView3 != null) {
                            formatTextView3.setText(c1127350fKk.LIZJ);
                            return;
                        }
                        return;
                    }
                    FormatTextView formatTextView4 = this.a.textView;
                    if (formatTextView4 == null) {
                        return;
                    }
                    formatTextView4.setText(c1127350fKk.LIZIZ);
                }
            });
        }
    }

    public static boolean com_ss_android_ugc_aweme_ug_common_capsule_PendantCapsuleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PendantCapsuleView pendantCapsuleView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(pendantCapsuleView.com_ss_android_ugc_aweme_ug_common_capsule_PendantCapsuleView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, pendantCapsuleView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug_.capsule.PendantCapsuleView", "com_ss_android_ugc_aweme_ug_common_capsule_PendantCapsuleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PendantCapsuleView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PendantCapsuleView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pendantSizeScale = 1.0f;
    }
}
