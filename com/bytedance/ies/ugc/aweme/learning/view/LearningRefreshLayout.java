package com.bytedance.ies.ugc.aweme.learning.view;

import X.C0XNL;
import X.C2287901Ea9;
import X.C2287941EaD;
import X.C23573095k;
import X.InterfaceC1395360mJ1;
import X.InterfaceC2180981AHd;
import X.InterfaceC2287951EaE;
import X.InterfaceC2287961EaF;
import Y.AUListenerS228S0100000_46;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshLayout;
import com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshState;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS159S0110000_49;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class LearningRefreshLayout extends ViewGroup implements InterfaceC1395360mJ1 {
    public LearningRefreshState A;
    public final ViewGroup.MarginLayoutParams B;
    public InterfaceC2180981AHd C;
    public MotionEvent D;
    public final Lazy a;
    public int b;
    public int c;
    public int d;
    public final long e;
    public final long f;
    public final int g;
    public float h;
    public float i;
    public float j;
    public float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public char f7736m;
    public boolean n;
    public boolean o;
    public ValueAnimator p;
    public int q;
    public int r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public int f7737t;
    public boolean u;
    public final float v;
    public final float w;
    public InterfaceC2287951EaE x;
    public C2287941EaD y;
    public boolean z;

    @Override // X.InterfaceC1395360mJ1
    public LearningRefreshState getCurrentState() {
        return this.A;
    }

    public InterfaceC2287961EaF getRefreshContent() {
        return this.y;
    }

    public InterfaceC2287951EaE getRefreshHeader() {
        return this.x;
    }

    private final int getMTouchSlop() {
        return ((Number) this.a.getValue()).intValue();
    }

    public final void LJIIIIZZ() {
        if (this.u) {
            if (this.A == LearningRefreshState.Refreshing) {
                return;
            }
            LIZLLL(this, this.f7737t, this.e, new ALambdaS880S0100000_49(this, 96), 2);
            return;
        }
        LJ();
    }

    public final void LJ() {
        if (this.A == LearningRefreshState.TwoLevel) {
            setState(LearningRefreshState.TwoLevelFinish);
            if (this.b == 0) {
                LJFF(0, false);
                setState(LearningRefreshState.TwoLevelReleased);
                setState(LearningRefreshState.None);
                return;
            }
            LIZLLL(this, 0, this.e, new ALambdaS880S0100000_49(this, 95), 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (i <= 2) {
                if (childAt instanceof InterfaceC2287951EaE) {
                    InterfaceC2287951EaE interfaceC2287951EaE = (InterfaceC2287951EaE) childAt;
                    this.x = interfaceC2287951EaE;
                    if (interfaceC2287951EaE != null) {
                        interfaceC2287951EaE.LIZJ(this);
                    }
                } else if (this.y == null) {
                    this.y = new C2287941EaD(childAt);
                }
            } else {
                throw new RuntimeException("Most only support two sub view");
            }
        }
    }

    public final void LJIIJ() {
        if (this.z) {
            ValueAnimator valueAnimator = this.p;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            setState(LearningRefreshState.RefreshWithOutPull);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.b, this.q);
            this.p = valueAnimatorOfInt;
            if (valueAnimatorOfInt != null) {
                valueAnimatorOfInt.setDuration(this.f);
            }
            ValueAnimator valueAnimator2 = this.p;
            if (valueAnimator2 != null) {
                valueAnimator2.addUpdateListener(new AUListenerS228S0100000_46(this, 1));
            }
            ValueAnimator valueAnimator3 = this.p;
            if (valueAnimator3 != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new AnimatorListenerAdapter() { // from class: X.1ALa
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        LearningRefreshLayout learningRefreshLayout = this.a;
                        if (learningRefreshLayout.p != null) {
                            learningRefreshLayout.p = null;
                            learningRefreshLayout.setStateRefreshing(true);
                        }
                    }
                });
            }
            ValueAnimator valueAnimator4 = this.p;
            if (valueAnimator4 != null) {
                valueAnimator4.start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2287941EaD c2287941EaD = this.y;
        if (c2287941EaD != null) {
            View view = c2287941EaD.a;
            if (view instanceof CoordinatorLayout) {
                try {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof AppBarLayout) {
                            ((AppBarLayout) childAt).addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) c2287941EaD);
                            return;
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.lea.ref.des15", "chcoo3lay", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public final void LJIIIZ() {
        switch (C2287901Ea9.LIZ[this.A.ordinal()]) {
            case 1:
                float f = this.b;
                float f2 = this.s;
                int i = this.f7737t;
                if (f > f2 * i) {
                    LIZLLL(this, i, this.e, null, 10);
                    break;
                } else {
                    LJ();
                    break;
                }
            case 2:
                int i2 = this.b;
                int i3 = this.q;
                if (i2 > i3) {
                    LIZLLL(this, i3, 0L, null, 14);
                    break;
                } else if (i2 < 0) {
                    LIZLLL(this, 0, 0L, null, 14);
                    break;
                }
                break;
            case 3:
                setState(LearningRefreshState.PullDownCanceled);
                break;
            case 4:
                setState(LearningRefreshState.Refreshing);
                break;
            case 5:
                setState(LearningRefreshState.TwoLevel);
                break;
            case 6:
                if (this.p == null) {
                    LIZLLL(this, this.q, 0L, null, 14);
                    break;
                }
                break;
            default:
                if (this.b != 0) {
                    LIZLLL(this, 0, 0L, null, 14);
                    break;
                }
                break;
        }
    }

    @Override // X.InterfaceC1395360mJ1
    public final LearningRefreshLayout LIZ(boolean z) {
        this.u = z;
        return this;
    }

    @Override // X.InterfaceC1395360mJ1
    public final LearningRefreshLayout LIZIZ(int i) {
        this.f7737t = i;
        return this;
    }

    @Override // X.InterfaceC1395360mJ1
    public final LearningRefreshLayout LIZJ(int i) {
        this.r = i;
        return this;
    }

    public final void LJII(LearningRefreshState learningRefreshState) {
        if (this.A != learningRefreshState) {
            this.A = learningRefreshState;
            InterfaceC2287951EaE interfaceC2287951EaE = this.x;
            if (interfaceC2287951EaE != null) {
                interfaceC2287951EaE.LIZIZ(learningRefreshState);
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.A == LearningRefreshState.TwoLevel) {
            return true;
        }
        return super.canScrollHorizontally(i);
    }

    public final void setStateRefreshing(boolean z) {
        LJII(LearningRefreshState.RefreshReleased);
        LIZLLL(this, this.q, 0L, new ALambdaS159S0110000_49(this, z, 3), 6);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.v.LearningRefreshLayout", "com_bytedance_ies_ugc_aweme_learning_view_LearningRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(float f) {
        double d;
        if (this.u) {
            d = this.f7737t;
        } else {
            d = this.q * this.v;
        }
        LearningRefreshState learningRefreshState = this.A;
        if (learningRefreshState == LearningRefreshState.TwoLevel && f > 0.0f) {
            if (f <= d) {
                LJFF((int) f, true);
                return;
            }
            return;
        }
        if (learningRefreshState == LearningRefreshState.Refreshing && f >= 0.0f) {
            int i = this.q;
            if (f < i) {
                LJFF((int) f, true);
                return;
            }
            double d2 = d - i;
            double dMax = Math.max((this.g * 4.0d) / 3, getHeight());
            int i2 = this.q;
            double d3 = dMax - i2;
            double dMax2 = Math.max(0.0f, (f - i2) * this.l);
            double d4 = 1;
            double d5 = -dMax2;
            if (d3 == 0.0d) {
                d3 = 1.0d;
            }
            LJFF(((int) Math.min(d2 * (d4 - Math.pow(100.0d, d5 / d3)), dMax2)) + this.q, true);
            return;
        }
        if (f < 0.0f) {
            return;
        }
        double dMax3 = Math.max(this.g / 2.0d, getHeight());
        double dMax4 = Math.max(0.0f, f * this.l);
        double d6 = 1;
        double d7 = -dMax4;
        if (dMax3 == 0.0d) {
            dMax3 = 1.0d;
        }
        LJFF((int) Math.min(d * (d6 - Math.pow(100.0d, d7 / dMax3)), dMax4), true);
    }

    public void setRefresh(boolean z) {
        if (z) {
            if (this.A == LearningRefreshState.None && this.z) {
                ValueAnimator valueAnimator = this.p;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                setState(LearningRefreshState.PullDownToRefresh);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.b, (int) (this.q * this.l));
                this.p = valueAnimatorOfInt;
                if (valueAnimatorOfInt != null) {
                    valueAnimatorOfInt.setDuration(this.f);
                }
                ValueAnimator valueAnimator2 = this.p;
                if (valueAnimator2 != null) {
                    valueAnimator2.addUpdateListener(new AUListenerS228S0100000_46(this, 3));
                }
                ValueAnimator valueAnimator3 = this.p;
                if (valueAnimator3 != null) {
                    TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new AnimatorListenerAdapter() { // from class: X.1EaC
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            LearningRefreshLayout learningRefreshLayout = this.a;
                            if (learningRefreshLayout.p != null) {
                                learningRefreshLayout.p = null;
                                LearningRefreshState learningRefreshState = learningRefreshLayout.A;
                                LearningRefreshState learningRefreshState2 = LearningRefreshState.ReleaseToRefresh;
                                if (learningRefreshState != learningRefreshState2) {
                                    learningRefreshLayout.setState(learningRefreshState2);
                                }
                                this.a.setStateRefreshing(true);
                            }
                        }
                    });
                }
                ValueAnimator valueAnimator4 = this.p;
                if (valueAnimator4 != null) {
                    valueAnimator4.start();
                    return;
                }
                return;
            }
            return;
        }
        if (this.p != null && (this.A.isDragging() || this.A == LearningRefreshState.RefreshReleased)) {
            ValueAnimator valueAnimator5 = this.p;
            this.p = null;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            setState(LearningRefreshState.None);
            return;
        }
        if (this.A != LearningRefreshState.Refreshing || this.y == null) {
            return;
        }
        LJII(LearningRefreshState.RefreshFinish);
        InterfaceC2287951EaE interfaceC2287951EaE = this.x;
        if (interfaceC2287951EaE != null) {
            interfaceC2287951EaE.onFinish();
        }
        if (this.n) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.n) {
                float f = this.k;
                this.i = f;
                this.d = 0;
                this.n = false;
                super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, this.j, (f + this.b) - (getMTouchSlop() * 2), 0));
                super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, this.j, this.k + this.b, 0));
            }
        }
        if (this.b != 0) {
            LIZLLL(this, 0, this.f, null, 8);
        } else {
            LJFF(0, false);
            setState(LearningRefreshState.None);
        }
    }

    public final void setState(LearningRefreshState learningRefreshState) {
        switch (C2287901Ea9.LIZ[learningRefreshState.ordinal()]) {
            case 1:
                LJIIIIZZ();
                break;
            case 2:
                setStateRefreshing(true);
                break;
            case 3:
                if (!this.A.isOpening()) {
                    LJII(LearningRefreshState.PullDownToRefresh);
                    break;
                }
                break;
            case 4:
                if (!this.A.isOpening() && this.z) {
                    LJII(LearningRefreshState.ReleaseToRefresh);
                    break;
                }
                break;
            case 5:
                if (!this.A.isOpening() && this.z) {
                    LJII(LearningRefreshState.ReleaseToTwoLevel);
                    break;
                }
                break;
            case 6:
                if (!this.A.isOpening() && this.z) {
                    LJII(LearningRefreshState.RefreshReleased);
                    break;
                }
                break;
            case 7:
                LearningRefreshState learningRefreshState2 = this.A;
                LearningRefreshState learningRefreshState3 = LearningRefreshState.None;
                if (learningRefreshState2 != learningRefreshState3 && this.b == 0) {
                    LJII(learningRefreshState3);
                    break;
                } else if (this.b != 0) {
                    LIZLLL(this, 0, 0L, null, 14);
                    break;
                }
                break;
            case 8:
                setState(LearningRefreshState.None);
                break;
            case 9:
                if (this.A == LearningRefreshState.Refreshing) {
                    LJII(LearningRefreshState.RefreshFinish);
                    break;
                }
                break;
            case 10:
                LJII(learningRefreshState);
                break;
            default:
                LJII(learningRefreshState);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LearningRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 77));
        this.e = 250L;
        this.f = 250L;
        this.g = ScreenUtils.getScreenHeight(getContext());
        this.l = 0.5f;
        this.f7736m = 'n';
        this.q = C23573095k.LIZJ(60.0f);
        this.s = 0.8f;
        this.v = 4.0f;
        this.w = 1.0f;
        this.A = LearningRefreshState.None;
        this.B = new ViewGroup.MarginLayoutParams(-1, -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(int r6, boolean r7) {
        /*
            r5 = this;
            int r3 = r5.b
            if (r3 != r6) goto L5
            return
        L5:
            r5.b = r6
            if (r7 == 0) goto L18
            boolean r0 = r5.u
            if (r0 == 0) goto L62
            int r0 = r5.r
            if (r0 == 0) goto L62
            if (r6 <= r0) goto L62
            com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshState r0 = com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshState.ReleaseToTwoLevel
            r5.setState(r0)
        L18:
            X.1EaD r1 = r5.y
            r2 = 0
            if (r1 == 0) goto L29
            if (r6 < 0) goto L2b
            boolean r0 = r5.z
            if (r0 == 0) goto L2d
            android.view.View r1 = r1.a
            float r0 = (float) r6
            r1.setTranslationY(r0)
        L29:
            if (r6 >= 0) goto L2d
        L2b:
            if (r3 <= 0) goto L5b
        L2d:
            X.1EaE r0 = r5.x
            if (r0 == 0) goto L5b
            int r4 = java.lang.Math.max(r6, r2)
            int r1 = r5.q
            boolean r0 = r5.u
            if (r0 == 0) goto L5c
            int r2 = r5.f7737t
        L3d:
            boolean r0 = r5.z
            if (r0 != 0) goto L49
            com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshState r1 = r5.A
            com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshState r0 = com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshState.RefreshFinish
            if (r1 != r0) goto L5b
            if (r7 != 0) goto L5b
        L49:
            int r0 = r5.b
            if (r3 == r0) goto L5b
            X.1EaE r0 = r5.x
            if (r0 == 0) goto L54
            r0.LJ(r6)
        L54:
            X.1EaE r0 = r5.x
            if (r0 == 0) goto L5b
            r0.LIZLLL(r4, r2)
        L5b:
            return
        L5c:
            float r1 = (float) r1
            float r0 = r5.v
            float r1 = r1 * r0
            int r2 = (int) r1
            goto L3d
        L62:
            float r2 = (float) r6
            int r0 = r5.q
            float r1 = (float) r0
            float r0 = r5.w
            float r1 = r1 * r0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L73
            com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshState r0 = com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshState.ReleaseToRefresh
            r5.setState(r0)
            goto L18
        L73:
            if (r6 <= 0) goto L18
            com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshState r0 = com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshState.PullDownToRefresh
            r5.setState(r0)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshLayout.LJFF(int, boolean):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int childCount = getChildCount();
        int measuredHeight = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                InterfaceC2287951EaE interfaceC2287951EaE = this.x;
                if (interfaceC2287951EaE != null && interfaceC2287951EaE.getView() == childAt) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams2 = this.B;
                    }
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams.width);
                    int i4 = layoutParams.height;
                    if (i4 > 0) {
                        childAt.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
                    } else {
                        childAt.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(RangesKt___RangesKt.coerceAtLeast((View.MeasureSpec.getSize(i2) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0), Integer.MIN_VALUE));
                    }
                }
                C2287941EaD c2287941EaD = this.y;
                if (c2287941EaD != null && c2287941EaD.a == childAt) {
                    ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    } else {
                        marginLayoutParams = this.B;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams2.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, layoutParams2.height));
                    measuredHeight += childAt.getMeasuredHeight();
                }
            }
        }
        setMeasuredDimension(ViewGroup.resolveSize(getSuggestedMinimumWidth(), i), ViewGroup.resolveSize(measuredHeight, i2));
        this.j = getMeasuredWidth() / 2.0f;
    }

    public static void LIZLLL(final LearningRefreshLayout learningRefreshLayout, int i, long j, final Function0 function0, int i2) {
        if ((i2 & 4) != 0) {
            j = learningRefreshLayout.f;
        }
        if ((i2 & 8) != 0) {
            function0 = null;
        }
        if (learningRefreshLayout.b != i) {
            ValueAnimator valueAnimator = learningRefreshLayout.p;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(learningRefreshLayout.b, i);
            learningRefreshLayout.p = valueAnimatorOfInt;
            if (valueAnimatorOfInt != null) {
                valueAnimatorOfInt.setDuration(j);
            }
            ValueAnimator valueAnimator2 = learningRefreshLayout.p;
            if (valueAnimator2 != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.1EaB
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        LearningRefreshState learningRefreshState;
                        LearningRefreshState learningRefreshState2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.p = null;
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        LearningRefreshLayout learningRefreshLayout2 = this.a;
                        if (learningRefreshLayout2.b == 0 && (learningRefreshState = learningRefreshLayout2.A) != (learningRefreshState2 = LearningRefreshState.None) && !learningRefreshState.isOpening() && !this.a.A.isDragging()) {
                            this.a.setState(learningRefreshState2);
                        }
                    }
                });
            }
            ValueAnimator valueAnimator3 = learningRefreshLayout.p;
            if (valueAnimator3 != null) {
                valueAnimator3.addUpdateListener(new AUListenerS228S0100000_46(learningRefreshLayout, 2));
            }
            ValueAnimator valueAnimator4 = learningRefreshLayout.p;
            if (valueAnimator4 != null) {
                valueAnimator4.setStartDelay(0);
            }
            ValueAnimator valueAnimator5 = learningRefreshLayout.p;
            if (valueAnimator5 != null) {
                valueAnimator5.start();
                return;
            }
            return;
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C2287941EaD c2287941EaD = this.y;
                if (c2287941EaD != null && c2287941EaD.a == childAt) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams2 = this.B;
                    }
                    int i6 = marginLayoutParams2.leftMargin + paddingLeft;
                    int i7 = marginLayoutParams2.topMargin + paddingTop;
                    childAt.layout(i6, i7, childAt.getMeasuredWidth() + i6, childAt.getMeasuredHeight() + i7);
                }
                InterfaceC2287951EaE interfaceC2287951EaE = this.x;
                if (interfaceC2287951EaE != null && interfaceC2287951EaE.getView() == childAt) {
                    ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    } else {
                        marginLayoutParams = this.B;
                    }
                    int i8 = marginLayoutParams.leftMargin;
                    int i9 = marginLayoutParams.topMargin;
                    childAt.layout(i8, i9 - childAt.getMeasuredHeight(), childAt.getMeasuredWidth() + i8, (childAt.getMeasuredHeight() + i9) - childAt.getMeasuredHeight());
                }
            }
        }
    }
}
