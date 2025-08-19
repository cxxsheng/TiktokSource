package com.ss.android.ugc.aweme.editSticker.interact.view;

import X.C0SXG;
import X.C0XNL;
import X.C1157620g7Z;
import X.C726660SVp;
import X.InterfaceC730060Sdd;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public class DefaultBorderLineView extends FrameLayout implements C0SXG {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final int a;
    public RectF b;
    public final int c;
    public final Paint d;
    public final DashPathEffect e;
    public final float f;
    public final float g;
    public float h;
    public RectF i;
    public final Vibrator j;
    public int k;
    public final C1157620g7Z l;

    /* renamed from: m, reason: collision with root package name */
    public int f9669m;
    public int n;
    public int o;
    public int p;
    public boolean q;

    @Override // X.C0SXG
    public View getContentView() {
        return this;
    }

    public final int getBottomPaintColor() {
        return this.p;
    }

    public final float getDeltaX() {
        return this.h;
    }

    public boolean getEnableFakeFeedView() {
        return this.q;
    }

    public final int getLeftPaintColor() {
        return this.f9669m;
    }

    public final RectF getMBorderRect() {
        return this.b;
    }

    public final float getMDeltaX() {
        return this.h;
    }

    public final int getRightPaintColor() {
        return this.o;
    }

    public final int getTopPaintColor() {
        return this.n;
    }

    public final RectF getViewRect() {
        return this.i;
    }

    public final InterfaceC730060Sdd getMFakeFeedView() {
        return (InterfaceC730060Sdd) this.l.getValue(this, r[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(DefaultBorderLineView.class, "mFakeFeedView", "getMFakeFeedView()Lcom/ss/android/ugc/aweme/editSticker/view/IFakeFeedView;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        r = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final void LJIJI() {
        Vibrator vibrator = this.j;
        if (vibrator != null) {
            try {
                vibrator.vibrate(30L);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.edi1.int3.v.def44", "vir1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    private final float getLeftViewXMargin() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (UIUtils.isRTL(context)) {
            return this.c;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return UIUtils.dip2Px(context2, 8.0f);
    }

    private final float getRightViewXMargin() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (UIUtils.isRTL(context)) {
            float width = getWidth();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            return width - UIUtils.dip2Px(context2, 8.0f);
        }
        return getWidth() - this.c;
    }

    public void LIZIZ() {
        LJIIL(this, false);
        LJIIIIZZ(this, false);
        LJIILLIIL(this, false);
        LJIILJJIL(this, false);
        LJIIJJI(false);
        LJIJ(false);
        LJIIIZ(false);
        LJIIZILJ(false);
        LJIILIIL(false);
        LJIILL(false);
        InterfaceC730060Sdd mFakeFeedView = getMFakeFeedView();
        if (mFakeFeedView != null) {
            mFakeFeedView.LIZ(false);
        }
        InterfaceC730060Sdd mFakeFeedView2 = getMFakeFeedView();
        if (mFakeFeedView2 != null) {
            mFakeFeedView2.LIZIZ(false);
        }
    }

    public final void LJFF() {
        LIZIZ();
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        if (getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        }
        this.b = new RectF(getLeftViewXMargin(), this.g, getRightViewXMargin(), getHeight() - this.f);
    }

    public final void setBottomPaintColor(int i) {
        this.p = i;
    }

    public final void setDeltaX(float f) {
        this.h = f;
    }

    @Override // X.C0SXG
    public void setEnableFakeFeedView(boolean z) {
        this.q = z;
    }

    public final void setLeftPaintColor(int i) {
        this.f9669m = i;
    }

    public final void setMBorderRect(RectF rectF) {
        this.b = rectF;
    }

    public final void setMDeltaX(float f) {
        this.h = f;
    }

    public final void setRightPaintColor(int i) {
        this.o = i;
    }

    public final void setTopPaintColor(int i) {
        this.n = i;
    }

    public final void setViewRect(RectF rectF) {
        this.i = rectF;
    }

    public final void setMFakeFeedView(InterfaceC730060Sdd interfaceC730060Sdd) {
        this.l.setValue(this, r[0], interfaceC730060Sdd);
    }

    public final void LJIIIZ(boolean z) {
        int i;
        if (z) {
            if ((this.k & 8) != 8) {
                LJIJI();
            }
            i = this.k | 8;
        } else {
            i = this.k & (-9);
        }
        this.k = i;
        postInvalidate();
    }

    public final void LJIIJJI(boolean z) {
        int i;
        if (z) {
            i = this.k | 32;
        } else {
            i = this.k & (-33);
        }
        this.k = i;
        postInvalidate();
    }

    public final void LJIILIIL(boolean z) {
        int i;
        if (z) {
            if ((this.k & 2) != 2) {
                LJIJI();
            }
            i = this.k | 2;
        } else {
            i = this.k & (-3);
        }
        this.k = i;
        postInvalidate();
    }

    public final void LJIILL(boolean z) {
        int i;
        if (z) {
            if ((this.k & 1) != 1) {
                LJIJI();
            }
            i = this.k | 1;
        } else {
            i = this.k & (-2);
        }
        this.k = i;
        postInvalidate();
    }

    public final void LJIIZILJ(boolean z) {
        int i;
        if (z) {
            if ((this.k & 4) != 4) {
                LJIJI();
            }
            i = this.k | 4;
        } else {
            i = this.k & (-5);
        }
        this.k = i;
        postInvalidate();
    }

    public final void LJIJ(boolean z) {
        int i;
        if (z) {
            i = this.k | 16;
        } else {
            i = this.k & (-17);
        }
        this.k = i;
        postInvalidate();
    }

    @Override // X.C0SXG
    public final float LIZ(float f) {
        if (Math.abs(f - 0.0f) < 1.0f) {
            return 0.0f;
        }
        if (Math.abs(Math.abs(f) - 90.0f) < 1.0f) {
            return 90.0f;
        }
        if (Math.abs(f - 45.0f) < 1.0f) {
            return 45.0f;
        }
        if (Math.abs(f - (-45.0f)) < 1.0f) {
            return -45.0f;
        }
        return f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.int3.v.def44", "com_ss_android_ugc_aweme_editSticker_interact_view_DefaultBorderLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        RectF rectF;
        RectF rectF2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.d.setPathEffect(null);
        if ((this.k & 256) == 256) {
            this.d.setColor(this.f9669m);
            canvas.drawLine(getLeftViewXMargin(), 0.0f, getLeftViewXMargin(), getHeight(), this.d);
        }
        if ((this.k & 128) == 128) {
            this.d.setColor(this.o);
            canvas.drawLine(getRightViewXMargin(), 0.0f, getRightViewXMargin(), getHeight(), this.d);
        }
        if ((this.k & 64) == 64) {
            this.d.setColor(this.p);
            canvas.drawLine(0.0f, getHeight() - this.f, getWidth(), getHeight() - this.f, this.d);
        }
        if ((this.k & 512) == 512) {
            this.d.setColor(this.n);
            canvas.drawLine(0.0f, this.g, getWidth(), this.g, this.d);
        }
        this.d.setColor(this.a);
        if ((this.k & 32) == 32) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.drawLine(0.0f, getHeight() / 2.0f, getWidth(), getHeight() / 2.0f, this.d);
        }
        if ((this.k & 16) == 16) {
            canvas.drawLine(getWidth() / 2.0f, 0.0f, getWidth() / 2.0f, getHeight(), this.d);
        }
        this.d.setPathEffect(this.e);
        if ((this.k & 8) == 8 && (rectF2 = this.i) != null) {
            Intrinsics.checkNotNull(rectF2);
            float fCenterY = rectF2.centerY();
            float width = getWidth();
            RectF rectF3 = this.i;
            Intrinsics.checkNotNull(rectF3);
            canvas.drawLine(0.0f, fCenterY, width, rectF3.centerY(), this.d);
        }
        if ((this.k & 4) == 4 && (rectF = this.i) != null) {
            Intrinsics.checkNotNull(rectF);
            float fCenterX = rectF.centerX();
            RectF rectF4 = this.i;
            Intrinsics.checkNotNull(rectF4);
            canvas.drawLine(fCenterX, 0.0f, rectF4.centerX(), getHeight(), this.d);
        }
        if ((this.k & 2) == 2 && this.i != null) {
            float height = getHeight();
            float height2 = getHeight();
            RectF rectF5 = this.i;
            Intrinsics.checkNotNull(rectF5);
            float fCenterY2 = height2 - rectF5.centerY();
            RectF rectF6 = this.i;
            Intrinsics.checkNotNull(rectF6);
            float fCenterX2 = height - (fCenterY2 + rectF6.centerX());
            RectF rectF7 = this.i;
            Intrinsics.checkNotNull(rectF7);
            float fCenterX3 = rectF7.centerX();
            float height3 = getHeight();
            RectF rectF8 = this.i;
            Intrinsics.checkNotNull(rectF8);
            canvas.drawLine(0.0f, fCenterX2, fCenterX3 + (height3 - rectF8.centerY()), getHeight(), this.d);
        }
        if ((this.k & 1) == 1 && this.i != null) {
            float width2 = getWidth();
            float height4 = getHeight();
            float width3 = getWidth();
            RectF rectF9 = this.i;
            Intrinsics.checkNotNull(rectF9);
            float fCenterX4 = width3 - rectF9.centerX();
            float height5 = getHeight();
            RectF rectF10 = this.i;
            Intrinsics.checkNotNull(rectF10);
            float fCenterY3 = height4 - (fCenterX4 + (height5 - rectF10.centerY()));
            float width4 = getWidth();
            float width5 = getWidth();
            RectF rectF11 = this.i;
            Intrinsics.checkNotNull(rectF11);
            float fCenterX5 = width5 - rectF11.centerX();
            float height6 = getHeight();
            RectF rectF12 = this.i;
            Intrinsics.checkNotNull(rectF12);
            canvas.drawLine(width2, fCenterY3, width4 - (fCenterX5 + (height6 - rectF12.centerY())), getHeight(), this.d);
        }
    }

    public static void LJIIIIZZ(DefaultBorderLineView defaultBorderLineView, boolean z) {
        int i;
        if (z) {
            if ((defaultBorderLineView.k & 64) != 64) {
                defaultBorderLineView.LJIJI();
            }
            i = defaultBorderLineView.k | 64;
        } else {
            i = defaultBorderLineView.k & (-65);
        }
        defaultBorderLineView.k = i;
        defaultBorderLineView.postInvalidate();
    }

    public static void LJIIL(DefaultBorderLineView defaultBorderLineView, boolean z) {
        int i;
        if (z) {
            if ((defaultBorderLineView.k & 256) != 256) {
                defaultBorderLineView.LJIJI();
            }
            i = defaultBorderLineView.k | 256;
        } else {
            i = defaultBorderLineView.k & (-257);
        }
        defaultBorderLineView.k = i;
        defaultBorderLineView.postInvalidate();
    }

    public static void LJIILJJIL(DefaultBorderLineView defaultBorderLineView, boolean z) {
        int i;
        if (z) {
            if ((defaultBorderLineView.k & 128) != 128) {
                defaultBorderLineView.LJIJI();
            }
            i = defaultBorderLineView.k | 128;
        } else {
            i = defaultBorderLineView.k & (-129);
        }
        defaultBorderLineView.k = i;
        defaultBorderLineView.postInvalidate();
    }

    public static void LJIILLIIL(DefaultBorderLineView defaultBorderLineView, boolean z) {
        int i;
        if (z) {
            if ((defaultBorderLineView.k & 512) != 512) {
                defaultBorderLineView.LJIJI();
            }
            i = defaultBorderLineView.k | 512;
        } else {
            i = defaultBorderLineView.k & (-513);
        }
        defaultBorderLineView.k = i;
        defaultBorderLineView.postInvalidate();
    }

    public final boolean LIZLLL(PointF[] pointFArr, float f) {
        if (pointFArr == null) {
            return true;
        }
        RectF rectFLIZJ = C726660SVp.LIZJ(pointFArr);
        if (rectFLIZJ.isEmpty()) {
            return true;
        }
        rectFLIZJ.offset(this.h, 0.0f);
        if (this.b == null) {
            return true;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(f, rectFLIZJ.centerX(), rectFLIZJ.centerY());
        matrix.mapRect(rectFLIZJ);
        RectF rectF = this.b;
        Intrinsics.checkNotNull(rectF);
        return rectF.contains(rectFLIZJ);
    }

    public final boolean LJ(PointF[] pointFArr, float f) {
        if (pointFArr == null) {
            return true;
        }
        RectF rectFLIZJ = C726660SVp.LIZJ(pointFArr);
        if (rectFLIZJ.isEmpty()) {
            return true;
        }
        rectFLIZJ.offset(this.h, 0.0f);
        if (this.b == null || f < 1.0f) {
            return true;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(f, f, rectFLIZJ.centerX(), rectFLIZJ.centerY());
        matrix.mapRect(rectFLIZJ);
        RectF rectF = this.b;
        Intrinsics.checkNotNull(rectF);
        return rectF.contains(rectFLIZJ);
    }

    public final boolean LJI(PointF[] pointFArr, float f, float f2) {
        if (pointFArr == null) {
            return true;
        }
        RectF rectFLIZJ = C726660SVp.LIZJ(pointFArr);
        if (rectFLIZJ.isEmpty()) {
            return true;
        }
        rectFLIZJ.offset(this.h + f, f2);
        RectF rectF = this.b;
        if (rectF == null) {
            return true;
        }
        Intrinsics.checkNotNull(rectF);
        return rectF.contains(rectFLIZJ);
    }

    public final PointF LIZJ(PointF[] pointFArr, float f, float f2) {
        if (pointFArr == null) {
            return new PointF(0.0f, 0.0f);
        }
        RectF rectFLIZJ = C726660SVp.LIZJ(pointFArr);
        rectFLIZJ.offset(this.h, 0.0f);
        PointF pointF = new PointF();
        pointF.x = 0.0f;
        pointF.y = 0.0f;
        float f3 = rectFLIZJ.right;
        RectF rectF = this.b;
        Intrinsics.checkNotNull(rectF);
        if (f3 - rectF.right > 0.0f) {
            RectF rectF2 = this.b;
            Intrinsics.checkNotNull(rectF2);
            pointF.x = rectF2.right - rectFLIZJ.right;
        }
        float f4 = rectFLIZJ.left;
        RectF rectF3 = this.b;
        Intrinsics.checkNotNull(rectF3);
        if (f4 - rectF3.left < 0.0f) {
            RectF rectF4 = this.b;
            Intrinsics.checkNotNull(rectF4);
            pointF.x = rectF4.left - rectFLIZJ.left;
        }
        float f5 = rectFLIZJ.bottom;
        RectF rectF5 = this.b;
        Intrinsics.checkNotNull(rectF5);
        if (f5 - rectF5.bottom > 0.0f) {
            RectF rectF6 = this.b;
            Intrinsics.checkNotNull(rectF6);
            pointF.y = rectF6.bottom - rectFLIZJ.bottom;
        }
        return pointF;
    }

    public PointF LJIIJ(PointF[] pointFArr, float f, float f2, boolean z) {
        if (pointFArr == null) {
            return new PointF(0.0f, 0.0f);
        }
        RectF rectFLIZJ = C726660SVp.LIZJ(pointFArr);
        rectFLIZJ.offset(this.h, 0.0f);
        PointF pointF = new PointF();
        pointF.x = f;
        pointF.y = f2;
        float f3 = 2;
        if (Math.abs(((Math.abs(rectFLIZJ.bottom - rectFLIZJ.top) / f3) + rectFLIZJ.top) - (getHeight() / 2.0f)) < 1.0f) {
            float f4 = rectFLIZJ.bottom;
            float f5 = rectFLIZJ.top;
            pointF.y = (getHeight() / 2.0f) - (((f4 - f5) / f3) + f5);
        }
        if (Math.abs(((Math.abs(rectFLIZJ.right - rectFLIZJ.left) / f3) + rectFLIZJ.left) - (getWidth() / 2.0f)) < 1.0f) {
            float f6 = rectFLIZJ.right;
            float f7 = rectFLIZJ.left;
            pointF.x = (getWidth() / 2.0f) - (((f6 - f7) / f3) + f7);
        }
        return pointF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultBorderLineView(Context context, AttributeSet attributeSet, float f, Float f2) {
        float fFloatValue;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -16717825;
        Paint paint = new Paint();
        this.d = paint;
        this.i = new RectF();
        this.l = new C1157620g7Z(new ALambdaS542S0200000_17(context, this, 3));
        this.f9669m = -16717825;
        this.n = -16717825;
        this.o = -16717825;
        this.p = -16717825;
        int iDip2Px = (int) UIUtils.dip2Px(context, 1.5f);
        this.c = (int) UIUtils.dip2Px(context, 56.0f);
        paint.setColor(-16717825);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(iDip2Px);
        setWillNotDraw(false);
        if (f2 != null) {
            fFloatValue = f2.floatValue();
        } else {
            fFloatValue = 201.0f;
        }
        this.f = UIUtils.dip2Px(context, fFloatValue);
        this.g = UIUtils.dip2Px(context, 86.0f) + f;
        this.e = new DashPathEffect(new float[]{UIUtils.dip2Px(context, 2.0f), UIUtils.dip2Px(context, 1.0f)}, 0.0f);
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.j = (Vibrator) systemService;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Szu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJFF();
            }
        });
        this.q = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int LJII(android.graphics.PointF[] r11, boolean r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.editSticker.interact.view.DefaultBorderLineView.LJII(android.graphics.PointF[], boolean, boolean, boolean):int");
    }
}
