package com.ss.android.ugc.dynamic.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.recorder.gesture.api.VideoRecordGestureLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DynamicRecordGestureLayout extends VideoRecordGestureLayout {
    public final Lazy n;
    public final Lazy o;

    private final int getBottomY() {
        return ((Number) this.o.getValue()).intValue();
    }

    public final int getTopY() {
        return ((Number) this.n.getValue()).intValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getY() > getTopY() && ev.getY() < getBottomY()) {
            onTouch(this, ev);
            onTouchEvent(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.bytedance.creativex.recorder.gesture.api.VideoRecordGestureLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.dy.ui.DynamicRecordGestureLayout", "com_ss_android_ugc_dynamic_ui_DynamicRecordGestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicRecordGestureLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(193));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 490));
    }
}
