package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class QuestionRootLayout extends FrameLayout {
    public boolean a;
    public float b;
    public float c;

    public final boolean getActive() {
        return this.a;
    }

    public final float getDownX() {
        return this.b;
    }

    public final float getDownY() {
        return this.c;
    }

    public final void setActive(boolean z) {
        this.a = z;
    }

    public final void setDownX(float f) {
        this.b = f;
    }

    public final void setDownY(float f) {
        this.c = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 2 && Math.abs(ev.getX() - this.b) < Math.abs(ev.getY() - this.c)) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        if (this.a && super.dispatchTouchEvent(ev)) {
            return true;
        }
        return false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.interestselection.QuestionRootLayout", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_interestselection_QuestionRootLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r3 = 1
            if (r7 == 0) goto L64
            int r0 = r7.getAction()
            if (r0 != 0) goto L24
            float r0 = r7.getX()
            r6.b = r0
            float r0 = r7.getY()
            r6.c = r0
            boolean r3 = super.onInterceptTouchEvent(r7)
        L19:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L88
            boolean r5 = r0.booleanValue()
            goto L69
        L24:
            r4 = 2
            if (r7 == 0) goto L64
            int r0 = r7.getAction()
            if (r0 != r4) goto L64
            float r1 = r7.getX()
            float r0 = r6.b
            float r1 = r1 - r0
            float r2 = java.lang.Math.abs(r1)
            float r1 = r7.getY()
            float r0 = r6.c
            float r1 = r1 - r0
            float r0 = java.lang.Math.abs(r1)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L64
            float r1 = r6.c
            float r0 = r7.getY()
            float r1 = r1 - r0
            android.content.Context r0 = r6.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledPagingTouchSlop()
            int r0 = r0 / r4
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L64
            r6.requestDisallowInterceptTouchEvent(r3)
            goto L19
        L64:
            boolean r3 = super.onInterceptTouchEvent(r7)
            goto L19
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
            java.lang.String r1 = "c.s.a.u.aw.f.pla1.bu.con6.interestselection.QuestionRootLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_interestselection_QuestionRootLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L87:
            return r5
        L88:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionRootLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuestionRootLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
