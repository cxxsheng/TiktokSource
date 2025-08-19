package com.ss.android.ugc.aweme.profile.ui.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.MarginLayoutParamsCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class ProfileBubbleLayout extends LinearLayout {
    public static final int o;
    public static final float p;
    public static final float q;
    public boolean a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public int f;
    public float g;
    public int h;
    public int i;
    public int j;
    public Paint k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public final Path f11918m;
    public final Path n;

    private final Path getMBubbleArrowPath() {
        return (Path) this.d.getValue();
    }

    private final Paint getMFillPaint() {
        return (Paint) this.b.getValue();
    }

    private final Path getMPath() {
        return (Path) this.c.getValue();
    }

    private final RectF getMRoundRect() {
        return (RectF) this.e.getValue();
    }

    static {
        float f;
        DisplayMetrics displayMetrics;
        if (ProfileLargeFontRefineExp.LIZ()) {
            f = 2;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 7;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        o = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
        p = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        q = TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public final void setBgColor(int i) {
        this.f = i;
    }

    public final void setBorderColor(int i) {
        this.j = i;
    }

    public final void setBubbleOrientation(int i) {
        this.h = i;
    }

    public final void setCornerRadius(float f) {
        this.l = f;
    }

    public final void setNeedArrow(boolean z) {
        this.a = z;
    }

    public final void setArrowOffset(float f) {
        int marginStart;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginStart = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
        } else {
            marginStart = 0;
        }
        this.g = f - marginStart;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.v.ProfileBubbleLayout", "com_ss_android_ugc_aweme_profile_ui_view_ProfileBubbleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setBorderWidth(int i) {
        if (i <= 0) {
            return;
        }
        this.i = i;
        if (this.k == null) {
            this.k = new Paint();
        }
        Paint paint = this.k;
        if (paint != null) {
            paint.setStyle(Paint.Style.STROKE);
        }
        Paint paint2 = this.k;
        if (paint2 != null) {
            paint2.setStrokeWidth(this.i);
        }
        Paint paint3 = this.k;
        if (paint3 != null) {
            paint3.setStrokeCap(Paint.Cap.BUTT);
        }
        Paint paint4 = this.k;
        if (paint4 != null) {
            paint4.setStrokeJoin(Paint.Join.MITER);
        }
        Paint paint5 = this.k;
        if (paint5 != null) {
            paint5.setAntiAlias(true);
        }
        Paint paint6 = this.k;
        if (paint6 != null) {
            paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        }
        Paint paint7 = this.k;
        if (paint7 != null) {
            paint7.setColor(this.j);
        }
        getMFillPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        getMFillPaint().setStrokeWidth(this.i);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float fMin;
        float fMin2;
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        getMFillPaint().setColor(this.f);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float f = this.g;
        float f2 = q;
        float f3 = o;
        float fMax = Math.max(f, f3 + f2);
        Matrix matrix = new Matrix();
        int i = this.i;
        int i2 = i / 2;
        int i3 = this.h;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        fMin = 0.0f;
                        fMin2 = 0.0f;
                    } else {
                        fMin = Math.min(fMax, (measuredWidth - f3) - f2);
                        fMin2 = measuredHeight - this.i;
                        matrix.postRotate(270.0f);
                        setPadding(0, 0, 0, i2);
                    }
                } else {
                    fMin = measuredWidth - i;
                    fMin2 = Math.min(fMax, (measuredHeight - f3) - f2);
                    matrix.postRotate(180.0f);
                    setPadding(0, 0, i2, 0);
                }
            } else {
                fMin = i;
                fMin2 = Math.min(fMax, (measuredHeight - f3) - f2);
                setPadding(i2, 0, 0, 0);
            }
        } else {
            fMin = Math.min(fMax, (measuredWidth - f3) - f2);
            fMin2 = this.i;
            matrix.postRotate(90.0f);
            setPadding(0, i2, 0, 0);
        }
        setGravity(17);
        RectF mRoundRect = getMRoundRect();
        float f4 = (r4 / 2) + f3;
        float f5 = this.i;
        mRoundRect.set(f4, f4, (measuredWidth - f3) - f5, (measuredHeight - f3) - f5);
        matrix.postTranslate(fMin, fMin2);
        getMPath().reset();
        this.f11918m.reset();
        Path path = this.f11918m;
        RectF mRoundRect2 = getMRoundRect();
        float f6 = this.l;
        path.addRoundRect(mRoundRect2, f6, f6, Path.Direction.CW);
        if (this.a) {
            this.n.reset();
            this.n.addPath(getMBubbleArrowPath(), matrix);
            this.f11918m.op(this.n, Path.Op.UNION);
        }
        getMPath().addPath(this.f11918m);
        Path mPath = getMPath();
        Paint mFillPaint = getMFillPaint();
        mFillPaint.setColor(this.f);
        canvas.drawPath(mPath, mFillPaint);
        if (this.i > 0 && (paint = this.k) != null) {
            canvas.drawPath(getMPath(), paint);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileBubbleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(448));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(449));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(447));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(450));
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2);
        this.g = 0.75f;
        this.h = 1;
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2);
        this.l = p;
        this.f11918m = new Path();
        this.n = new Path();
        getMFillPaint().setStyle(Paint.Style.FILL);
        getMFillPaint().setStrokeCap(Paint.Cap.BUTT);
        getMFillPaint().setAntiAlias(true);
        getMFillPaint().setStrokeJoin(Paint.Join.MITER);
        getMFillPaint().setColor(this.f);
        setLayerType(1, null);
        getMBubbleArrowPath().moveTo(0.0f, 0.0f);
        float f = o / 7.0f;
        float f2 = f * 0.0f;
        float f3 = f * 7.0f;
        getMBubbleArrowPath().cubicTo(f2, f * (-2.5f), f3, f * (-4.0f), f3, f * (-10.0f));
        getMBubbleArrowPath().lineTo(f3, 10.0f * f);
        getMBubbleArrowPath().cubicTo(f3, f * 4.0f, f2, f * 2.5f, f2, f2);
        getMBubbleArrowPath().close();
        setBackgroundColor(0);
    }
}
