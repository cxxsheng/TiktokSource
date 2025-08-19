package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import X.C04G0;
import X.C0XNL;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VoiceCloneRecordBtnView extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public float d;
    public float e;
    public float f;
    public float g;
    public final float h;
    public final float i;
    public final Bitmap j;
    public final Path k;
    public ValueAnimator l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13605m;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.voi4.VoiceCloneRecordBtnView", "com_ss_android_ugc_aweme_tools_infini_voiceclone_VoiceCloneRecordBtnView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.k.reset();
        if (!this.f13605m) {
            canvas.drawCircle(this.e, this.f, this.g, this.b);
        }
        float f = 2;
        canvas.drawCircle(this.e, this.f, this.g - (C04G0.LIZ(4.0f) / f), this.a);
        float f2 = this.g;
        float f3 = 1 - this.d;
        float f4 = f2 - ((f2 - this.i) * f3);
        float f5 = f2 * f;
        float f6 = f5 - (f3 * (f5 - this.h));
        float f7 = this.e;
        float f8 = f6 / f;
        float f9 = this.f;
        this.k.addRoundRect(f7 - f8, f9 - f8, f7 + f8, f9 + f8, f4, f4, Path.Direction.CW);
        canvas.drawPath(this.k, this.b);
        Bitmap bitmap = this.j;
        if (bitmap != null) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, bitmap.getWidth() / 3, bitmap.getHeight() / 3, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            float f10 = this.e - (r2 / 2);
            float f11 = this.f - (r6 / 2);
            if (!this.f13605m) {
                this.c.setAlpha(255);
                this.f13605m = true ^ this.f13605m;
            }
            canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, f10, f11, this.c);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceCloneRecordBtnView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        this.c = new Paint();
        this.d = 1.0f;
        this.h = C04G0.LIZ(24.0f);
        this.i = C04G0.LIZ(4.0f);
        this.k = new Path();
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06112d));
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06112d));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(C04G0.LIZ(4.0f));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 264));
        this.l = valueAnimatorOfFloat;
        this.j = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f08320e);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        float f = i / 2.0f;
        this.e = f;
        this.f = i2 / 2.0f;
        this.g = f;
    }
}
