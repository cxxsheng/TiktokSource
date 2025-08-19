package com.ss.android.ugc.aweme.im.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class AudioBubbleView extends View {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f10905m = 0;
    public final float a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public float f;
    public int g;
    public final Path h;
    public final Path i;
    public int j;
    public final Lazy k;
    public final Lazy l;

    public final int getArrowPadding() {
        return this.j;
    }

    private final Matrix getBubbleArrowMatrix() {
        return (Matrix) this.l.getValue();
    }

    private final Path getBubbleArrowPath() {
        return (Path) this.d.getValue();
    }

    private final boolean getEnableASRViewMemoryOpt() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    private final Paint getFillPaint() {
        return (Paint) this.b.getValue();
    }

    private final Path getPath() {
        return (Path) this.c.getValue();
    }

    private final RectF getRoundRect() {
        return (RectF) this.e.getValue();
    }

    public final void setArrowPadding(int i) {
        this.j = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.AudioBubbleView", "com_ss_android_ugc_aweme_im_widget_AudioBubbleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Matrix matrix;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        float f = this.f;
        float f2 = DuxPopoverLayout.E;
        float fMax = Math.max(f, DuxPopoverLayout.C + f2);
        if (getEnableASRViewMemoryOpt()) {
            getBubbleArrowMatrix().reset();
            matrix = getBubbleArrowMatrix();
        } else {
            matrix = new Matrix();
        }
        float fMin = Math.min(fMax, (width - this.j) - f2);
        matrix.postRotate(270.0f);
        RectF roundRect = getRoundRect();
        float f3 = this.j;
        roundRect.set(f3, f3, width - f3, height - f3);
        matrix.postTranslate(fMin, height);
        getPath().reset();
        this.h.reset();
        Path path = this.h;
        RectF roundRect2 = getRoundRect();
        float f4 = this.a;
        path.addRoundRect(roundRect2, f4, f4, Path.Direction.CW);
        this.i.reset();
        this.i.addPath(getBubbleArrowPath(), matrix);
        this.h.op(this.i, Path.Op.UNION);
        getPath().addPath(this.h);
        Path path2 = getPath();
        Paint fillPaint = getFillPaint();
        fillPaint.setColor(this.g);
        canvas.drawPath(path2, fillPaint);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioBubbleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(417));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(418));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(415));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(419));
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060ec1);
        this.h = new Path();
        this.i = new Path();
        this.j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(416));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(414));
        getFillPaint().setStyle(Paint.Style.FILL);
        getFillPaint().setStrokeCap(Paint.Cap.BUTT);
        getFillPaint().setAntiAlias(true);
        getFillPaint().setStrokeJoin(Paint.Join.MITER);
        if (!getEnableASRViewMemoryOpt()) {
            setLayerType(1, null);
        }
        getBubbleArrowPath().moveTo(0.0f, 0.0f);
        float f = this.j / 7.0f;
        float f2 = f * 0.0f;
        float f3 = f * 7.0f;
        getBubbleArrowPath().cubicTo(f2, f * (-2.5f), f3, f * (-4.0f), f3, f * (-10.0f));
        getBubbleArrowPath().lineTo(f3, 10.0f * f);
        getBubbleArrowPath().cubicTo(f3, f * 4.0f, f2, f * 2.5f, f2, f2);
        getBubbleArrowPath().close();
    }
}
