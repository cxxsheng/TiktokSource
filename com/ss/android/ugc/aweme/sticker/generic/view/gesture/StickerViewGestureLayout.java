package com.ss.android.ugc.aweme.sticker.generic.view.gesture;

import X.C0XNL;
import X.C1826240xVz;
import X.InterfaceC1826670xWg;
import Y.AUListenerS220S0100000_36;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.LinearLayout;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.IGenericEffectCategoryListViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class StickerViewGestureLayout extends LinearLayout {
    public static final /* synthetic */ int n = 0;
    public ViewGroup a;
    public InterfaceC1826670xWg b;
    public C1826240xVz c;
    public IGenericEffectCategoryListViewModel d;
    public ViewGroup e;
    public boolean f;
    public boolean g;
    public float h;
    public boolean i;
    public VelocityTracker j;
    public final int k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12769m;

    private final int getCurrentPanelHeight() {
        ViewGroup viewGroup = this.a;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            viewGroup = null;
        }
        return viewGroup.getMeasuredHeight();
    }

    private final RecyclerView getCurrentRecyclerView() {
        InterfaceC1826670xWg interfaceC1826670xWg = this.b;
        if (interfaceC1826670xWg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabListView");
            interfaceC1826670xWg = null;
        }
        return interfaceC1826670xWg.xO();
    }

    private final GestureDetectorCompat getGestureDetector() {
        return (GestureDetectorCompat) this.f12769m.getValue();
    }

    public final int getTouchSlop() {
        return ((Number) this.l.getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x008a  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r4 = 1
            if (r7 == 0) goto L8a
            int r0 = r7.getAction()
            if (r0 != 0) goto L72
            r0 = 1
        La:
            r1 = 0
            if (r0 == 0) goto L6f
            float r0 = r7.getRawY()
            r6.h = r0
            android.view.ViewGroup r0 = r6.e
            if (r0 != 0) goto L1d
            java.lang.String r0 = "tabBarLayout"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        L1d:
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            r0.getGlobalVisibleRect(r3)
            float r0 = r7.getRawX()
            int r2 = (int) r0
            float r0 = r7.getRawY()
            int r0 = (int) r0
            boolean r0 = r3.contains(r2, r0)
            r6.g = r0
            android.view.VelocityTracker r0 = r6.j
            if (r0 != 0) goto L3f
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.j = r0
        L3f:
            android.view.VelocityTracker r0 = r6.j
            if (r0 == 0) goto L46
            r0.clear()
        L46:
            android.view.VelocityTracker r0 = r6.j
            if (r0 == 0) goto L4d
            r0.addMovement(r7)
        L4d:
            boolean r0 = r6.g
            if (r0 == 0) goto L8c
            androidx.core.view.GestureDetectorCompat r0 = r6.getGestureDetector()
            boolean r0 = r0.onTouchEvent(r7)
        L59:
            r6.f = r0
            if (r0 != 0) goto L64
            boolean r0 = super.onInterceptTouchEvent(r7)
            if (r0 != 0) goto L64
            r4 = 0
        L64:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto Ld6
            boolean r5 = r0.booleanValue()
            goto Lb7
        L6f:
            if (r7 != 0) goto L4d
            goto L8a
        L72:
            r0 = 0
            goto La
        L74:
            androidx.core.view.GestureDetectorCompat r0 = r6.getGestureDetector()
            boolean r0 = r0.onTouchEvent(r7)
            if (r0 == 0) goto L8a
            androidx.recyclerview.widget.RecyclerView r0 = r6.getCurrentRecyclerView()
            if (r0 == 0) goto Lb3
            int r0 = r0.computeVerticalScrollOffset()
            if (r0 <= 0) goto Lb3
        L8a:
            r0 = 0
            goto L59
        L8c:
            boolean r0 = r6.i
            if (r0 != 0) goto L74
            androidx.core.view.GestureDetectorCompat r0 = r6.getGestureDetector()
            boolean r0 = r0.onTouchEvent(r7)
            if (r0 == 0) goto L8a
            androidx.recyclerview.widget.RecyclerView r0 = r6.getCurrentRecyclerView()
            if (r0 == 0) goto Lb3
            int r0 = r0.computeVerticalScrollOffset()
            if (r0 <= 0) goto Lb3
            X.0xVz r0 = r6.c
            if (r0 != 0) goto Lb5
            java.lang.String r0 = "panelDragConfig"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        Laf:
            boolean r0 = r1.LJI
            if (r0 == 0) goto L8a
        Lb3:
            r0 = 1
            goto L59
        Lb5:
            r1 = r0
            goto Laf
        Lb7:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lc9
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lc9
            if (r0 == 0) goto Ld5
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lc9
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lc9
            if (r0 == 0) goto Ld5
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Lc9
            return r5
        Lc9:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.st.generic.v.ges.StickerViewGestureLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_sticker_generic_view_gesture_StickerViewGestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ld5:
            return r5
        Ld6:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.generic.view.gesture.StickerViewGestureLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Float fValueOf;
        float fFloatValue;
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        boolean z4 = false;
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        this.g = false;
                    } else if (this.f) {
                        float rawY = motionEvent.getRawY();
                        if (Math.abs((rawY - this.h) * 1.0f) > getTouchSlop()) {
                            LIZ(getCurrentPanelHeight() - ((int) r2), false);
                            this.h = rawY;
                        }
                        VelocityTracker velocityTracker = this.j;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                    }
                } else {
                    VelocityTracker velocityTracker2 = this.j;
                    if (velocityTracker2 != null) {
                        velocityTracker2.computeCurrentVelocity(1000);
                    }
                    VelocityTracker velocityTracker3 = this.j;
                    if (velocityTracker3 != null) {
                        fValueOf = Float.valueOf(velocityTracker3.getYVelocity());
                    } else {
                        fValueOf = null;
                    }
                    if (fValueOf != null) {
                        fFloatValue = fValueOf.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    float currentPanelHeight = getCurrentPanelHeight();
                    C1826240xVz c1826240xVz = this.c;
                    if (c1826240xVz == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                        c1826240xVz = null;
                    }
                    float f2 = c1826240xVz.LIZJ;
                    C1826240xVz c1826240xVz2 = this.c;
                    if (c1826240xVz2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                        c1826240xVz2 = null;
                    }
                    float f3 = f2 - c1826240xVz2.LIZLLL;
                    C1826240xVz c1826240xVz3 = this.c;
                    if (c1826240xVz3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                        c1826240xVz3 = null;
                    }
                    float f4 = f3 * c1826240xVz3.LJ;
                    if (Math.abs(fFloatValue) > this.k) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (fFloatValue < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z) {
                        if (z2) {
                            C1826240xVz c1826240xVz4 = this.c;
                            if (c1826240xVz4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                                c1826240xVz4 = null;
                            }
                            f = c1826240xVz4.LIZJ;
                        } else {
                            C1826240xVz c1826240xVz5 = this.c;
                            if (c1826240xVz5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                                c1826240xVz5 = null;
                            }
                            f = c1826240xVz5.LIZLLL;
                        }
                    } else {
                        C1826240xVz c1826240xVz6 = this.c;
                        if (c1826240xVz6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                            c1826240xVz6 = null;
                        }
                        if (currentPanelHeight - c1826240xVz6.LIZLLL > f4) {
                            C1826240xVz c1826240xVz7 = this.c;
                            if (c1826240xVz7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                                c1826240xVz7 = null;
                            }
                            f = c1826240xVz7.LIZJ;
                        } else {
                            C1826240xVz c1826240xVz8 = this.c;
                            if (c1826240xVz8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                                c1826240xVz8 = null;
                            }
                            f = c1826240xVz8.LIZLLL;
                        }
                    }
                    C1826240xVz c1826240xVz9 = this.c;
                    if (c1826240xVz9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                        c1826240xVz9 = null;
                    }
                    if (f == c1826240xVz9.LIZJ) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.i = z3;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(currentPanelHeight, f);
                    valueAnimatorOfFloat.setDuration(300L);
                    valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator(0.5f));
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS220S0100000_36(this, 8));
                    valueAnimatorOfFloat.start();
                    VelocityTracker velocityTracker4 = this.j;
                    if (velocityTracker4 != null) {
                        velocityTracker4.recycle();
                        this.j = null;
                    }
                }
            } else {
                this.h = motionEvent.getRawY();
            }
            z4 = this.f;
        }
        Boolean boolValueOf = Boolean.valueOf(z4);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.generic.v.ges.StickerViewGestureLayout", "com_ss_android_ugc_aweme_sticker_generic_view_gesture_StickerViewGestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerViewGestureLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 856));
        this.f12769m = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 855));
    }

    public final void LIZ(float f, boolean z) {
        C1826240xVz c1826240xVz = this.c;
        C1826240xVz c1826240xVz2 = null;
        if (c1826240xVz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
            c1826240xVz = null;
        }
        if (f < c1826240xVz.LIZLLL) {
            C1826240xVz c1826240xVz3 = this.c;
            if (c1826240xVz3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                c1826240xVz3 = null;
            }
            f = c1826240xVz3.LIZLLL;
        } else {
            C1826240xVz c1826240xVz4 = this.c;
            if (c1826240xVz4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                c1826240xVz4 = null;
            }
            if (f > c1826240xVz4.LIZJ) {
                C1826240xVz c1826240xVz5 = this.c;
                if (c1826240xVz5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                    c1826240xVz5 = null;
                }
                f = c1826240xVz5.LIZJ;
            }
        }
        ViewGroup viewGroup = this.a;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            viewGroup = null;
        }
        int i = (int) f;
        if (viewGroup.getLayoutParams().height != i) {
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                viewGroup2 = null;
            }
            ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
            layoutParams.height = i;
            ViewGroup viewGroup3 = this.a;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                viewGroup3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, layoutParams);
            ViewGroup viewGroup4 = this.a;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                viewGroup4 = null;
            }
            TimonTransmit.android_view_View_post(viewGroup4, new Runnable() { // from class: X.0xWV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroup5 = this.a.a;
                    if (viewGroup5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("root");
                        viewGroup5 = null;
                    }
                    viewGroup5.requestLayout();
                }
            });
            if (!z) {
                C1826240xVz c1826240xVz6 = this.c;
                if (c1826240xVz6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelDragConfig");
                } else {
                    c1826240xVz2 = c1826240xVz6;
                }
                c1826240xVz2.LJFF.invoke(Float.valueOf(f));
            }
        }
    }
}
