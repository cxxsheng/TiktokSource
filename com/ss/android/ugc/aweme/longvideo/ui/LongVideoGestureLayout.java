package com.ss.android.ugc.aweme.longvideo.ui;

import X.C0XNL;
import X.C2337608z5;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongVideoGestureLayout extends ConstraintLayout {
    public GestureDetector a;
    public C2337608z5 b;

    public final void setGestureDetector(GestureDetector gestureDetector) {
        Intrinsics.checkNotNullParameter(gestureDetector, "gestureDetector");
        this.a = gestureDetector;
    }

    public final void setGestureListener(C2337608z5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C2337608z5 c2337608z5;
        GestureDetector gestureDetector;
        if (motionEvent != null && (gestureDetector = this.a) != null) {
            gestureDetector.onTouchEvent(motionEvent);
        }
        C2337608z5 c2337608z52 = this.b;
        if (c2337608z52 != null) {
            c2337608z52.onReceiveTouchEvent(motionEvent);
        }
        if (motionEvent != null && ((motionEvent.getAction() == 3 || motionEvent.getAction() == 1) && (c2337608z5 = this.b) != null)) {
            c2337608z5.LIZ();
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon10.ui.LongVideoGestureLayout", "com_ss_android_ugc_aweme_longvideo_ui_LongVideoGestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoGestureLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
