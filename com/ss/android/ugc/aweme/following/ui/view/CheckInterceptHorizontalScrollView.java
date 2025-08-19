package com.ss.android.ugc.aweme.following.ui.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.HorizontalableScrollView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CheckInterceptHorizontalScrollView extends HorizontalableScrollView {
    public final int b;
    public float c;
    public boolean d;
    public boolean e;
    public ScrollViewIndicator f;

    public final void setIndicator(ScrollViewIndicator scrollViewIndicator) {
        this.f = scrollViewIndicator;
    }

    @Override // com.ss.android.ugc.aweme.views.HorizontalableScrollView, android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.v.CheckInterceptHorizontalScrollView", "com_ss_android_ugc_aweme_following_ui_view_CheckInterceptHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    @Override // com.ss.android.ugc.aweme.views.HorizontalableScrollView, android.widget.HorizontalScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.getAction()
            r2 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            r3 = 0
            if (r2 == 0) goto L5c
            r4 = 1
            if (r2 == r4) goto L55
            r0 = 2
            if (r2 == r0) goto L30
            r0 = 3
            if (r2 == r0) goto L55
        L18:
            boolean r0 = r6.d
            if (r0 == 0) goto L2b
            boolean r0 = r6.e
            if (r0 != 0) goto L2b
        L20:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L88
            boolean r5 = r0.booleanValue()
            goto L69
        L2b:
            boolean r3 = super.onInterceptTouchEvent(r7)
            goto L20
        L30:
            boolean r0 = r6.d
            if (r0 != 0) goto L18
            float r2 = r7.getX()
            float r0 = r6.c
            float r0 = r2 - r0
            float r1 = java.lang.Math.abs(r0)
            int r0 = r6.b
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L18
            float r0 = r6.c
            float r2 = r2 - r0
            int r0 = (int) r2
            r6.d = r4
            int r0 = -r0
            boolean r0 = r6.canScrollHorizontally(r0)
            r6.e = r0
            goto L18
        L55:
            r6.c = r1
            r6.d = r3
            r6.e = r3
            goto L18
        L5c:
            r6.c = r1
            r6.d = r3
            r6.e = r3
            float r0 = r7.getX()
            r6.c = r0
            goto L18
        L69:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L7b
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L7b
            if (r0 == 0) goto L87
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L7b
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L7b
            if (r0 == 0) goto L87
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L7b
            return r5
        L7b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.fol.ui.v.CheckInterceptHorizontalScrollView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_following_ui_view_CheckInterceptHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L87:
            return r5
        L88:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.ui.view.CheckInterceptHorizontalScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckInterceptHorizontalScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getChildCount() <= 0) {
            return;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).getWidth() > getWidth() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).getVisibility() == 0) {
            ScrollViewIndicator scrollViewIndicator = this.f;
            if (scrollViewIndicator != null) {
                scrollViewIndicator.setVisibility(0);
                return;
            }
            return;
        }
        ScrollViewIndicator scrollViewIndicator2 = this.f;
        if (scrollViewIndicator2 == null) {
            return;
        }
        scrollViewIndicator2.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckInterceptHorizontalScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (this.f == null || getChildCount() <= 0) {
            return;
        }
        if (getWidth() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).getWidth() != 0) {
            float fAbs = Math.abs(getScrollX() / (getWidth() - r2));
            ScrollViewIndicator scrollViewIndicator = this.f;
            if (scrollViewIndicator != null && fAbs >= 0.0f && fAbs <= 1.0f) {
                scrollViewIndicator.b.setTranslationX((scrollViewIndicator.a.getMeasuredWidth() - scrollViewIndicator.b.getMeasuredWidth()) * fAbs);
            }
        }
    }
}
