package com.ss.android.ugc.aweme.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LeftArrowBubbleLayout extends FrameLayout {
    public final Path a;
    public final Paint b;
    public int c;

    public final int getBubbleColor() {
        return this.c;
    }

    private final float getArrowWidthPx() {
        return TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    private final float getCornerRadiusPx() {
        return TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    public final void setBubbleColor(int i) {
        this.c = i;
        this.b.setColor(i);
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.LeftArrowBubbleLayout", "com_ss_android_ugc_aweme_view_LeftArrowBubbleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeftArrowBubbleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Path();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060c6e));
        this.b = paint;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060c6e);
        setWillNotDraw(false);
        setPadding((int) getArrowWidthPx(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.reset();
        float f = i2;
        this.a.addRoundRect(new RectF(getArrowWidthPx(), 0.0f, i, f), getCornerRadiusPx(), getCornerRadiusPx(), Path.Direction.CW);
        Path path = new Path();
        float arrowWidthPx = getArrowWidthPx() / 7.0f;
        path.moveTo(0.0f, 0.0f);
        float f2 = arrowWidthPx * 0.0f;
        float f3 = 7.0f * arrowWidthPx;
        path.cubicTo(f2, arrowWidthPx * (-2.5f), f3, arrowWidthPx * (-4.0f), f3, arrowWidthPx * (-10.0f));
        path.lineTo(f3, 10.0f * arrowWidthPx);
        path.cubicTo(f3, arrowWidthPx * 4.0f, f2, arrowWidthPx * 2.5f, 0.0f, 0.0f);
        path.close();
        path.offset(0.0f, f / 2.0f);
        this.a.addPath(path);
        Path path2 = this.a;
        path2.op(path, path2, Path.Op.UNION);
    }
}
