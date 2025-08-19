package com.bytedance.android.xr.widget;

import X.C0XNL;
import X.C2220741Bp7;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class OvalClipImageView extends MayaAsyncImageView {
    public final C2220741Bp7 c;
    public Float d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public Paint j;
    public int k;

    public final Float getFixedRadius() {
        return this.d;
    }

    public boolean getUseRect() {
        return this.e;
    }

    static {
        new Object() { // from class: X.0xKq
        };
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void LJIIL() {
        RoundingParams roundingParams = getHierarchy().getRoundingParams();
        if (roundingParams == null) {
            roundingParams = new RoundingParams();
        }
        roundingParams.setRoundAsCircle(true);
        roundingParams.setOverlayColor(0);
        roundingParams.setRoundingMethod(RoundingParams.RoundingMethod.BITMAP_ONLY);
        int i = this.g;
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        RoundingParams roundingParams2 = new RoundingParams();
                        roundingParams2.setRoundAsCircle(true);
                        getHierarchy().setRoundingParams(roundingParams2);
                        return;
                    } else {
                        roundingParams.setBorder(this.k, this.h);
                        getHierarchy().setRoundingParams(roundingParams);
                        return;
                    }
                }
            } else {
                roundingParams.setBorder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0623d1), getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070e32));
                getHierarchy().setRoundingParams(roundingParams);
                return;
            }
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0623d0);
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        roundingParams.setBorder(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, Math.round((UIUtils.getScreenWidth(r1) / 360) * 1));
        getHierarchy().setRoundingParams(roundingParams);
    }

    public final void setFixedRadius(Float f) {
        this.d = f;
    }

    public final void setCustomStrokeStyle(int i) {
        this.g = i;
        LJIIL();
    }

    public final void setStrokeColor(int i) {
        this.k = i;
        LJIIL();
    }

    public final void setStrokeStyle(int i) {
        this.g = i;
        LJIIL();
    }

    public final void setStrokeWidth(int i) {
        this.h = i;
        LJIIL();
    }

    public final void setClipEnable(boolean z) {
        if (this.f != z) {
            invalidate();
            this.f = z;
        }
    }

    public void setUseRect(boolean z) {
        if (this.e != z) {
            invalidate();
            this.e = z;
        }
    }

    @Override // com.bytedance.android.xr.widget.MayaAsyncImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.w.OvalClipImageView", "com_bytedance_android_xr_widget_OvalClipImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setFixedCornerRadius(Float f) {
        this.d = f;
        if (!Intrinsics.areEqual(this.c.LJ, f)) {
            if (f != null) {
                this.c.LIZJ(f.floatValue());
                this.c.LIZLLL(getWidth(), getHeight());
                invalidate();
                return;
            }
        } else if (f != null) {
            return;
        }
        this.c.LIZJ(Math.min(getWidth(), getHeight()));
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!getUseRect() && this.j != null) {
            float f = 2;
            float width = ((canvas.getWidth() - getPaddingRight()) - getPaddingLeft()) / f;
            Paint paint = this.j;
            Intrinsics.checkNotNull(paint);
            canvas.drawCircle(getPaddingLeft() + width, (((canvas.getHeight() - getPaddingBottom()) - getPaddingTop()) / f) + getPaddingTop(), width - (this.h / 2.0f), paint);
        }
    }

    public OvalClipImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new C2220741Bp7(getMeasuredWidth());
        this.f = true;
        this.g = 3;
        init(context, attributeSet);
    }

    public final void init(Context context, AttributeSet attributeSet) {
        if (context != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04096e, R.attr.__res_0x7f04096f, R.attr.__res_0x7f040d12});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.g = typedArrayObtainStyledAttributes.getInt(2, this.g);
            this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, this.h);
            this.k = typedArrayObtainStyledAttributes.getColor(0, this.k);
            typedArrayObtainStyledAttributes.recycle();
            LJIIL();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (!this.f) {
            return;
        }
        if (i == i3 && i2 == i4) {
            return;
        }
        Float f = this.d;
        if (f != null) {
            C2220741Bp7 c2220741Bp7 = this.c;
            Intrinsics.checkNotNull(f, "null cannot be cast to non-null type kotlin.Float");
            c2220741Bp7.LIZJ(f.floatValue());
        } else {
            this.c.LIZJ(Math.min(i, i2));
        }
        this.c.LIZLLL(i, i2);
    }
}
