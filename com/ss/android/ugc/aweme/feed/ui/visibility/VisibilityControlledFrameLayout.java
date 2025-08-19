package com.ss.android.ugc.aweme.feed.ui.visibility;

import X.C0XNL;
import X.C1681980tlJ;
import Y.AUListenerS217S0100000_33;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout;
import com.ss.android.ugc.aweme.homepage.tab.top.shadow.TopShadowViewProxy;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS101S0110000_33;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class VisibilityControlledFrameLayout extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public float e;

    private final DialogShowingManager getDialogShowingManager() {
        return (DialogShowingManager) this.b.getValue();
    }

    private final ValueAnimator getDismissingAnimator() {
        return (ValueAnimator) this.d.getValue();
    }

    private final ValueAnimator getShowingAnimator() {
        return (ValueAnimator) this.c.getValue();
    }

    private final C1681980tlJ getVisibilityManager() {
        return (C1681980tlJ) this.a.getValue();
    }

    public final boolean LIZIZ() {
        return getDismissingAnimator().isRunning();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        LIZLLL(i, Integer.MIN_VALUE, false, false);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.visibility.VisibilityControlledFrameLayout", "com_ss_android_ugc_aweme_feed_ui_visibility_VisibilityControlledFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setAlpha(float f2) {
        LIZJ(f2, false);
        if (!getShowingAnimator().isRunning() && !getDismissingAnimator().isRunning() && (!(this instanceof TopShadowViewProxy))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAlpha: ");
            sb.append(f2);
            ALog.i("VisibilityControlledFrameLayout", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager r1 = r6.getDialogShowingManager()
            r2 = 1
            r0 = 1
            boolean r0 = r1.isTopRightLuckyBagGuideShowing(r0)
            if (r0 == 0) goto L30
            android.content.Context r0 = r6.getContext()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r0 == 0) goto L30
            android.content.Context r1 = r6.getContext()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.IMainActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.main.IMainActivity r1 = (com.ss.android.ugc.aweme.main.IMainActivity) r1
            boolean r0 = r1.onFeedPage()
            if (r0 == 0) goto L30
        L25:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L54
            boolean r5 = r0.booleanValue()
            goto L35
        L30:
            boolean r2 = super.onInterceptTouchEvent(r7)
            goto L25
        L35:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L47
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L53
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L47
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L53
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L47
            return r5
        L47:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.ui.visibility.VisibilityControlledFrameLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_feed_ui_visibility_VisibilityControlledFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L53:
            return r5
        L54:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisibilityControlledFrameLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 450));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 249));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(526));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(525));
        this.e = 1.0f;
    }

    public final void LIZJ(float f2, boolean z) {
        super.setAlpha(f2);
        if (!z) {
            this.e = f2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisibilityControlledFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 450));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 249));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(526));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(525));
        this.e = 1.0f;
    }

    public final void LJ(final int i, boolean z) {
        if (!(this instanceof TopShadowViewProxy)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("super.setVisibility: ");
            sb.append(i);
            ALog.i("VisibilityControlledFrameLayout", StringBuilderCache.release(sb));
        }
        if (getShowingAnimator().isRunning()) {
            getShowingAnimator().end();
        }
        if (getDismissingAnimator().isRunning()) {
            getDismissingAnimator().end();
        }
        if (!z) {
            super.setVisibility(i);
            return;
        }
        int visibility = getVisibility();
        if (visibility == 8) {
            if (i == 0) {
                getShowingAnimator().setFloatValues(0.0f, this.e);
                getShowingAnimator().removeAllListeners();
                ValueAnimator showingAnimator = getShowingAnimator();
                Intrinsics.checkNotNullExpressionValue(showingAnimator, "<get-showingAnimator>(...)");
                TimonTransmit.android_animation_Animator_addListener(showingAnimator, new Animator.AnimatorListener() { // from class: X.0tmC
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        VisibilityControlledFrameLayout visibilityControlledFrameLayout = this.a;
                        visibilityControlledFrameLayout.setAlpha(visibilityControlledFrameLayout.e);
                    }
                });
                getShowingAnimator().addUpdateListener(new AUListenerS217S0100000_33(this, 15));
                LIZJ(0.0f, true);
                getShowingAnimator().start();
            }
        } else if (visibility == 0 && i == 8) {
            getDismissingAnimator().setFloatValues(getAlpha(), 0.0f);
            getDismissingAnimator().removeAllListeners();
            ValueAnimator dismissingAnimator = getDismissingAnimator();
            Intrinsics.checkNotNullExpressionValue(dismissingAnimator, "<get-dismissingAnimator>(...)");
            TimonTransmit.android_animation_Animator_addListener(dismissingAnimator, new Animator.AnimatorListener() { // from class: X.0tmB
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    super/*android.widget.FrameLayout*/.setVisibility(i);
                    VisibilityControlledFrameLayout visibilityControlledFrameLayout = this.a;
                    visibilityControlledFrameLayout.setAlpha(visibilityControlledFrameLayout.e);
                }
            });
            getDismissingAnimator().addUpdateListener(new AUListenerS217S0100000_33(this, 16));
            getDismissingAnimator().start();
            return;
        }
        super.setVisibility(i);
    }

    public boolean LIZLLL(int i, int i2, boolean z, boolean z2) {
        if (i2 == Integer.MIN_VALUE) {
            i2 = -2147483647;
        }
        if (!(this instanceof TopShadowViewProxy)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVisibility: ");
            sb.append(i);
            sb.append(", callerPriority: ");
            sb.append(i2);
            sb.append(", resetLowerPriority: ");
            sb.append(z);
            sb.append(", withAnimation: ");
            sb.append(z2);
            ALog.i("VisibilityControlledFrameLayout", StringBuilderCache.release(sb));
        }
        return getVisibilityManager().LIZIZ(i, i2, z, new ALambdaS101S0110000_33(this, z2, 1));
    }
}
