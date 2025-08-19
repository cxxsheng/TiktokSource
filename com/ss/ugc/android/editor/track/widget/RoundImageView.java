package com.ss.ugc.android.editor.track.widget;

import X.C0SW1;
import X.C0XNL;
import X.C726000STb;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RoundImageView extends View {
    public float a;
    public Bitmap b;
    public String c;
    public final Lazy d;
    public final Paint e;
    public final PorterDuffXfermode f;

    public final Bitmap getMBitmap() {
        return this.b;
    }

    public final float getMRound() {
        return this.a;
    }

    public final String getTimeText() {
        return this.c;
    }

    private final Paint getTextPaint() {
        return (Paint) this.d.getValue();
    }

    public final void setMBitmap(Bitmap bitmap) {
        this.b = bitmap;
    }

    public final void setMRound(float f) {
        this.a = f;
    }

    public final void setTimeText(String str) {
        this.c = str;
    }

    public RoundImageView(Context context) {
        super(context, null, 0);
        setLayerType(1, null);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(956));
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.e = paint;
        this.f = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.RoundImageView", "com_ss_ugc_android_editor_track_widget_RoundImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        float width = getWidth();
        float height = getHeight();
        float f = this.a;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, f, f, this.e);
        this.e.setXfermode(this.f);
        Bitmap bitmap = this.b;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.e);
        }
        this.e.setXfermode(null);
        canvas.restore();
        String str = this.c;
        if (str != null) {
            canvas.drawText(str, C0SW1.LIZ(4.0f), C726000STb.LIZIZ - C0SW1.LIZ(5.0f), getTextPaint());
        }
    }
}
