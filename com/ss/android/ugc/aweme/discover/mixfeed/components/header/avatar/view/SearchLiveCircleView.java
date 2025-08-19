package com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.view;

import X.C0XNL;
import android.content.Context;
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
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SearchLiveCircleView extends View {
    public Paint a;
    public Paint b;
    public float c;
    public float d;
    public float e;
    public float f;
    public final float g;
    public final boolean h;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint2 = this.a;
        if (paint2 != null) {
            canvas.drawCircle(this.c, this.d, this.e, paint2);
        }
        if (this.h && (paint = this.b) != null) {
            canvas.drawCircle(this.c, this.d, this.f, paint);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.com7.he.ava.v.sea346", "com_ss_android_ugc_aweme_discover_mixfeed_components_header_avatar_view_SearchLiveCircleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setFraction(float f) {
        float f2 = 1;
        float f3 = f / 0.5f;
        this.f = ((this.g * f3) + f2) * this.e;
        if (Math.abs(r0 - r1) < 0.5d) {
            return;
        }
        float f4 = (f2 - f3) * 255;
        Paint paint = this.b;
        if (paint != null) {
            paint.setAlpha((int) f4);
        }
        postInvalidate();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = getMeasuredWidth() / 2.0f;
        this.d = getMeasuredHeight() / 2.0f;
        float measuredHeight = (getMeasuredHeight() / 2.0f) - getPaddingBottom();
        this.e = measuredHeight;
        this.f = measuredHeight;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLiveCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = 0.15f;
        this.h = true;
        this.a = new Paint();
        try {
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"), Shader.TileMode.MIRROR);
            Paint paint = this.a;
            if (paint != null) {
                paint.setShader(linearGradient);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.com7.he.ava.v.sea346", "in", "java/lang/Exception", ProfileManager.VERSION);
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
            paint5.setStrokeWidth(UIUtils.dip2Px(context, 1.0f));
        }
        this.b = new Paint(this.a);
    }
}
