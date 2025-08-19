package com.ss.android.ugc.aweme.im.sdk.chat.view;

import X.C0XNL;
import X.C1720520ulT;
import X.C1865790yXm;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import defpackage.v2;

/* loaded from: classes7.dex */
public class IMBubbleLayout extends FrameLayout {
    public static final int s = UnitUtils.dp2px(12.0d);
    public Paint a;
    public Paint b;
    public boolean c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f10662m;
    public final int n;
    public int o;
    public RectF p;
    public int q;
    public int r;

    public void LIZJ(Canvas canvas) {
    }

    public void LJFF() {
        Paint paint = new Paint();
        this.a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.a.setAntiAlias(true);
        this.a.setColor(this.q);
        if (!C1865790yXm.LJIILJJIL()) {
            this.a.setShadowLayer(this.g, 0.0f, 0.0f, 1065912456);
        }
    }

    public void LJI() {
        float f;
        if (this.b != null) {
            if (!C1865790yXm.LJIILJJIL()) {
                if (this.c) {
                    f = this.g + 0.5f;
                } else {
                    f = -(this.g + 0.5f);
                }
                this.b.setShadowLayer((this.g + 0.5f) / 2.0f, 0.0f, f / 2.0f, 1065912456);
                return;
            }
            this.b.setShadowLayer(0.0f, 0.0f, 0.0f, -7829368);
        }
    }

    public void setExpectArrowX(int i) {
        this.o = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        LIZJ(canvas);
        LIZIZ(canvas);
        LIZ(canvas);
    }

    public void LJ(Context context) {
        int i;
        if (C1720520ulT.LIZJ) {
            i = R.color.__res_0x7f060ff2;
        } else if (C1865790yXm.LJIILJJIL()) {
            i = R.color.__res_0x7f060ff0;
        } else {
            i = R.color.__res_0x7f060ff1;
        }
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
    }

    public void LIZIZ(Canvas canvas) {
        this.p.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
        RectF rectF = this.p;
        int i = this.r;
        canvas.drawRoundRect(rectF, i, i, this.a);
    }

    public void isArrowInBottomAndCalculatePadding(boolean z) {
        int i;
        int i2;
        int i3;
        this.c = z;
        int i4 = this.d;
        if (z) {
            i = this.g;
            i2 = this.f + this.g;
        } else {
            i = this.f + this.g;
            i2 = this.g;
        }
        setPadding(i4, i, i4, i2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (this.c) {
                i3 = 80;
            } else {
                i3 = 48;
            }
            layoutParams2.gravity = i3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.IMBubbleLayout", "com_ss_android_ugc_aweme_im_sdk_chat_view_IMBubbleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZ(Canvas canvas) {
        boolean z;
        int paddingTop;
        float f;
        int measuredWidth = getMeasuredWidth() / 2;
        int i = this.o;
        if (i != -1) {
            measuredWidth = i;
        }
        int i2 = this.e;
        int measuredWidth2 = measuredWidth - (i2 / 2);
        boolean z2 = true;
        if (i2 + measuredWidth2 > (getMeasuredWidth() - getPaddingRight()) - this.r) {
            z = true;
        } else {
            z = false;
        }
        if (measuredWidth2 >= getPaddingLeft() + this.r) {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                measuredWidth2 = getPaddingLeft() + this.r;
            }
        } else {
            measuredWidth2 = ((getMeasuredWidth() - getPaddingRight()) - this.r) - this.e;
        }
        if (measuredWidth2 < 0) {
            return;
        }
        if (this.c) {
            paddingTop = getMeasuredHeight() - getPaddingBottom();
        } else {
            paddingTop = getPaddingTop();
        }
        float f2 = paddingTop;
        if (this.c) {
            f = this.i + f2;
        } else {
            f = f2 - this.i;
        }
        float f3 = this.h + measuredWidth2;
        float f4 = this.j + measuredWidth2;
        float f5 = this.k + measuredWidth2;
        float f6 = this.l + measuredWidth2;
        float f7 = this.f10662m + measuredWidth2;
        float f8 = this.n + measuredWidth2;
        Path path = new Path();
        float f9 = measuredWidth2;
        path.moveTo(f9, f2);
        path.cubicTo(f3, f2, f4, f, f5, f);
        path.cubicTo(f6, f, f7, f2, f8, f2);
        path.lineTo(f9, f2);
        LJI();
        canvas.drawPath(path, this.b);
    }

    public final void LIZLLL(Context context, AttributeSet attributeSet) {
        this.p = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0406ab});
        try {
            this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, s);
            typedArrayObtainStyledAttributes.recycle();
            LJ(context);
            LJFF();
            Paint paint = new Paint();
            this.b = paint;
            paint.setStyle(Paint.Style.FILL);
            this.b.setAntiAlias(true);
            this.b.setColor(this.q);
            setLayerType(1, null);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public IMBubbleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = (int) getContext().getResources().getDimension(R.dimen.__res_0x7f070640);
        this.e = ZoomUtils.LJI(getContext(), 20);
        this.f = ZoomUtils.LJI(getContext(), 10);
        this.g = UnitUtils.dp2px(2.0d);
        this.h = ZoomUtils.LJI(getContext(), 6);
        this.i = ZoomUtils.LJI(getContext(), 7);
        this.j = ZoomUtils.LJ(getContext(), 7.5d);
        this.k = ZoomUtils.LJI(getContext(), 10);
        this.l = ZoomUtils.LJ(getContext(), 12.5d);
        this.f10662m = ZoomUtils.LJI(getContext(), 14);
        this.n = ZoomUtils.LJI(getContext(), 20);
        this.o = -1;
        this.r = s;
        LIZLLL(context, attributeSet);
    }

    public IMBubbleLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = (int) getContext().getResources().getDimension(R.dimen.__res_0x7f070640);
        this.e = ZoomUtils.LJI(getContext(), 20);
        this.f = ZoomUtils.LJI(getContext(), 10);
        this.g = UnitUtils.dp2px(2.0d);
        this.h = ZoomUtils.LJI(getContext(), 6);
        this.i = ZoomUtils.LJI(getContext(), 7);
        this.j = ZoomUtils.LJ(getContext(), 7.5d);
        this.k = ZoomUtils.LJI(getContext(), 10);
        this.l = ZoomUtils.LJ(getContext(), 12.5d);
        this.f10662m = ZoomUtils.LJI(getContext(), 14);
        this.n = ZoomUtils.LJI(getContext(), 20);
        this.o = -1;
        this.r = s;
        LIZLLL(context, attributeSet);
    }
}
