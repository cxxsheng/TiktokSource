package com.ss.android.ugc.aweme.pinch.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ImageCanvasView extends View {
    public View a;

    public final View getImageView() {
        return this.a;
    }

    public final void setImageView(View view) {
        this.a = view;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        int width2 = getWidth();
        View view = this.a;
        int height = 0;
        if (view != null) {
            width = view.getWidth();
        } else {
            width = 0;
        }
        float f = 2;
        float f2 = (width2 - width) / f;
        int height2 = getHeight();
        View view2 = this.a;
        if (view2 != null) {
            height = view2.getHeight();
        }
        canvas.translate(f2, (height2 - height) / f);
        View view3 = this.a;
        if (view3 != null) {
            view3.draw(canvas);
        }
        canvas.restore();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.ui.ImageCanvasView", "com_ss_android_ugc_aweme_pinch_ui_ImageCanvasView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageCanvasView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
