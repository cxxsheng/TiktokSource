package com.ss.android.ugc.aweme.im.plane.guide;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ImPlaneHomepageGuideMaskView extends ConstraintLayout {
    public final int a;
    public final PorterDuffXfermode b;
    public View c;
    public final Paint d;

    public final void setHighlightAnchorView(View view) {
        this.c = view;
        postInvalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.plane.gu.ImPlaneHomepageGuideMaskView", "com_ss_android_ugc_aweme_im_plane_guide_ImPlaneHomepageGuideMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.d.setColor(this.a);
        canvas.drawRect(getLeft(), getTop(), getRight(), getBottom(), this.d);
        this.d.setColor(-1);
        this.d.setXfermode(this.b);
        View view = this.c;
        if (view != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            int width = view.getWidth();
            int height = view.getHeight();
            new RectF(i, i2, i + width, i2 + height);
            int i3 = width / 2;
            int i4 = height / 2;
            canvas.drawCircle(i + i3, i2 + i4, (float) Math.sqrt((i3 * i3) + (i4 * i4)), this.d);
        }
        this.d.setXfermode(null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImPlaneHomepageGuideMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImPlaneHomepageGuideMaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF000000");
        this.b = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        setLayerType(1, null);
        this.d = paint;
        setWillNotDraw(false);
    }
}
