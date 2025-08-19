package com.ss.android.ugc.aweme.music.view;

import X.C0XNL;
import Y.AUListenerS201S0100000_16;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MusicPlayingAnimationView extends View {
    public float a;
    public float b;
    public float c;
    public final float d;
    public final Paint e;
    public final RectF f;
    public final RectF g;
    public final RectF h;
    public final ValueAnimator i;
    public final ValueAnimator j;
    public final ValueAnimator k;

    public final void LIZ() {
        this.i.start();
        this.j.start();
        this.k.start();
    }

    public final void LIZIZ() {
        this.i.cancel();
        this.j.cancel();
        this.k.cancel();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.f;
        rectF.top = this.a;
        this.g.top = this.b;
        this.h.top = this.c;
        float f = this.d;
        canvas.drawRoundRect(rectF, f, f, this.e);
        RectF rectF2 = this.g;
        float f2 = this.d;
        canvas.drawRoundRect(rectF2, f2, f2, this.e);
        RectF rectF3 = this.h;
        float f3 = this.d;
        canvas.drawRoundRect(rectF3, f3, f3, this.e);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v.MusicPlayingAnimationView", "com_ss_android_ugc_aweme_music_view_MusicPlayingAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicPlayingAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = DuxUnitExtensionKt.dp2px(10.0f);
        this.b = DuxUnitExtensionKt.dp2px(8.0f);
        this.c = DuxUnitExtensionKt.dp2px(10.0f);
        float fDp2px = DuxUnitExtensionKt.dp2px(2.0f);
        float fDp2px2 = DuxUnitExtensionKt.dp2px(13.0f);
        float f = 2;
        float f2 = fDp2px / f;
        this.d = f2;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156));
        this.e = paint;
        this.f = new RectF(fDp2px + f2, this.a, (f * fDp2px) + f2, fDp2px2);
        this.g = new RectF((3 * fDp2px) + f2, this.b, (4 * fDp2px) + f2, fDp2px2);
        this.h = new RectF((5 * fDp2px) + f2, this.c, (6 * fDp2px) + f2, fDp2px2);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(DuxUnitExtensionKt.dp2px(10.0f), DuxUnitExtensionKt.dp2px(3.0f));
        valueAnimatorOfFloat.setDuration(450L);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS201S0100000_16(this, 32));
        this.i = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(DuxUnitExtensionKt.dp2px(10.0f), DuxUnitExtensionKt.dp2px(3.0f));
        valueAnimatorOfFloat2.setDuration(450L);
        valueAnimatorOfFloat2.setRepeatMode(2);
        valueAnimatorOfFloat2.setRepeatCount(-1);
        valueAnimatorOfFloat2.setStartDelay(160L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS201S0100000_16(this, 33));
        this.j = valueAnimatorOfFloat2;
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(DuxUnitExtensionKt.dp2px(10.0f), DuxUnitExtensionKt.dp2px(3.0f));
        valueAnimatorOfFloat3.setDuration(450L);
        valueAnimatorOfFloat3.setRepeatMode(2);
        valueAnimatorOfFloat3.setRepeatCount(-1);
        valueAnimatorOfFloat3.setStartDelay(320L);
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS201S0100000_16(this, 34));
        this.k = valueAnimatorOfFloat3;
    }
}
