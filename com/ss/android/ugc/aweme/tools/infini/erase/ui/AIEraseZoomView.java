package com.ss.android.ugc.aweme.tools.infini.erase.ui;

import X.C0XNL;
import X.C556170Lkq;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AIEraseZoomView extends View {
    public AIEraseTouchView a;
    public final Lazy b;
    public final RectF c;

    private final Paint getBoardPaint() {
        return (Paint) this.b.getValue();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        AIEraseTouchView aIEraseTouchView = this.a;
        if (aIEraseTouchView != null) {
            aIEraseTouchView.LJFF(getWidth(), getHeight(), canvas);
        }
        this.c.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(this.c, C556170Lkq.LIZIZ(4), C556170Lkq.LIZIZ(4), getBoardPaint());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.era.ui.AIEraseZoomView", "com_ss_android_ugc_aweme_tools_infini_erase_ui_AIEraseZoomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AIEraseZoomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(409));
        this.c = new RectF();
    }
}
