package com.bytedance.ies.ugc.aweme.classroom.ui.view.stikcy;

import X.C0XNL;
import X.C818160VwR;
import X.C844870WyQ;
import android.animation.Animator;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ClassroomStickyNestedScrollLayout extends FrameLayout {
    public static final /* synthetic */ int j = 0;
    public View a;
    public final C844870WyQ b;
    public Animator c;
    public boolean d;
    public float e;
    public float f;
    public float g;
    public float h;
    public boolean i;

    public final View getHeadView() {
        return this.a;
    }

    public final NestedScrollView getScrollView() {
        return this.b;
    }

    public final LinearLayout getStickyParent() {
        return this.b.a;
    }

    public final int getStickyViewTop() {
        return this.b.LJII(0);
    }

    public final boolean LIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.ssy);
        if (this.b.canScrollVertically(-1)) {
            return false;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.canScrollVertically(-1)) {
            return false;
        }
        return true;
    }

    public final void setHeadView(View view) {
        this.a = view;
    }

    public final void setOnStickyScrollChangedListener(Function2<? super Integer, ? super Integer, Unit> function2) {
        this.b.f = function2;
    }

    public final void setOnChangedListener(NestedScrollView.OnScrollChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.b.g).add(listener);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.width == -2) {
            params.width = -1;
        }
        if (params.height == -2) {
            params.height = -1;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(params);
            }
            return;
        }
        super.setLayoutParams(params);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 2 && LIZ() && this.d) {
            zOnInterceptTouchEvent = true;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ui.v.stikcy.ClassroomStickyNestedScrollLayout", "com_bytedance_ies_ugc_aweme_classroom_ui_view_stikcy_ClassroomStickyNestedScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Animator animator;
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean z = false;
        if (ev.getAction() == 0 && (animator = this.c) != null) {
            animator.cancel();
        }
        this.h = ev.getY();
        int action = ev.getAction();
        if (action == 0) {
            this.f = ev.getX();
            this.e = ev.getY();
            this.g = ev.getY();
            this.d = false;
            View view = this.a;
            if (view != null) {
                int x = (int) ev.getX();
                int y = (int) ev.getY();
                if (x > view.getLeft() && x < view.getRight() && y > view.getTop() && y < view.getBottom()) {
                    z = true;
                }
                this.i = !z;
            }
        } else if (action == 2) {
            float y2 = ev.getY() - this.g;
            float y3 = ev.getY() - this.e;
            float x2 = ev.getX() - this.f;
            if (LIZ() && this.i && y2 > 0.0f && Math.abs(y3) > Math.abs(x2)) {
                this.d = true;
                onInterceptTouchEvent(ev);
                onTouchEvent(ev);
                return true;
            }
            this.g = ev.getY();
            this.d = false;
        } else if ((action == 3 || action == 1) && this.d && LIZ() && this.i) {
            onTouchEvent(ev);
            return true;
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = r7.getAction()
            r5 = 0
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == r4) goto L46
            if (r1 == r2) goto L23
            r0 = 3
            if (r1 == r0) goto L46
        L14:
            boolean r4 = super.onTouchEvent(r7)
        L18:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto L98
            boolean r5 = r0.booleanValue()
            goto L79
        L23:
            boolean r0 = r6.d
            if (r0 == 0) goto L14
            boolean r0 = r6.LIZ()
            if (r0 == 0) goto L14
            boolean r0 = r6.i
            if (r0 == 0) goto L14
            float r2 = r7.getY()
            float r0 = r6.g
            float r2 = r2 - r0
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 <= 0) goto L44
            X.0WyQ r1 = r6.b
            float r0 = -r2
            int r0 = (int) r0
            r1.onScrollChanged(r3, r0, r3, r3)
            r3 = 1
        L44:
            r4 = r3
            goto L18
        L46:
            boolean r0 = r6.d
            if (r0 == 0) goto L14
            boolean r0 = r6.LIZ()
            if (r0 == 0) goto L14
            float r1 = r7.getY()
            float r0 = r6.g
            float r1 = r1 - r0
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L18
            float[] r0 = new float[r2]
            r0[r3] = r1
            r0[r4] = r5
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofFloat(r0)
            r0 = 100
            android.animation.ValueAnimator r2 = r2.setDuration(r0)
            Y.AUListenerS205S0100000_20 r1 = new Y.AUListenerS205S0100000_20
            r0 = 16
            r1.<init>(r6, r0)
            r2.addUpdateListener(r1)
            r2.start()
            goto L18
        L79:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L8b
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L8b
            if (r0 == 0) goto L97
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L8b
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L8b
            if (r0 == 0) goto L97
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L8b
            return r5
        L8b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.u.aw.cla.ui.v.stikcy.ClassroomStickyNestedScrollLayout"
            java.lang.String r0 = "com_bytedance_ies_ugc_aweme_classroom_ui_view_stikcy_ClassroomStickyNestedScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L97:
            return r5
        L98:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.ui.view.stikcy.ClassroomStickyNestedScrollLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomStickyNestedScrollLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.b = new C844870WyQ(linearLayout);
        this.i = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(getResources().getDisplayMetrics().heightPixels, View.MeasureSpec.getSize(i2)), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        if (getChildCount() <= 0) {
            this.b.setClipChildren(getClipChildren());
            this.b.addView(child, i, params);
            super.addView(this.b, -1, new FrameLayout.LayoutParams(-1, -1));
            super.addView(this.b.a, -1, new FrameLayout.LayoutParams(-1, -2));
            return;
        }
        throw new RuntimeException("只允许添加一个子类");
    }
}
