package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class NearbySkylightPullExtendLayout extends FrameLayout {
    public VelocityTracker a;
    public int b;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        VelocityTracker velocityTracker = this.a;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.a = null;
    }

    public final void LIZ(MotionEvent motionEvent) {
        int i;
        if (motionEvent == null) {
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.b) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            motionEvent.getX(i);
            motionEvent.getY(i);
            this.b = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            super.onInterceptTouchEvent(r7)
            if (r7 == 0) goto L6b
            r7.getAction()
            int r0 = r7.getAction()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L10:
            r5 = 0
            if (r2 == 0) goto L31
            int r0 = r2.intValue()
            if (r0 != 0) goto L47
            int r0 = r7.getPointerId(r5)
            r6.b = r0
            int r0 = r7.findPointerIndex(r0)
            if (r0 < 0) goto L42
            r7.getX(r0)
            r7.getY(r0)
            r7.getX(r0)
            r7.getY(r0)
        L31:
            android.view.VelocityTracker r0 = r6.a
            if (r0 != 0) goto L3b
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.a = r0
        L3b:
            android.view.VelocityTracker r0 = r6.a
            if (r0 == 0) goto L42
            r0.addMovement(r7)
        L42:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            if (r0 == 0) goto L8c
            goto L6d
        L47:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L60
            int r1 = r6.b
            r0 = -1
            if (r1 == r0) goto L42
            int r0 = r7.findPointerIndex(r1)
            if (r0 < 0) goto L42
            r7.getX(r0)
            r7.getY(r0)
            goto L31
        L60:
            int r1 = r2.intValue()
            r0 = 6
            if (r1 != r0) goto L31
            r6.LIZ(r7)
            goto L31
        L6b:
            r2 = 0
            goto L10
        L6d:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L7f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto L8b
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L7f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto L8b
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L7f
            return r5
        L7f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bi.fu.sky.ui.NearbySkylightPullExtendLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_bizmodule_fullfeed_skylight_ui_NearbySkylightPullExtendLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L8b:
            return r5
        L8c:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.ui.NearbySkylightPullExtendLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        super.onTouchEvent(motionEvent);
        if (this.a == null) {
            this.a = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.a;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        boolean z = true;
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                motionEvent.getX();
                motionEvent.getY();
                motionEvent.getX();
                motionEvent.getY();
                this.b = motionEvent.getPointerId(0);
            } else if (numValueOf.intValue() == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.b);
                if (iFindPointerIndex == -1) {
                    z = false;
                } else {
                    motionEvent.getX(iFindPointerIndex);
                    motionEvent.getY(iFindPointerIndex);
                }
            } else if (numValueOf.intValue() == 5) {
                int actionIndex = motionEvent.getActionIndex();
                motionEvent.getX(actionIndex);
                motionEvent.getY(actionIndex);
                this.b = motionEvent.getPointerId(actionIndex);
            } else if (numValueOf.intValue() == 6) {
                LIZ(motionEvent);
                motionEvent.getX(motionEvent.findPointerIndex(this.b));
                motionEvent.getY(motionEvent.findPointerIndex(this.b));
            } else if (numValueOf.intValue() != 1) {
                numValueOf.intValue();
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.ui.NearbySkylightPullExtendLayout", "com_ss_android_ugc_aweme_bizmodule_fullfeed_skylight_ui_NearbySkylightPullExtendLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbySkylightPullExtendLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        UIUtils.dip2Px(context, 300.0f);
        this.b = -1;
        ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
