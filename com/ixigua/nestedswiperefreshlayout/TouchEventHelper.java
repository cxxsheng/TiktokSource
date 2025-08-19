package com.ixigua.nestedswiperefreshlayout;

import X.C2296911Eog;
import X.C2296921Eoh;
import X.C2296951Eok;
import X.C2296961Eol;
import X.InterfaceC2296971Eom;
import X.InterfaceC2296991Eoo;
import X.InterfaceC2297011Eoq;
import Y.AUListenerS24S0100100_49;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ixigua.nestedswiperefreshlayout.TouchEventHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class TouchEventHelper implements NestedScrollingParent2, NestedScrollingChild2 {
    public static final FastOutSlowInInterpolator v = new FastOutSlowInInterpolator();
    public final NestedSwipeRefreshLayout a;
    public final NestedSwipeRefreshLayout b;
    public final InterfaceC2297011Eoq c;
    public final InterfaceC2296991Eoo d;
    public int f;
    public final int g;
    public boolean h;
    public final NestedScrollingParentHelper i;
    public final NestedScrollingChildHelper j;

    /* renamed from: m, reason: collision with root package name */
    public int f8211m;
    public boolean n;
    public Animator s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8212t;
    public int e = -1;
    public final int[] k = new int[2];
    public final int[] l = new int[2];
    public final int[] o = new int[2];
    public final int[] p = new int[2];
    public UIState q = UIState.IDLE;
    public State r = State.NOTHING;
    public boolean u = true;

    public enum State {
        NOTHING,
        REFRESHING,
        LOADING_MORE
    }

    public enum UIState {
        IDLE,
        REFRESHING,
        DRAGGING,
        ANIMATING
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // androidx.core.view.NestedScrollingParent
    public final int getNestedScrollAxes() {
        return this.i.getNestedScrollAxes();
    }

    @Override // androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.j.isNestedScrollingEnabled();
    }

    @Override // androidx.core.view.NestedScrollingChild
    public final boolean hasNestedScrollingParent() {
        return this.j.hasNestedScrollingParent();
    }

    @Override // androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        this.j.stopNestedScroll();
    }

    public final void LIZIZ() {
        UIState uIState;
        ValueAnimator valueAnimatorLIZ;
        UIState uIState2 = this.q;
        if (uIState2 != UIState.IDLE && uIState2 != (uIState = UIState.ANIMATING) && uIState2 != UIState.REFRESHING) {
            int i = this.b.f8210m;
            int headerRefreshAnimatingHeight = ((C2296961Eol) this.c).LIZ.getHeaderRefreshAnimatingHeight();
            this.c.getClass();
            int i2 = C2296911Eog.LIZ[this.r.ordinal()];
            Runnable runnable = null;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        if (i < -200) {
                            int i3 = this.b.f8210m;
                            this.c.getClass();
                            valueAnimatorLIZ = LIZ(i3, -200);
                            this.q = uIState;
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new C2296921Eoh() { // from class: X.1Eod
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    super.onAnimationEnd(animator);
                                    if (!this.a) {
                                        this.b.q = TouchEventHelper.UIState.REFRESHING;
                                    }
                                }
                            });
                        } else {
                            if (i <= 0) {
                                return;
                            }
                            valueAnimatorLIZ = LIZ(this.b.f8210m, 0);
                            this.q = uIState;
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new C2296921Eoh() { // from class: X.1Eoe
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    super.onAnimationEnd(animator);
                                    if (!this.a) {
                                        this.b.q = TouchEventHelper.UIState.REFRESHING;
                                    }
                                }
                            });
                        }
                    } else {
                        return;
                    }
                } else if (i > headerRefreshAnimatingHeight) {
                    valueAnimatorLIZ = LIZ(this.b.f8210m, ((C2296961Eol) this.c).LIZ.getHeaderRefreshAnimatingHeight());
                    this.q = uIState;
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new C2296921Eoh() { // from class: X.1Eob
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            if (!this.a) {
                                this.b.q = TouchEventHelper.UIState.REFRESHING;
                            }
                        }
                    });
                } else {
                    if (i >= 0) {
                        return;
                    }
                    valueAnimatorLIZ = LIZ(this.b.f8210m, 0);
                    this.q = uIState;
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new C2296921Eoh() { // from class: X.1Eoc
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            if (!this.a) {
                                this.b.q = TouchEventHelper.UIState.REFRESHING;
                            }
                        }
                    });
                }
            } else if (i > -200 && i < headerRefreshAnimatingHeight) {
                valueAnimatorLIZ = LIZ(this.b.f8210m, 0);
                this.r = State.NOTHING;
                this.q = uIState;
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new C2296921Eoh() { // from class: X.1Eof
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (!this.a) {
                            this.b.q = TouchEventHelper.UIState.IDLE;
                        }
                    }
                });
                runnable = i > 0 ? new Runnable() { // from class: X.1Eoi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }
                } : new Runnable() { // from class: X.1Eoj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }
                };
            } else if (i >= headerRefreshAnimatingHeight) {
                this.r = State.REFRESHING;
                this.q = uIState;
                valueAnimatorLIZ = LIZ(this.b.f8210m, ((C2296961Eol) this.c).LIZ.getHeaderRefreshAnimatingHeight());
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new C2296921Eoh() { // from class: X.1EoZ
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (!this.a) {
                            this.b.q = TouchEventHelper.UIState.REFRESHING;
                        }
                    }
                });
                runnable = new Runnable() { // from class: X.1EoX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2296951Eok c2296951Eok = (C2296951Eok) this.a.d;
                        c2296951Eok.LIZJ.a.LIZ();
                        InterfaceC2296971Eom interfaceC2296971Eom = c2296951Eok.LIZJ.d;
                        if (interfaceC2296971Eom != null) {
                            interfaceC2296971Eom.onRefresh();
                        }
                    }
                };
            } else {
                if (i > -200) {
                    return;
                }
                this.r = State.LOADING_MORE;
                this.q = uIState;
                int i4 = this.b.f8210m;
                this.c.getClass();
                valueAnimatorLIZ = LIZ(i4, -200);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new C2296921Eoh() { // from class: X.1Eoa
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (!this.a) {
                            this.b.q = TouchEventHelper.UIState.REFRESHING;
                        }
                    }
                });
                runnable = new Runnable() { // from class: X.1EoY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((C2296951Eok) this.a.d).LIZJ.b.LIZ();
                    }
                };
            }
            if (valueAnimatorLIZ != null) {
                this.s = valueAnimatorLIZ;
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new C2296921Eoh() { // from class: X.1EoW
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (!this.a) {
                            this.b.b.LIZJ(((Integer) ((ValueAnimator) animator).getAnimatedValue()).intValue() - this.b.b.f8210m);
                        }
                        this.b.s = null;
                    }
                });
                valueAnimatorLIZ.addUpdateListener(new AUListenerS24S0100100_49(this, 2));
                valueAnimatorLIZ.start();
            }
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i) {
        return this.j.hasNestedScrollingParent(i);
    }

    @Override // androidx.core.view.NestedScrollingParent, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // androidx.core.view.NestedScrollingChild
    public final void setNestedScrollingEnabled(boolean z) {
        this.j.setNestedScrollingEnabled(z);
    }

    @Override // androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i) {
        return this.j.startNestedScroll(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        this.j.stopNestedScroll(i);
    }

    public final boolean LIZLLL(boolean z) {
        State state = State.NOTHING;
        State state2 = this.r;
        if (state2 == state || state2 == State.REFRESHING) {
            return true;
        }
        this.r = state;
        UIState uIState = this.q;
        UIState uIState2 = UIState.ANIMATING;
        if (uIState == uIState2) {
            this.s.cancel();
            this.s = null;
        }
        State state3 = this.r;
        if (state3 == state) {
            this.q = uIState2;
            ValueAnimator valueAnimatorLIZ = LIZ(this.b.f8210m, 0);
            valueAnimatorLIZ.addUpdateListener(new AUListenerS24S0100100_49(this, 3));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new C2296921Eoh() { // from class: X.1EoT
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (!this.a) {
                        this.b.b.LIZJ(((Integer) ((ValueAnimator) animator).getAnimatedValue()).intValue() - this.b.b.f8210m);
                        TouchEventHelper touchEventHelper = this.b;
                        touchEventHelper.q = TouchEventHelper.UIState.IDLE;
                        touchEventHelper.s = null;
                        ((C2296951Eok) touchEventHelper.d).LIZJ.b.reset();
                        TouchEventHelper touchEventHelper2 = this.b;
                        if (touchEventHelper2.n) {
                            touchEventHelper2.f8212t = true;
                        }
                    }
                }
            });
            this.s = valueAnimatorLIZ;
            valueAnimatorLIZ.start();
            ((C2296951Eok) this.d).LIZJ.b.LJJJLIIL();
        } else if (state3 == State.LOADING_MORE) {
            this.q = uIState2;
            int i = this.b.f8210m;
            this.c.getClass();
            ValueAnimator valueAnimatorLIZ2 = LIZ(i, -200);
            valueAnimatorLIZ2.addUpdateListener(new AUListenerS24S0100100_49(this, 4));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ2, new C2296921Eoh() { // from class: X.1EoV
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (!this.a) {
                        this.b.b.LIZJ(((Integer) ((ValueAnimator) animator).getAnimatedValue()).intValue() - this.b.b.f8210m);
                        TouchEventHelper touchEventHelper = this.b;
                        touchEventHelper.q = TouchEventHelper.UIState.REFRESHING;
                        touchEventHelper.s = null;
                    }
                }
            });
            this.s = valueAnimatorLIZ2;
            valueAnimatorLIZ2.start();
            ((C2296951Eok) this.d).LIZJ.b.LIZ();
            return true;
        }
        return true;
    }

    @Override // androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.j.dispatchNestedPreFling(f, f2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        return this.j.startNestedScroll(i, i2);
    }

    public static ValueAnimator LIZ(int i, int i2) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(v);
        return valueAnimatorOfInt;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View view, int i) {
        this.i.onStopNestedScroll(view, i);
        stopNestedScroll(i);
        LIZIZ();
        this.n = false;
        this.f8212t = false;
    }

    public final boolean LJ(boolean z, boolean z2) {
        State state;
        Animator animator;
        if (z) {
            state = State.REFRESHING;
        } else {
            state = State.NOTHING;
        }
        State state2 = this.r;
        if (state2 == state) {
            return true;
        }
        if (z) {
            if (state2 == State.LOADING_MORE) {
                return false;
            }
        } else if (state2 == State.LOADING_MORE) {
            return true;
        }
        this.r = state;
        UIState uIState = this.q;
        UIState uIState2 = UIState.ANIMATING;
        if (uIState == uIState2 && (animator = this.s) != null) {
            animator.cancel();
            this.s = null;
        }
        State state3 = this.r;
        if (state3 == State.NOTHING) {
            this.q = uIState2;
            ValueAnimator valueAnimatorLIZ = LIZ(this.b.f8210m, 0);
            valueAnimatorLIZ.addUpdateListener(new AUListenerS24S0100100_49(this, 0));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new C2296921Eoh() { // from class: X.1EoS
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    super.onAnimationEnd(animator2);
                    if (!this.a) {
                        this.b.b.LIZJ(((Integer) ((ValueAnimator) animator2).getAnimatedValue()).intValue() - this.b.b.f8210m);
                        TouchEventHelper touchEventHelper = this.b;
                        touchEventHelper.q = TouchEventHelper.UIState.IDLE;
                        touchEventHelper.s = null;
                        ((C2296951Eok) touchEventHelper.d).LIZJ.a.reset();
                        TouchEventHelper touchEventHelper2 = this.b;
                        if (touchEventHelper2.n) {
                            touchEventHelper2.f8212t = true;
                        }
                    }
                }
            });
            this.s = valueAnimatorLIZ;
            valueAnimatorLIZ.start();
            ((C2296951Eok) this.d).LIZJ.a.LJJJLIIL();
        } else if (state3 == State.REFRESHING) {
            this.q = uIState2;
            ValueAnimator valueAnimatorLIZ2 = LIZ(this.b.f8210m, ((C2296961Eol) this.c).LIZ.getHeaderRefreshAnimatingHeight());
            valueAnimatorLIZ2.addUpdateListener(new AUListenerS24S0100100_49(this, 1));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ2, new C2296921Eoh() { // from class: X.1EoU
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    super.onAnimationEnd(animator2);
                    if (!this.a) {
                        this.b.b.LIZJ(((Integer) ((ValueAnimator) animator2).getAnimatedValue()).intValue() - this.b.b.f8210m);
                        TouchEventHelper touchEventHelper = this.b;
                        touchEventHelper.q = TouchEventHelper.UIState.REFRESHING;
                        touchEventHelper.s = null;
                    }
                }
            });
            this.s = valueAnimatorLIZ2;
            valueAnimatorLIZ2.start();
            C2296951Eok c2296951Eok = (C2296951Eok) this.d;
            c2296951Eok.LIZJ.a.LIZ();
            InterfaceC2296971Eom interfaceC2296971Eom = c2296951Eok.LIZJ.d;
            if (interfaceC2296971Eom != null && z2) {
                interfaceC2296971Eom.onRefresh();
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZJ(int r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.nestedswiperefreshlayout.TouchEventHelper.LIZJ(int, boolean):int");
    }

    @Override // androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.j.dispatchNestedFling(f, f2, z);
    }

    @Override // androidx.core.view.NestedScrollingParent, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // androidx.core.view.NestedScrollingParent, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        onNestedScrollAccepted(view, view2, i, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return onStartNestedScroll(view, view2, i, 0);
    }

    public TouchEventHelper(NestedSwipeRefreshLayout nestedSwipeRefreshLayout, C2296961Eol c2296961Eol, C2296951Eok c2296951Eok) {
        this.a = nestedSwipeRefreshLayout;
        this.b = nestedSwipeRefreshLayout;
        this.c = c2296961Eol;
        this.d = c2296951Eok;
        Resources resources = nestedSwipeRefreshLayout.getContext().getResources();
        this.g = ViewConfiguration.get(nestedSwipeRefreshLayout.getContext()).getScaledTouchSlop();
        resources.getDisplayMetrics();
        this.i = new NestedScrollingParentHelper(nestedSwipeRefreshLayout);
        this.j = new NestedScrollingChildHelper(nestedSwipeRefreshLayout);
        setNestedScrollingEnabled(true);
    }

    @Override // androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.j.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    @Override // androidx.core.view.NestedScrollingParent, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // androidx.core.view.NestedScrollingParent, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        onNestedPreScroll(view, i, i2, iArr, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        this.i.onNestedScrollAccepted(view, view2, i, i2);
        startNestedScroll(2, i2);
        this.n = true;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.j.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // androidx.core.view.NestedScrollingParent, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        onNestedScroll(view, i, i2, i3, i4, 0);
    }

    @Override // androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.j.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        int i4;
        int iMin;
        boolean z;
        boolean z2;
        int i5 = i2;
        int[] iArr2 = this.o;
        iArr2[0] = 0;
        iArr2[1] = 0;
        if (i5 > 0) {
            int i6 = this.b.f8210m;
            if (i6 > 0) {
                iMin = Math.min(i6, Math.abs(i5));
                int i7 = -iMin;
                if (i3 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                LIZJ(i7, z2);
                if (iArr != null) {
                    iArr[1] = iMin;
                }
                i5 -= iMin;
            }
        } else if (i5 < 0 && (i4 = this.b.f8210m) < 0) {
            iMin = -Math.min(-i4, Math.abs(i5));
            int i8 = -iMin;
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            LIZJ(i8, z);
            if (iArr != null) {
                iArr[1] = iMin;
            }
            i5 -= iMin;
        }
        dispatchNestedPreScroll(i, i5, this.o, null, i3);
        if (iArr != null) {
            int i9 = iArr[0];
            int[] iArr3 = this.o;
            iArr[0] = i9 + iArr3[0];
            iArr[1] = iArr[1] + iArr3[1];
        }
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.j.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        boolean z;
        boolean z2;
        int i6;
        int[] iArr = this.p;
        boolean z3 = false;
        iArr[0] = 0;
        iArr[1] = 0;
        dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
        if (this.f8212t) {
            this.f8212t = false;
            return;
        }
        int i7 = this.p[1];
        int i8 = i4 + i7;
        if (i7 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (i8 != 0) {
            if (i5 == 0) {
                LIZJ(-i8, true);
            } else {
                if (i5 == 1) {
                    State state = this.r;
                    if (state == State.REFRESHING) {
                        int i9 = -i8;
                        if (i9 > 0) {
                            LIZJ(Math.min(((C2296961Eol) this.c).LIZ.getHeaderRefreshAnimatingHeight() - this.b.f8210m, i9), false);
                        }
                    } else if (state == State.LOADING_MORE && (i6 = -i8) < 0) {
                        this.c.getClass();
                        LIZJ(Math.max((-200) - this.b.f8210m, i6), false);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onNestedScroll ");
                    sb.append(-i8);
                    StringBuilderCache.release(sb);
                    this.a.getClass();
                }
                z2 = false;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onNestedScroll ");
                sb2.append(-i8);
                StringBuilderCache.release(sb2);
                this.a.getClass();
            }
            z2 = true;
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("onNestedScroll ");
            sb22.append(-i8);
            StringBuilderCache.release(sb22);
            this.a.getClass();
        } else {
            z2 = false;
        }
        if (i4 != 0) {
            z3 = true;
        }
        if (this.a.h && z3 && !z && !z2 && i5 == 1) {
            ViewCompat.stopNestedScroll(view, 1);
        }
    }
}
