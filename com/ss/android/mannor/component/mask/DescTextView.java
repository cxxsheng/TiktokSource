package com.ss.android.mannor.component.mask;

import X.C04BY;
import X.C0XNL;
import X.C2186108ae;
import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class DescTextView extends AppCompatTextView {
    public final String a;
    public int b;
    public String c;
    public float d;

    public final float getImageSpanXAxisAdjust() {
        return this.d;
    }

    public final String getMoreString() {
        return this.c;
    }

    private final int getDotWidth() {
        return (int) getPaint().measureText(this.a);
    }

    private final C2186108ae getImageSpan() {
        C2186108ae c2186108ae = new C2186108ae(getContext(), this.b);
        c2186108ae.a = (int) C04BY.LIZ(getContext(), getImageSpanXAxisAdjust());
        return c2186108ae;
    }

    private final int getSpanWidth() {
        return (int) (Math.ceil(getImageSpan().getDrawable().getIntrinsicWidth()) + C04BY.LIZ(getContext(), this.d));
    }

    public final void setDescLightDrawable(int i) {
        this.b = i;
    }

    public final void setImageSpanXAxisAdjust(float f) {
        this.d = f;
    }

    public final void setMoreString(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.c = value;
        invalidate();
    }

    public final void setViewLineHeight(int i) {
        int fontMetricsInt;
        if (i >= 0 && i != (fontMetricsInt = getPaint().getFontMetricsInt(null))) {
            setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    public final SpannableString LJIJJ(String str) {
        String strStringPlus = Intrinsics.stringPlus(StringsKt__StringsKt.trimEnd((CharSequence) str).toString(), " ");
        SpannableString spannableString = new SpannableString(strStringPlus);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, getImageSpan(), strStringPlus.length() - 1, strStringPlus.length(), 33);
        return spannableString;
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
                CatcherTrace.reportThrowable(e, "c.s.a.man1.com3.mas.DescTextView", "com_ss_android_mannor_component_mask_DescTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DescTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String LJIJJLI(int i, String str) {
        int i2 = i;
        TextPaint paint = getPaint();
        if (i2 < 0) {
            i2 = 0;
        }
        StaticLayout staticLayout = new StaticLayout(str, paint, i2, Layout.Alignment.ALIGN_CENTER, getLineSpacingMultiplier(), getLineSpacingExtra(), getIncludeFontPadding());
        String strSubstring = str.substring(staticLayout.getLineStart(getMaxLines() - 1), staticLayout.getLineEnd(getMaxLines() - 1));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        SpannableString spannableStringLJIJJ;
        int size = View.MeasureSpec.getSize(i);
        String string = getText().toString();
        TextPaint paint = getPaint();
        if (size < 0) {
            i3 = 0;
        } else {
            i3 = size;
        }
        if (new StaticLayout(string, paint, i3, Layout.Alignment.ALIGN_CENTER, getLineSpacingMultiplier(), getLineSpacingExtra(), getIncludeFontPadding()).getLineCount() < getMaxLines()) {
            spannableStringLJIJJ = LJIJJ(getText().toString());
        } else {
            if (size > getSpanWidth() + getPaint().measureText(LJIJJLI(size, getText().toString()))) {
                spannableStringLJIJJ = LJIJJ(getText().toString());
            } else {
                String string2 = getText().toString();
                TextPaint paint2 = getPaint();
                if (size < 0) {
                    i4 = 0;
                } else {
                    i4 = size;
                }
                String strSubstring = string2.substring(0, new StaticLayout(string2, paint2, i4, Layout.Alignment.ALIGN_CENTER, getLineSpacingMultiplier(), getLineSpacingExtra(), getIncludeFontPadding()).getLineStart(getMaxLines() - 1));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String string3 = getText().toString();
                int dotWidth = ((size - getDotWidth()) - getSpanWidth()) - 3;
                String strLJIJJLI = LJIJJLI(size, string3);
                TextPaint paint3 = getPaint();
                if (dotWidth <= 0) {
                    dotWidth = 0;
                }
                StaticLayout staticLayout = new StaticLayout(strLJIJJLI, paint3, dotWidth, Layout.Alignment.ALIGN_CENTER, getLineSpacingMultiplier(), getLineSpacingExtra(), getIncludeFontPadding());
                String strSubstring2 = LJIJJLI(size, string3).substring(staticLayout.getLineStart(0), staticLayout.getLineEnd(0));
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                spannableStringLJIJJ = LJIJJ(Intrinsics.stringPlus(strSubstring, Intrinsics.stringPlus(strSubstring2, this.a)));
            }
        }
        setText(spannableStringLJIJJ);
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DescTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "...";
        this.b = R.drawable.__res_0x7f0844df;
        this.c = "";
        setViewLineHeight((int) C04BY.LIZ(context, 20.0f));
        this.d = 4.0f;
        new LinkedHashMap();
    }
}
