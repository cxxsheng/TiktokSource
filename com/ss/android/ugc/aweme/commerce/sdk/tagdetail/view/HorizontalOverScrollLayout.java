package com.ss.android.ugc.aweme.commerce.sdk.tagdetail.view;

import X.C05X4;
import X.C0XNL;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class HorizontalOverScrollLayout extends LinearLayout {
    public RecyclerView a;
    public final Rect b;
    public boolean c;
    public float d;
    public int e;
    public C05X4 f;
    public int g;
    public ValueAnimator h;

    public final int getMaxItemCount() {
        return this.g;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        this.a = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
    }

    public final boolean LIZ() {
        int itemCount;
        Integer numValueOf;
        RecyclerView recyclerView = this.a;
        if (recyclerView == null) {
            return false;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        if (itemCount <= this.g) {
            return false;
        }
        int i = itemCount - 1;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        if (linearLayoutManager == null || (numValueOf = Integer.valueOf(linearLayoutManager.findLastCompletelyVisibleItemPosition())) == null || i != numValueOf.intValue()) {
            return false;
        }
        return true;
    }

    public final void setMaxItemCount(int i) {
        this.g = i;
    }

    public final void setScrollListener(C05X4 c05x4) {
        this.f = c05x4;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        int action;
        Intrinsics.checkNotNullParameter(ev, "ev");
        ValueAnimator valueAnimator = this.h;
        boolean zOnInterceptTouchEvent = false;
        if ((valueAnimator == null || !valueAnimator.isRunning()) && (action = ev.getAction()) != 0) {
            if (action != 1) {
                if (action != 2) {
                    zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
                } else if (!this.c) {
                    if (this.d == 0.0f && LIZ()) {
                        this.d = ev.getX();
                    } else if (((int) (ev.getX() - this.d)) < 0 && LIZ()) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.c = true;
                        zOnInterceptTouchEvent = true;
                    } else {
                        this.d = 0.0f;
                    }
                } else {
                    zOnInterceptTouchEvent = true;
                }
            } else {
                zOnInterceptTouchEvent = this.c;
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.tagdetail.v.HorizontalOverScrollLayout", "com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_HorizontalOverScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r1 = r8.getAction()
            r5 = 1
            r2 = 2
            if (r1 == r5) goto L45
            if (r1 == r2) goto L17
            r0 = 3
            if (r1 == r0) goto L45
        L12:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            if (r0 == 0) goto La3
            goto L7f
        L17:
            float r1 = r8.getX()
            float r0 = r7.d
            float r1 = r1 - r0
            int r0 = (int) r1
            float r1 = (float) r0
            r0 = 1050253722(0x3e99999a, float:0.3)
            float r1 = r1 * r0
            int r6 = (int) r1
            r7.e = r6
            if (r6 <= 0) goto L31
            androidx.recyclerview.widget.RecyclerView r0 = r7.a
            if (r0 == 0) goto L12
            r0.onTouchEvent(r8)
            goto L12
        L31:
            androidx.recyclerview.widget.RecyclerView r4 = r7.a
            if (r4 == 0) goto L12
            android.graphics.Rect r0 = r7.b
            int r3 = r0.left
            int r3 = r3 + r6
            int r2 = r0.top
            int r1 = r0.right
            int r1 = r1 + r6
            int r0 = r0.bottom
            r4.layout(r3, r2, r1, r0)
            goto L12
        L45:
            r0 = 0
            r7.d = r0
            int r1 = r7.e
            r3 = 0
            if (r1 >= 0) goto L66
            int[] r0 = new int[r2]
            r0[r3] = r1
            r0[r5] = r3
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofInt(r0)
            Y.AUListenerS190S0100000_2 r1 = new Y.AUListenerS190S0100000_2
            r0 = 16
            r1.<init>(r7, r0)
            r2.addUpdateListener(r1)
            r2.start()
            r7.h = r2
        L66:
            r7.c = r3
            int r1 = r7.e
            r0 = -150(0xffffffffffffff6a, float:NaN)
            if (r1 >= r0) goto L75
            X.05X4 r0 = r7.f
            if (r0 == 0) goto L75
            r0.LIZ()
        L75:
            r7.e = r3
            android.view.ViewParent r0 = r7.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            goto L12
        L7f:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L96
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L96
            if (r0 == 0) goto La2
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L96
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L96
            if (r0 == 0) goto La2
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Exception -> L96
            defpackage.v2.LIZJ(r5, r8, r7)     // Catch: java.lang.Exception -> L96
            return r5
        L96:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com2.sd.tagdetail.v.HorizontalOverScrollLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_HorizontalOverScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        La2:
            return r5
        La3:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.view.HorizontalOverScrollLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalOverScrollLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new Rect();
        this.g = 5;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            this.b.set(recyclerView.getLeft(), recyclerView.getTop(), recyclerView.getRight(), recyclerView.getBottom());
        }
    }
}
