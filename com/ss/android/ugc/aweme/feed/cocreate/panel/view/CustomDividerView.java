package com.ss.android.ugc.aweme.feed.cocreate.panel.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class CustomDividerView extends View {
    public final Paint a;
    public final Path b;
    public final float c;
    public final float d;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.pa.v.CustomDividerView", "com_ss_android_ugc_aweme_feed_cocreate_panel_view_CustomDividerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.b.reset();
        Path path = this.b;
        float f = this.c;
        path.quadTo(0.0f, f, f, f);
        Path path2 = this.b;
        float width = getWidth();
        float f2 = this.c;
        path2.lineTo(width - f2, f2);
        this.b.quadTo(getWidth(), this.c, getWidth(), 0.0f);
        Path path3 = this.b;
        float width2 = getWidth();
        float f3 = this.c;
        path3.lineTo(width2, this.d + f3 + f3);
        Path path4 = this.b;
        float width3 = getWidth();
        float f4 = this.c + this.d;
        float width4 = getWidth();
        float f5 = this.c;
        path4.quadTo(width3, f4, width4 - f5, f5 + this.d);
        Path path5 = this.b;
        float f6 = this.c;
        path5.lineTo(f6, this.d + f6);
        Path path6 = this.b;
        float f7 = this.c;
        float f8 = this.d;
        path6.quadTo(0.0f, f7 + f8, 0.0f, f8 + f7 + f7);
        this.b.lineTo(0.0f, 0.0f);
        this.b.close();
        canvas.drawPath(this.b, this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomDividerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setColor(1447971);
        paint.setStyle(Paint.Style.FILL);
        paint.setAlpha(8);
        this.a = paint;
        this.b = new Path();
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10.6f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
