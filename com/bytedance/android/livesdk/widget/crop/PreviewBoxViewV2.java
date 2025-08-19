package com.bytedance.android.livesdk.widget.crop;

import X.C0XNL;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.widget.crop.PreviewBoxViewV2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class PreviewBoxViewV2 extends FrameLayout {
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public ValueAnimator f;
    public int g;
    public final float h;
    public RectF i;
    public RectF j;
    public RectF k;
    public RectF l;

    /* renamed from: m, reason: collision with root package name */
    public ConstraintLayout f6955m;
    public float n;
    public final float o;
    public int p;

    public Rect getPreviewRect() {
        Rect rect = new Rect();
        RectF rectF = this.j;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        return rect;
    }

    public Rect getVisibleRect() {
        Rect rect = new Rect();
        RectF rectF = this.i;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        return rect;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public void setTopOffset(int i) {
        this.p = i;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.PreviewBoxViewV2", "com_bytedance_android_livesdk_widget_crop_PreviewBoxViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.i == null) {
            return;
        }
        this.a.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0f0f0f") + (((int) (this.n * 255.0f)) << 24));
        canvas.drawRect(0.0f, 0.0f, getWidth(), this.i.top, this.a);
        RectF rectF = this.i;
        canvas.drawRect(0.0f, rectF.top, rectF.left, rectF.bottom, this.a);
        RectF rectF2 = this.i;
        canvas.drawRect(rectF2.right, rectF2.top, getWidth(), this.i.bottom, this.a);
        canvas.drawRect(0.0f, this.i.bottom, getWidth(), getHeight(), this.a);
        canvas.drawRect(this.i, this.b);
        canvas.drawRect(this.k, this.c);
        canvas.drawRect(this.l, this.c);
    }

    public PreviewBoxViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = 0.5625f;
        this.o = 0.85f;
        this.p = -1;
        this.f6955m = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d37e2, this, true), R.id.fj_);
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.g = (int) UIUtils.dip2Px(context, 20.0f);
        this.p = (int) UIUtils.dip2Px(context, 50.0f);
        this.n = 0.5f;
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.b.setAntiAlias(true);
        this.b.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white));
        this.b.setStrokeWidth(UIUtils.dip2Px(context, 2.0f));
        Paint paint3 = new Paint();
        this.d = paint3;
        paint3.setAntiAlias(true);
        this.d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint();
        this.c = paint4;
        paint4.setAntiAlias(true);
        this.c.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0f0f0f") + 2130706432);
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int width = (int) ((getWidth() - (this.g * 2)) / this.h);
        int iMax = this.p;
        if (iMax < 0) {
            iMax = Math.max(0, (getHeight() - width) / 2);
        }
        this.i = new RectF(this.g, iMax, r0 + r7, iMax + width);
        Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        if (this.j == null) {
            this.j = new RectF();
        }
        float f = point.x;
        float f2 = point.y;
        RectF rectF = this.i;
        float f3 = rectF.bottom;
        float f4 = rectF.top;
        RectF rectF2 = this.j;
        rectF2.bottom = f3;
        rectF2.top = f4;
        float f5 = ((f3 - f4) / f2) * f;
        float f6 = (f - f5) / 2.0f;
        rectF2.left = f6;
        rectF2.right = f6 + f5;
        RectF rectF3 = this.i;
        this.k = new RectF(rectF3.left, rectF3.top, this.j.left, rectF3.bottom);
        float f7 = this.j.right;
        RectF rectF4 = this.i;
        this.l = new RectF(f7, rectF4.top, rectF4.right, rectF4.bottom);
        TimonTransmit.android_view_View_post(this.f6955m, new Runnable() { // from class: X.0O5P
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.a.f6955m.getLayoutParams();
                PreviewBoxViewV2 previewBoxViewV2 = this.a;
                RectF rectF5 = previewBoxViewV2.j;
                layoutParams.leftMargin = (int) rectF5.left;
                layoutParams.topMargin = (int) rectF5.top;
                float width2 = previewBoxViewV2.getWidth();
                PreviewBoxViewV2 previewBoxViewV22 = this.a;
                layoutParams.rightMargin = (int) (width2 - previewBoxViewV22.j.right);
                float height = previewBoxViewV22.getHeight();
                PreviewBoxViewV2 previewBoxViewV23 = this.a;
                RectF rectF6 = previewBoxViewV23.j;
                float f8 = rectF6.bottom;
                layoutParams.bottomMargin = (int) (height - f8);
                int i5 = (int) (rectF6.right - rectF6.left);
                layoutParams.width = i5;
                layoutParams.height = (int) (f8 - rectF6.top);
                previewBoxViewV23.f6955m.setMinWidth(i5);
                this.a.f6955m.setMinHeight(layoutParams.height);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.f6955m, layoutParams);
            }
        });
    }
}
