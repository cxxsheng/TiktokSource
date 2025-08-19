package com.ss.android.ugc.aweme.widget;

import X.C0XNL;
import X.C2297021Eor;
import X.C2297031Eos;
import X.InterfaceC1297440jl5;
import X.InterfaceC1303160juJ;
import X.InterfaceC1404200mXH;
import Y.ATListenerS653S0100000_49;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes46.dex */
public class SwipeBackLayout extends ViewGroup {
    public float A;
    public DragDirectMode a;
    public DragEdge b;
    public ViewDragHelper c;
    public View d;
    public View e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public float f13714m;
    public boolean n;
    public final GestureDetector o;
    public float p;
    public final boolean q;
    public InterfaceC1404200mXH r;
    public InterfaceC1297440jl5 s;

    /* renamed from: t, reason: collision with root package name */
    public float f13715t;
    public float u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    /* loaded from: classes43.dex */
    public enum DragDirectMode {
        EDGE,
        VERTICAL,
        HORIZONTAL
    }

    public enum DragEdge {
        LEFT,
        TOP,
        RIGHT,
        BOTTOM
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.c.continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public final boolean LIZ() {
        InterfaceC1404200mXH interfaceC1404200mXH = this.r;
        if (interfaceC1404200mXH != null && interfaceC1404200mXH.LIZ(this.z, this.A, getMeasuredWidth())) {
            return true;
        }
        View view = this.e;
        if (view == null) {
            return false;
        }
        return ViewCompat.canScrollVertically(view, 1);
    }

    public int getDragRange() {
        int i = C2297031Eos.LIZ[this.b.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                return this.f;
            }
            return this.g;
        }
        return this.f;
    }

    public void setChildScrollableListener(InterfaceC1404200mXH interfaceC1404200mXH) {
        this.r = interfaceC1404200mXH;
    }

    public void setDisableTouchEvent(boolean z) {
        this.l = z;
    }

    public void setDragEdge(DragEdge dragEdge) {
        this.b = dragEdge;
    }

    public void setEnableFlingBack(boolean z) {
        this.n = z;
    }

    public void setEnablePullToBack(boolean z) {
        this.j = z;
    }

    public void setFinishAnchor(float f) {
        this.f13714m = f;
    }

    public void setOnPullToBackListener(InterfaceC1297440jl5 interfaceC1297440jl5) {
        this.s = interfaceC1297440jl5;
    }

    public void setOnSwipeBackListener(InterfaceC1297440jl5 interfaceC1297440jl5) {
        this.s = interfaceC1297440jl5;
    }

    public void setPullGestureEnable(boolean z) {
        this.k = z;
    }

    public void setScrollChild(View view) {
        this.e = view;
    }

    public void setVerticalScrollTriggerRatio(float f) {
        this.p = f;
    }

    public void setOnFinishListener(InterfaceC1303160juJ interfaceC1303160juJ) {
        this.c = ViewDragHelper.create(this, 1.0f, new C2297021Eor(this, interfaceC1303160juJ));
    }

