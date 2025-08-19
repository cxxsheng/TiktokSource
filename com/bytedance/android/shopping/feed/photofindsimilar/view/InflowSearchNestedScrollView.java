package com.bytedance.android.shopping.feed.photofindsimilar.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.core.widget.NestedScrollView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.photofindsimilar.enums.SearchAppBarState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InflowSearchNestedScrollView extends NestedScrollView {
    public final int a;
    public float b;
    public boolean c;
    public String d;
    public int e;

    private final boolean getImageTypeNormal() {
        int i = this.e;
        if (i == 1 || i == 3) {
            return true;
        }
        return false;
    }

    public void setInnerLandingImageSearch(int i) {
        this.e = i;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pho7.v.InflowSearchNestedScrollView", "com_bytedance_android_shopping_feed_photofindsimilar_view_InflowSearchNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c2  */
    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.android.ec.sdk.log.ECLogService r4 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r2 = "InflowSearchNestedScrollView"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r3 = r4.tag(r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onInterceptTouchEvent ev = "
            r1.append(r0)
            int r0 = r7.getAction()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.d(r0)
            int r0 = r7.getAction()
            r1 = r0 & 255(0xff, float:3.57E-43)
            if (r1 == 0) goto L98
            r0 = 2
            if (r1 != r0) goto L9e
            float r3 = r6.b
            float r0 = r7.getRawY()
            float r3 = r3 - r0
            float r1 = java.lang.Math.abs(r3)
            int r0 = r6.a
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L9e
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r4.tag(r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "searchCanScrollTop = "
            r1.append(r0)
            boolean r0 = r6.c
            r1.append(r0)
            java.lang.String r0 = " slideRawY = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.d(r0)
            r2 = 0
            int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            r4 = 1
            if (r0 >= 0) goto L81
            r0 = -1
            boolean r0 = r6.canScrollVertically(r0)
            if (r0 == 0) goto L81
            boolean r0 = r6.c
            if (r0 != 0) goto L81
            java.lang.String r1 = r6.d
            com.bytedance.android.shopping.feed.photofindsimilar.enums.SearchAppBarState r0 = com.bytedance.android.shopping.feed.photofindsimilar.enums.SearchAppBarState.EXPANDED
            java.lang.String r0 = r0.getState()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L8b
        L81:
            int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r0 <= 0) goto L96
            boolean r0 = r6.canScrollVertically(r4)
            if (r0 == 0) goto L96
        L8b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto Lc2
            boolean r5 = r0.booleanValue()
            goto La3
        L96:
            r4 = 0
            goto L8b
        L98:
            float r0 = r7.getRawY()
            r6.b = r0
        L9e:
            boolean r4 = super.onInterceptTouchEvent(r7)
            goto L8b
        La3:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lb5
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto Lc1
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lb5
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto Lc1
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Lb5
            return r5
        Lb5:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.f.pho7.v.InflowSearchNestedScrollView"
            java.lang.String r0 = "com_bytedance_android_shopping_feed_photofindsimilar_view_InflowSearchNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lc1:
            return r5
        Lc2:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.photofindsimilar.view.InflowSearchNestedScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InflowSearchNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InflowSearchNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.d = SearchAppBarState.EXPANDED.getState();
    }
}
