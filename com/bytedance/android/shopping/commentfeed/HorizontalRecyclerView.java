package com.bytedance.android.shopping.commentfeed;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.commentfeed.widget.VerticalViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class HorizontalRecyclerView extends RecyclerView {
    public float a;
    public float b;
    public VerticalViewPager c;

    public final VerticalViewPager getViewPager() {
        return this.c;
    }

    public final void setViewPager(VerticalViewPager verticalViewPager) {
        this.c = verticalViewPager;
    }

    public static RecyclerView LJIJJLI(View view) {
        Object parent = view.getParent();
        if (parent instanceof RecyclerView) {
            return (RecyclerView) parent;
        }
        if (!(parent instanceof View) || parent == null) {
            return null;
        }
        return LJIJJLI((View) parent);
    }

    public static VerticalViewPager LJJ(View view) {
        Object parent = view.getParent();
        if (parent instanceof VerticalViewPager) {
            return (VerticalViewPager) parent;
        }
        if (!(parent instanceof View) || parent == null) {
            return null;
        }
        return LJJ((View) parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.com49.HorizontalRecyclerView", "com_bytedance_android_shopping_commentfeed_HorizontalRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r1 = r5.getAction()
            r3 = 1
            if (r1 == 0) goto L4d
            if (r1 == r3) goto L47
            r0 = 2
            if (r1 == r0) goto L19
            r0 = 3
            if (r1 == r0) goto L47
        L14:
            boolean r0 = super.dispatchTouchEvent(r5)
            return r0
        L19:
            float r1 = r5.getX()
            float r2 = r5.getY()
            float r0 = r4.a
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            float r0 = r4.b
            float r2 = r2 - r0
            float r0 = java.lang.Math.abs(r2)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L14
            com.bytedance.android.shopping.commentfeed.widget.VerticalViewPager r1 = LJJ(r4)
            if (r1 == 0) goto L3d
            r0 = 0
            r1.requestDisallowInterceptTouchEvent(r0)
        L3d:
            androidx.recyclerview.widget.RecyclerView r0 = LJIJJLI(r4)
            if (r0 == 0) goto L14
            r0.requestDisallowInterceptTouchEvent(r3)
            goto L14
        L47:
            r0 = 0
            r4.b = r0
            r4.a = r0
            goto L14
        L4d:
            float r0 = r5.getX()
            r4.a = r0
            float r0 = r5.getY()
            r4.b = r0
            com.bytedance.android.shopping.commentfeed.widget.VerticalViewPager r0 = LJJ(r4)
            if (r0 == 0) goto L62
            r0.requestDisallowInterceptTouchEvent(r3)
        L62:
            androidx.recyclerview.widget.RecyclerView r0 = LJIJJLI(r4)
            if (r0 == 0) goto L14
            r0.requestDisallowInterceptTouchEvent(r3)
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.commentfeed.HorizontalRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HorizontalRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutManager(new LinearLayoutManager(context, 0, false));
    }
}