    public void setDragDirectMode(DragDirectMode dragDirectMode) {
        this.a = dragDirectMode;
        if (dragDirectMode == DragDirectMode.VERTICAL) {
            this.b = DragEdge.TOP;
        } else {
            if (dragDirectMode != DragDirectMode.HORIZONTAL) {
                return;
            }
            this.b = DragEdge.LEFT;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.l) {
            return true;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.z = motionEvent.getX();
            this.A = motionEvent.getY();
        } else if (action == 1 || action == 3) {
            setEnablePullToBack(true);
            return zDispatchTouchEvent;
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.k) {
            try {
                this.c.processTouchEvent(motionEvent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.SwipeBackLayout", "com_ss_android_ugc_aweme_widget_SwipeBackLayout__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            }
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.w.SwipeBackLayout", "com_ss_android_ugc_aweme_widget_SwipeBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b8  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.d
            r3 = 1
            r1 = 0
            if (r0 != 0) goto L51
            int r0 = r6.getChildCount()
            if (r0 > r3) goto L47
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r6, r1)
            r6.d = r5
            android.view.View r0 = r6.e
            if (r0 != 0) goto L51
            if (r5 == 0) goto L51
            boolean r0 = r5 instanceof android.view.ViewGroup
            if (r0 == 0) goto L4f
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            r6.e = r5
            int r0 = r5.getChildCount()
            if (r0 <= 0) goto L51
            int r4 = r5.getChildCount()
            r2 = 0
        L2b:
            if (r2 >= r4) goto L51
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r5, r2)
            boolean r0 = r1 instanceof android.widget.AbsListView
            if (r0 != 0) goto L44
            boolean r0 = r1 instanceof android.widget.ScrollView
            if (r0 != 0) goto L44
            boolean r0 = r1 instanceof androidx.viewpager.widget.ViewPager
            if (r0 != 0) goto L44
            boolean r0 = r1 instanceof android.webkit.WebView
            if (r0 != 0) goto L44
            int r2 = r2 + 1
            goto L2b
        L44:
            r6.e = r1
            goto L51
        L47:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "SwipeBackLayout must contains only one direct child"
            r1.<init>(r0)
            throw r1
        L4f:
            r6.e = r5
        L51:
            boolean r0 = r6.isEnabled()
            if (r0 == 0) goto L93
            boolean r0 = r6.k
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.widget.SwipeBackLayout$DragEdge r1 = r6.b
            com.ss.android.ugc.aweme.widget.SwipeBackLayout$DragEdge r0 = com.ss.android.ugc.aweme.widget.SwipeBackLayout.DragEdge.TOP
            if (r1 == r0) goto L66
            com.ss.android.ugc.aweme.widget.SwipeBackLayout$DragEdge r0 = com.ss.android.ugc.aweme.widget.SwipeBackLayout.DragEdge.BOTTOM
            if (r1 == r0) goto L66
            r3 = 0
        L66:
            androidx.customview.widget.ViewDragHelper r0 = r6.c
            boolean r2 = r0.shouldInterceptTouchEvent(r7)
            if (r2 == 0) goto L84
            boolean r0 = r6.q
            if (r0 == 0) goto L82
            if (r3 == 0) goto L82
            float r1 = r6.p
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 == 0) goto L82
            android.view.GestureDetector r0 = r6.o
            boolean r2 = r0.onTouchEvent(r7)
        L82:
            if (r2 != 0) goto L88
        L84:
            boolean r2 = super.onInterceptTouchEvent(r7)
        L88:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto Lb8
            boolean r5 = r0.booleanValue()
            goto L99
        L93:
            androidx.customview.widget.ViewDragHelper r0 = r6.c
            r0.cancel()
            goto L84
        L99:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lab
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lab
            if (r0 == 0) goto Lb7
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lab
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lab
            if (r0 == 0) goto Lb7
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Lab
            return r5
        Lab:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.w.SwipeBackLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_widget_SwipeBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lb7:
            return r5
        Lb8:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.widget.SwipeBackLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = DragDirectMode.EDGE;
        this.b = DragEdge.TOP;
        this.j = true;
        this.k = true;
        this.n = true;
        this.p = 1.2f;
        this.q = true;
        this.c = ViewDragHelper.create(this, 1.0f, new C2297021Eor(this));
        this.o = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.1Eot
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (Math.abs(f2) > Math.abs(f) * this.a.p) {
                    return true;
                }
                return false;
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS653S0100000_49(this, 16));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getChildCount() <= 1) {
            if (getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
                return;
            }
            return;
        }
        throw new IllegalStateException("SwipeBackLayout must contains only one direct child.");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f = i2;
        this.g = i;
        int i5 = C2297031Eos.LIZ[this.b.ordinal()];
        if (i5 != 1 && i5 != 2) {
            if (i5 != 3 && i5 != 4) {
                return;
            }
            float f = this.f13714m;
            if (f <= 0.0f) {
                f = this.g * 0.5f;
            }
            this.f13714m = f;
            return;
        }
        float f2 = this.f13714m;
        if (f2 <= 0.0f) {
            f2 = this.f * 0.5f;
        }
        this.f13714m = f2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (measuredHeight - getPaddingTop()) - getPaddingBottom();
        int paddingLeft2 = getPaddingLeft();
        int paddingTop2 = getPaddingTop();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(paddingLeft2, paddingTop2, paddingLeft + paddingLeft2, paddingTop + paddingTop2);
        int i5 = this.i;
        if (i5 > 0 && this.q) {
            DragEdge dragEdge = this.b;
            if (dragEdge != DragEdge.BOTTOM && dragEdge != DragEdge.TOP) {
                ViewCompat.offsetTopAndBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i5);
            } else {
                ViewCompat.offsetTopAndBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i5);
            }
        }
    }
}
