package com.bytedance.android.shopping.deepfeed.ui.view;

import X.C0XNL;
import X.C1108004Ex;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdapterScreenSimpleDraweeView extends SimpleDraweeView {
    public final Paint a;
    public final Path b;
    public final RectF c;
    public final boolean d;
    public final C1108004Ex e;
    public final Integer f;
    public final float[] g;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.ui.v.AdapterScreenSimpleDraweeView", "com_bytedance_android_shopping_deepfeed_ui_view_AdapterScreenSimpleDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iSave = canvas.save();
        Integer num = this.f;
        if (num != null && num.intValue() > 0) {
            this.c.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.reset();
            this.b.addRoundRect(this.c, this.f.intValue(), this.f.intValue(), Path.Direction.CW);
            canvas.clipPath(this.b);
        } else if (this.d) {
            this.c.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRect(this.c, this.a);
        }
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdapterScreenSimpleDraweeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        Pair<Integer, Integer> pairLIZJ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C1108004Ex c1108004Ex;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null && (c1108004Ex = this.e) != null) {
            c1108004Ex.LIZ(marginLayoutParams, this.g);
        }
        C1108004Ex c1108004Ex2 = this.e;
        if (c1108004Ex2 != null && (pairLIZJ = c1108004Ex2.LIZJ(i, i2)) != null) {
            super.onMeasure(pairLIZJ.getFirst().intValue(), pairLIZJ.getSecond().intValue());
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdapterScreenSimpleDraweeView(Context context, AttributeSet attributeSet, int i) {
        int dp;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.a = paint;
        this.b = new Path();
        this.c = new RectF();
        C1108004Ex c1108004Ex = C1108004Ex.LIZJ;
        this.e = c1108004Ex;
        float[] fArr = new float[4];
        this.g = fArr;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04049e, R.attr.__res_0x7f04049f, R.attr.__res_0x7f0404a0, R.attr.__res_0x7f0404a1, R.attr.__res_0x7f0404a2, R.attr.__res_0x7f0404a4}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(0);
        if (string != null && string.length() > 0) {
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string));
            this.d = true;
        }
        int i2 = typedArrayObtainStyledAttributes.getInt(5, 0);
        if (c1108004Ex != null) {
            dp = c1108004Ex.LIZIZ(i2);
        } else {
            dp = ECDensityUtil.INSTANCE.getDp(Integer.valueOf(i2));
        }
        this.f = Integer.valueOf(dp);
        fArr[0] = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        fArr[1] = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        fArr[2] = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        fArr[3] = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }
}
