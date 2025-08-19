package com.ss.android.ugc.aweme.teen.commonfeed.more.share;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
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
public final class TeenDownloadProgressBar extends View {
    public final Paint a;
    public int b;
    public final RectF c;
    public float d;

    public final float getCornerRadius() {
        return this.d;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return (int) UIUtils.dip2Px(getContext(), 44.0f);
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return (int) UIUtils.dip2Px(getContext(), 240.0f);
    }

    public final void setCornerRadius(float f) {
        this.d = f;
    }

    public final void setProgress(int i) {
        if (i >= 0 && i < 101) {
            this.b = i;
            postInvalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int i = this.b;
        if (i >= 0 && i < 101) {
            RectF rectF = this.c;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            rectF.right = (getMeasuredWidth() * this.b) / 100;
            this.c.bottom = getMeasuredHeight();
            RectF rectF2 = this.c;
            float f = this.d;
            canvas.drawRoundRect(rectF2, f, f, this.a);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.mor.sha.TeenDownloadProgressBar", "com_ss_android_ugc_aweme_teen_commonfeed_more_share_TeenDownloadProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(LIZ(i, true), LIZ(i2, false));
    }

    public final int LIZ(int i, boolean z) {
        int paddingTop;
        int paddingBottom;
        int suggestedMinimumHeight;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            if (z) {
                paddingTop = getPaddingLeft();
                paddingBottom = getPaddingRight();
            } else {
                paddingTop = getPaddingTop();
                paddingBottom = getPaddingBottom();
            }
            int i2 = paddingTop + paddingBottom;
            if (z) {
                suggestedMinimumHeight = getSuggestedMinimumWidth();
            } else {
                suggestedMinimumHeight = getSuggestedMinimumHeight();
            }
            int i3 = suggestedMinimumHeight + i2;
            if (mode == Integer.MIN_VALUE) {
                if (z) {
                    return Math.max(i3, size);
                }
                return Math.min(i3, size);
            }
            return i3;
        }
        return size;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenDownloadProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        this.a = paint;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040d7f, R.attr.__res_0x7f040d80}, 0, 0);
        try {
            int color = typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(typedArrayObtainStyledAttributes.getResources(), R.color.BGInputReverse));
            this.d = typedArrayObtainStyledAttributes.getDimension(0, UIUtils.dip2Px(context, 8.0f));
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.transparent));
            paint.setColor(color);
            typedArrayObtainStyledAttributes.recycle();
            this.c = new RectF();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
