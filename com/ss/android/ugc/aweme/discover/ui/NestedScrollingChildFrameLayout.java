package com.ss.android.ugc.aweme.discover.ui;

import X.C0XNL;
import X.C1217620hgL;
import X.C1EUB;
import X.InterfaceC1217640hgN;
import X.InterfaceC1217870hgk;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ScrollingView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes20.dex */
public class NestedScrollingChildFrameLayout extends FrameLayout implements NestedScrollingChild, ScrollingView {
    public final int a;
    public int b;
    public float c;
    public float d;
    public final int[] e;
    public final int[] f;
    public boolean g;
    public final NestedScrollingChildHelper h;
    public InterfaceC1217870hgk i;
    public NestedScrollingParent j;
    public final C1217620hgL k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9483m;

    public InterfaceC1217640hgN getiDispatchNestedPreFling() {
        return this.k;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean hasNestedScrollingParent() {
        return this.h.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.h.isNestedScrollingEnabled();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        this.h.stopNestedScroll();
    }

    private RecyclerView getScrollingView() {
        InterfaceC1217870hgk interfaceC1217870hgk = this.i;
        if (interfaceC1217870hgk == null) {
            return null;
        }
        return interfaceC1217870hgk.al();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollExtent() {
        if (getScrollingView() != null) {
            getScrollingView().computeHorizontalScrollExtent();
            return 0;
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollOffset() {
        if (getScrollingView() != null) {
            getScrollingView().computeHorizontalScrollOffset();
            return 0;
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollRange() {
        if (getScrollingView() != null) {
            getScrollingView().computeHorizontalScrollRange();
            return 0;
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollExtent() {
        if (getScrollingView() != null) {
            getScrollingView().computeVerticalScrollExtent();
            return 0;
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollOffset() {
        if (getScrollingView() != null) {
            getScrollingView().computeVerticalScrollOffset();
            return 0;
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollRange() {
        if (getScrollingView() != null) {
            getScrollingView().computeVerticalScrollRange();
            return 0;
        }
        return 0;
    }

    public void setGetScrollingView(InterfaceC1217870hgk interfaceC1217870hgk) {
        this.i = interfaceC1217870hgk;
    }

    public void setNestedScrollingParent(NestedScrollingParent nestedScrollingParent) {
        this.j = nestedScrollingParent;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.h.setNestedScrollingEnabled(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i) {
        return this.h.startNestedScroll(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.NestedScrollingChildFrameLayout", "com_ss_android_ugc_aweme_discover_ui_NestedScrollingChildFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r3 = androidx.core.view.MotionEventCompat.getActionMasked(r5)
            r2 = 1
            r1 = 0
            if (r3 == 0) goto L3a
            if (r3 == r2) goto L2a
            r0 = 2
            if (r3 == r0) goto L15
            r0 = 3
            if (r3 == r0) goto L2a
        L10:
            boolean r0 = super.dispatchTouchEvent(r5)
            return r0
        L15:
            int r0 = r4.b
            float r1 = LIZ(r5, r0)
            float r0 = r4.c
            float r0 = r0 - r1
            int r0 = (int) r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r4.a
            if (r1 < r0) goto L10
            r4.l = r2
            goto L10
        L2a:
            boolean r0 = r4.l
            if (r0 == 0) goto L35
            boolean r0 = r4.f9483m
            if (r0 == 0) goto L35
            r4.stopNestedScroll()
        L35:
            r4.l = r1
            r4.f9483m = r1
            goto L10
        L3a:
            r4.l = r1
            int r0 = androidx.core.view.MotionEventCompat.getPointerId(r5, r1)
            r4.b = r0
            float r0 = LIZ(r5, r0)
            r4.c = r0
            X.0hgk r0 = r4.i
            if (r0 == 0) goto L55
            boolean r0 = r0.ZK(r5)
            if (r0 == 0) goto L55
        L52:
            r4.f9483m = r2
            goto L10
        L55:
            r2 = 0
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.NestedScrollingChildFrameLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.NestedScrollingChildFrameLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public static float LIZ(MotionEvent motionEvent, int i) {
        int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i);
        if (iFindPointerIndex < 0) {
            return -1.0f;
        }
        return MotionEventCompat.getY(motionEvent, iFindPointerIndex);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        try {
            return C1EUB.LIZIZ((ViewGroup) this.j, this, f, f2);
        } catch (AbstractMethodError unused) {
            return false;
        }
    }

    public NestedScrollingChildFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = -1;
        this.e = new int[2];
        this.f = new int[2];
        this.k = new C1217620hgL(this);
        this.l = false;
        this.f9483m = false;
        this.h = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.h.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.h.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.h.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }
}
