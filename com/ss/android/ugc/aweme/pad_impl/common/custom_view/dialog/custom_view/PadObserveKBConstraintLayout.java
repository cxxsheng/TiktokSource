package com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.custom_view;

import X.C090G;
import X.C090I;
import X.C0XNL;
import X.InterpolatorC836940Wld;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS211S0200000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.custom_view.PadObserveKBConstraintLayout;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class PadObserveKBConstraintLayout extends ConstraintLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final InterpolatorC836940Wld f11505m = new InterpolatorC836940Wld(0.25f, 1.0f, 0.25f, 1.0f);
    public boolean a;
    public ValueAnimator b;
    public final int c;
    public boolean d;
    public ValueAnimator e;
    public int f;
    public boolean g;
    public int h;
    public View i;
    public volatile boolean j;
    public final C090I k;
    public final C090G l;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onAttachedToWindow();
        View rootView = getRootView();
        if (rootView != null && (viewTreeObserver = rootView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.l);
        }
    }

    public final ValueAnimator getAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L).setInterpolator(f11505m);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        View rootView = getRootView();
        if (rootView != null && (viewTreeObserver = rootView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.l);
        }
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
        this.b = null;
        ValueAnimator valueAnimator2 = this.e;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            valueAnimator2.cancel();
        }
        this.e = null;
    }

    public final void setIsDelayShow(boolean z) {
        this.g = z;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        if (!z || !this.g || getVisibility() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain(), null, new C2432861(null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.custom_view.PadObserveKBConstraintLayout$onConfigurationChanged$1", f = "PadObserveKBConstraintLayout.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.custom_view.PadObserveKBConstraintLayout$onConfigurationChanged$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PadObserveKBConstraintLayout.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PadObserveKBConstraintLayout.this.j = false;
            return Unit.INSTANCE;
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.j = true;
        int i = getRootView().getContext().getResources().getDisplayMetrics().heightPixels;
        if (this.h != i) {
            this.h = i;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass1(null), 2, null);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.com.cus5.di.cus5.PadObserveKBConstraintLayout", "com_ss_android_ugc_aweme_pad_impl_common_custom_view_dialog_custom_view_PadObserveKBConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setOnKeyboardVisibilityChangeCallback(Function4<? super Float, ? super Integer, ? super Integer, ? super Boolean, Unit> function4) {
        if (this.b == null) {
            this.b = getAnimator();
        }
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.addUpdateListener(new AUListenerS211S0200000_4(function4, this, 21));
            TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.090H
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.requestLayout();
                    View view = this.a.i;
                    if (view != null) {
                        view.requestFocus();
                    }
                    this.a.i = null;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    PadObserveKBConstraintLayout padObserveKBConstraintLayout = this.a;
                    padObserveKBConstraintLayout.i = padObserveKBConstraintLayout.findFocus();
                    this.a.requestFocus();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation, z);
                    this.a.d = z;
                }
            });
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.custom_view.PadObserveKBConstraintLayout$onWindowFocusChanged$1", f = "PadObserveKBConstraintLayout.kt", i = {}, l = {161}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.custom_view.PadObserveKBConstraintLayout$onWindowFocusChanged$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2432861(Continuation<? super C2432861> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PadObserveKBConstraintLayout.this.new C2432861(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PadObserveKBConstraintLayout.this.setVisibility(0);
            PadObserveKBConstraintLayout.this.setAlpha(0.0f);
            PadObserveKBConstraintLayout padObserveKBConstraintLayout = PadObserveKBConstraintLayout.this;
            if (padObserveKBConstraintLayout.e == null) {
                padObserveKBConstraintLayout.e = padObserveKBConstraintLayout.getAnimator();
            }
            PadObserveKBConstraintLayout padObserveKBConstraintLayout2 = PadObserveKBConstraintLayout.this;
            ValueAnimator valueAnimator = padObserveKBConstraintLayout2.e;
            if (valueAnimator != null) {
                valueAnimator.addUpdateListener(new AUListenerS192S0100000_4(padObserveKBConstraintLayout2, 136));
                valueAnimator.start();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.090G] */
    public PadObserveKBConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = KeyboardUtils.getKeyBoardHeightInPx() - (StatusBarUtil.getStatusBarHeight() * 2);
        this.h = -1;
        this.k = new C090I(this);
        this.l = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.090G
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.getRootView() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.a.getRootView(), new Rect());
                    int i = this.a.getRootView().getContext().getResources().getDisplayMetrics().heightPixels;
                    PadObserveKBConstraintLayout padObserveKBConstraintLayout = this.a;
                    int i2 = padObserveKBConstraintLayout.h;
                    if ((i == i2 || i2 == -1) && !padObserveKBConstraintLayout.j) {
                        int i3 = 0;
                        if (r2.bottom < i * 0.75f) {
                            C090I c090i = this.a.k;
                            PadObserveKBConstraintLayout padObserveKBConstraintLayout2 = c090i.LIZ;
                            if (!padObserveKBConstraintLayout2.a) {
                                padObserveKBConstraintLayout2.a = true;
                                int i4 = C2256541DDt.LIZ;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(padObserveKBConstraintLayout2, R.id.swo);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    int[] iArr = new int[2];
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
                                    int height = iArr[1] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
                                    Rect rect = new Rect();
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(padObserveKBConstraintLayout2, rect);
                                    i3 = (height - rect.bottom) - C2256541DDt.LIZLLL;
                                }
                                padObserveKBConstraintLayout2.f = i3;
                                ValueAnimator valueAnimator = c090i.LIZ.b;
                                if (valueAnimator != null) {
                                    valueAnimator.start();
                                }
                                c090i.LIZ.h = i;
                                return;
                            }
                            return;
                        }
                        C090I c090i2 = this.a.k;
                        PadObserveKBConstraintLayout padObserveKBConstraintLayout3 = c090i2.LIZ;
                        if (!padObserveKBConstraintLayout3.a) {
                            return;
                        }
                        padObserveKBConstraintLayout3.a = false;
                        ValueAnimator valueAnimator2 = padObserveKBConstraintLayout3.b;
                        if (valueAnimator2 != null) {
                            valueAnimator2.reverse();
                        }
                        c090i2.LIZ.h = -1;
                    }
                }
            }
        };
    }
}
