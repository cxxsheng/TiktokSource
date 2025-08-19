package com.ss.android.ugc.aweme.common.widget.nestscroll.view;

import X.C0XNL;
import X.C2387041IPr;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ChildNestScrollLayout extends FrameLayout {
    public int a;
    public C2387041IPr b;

    public final int getMaxHeight() {
        return this.a;
    }

    public final C2387041IPr getParentNestedScrollView() {
        return this.b;
    }

    public final void setMaxHeight(int i) {
        this.a = i;
    }

    public final void setParentNestedScrollView(C2387041IPr c2387041IPr) {
        this.b = c2387041IPr;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.nestscroll.v.ChildNestScrollLayout", "com_ss_android_ugc_aweme_common_widget_nestscroll_view_ChildNestScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            X.1IPr r3 = r6.b
            if (r3 == 0) goto L3b
            if (r7 == 0) goto L3b
            int r0 = r7.getAction()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L3b
            int r0 = r0.intValue()
            r2 = 1
            if (r0 != r2) goto L3b
            com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext r0 = r3.getSContext$profile_release()
            int r1 = r0.LJIIL
            com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext r0 = r3.getSContext$profile_release()
            int r0 = r0.LJIIJ
            int r1 = r1 - r0
            int r1 = java.lang.Math.abs(r1)
            com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext r0 = r3.getSContext$profile_release()
            int r0 = r0.LIZ
            if (r1 <= r0) goto L3b
        L30:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L5f
            boolean r5 = r0.booleanValue()
            goto L40
        L3b:
            boolean r2 = super.onInterceptTouchEvent(r7)
            goto L30
        L40:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L52
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L52
            if (r0 == 0) goto L5e
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L52
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L52
            if (r0 == 0) goto L5e
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L52
            return r5
        L52:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com.w.nestscroll.v.ChildNestScrollLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_common_widget_nestscroll_view_ChildNestScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L5e:
            return r5
        L5f:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.nestscroll.view.ChildNestScrollLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChildNestScrollLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int i3 = this.a;
        if (i3 > 0 && mode != 1073741824) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
    }
}
