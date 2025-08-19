package com.ss.android.ugc.aweme.closefriends.doublecamera.component;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BlackEdgeMomentRoundedImageView extends MomentRoundedImageView {
    public int b;
    public int c;
    public final Paint d;
    public boolean e;
    public float f;

    public final float getMLineWidthScale() {
        return this.f;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setLineWidthScale(float f) {
        this.f = f;
    }

    public final void setMLineWidthScale(float f) {
        this.f = f;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedImageView, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.dou6.com3.BlackEdgeMomentRoundedImageView", "com_ss_android_ugc_aweme_closefriends_doublecamera_component_BlackEdgeMomentRoundedImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        float fDip2Px;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.e) {
            float f = this.f;
            if (f == 0.0f) {
                fDip2Px = UIUtils.dip2Px(getContext(), 2.0f);
            } else {
                fDip2Px = this.b * f;
            }
            Paint paint = this.d;
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(fDip2Px);
            float fLIZLLL = MomentUtilsInnerKt.LIZLLL();
            float f2 = fDip2Px / 2;
            canvas.drawRoundRect(f2, f2, getWidth() - f2, getHeight() - f2, fLIZLLL, fLIZLLL, this.d);
        }
    }

    public BlackEdgeMomentRoundedImageView(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        this.d = new Paint();
        if (context != null && (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040866, R.attr.__res_0x7f040941})) != null) {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 1) {
                    this.e = typedArrayObtainStyledAttributes.getBoolean(index, false);
                } else if (index == 0) {
                    this.f = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.b = i;
        this.c = i2;
        new RectF(0.0f, 0.0f, this.b, this.c);
    }
}
