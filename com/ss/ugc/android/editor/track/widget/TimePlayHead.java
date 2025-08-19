package com.ss.ugc.android.editor.track.widget;

import X.C0SW1;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TimePlayHead extends View {
    public final boolean a;
    public final boolean b;
    public final int[] c;
    public final float[] d;
    public final Paint e;
    public final Paint f;
    public final Paint g;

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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.TimePlayHead", "com_ss_ugc_android_editor_track_widget_TimePlayHead_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.b) {
            RectF rectF = new RectF(new Rect(0, 0, getWidth(), getHeight()));
            this.g.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, this.c, this.d, Shader.TileMode.MIRROR));
            canvas.drawRect(rectF, this.g);
        }
        float width = getWidth() / 2.0f;
        float f = 2;
        float strokeWidth = this.e.getStrokeWidth() / f;
        float strokeWidth2 = this.f.getStrokeWidth() / f;
        if (this.a) {
            canvas.drawLine(width, strokeWidth, width, getHeight() - strokeWidth, this.e);
        }
        canvas.drawLine(width, strokeWidth2, width, getHeight() - strokeWidth2, this.f);
    }

    public TimePlayHead(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
        int[] iArr = new int[3];
        this.c = iArr;
        float[] fArr = new float[3];
        this.d = fArr;
        C0SW1.LIZ(4.0f);
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint();
        this.f = paint2;
        Paint paint3 = new Paint();
        this.g = paint3;
        paint.setStrokeWidth(C0SW1.LIZ(40.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        paint2.setStrokeWidth(C0SW1.LIZ(2.0f));
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-1);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setAntiAlias(true);
        if (context != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040948, R.attr.__res_0x7f040949}, 0, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                this.a = typedArrayObtainStyledAttributes.getBoolean(0, true);
                boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
                this.b = z;
                if (z) {
                    iArr[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000");
                    iArr[1] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F000000");
                    iArr[2] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000");
                    fArr[0] = 0.0f;
                    fArr[1] = 0.5f;
                    fArr[2] = 1.0f;
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }
}
