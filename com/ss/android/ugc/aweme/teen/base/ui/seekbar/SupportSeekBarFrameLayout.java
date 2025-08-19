package com.ss.android.ugc.aweme.teen.base.ui.seekbar;

import X.C0XNL;
import X.C835560WjP;
import X.C843800Wwh;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SupportSeekBarFrameLayout extends FrameLayout {
    public C835560WjP a;

    public final void setDelegate(C835560WjP delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = delegate;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        if (r3 != 6) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(android.view.MotionEvent r8) {
        /*
            r7 = this;
            X.0WjP r5 = r7.a
            r0 = 0
            if (r5 == 0) goto L32
            java.lang.String r1 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            float r1 = r8.getRawX()
            int r6 = (int) r1
            float r1 = r8.getRawY()
            int r4 = (int) r1
            int r3 = r8.getActionMasked()
            r2 = 1
            if (r3 == 0) goto L38
            if (r3 == r2) goto L33
            r1 = 2
            if (r3 == r1) goto L4f
            r1 = 3
            if (r3 == r1) goto L33
            r1 = 5
            if (r3 == r1) goto L4f
            r1 = 6
            if (r3 == r1) goto L4f
        L29:
            java.lang.String r3 = "onTouch"
            java.lang.String r2 = "end"
            java.lang.String r1 = "SeekBarTouchDelegate"
            X.C843800Wwh.LIZ(r8, r1, r3, r2)
        L32:
            return r0
        L33:
            boolean r2 = r5.LIZJ
            r5.LIZJ = r0
            goto L51
        L38:
            android.graphics.Rect r1 = r5.LIZ
            boolean r1 = r1.contains(r6, r4)
            if (r1 == 0) goto L4d
            android.view.View r1 = r5.LIZIZ
            if (r1 == 0) goto L4d
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L4d
        L4a:
            r5.LIZJ = r2
            goto L51
        L4d:
            r2 = 0
            goto L4a
        L4f:
            boolean r2 = r5.LIZJ
        L51:
            if (r2 == 0) goto L29
            android.view.View r1 = r5.LIZIZ
            if (r1 == 0) goto L29
            boolean r0 = r1.onTouchEvent(r8)
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.base.ui.seekbar.SupportSeekBarFrameLayout.LIZ(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        C843800Wwh.LIZ(ev, "SupportSeekBarFrameLayout", "onInterceptTouchEvent", "begin");
        if (LIZ(ev)) {
            zOnInterceptTouchEvent = true;
            requestDisallowInterceptTouchEvent(true);
            C843800Wwh.LIZ(ev, "SupportSeekBarFrameLayout", "onInterceptTouchEvent", "end");
        } else {
            C843800Wwh.LIZ(ev, "SupportSeekBarFrameLayout", "onInterceptTouchEvent", "end");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ui.see.SupportSeekBarFrameLayout", "com_ss_android_ugc_aweme_teen_base_ui_seekbar_SupportSeekBarFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C843800Wwh.LIZ(event, "SupportSeekBarFrameLayout", "onTouch", "begin");
        boolean zLIZ = LIZ(event);
        boolean zOnTouchEvent = true;
        if (event.getAction() == 1 || event.getAction() == 3) {
            zLIZ = false;
        }
        if (zLIZ) {
            C843800Wwh.LIZ(event, "SupportSeekBarFrameLayout", "onTouch", "end");
        } else {
            C843800Wwh.LIZ(event, "SupportSeekBarFrameLayout", "onTouch", "end");
            zOnTouchEvent = super.onTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ui.see.SupportSeekBarFrameLayout", "com_ss_android_ugc_aweme_teen_base_ui_seekbar_SupportSeekBarFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportSeekBarFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
