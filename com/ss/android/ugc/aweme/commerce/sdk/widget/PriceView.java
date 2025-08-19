package com.ss.android.ugc.aweme.commerce.sdk.widget;

import X.C0XNL;
import X.C347120DcR;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.TextViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS5S0000001_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class PriceView extends AppCompatTextView {
    public final C347120DcR a;
    public final Paint b;

    public final C347120DcR getBuilder() {
        return this.a;
    }

    public final void setMaxWidth(float f) {
        updatePrice(new ALambdaS5S0000001_7(f, 1));
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.w.PriceView", "com_ss_android_ugc_aweme_commerce_sdk_widget_PriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.a.LJIIJ) {
            float f = 3;
            canvas.drawLine(getPaddingLeft(), getPaddingTop() + ((((getHeight() - getPaddingTop()) - getPaddingBottom()) / 5.0f) * f), getWidth() - getPaddingRight(), ((((getHeight() - getPaddingTop()) - getPaddingBottom()) / 5.0f) * f) + getPaddingTop(), this.b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0303  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updatePrice(kotlin.jvm.functions.Function1<? super X.C347120DcR, kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.widget.PriceView.updatePrice(kotlin.jvm.functions.Function1):void");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        if (TextViewCompat.getAutoSizeTextType(this) != 1 && this.a.LJJI) {
            int mode = View.MeasureSpec.getMode(i);
            int i3 = this.a.LJJIFFI;
            int size2 = UserPublishActiveness.INVALID_VALUE;
            if (mode == 0) {
                size = UserPublishActiveness.INVALID_VALUE;
            } else {
                size = View.MeasureSpec.getSize(i);
            }
            int iMin = Math.min(i3, size);
            if (View.MeasureSpec.getMode(i2) != 0) {
                size2 = View.MeasureSpec.getSize(i2);
            }
            float fSp2px = this.a.LIZIZ;
            setTextSize(0, fSp2px);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 0), i2);
            while (true) {
                if ((getMeasuredHeight() > size2 || getMeasuredWidth() > iMin) && fSp2px > 0.0f) {
                    fSp2px -= UIUtils.sp2px(getContext(), 1.0f);
                    setTextSize(0, fSp2px);
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 0), i2);
                } else {
                    return;
                }
            }
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C347120DcR c347120DcR = new C347120DcR(this);
        this.a = c347120DcR;
        Paint paint = new Paint();
        this.b = paint;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040a69, R.attr.__res_0x7f040a6a, R.attr.__res_0x7f040a6b, R.attr.__res_0x7f040a6c, R.attr.__res_0x7f040a6e, R.attr.__res_0x7f040a6f, R.attr.__res_0x7f040a70, R.attr.__res_0x7f040a71, R.attr.__res_0x7f040a72, R.attr.__res_0x7f040a73, R.attr.__res_0x7f040a74, R.attr.__res_0x7f040a75, R.attr.__res_0x7f040a76, R.attr.__res_0x7f040a77, R.attr.__res_0x7f040a78, R.attr.__res_0x7f040a79, R.attr.__res_0x7f040a7a, R.attr.__res_0x7f040a7b, R.attr.__res_0x7f040a7d, R.attr.__res_0x7f040a7e, R.attr.__res_0x7f040a7f});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        c347120DcR.LIZIZ = getTextSize();
        c347120DcR.LIZJ = typedArrayObtainStyledAttributes.getInteger(8, 0);
        c347120DcR.LJJ = Long.valueOf(typedArrayObtainStyledAttributes.getInteger(9, 0));
        c347120DcR.LIZLLL = typedArrayObtainStyledAttributes.getColor(10, -119723);
        c347120DcR.LJ = typedArrayObtainStyledAttributes.getFloat(7, 0.6666667f);
        c347120DcR.LJFF = typedArrayObtainStyledAttributes.getBoolean(6, false);
        c347120DcR.LJI = typedArrayObtainStyledAttributes.getBoolean(1, false);
        c347120DcR.LJII = typedArrayObtainStyledAttributes.getFloat(20, 0.6666667f);
        c347120DcR.LJIIIIZZ = typedArrayObtainStyledAttributes.getBoolean(18, false);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c347120DcR.LJIIIZ = typedArrayObtainStyledAttributes.getDimensionPixelSize(19, DimensUtilKt.dp2Px(context2, 2.0f));
        c347120DcR.LJIIJ = typedArrayObtainStyledAttributes.getBoolean(11, false);
        c347120DcR.LJIIJJI = typedArrayObtainStyledAttributes.getColor(12, c347120DcR.LIZLLL);
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        c347120DcR.LJIIL = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, DimensUtilKt.dp2Px(r0, 1.0f));
        String string = typedArrayObtainStyledAttributes.getString(3);
        c347120DcR.LJIILIIL = string == null ? "" : string;
        c347120DcR.LJIILL = typedArrayObtainStyledAttributes.getFloat(5, 1.0f);
        c347120DcR.LJIILLIIL = typedArrayObtainStyledAttributes.getColor(4, c347120DcR.LIZLLL);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        c347120DcR.LJIIZILJ = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, DimensUtilKt.dp2Px(context3, 4.0f));
        String string2 = typedArrayObtainStyledAttributes.getString(14);
        c347120DcR.LJIJ = string2 != null ? string2 : "";
        c347120DcR.LJIJJ = typedArrayObtainStyledAttributes.getFloat(17, 1.0f);
        c347120DcR.LJIL = typedArrayObtainStyledAttributes.getColor(15, c347120DcR.LIZLLL);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        c347120DcR.LJIJJLI = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, DimensUtilKt.dp2Px(context4, 2.0f));
        c347120DcR.LJJI = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        paint.setStrokeWidth(c347120DcR.LJIIL);
        paint.setColor(c347120DcR.LJIIJJI);
        setMaxLines(1);
        setIncludeFontPadding(false);
        updatePrice(new ALambdaS891S0100000_7(this, 524));
    }
}
