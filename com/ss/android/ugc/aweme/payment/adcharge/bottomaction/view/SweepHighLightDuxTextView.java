package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SweepHighLightDuxTextView extends DuxTextView {
    public final Lazy i;
    public final Paint j;
    public final Lazy k;
    public final Matrix l;

    /* renamed from: m, reason: collision with root package name */
    public Path f11520m;
    public boolean n;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final LinearGradient getGradientShader() {
        return (LinearGradient) this.k.getValue();
    }

    private final Bitmap getSweepHighLightResource() {
        return (Bitmap) this.i.getValue();
    }

    public final void setGradientOffset(float f) {
        this.l.setTranslate(f, 0.0f);
        getGradientShader().setLocalMatrix(this.l);
        if (this.n) {
            invalidate();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.translate(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        if (this.n) {
            getGradientShader();
            canvas.save();
            canvas.clipPath(this.f11520m);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.j);
            canvas.restore();
        }
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.v.SweepHighLightDuxTextView", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_view_SweepHighLightDuxTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SweepHighLightDuxTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SweepHighLightDuxTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 368));
        this.j = new Paint(1);
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(747));
        this.l = new Matrix();
        this.f11520m = new Path();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != 0 && i2 != 0) {
            this.j.setShader(getGradientShader());
            this.l.setRotate(-30.0f);
            setGradientOffset(-TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            Path path = new Path();
            float f = 8;
            path.addRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), Path.Direction.CW);
            this.f11520m = path;
        }
    }
}
