package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AvatarLiveCircleView extends View {
    public Paint a;
    public int b;
    public int c;
    public float d;
    public float e;
    public int f;
    public Paint g;

    public final void setStrokeWidth(int i) {
    }

    public final void setAlphaFraction(float f) {
        Paint paint = this.g;
        if (paint != null) {
            paint.setAlpha((int) (255 * f));
        }
    }

    public final void setFraction(float f) {
        this.e = this.d + (this.f * f);
        postInvalidate();
    }

    public final void setPaintStrokeWidth(float f) {
        Paint paint = this.a;
        if (paint != null) {
            paint.setStrokeWidth(UIUtils.dip2Px(getContext(), f));
        }
        Paint paint2 = this.g;
        if (paint2 != null) {
            paint2.setStrokeWidth(UIUtils.dip2Px(getContext(), f));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint2 = this.a;
        if (paint2 == null || (paint = this.g) == null) {
            return;
        }
        canvas.drawCircle(this.b, this.c, this.d, paint2);
        canvas.drawCircle(this.b, this.c, this.e, paint);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.AvatarLiveCircleView", "com_ss_android_ugc_aweme_profile_ui_widget_AvatarLiveCircleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = getMeasuredWidth() / 2;
        this.c = getMeasuredHeight() / 2;
        float measuredHeight = (getMeasuredHeight() / 2) - getPaddingBottom();
        this.d = measuredHeight;
        this.e = measuredHeight;
        this.f = getPaddingBottom();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarLiveCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04087b, R.attr.__res_0x7f040885});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.getDimension(1, UIUtils.dip2Px(context, 1.5f));
        typedArrayObtainStyledAttributes.recycle();
        this.a = new Paint();
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495"), Shader.TileMode.MIRROR);
        Paint paint = this.a;
        if (paint != null) {
            paint.setShader(linearGradient);
        }
        Paint paint2 = this.a;
        if (paint2 != null) {
            paint2.setAntiAlias(true);
        }
        Paint paint3 = this.a;
        if (paint3 != null) {
            paint3.setDither(true);
        }
        Paint paint4 = this.a;
        if (paint4 != null) {
            paint4.setStyle(Paint.Style.STROKE);
        }
        Paint paint5 = this.a;
        if (paint5 != null) {
            paint5.setStrokeWidth(UIUtils.dip2Px(context, 2.0f));
        }
        this.g = new Paint(this.a);
    }
}
