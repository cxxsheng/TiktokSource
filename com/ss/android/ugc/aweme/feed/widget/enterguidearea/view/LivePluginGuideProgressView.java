package com.ss.android.ugc.aweme.feed.widget.enterguidearea.view;

import X.C0ODN;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LivePluginGuideProgressView extends View {
    public int a;
    public float b;
    public int c;
    public int d;
    public C0ODN e;
    public C0ODN f;
    public float g;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent17.v.LivePluginGuideProgressView", "com_ss_android_ugc_aweme_feed_widget_enterguidearea_view_LivePluginGuideProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        C0ODN c0odn = this.f;
        C0ODN c0odn2 = null;
        if (c0odn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokePaintInfo");
            c0odn = null;
        }
        RectF rectF = c0odn.LIZIZ;
        C0ODN c0odn3 = this.f;
        if (c0odn3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokePaintInfo");
            c0odn3 = null;
        }
        float f = c0odn3.LIZJ;
        C0ODN c0odn4 = this.f;
        if (c0odn4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokePaintInfo");
            c0odn4 = null;
        }
        float f2 = c0odn4.LIZJ;
        C0ODN c0odn5 = this.f;
        if (c0odn5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokePaintInfo");
            c0odn5 = null;
        }
        canvas.drawRoundRect(rectF, f, f2, c0odn5.LIZ);
        float width = getWidth() * this.g;
        canvas.save();
        RectF rectF2 = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        Path path = new Path();
        C0ODN c0odn6 = this.e;
        if (c0odn6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentPaintInfo");
            c0odn6 = null;
        }
        float f3 = c0odn6.LIZJ;
        C0ODN c0odn7 = this.e;
        if (c0odn7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentPaintInfo");
            c0odn7 = null;
        }
        path.addRoundRect(rectF2, f3, c0odn7.LIZJ, Path.Direction.CW);
        canvas.clipPath(path);
        float height = getHeight();
        C0ODN c0odn8 = this.e;
        if (c0odn8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentPaintInfo");
        } else {
            c0odn2 = c0odn8;
        }
        canvas.drawRect(0.0f, 0.0f, width, height, c0odn2.LIZ);
        canvas.restore();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePluginGuideProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -16711936;
        this.b = 10.0f;
        this.c = ViewCompat.MEASURED_STATE_MASK;
        this.d = 1308622847;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.a);
        paint.setStyle(Paint.Style.FILL);
    }

    public final void LIZ(float f, float f2) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.d);
        paint.setStyle(Paint.Style.FILL);
        float f3 = f2 / 2.0f;
        this.e = new C0ODN(paint, new RectF(0.0f, 0.0f, f, f2), f3);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(this.c);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(this.b);
        this.f = new C0ODN(paint2, new RectF(0.0f, 0.0f, f, f2), f3);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ(i, i2);
    }
}
