package com.ss.android.ugc.aweme.feed.widget.price;

import X.C0XNL;
import X.C2283011EHo;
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
import kotlin.jvm.internal.ALambdaS14S0000001_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class PriceView extends AppCompatTextView {
    public final C2283011EHo a;
    public final Paint b;

    public final void setMaxWidth(float f) {
        updatePrice(new ALambdaS14S0000001_49(f, 1));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.pri23.PriceView", "com_ss_android_ugc_aweme_feed_widget_price_PriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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

    /* JADX WARN: Removed duplicated region for block: B:75:0x02df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updatePrice(kotlin.jvm.functions.Function1<? super X.C2283011EHo, kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.price.PriceView.updatePrice(kotlin.jvm.functions.Function1):void");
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
        C2283011EHo c2283011EHo = new C2283011EHo(this);
        this.a = c2283011EHo;
        Paint paint = new Paint();
        this.b = paint;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040a69, R.attr.__res_0x7f040a6a, R.attr.__res_0x7f040a6b, R.attr.__res_0x7f040a6c, R.attr.__res_0x7f040a6d, R.attr.__res_0x7f040a6e, R.attr.__res_0x7f040a6f, R.attr.__res_0x7f040a70, R.attr.__res_0x7f040a71, R.attr.__res_0x7f040a72, R.attr.__res_0x7f040a73, R.attr.__res_0x7f040a74, R.attr.__res_0x7f040a75, R.attr.__res_0x7f040a76, R.attr.__res_0x7f040a77, R.attr.__res_0x7f040a78, R.attr.__res_0x7f040a79, R.attr.__res_0x7f040a7a, R.attr.__res_0x7f040a7b, R.attr.__res_0x7f040a7c, R.attr.__res_0x7f040a7d, R.attr.__res_0x7f040a7e, R.attr.__res_0x7f040a7f});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        c2283011EHo.LIZIZ = getTextSize();
        c2283011EHo.LIZJ = typedArrayObtainStyledAttributes.getInteger(9, 0);
        c2283011EHo.LJJ = Long.valueOf(typedArrayObtainStyledAttributes.getInteger(10, 0));
        c2283011EHo.LIZLLL = typedArrayObtainStyledAttributes.getColor(11, -119723);
        c2283011EHo.LJ = typedArrayObtainStyledAttributes.getFloat(8, 0.6666667f);
        c2283011EHo.LJFF = typedArrayObtainStyledAttributes.getBoolean(7, false);
        c2283011EHo.LJI = typedArrayObtainStyledAttributes.getBoolean(1, false);
        c2283011EHo.LJII = typedArrayObtainStyledAttributes.getFloat(22, 0.6666667f);
        c2283011EHo.LJIIIIZZ = typedArrayObtainStyledAttributes.getBoolean(20, false);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c2283011EHo.LJIIIZ = typedArrayObtainStyledAttributes.getDimensionPixelSize(21, DimensUtilKt.dp2Px(context2, 2.0f));
        c2283011EHo.LJIIJ = typedArrayObtainStyledAttributes.getBoolean(12, false);
        c2283011EHo.LJIIJJI = typedArrayObtainStyledAttributes.getColor(13, c2283011EHo.LIZLLL);
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        c2283011EHo.LJIIL = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, DimensUtilKt.dp2Px(r0, 1.0f));
        String string = typedArrayObtainStyledAttributes.getString(3);
        c2283011EHo.LJIILIIL = string == null ? "" : string;
        c2283011EHo.LJIILL = typedArrayObtainStyledAttributes.getFloat(6, 1.0f);
        c2283011EHo.LJIILLIIL = typedArrayObtainStyledAttributes.getColor(5, c2283011EHo.LIZLLL);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        c2283011EHo.LJIIZILJ = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, DimensUtilKt.dp2Px(context3, 4.0f));
        String string2 = typedArrayObtainStyledAttributes.getString(15);
        c2283011EHo.LJIJ = string2 != null ? string2 : "";
        c2283011EHo.LJIJJ = typedArrayObtainStyledAttributes.getFloat(18, 1.0f);
        c2283011EHo.LJIL = typedArrayObtainStyledAttributes.getColor(16, c2283011EHo.LIZLLL);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        c2283011EHo.LJIJJLI = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, DimensUtilKt.dp2Px(context4, 2.0f));
        c2283011EHo.LJJI = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        paint.setStrokeWidth(c2283011EHo.LJIIL);
        paint.setColor(c2283011EHo.LJIIJJI);
        setMaxLines(1);
        setIncludeFontPadding(false);
        updatePrice(new ALambdaS933S0100000_49(this, 159));
    }
}
