package com.ss.android.ugc.aweme.commercialize.uikit;

import X.C0XNL;
import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class DescTextView extends DmtTextView {
    public String a;
    public boolean b;
    public int c;
    public String d;
    public float e;

    public final float getImageSpanXAxisAdjust() {
        return this.e;
    }

    public final String getMoreString() {
        return this.d;
    }

    private final int getDotWidth() {
        return (int) getPaint().measureText(this.a);
    }

    private final CenterImageSpan getImageSpan() {
        CenterImageSpan centerImageSpan = new CenterImageSpan(getContext(), this.c);
        centerImageSpan.a = (int) UIUtils.dip2Px(getContext(), this.e);
        return centerImageSpan;
    }

    private final int getSpanWidth() {
        return (int) (Math.ceil(getImageSpan().getDrawable().getIntrinsicWidth()) + UIUtils.dip2Px(getContext(), this.e));
    }

    public final void setDescLightDrawable(int i) {
        this.c = i;
    }

    public final void setImageSpanXAxisAdjust(float f) {
        this.e = f;
    }

    public final void setMoreString(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.d = value;
        invalidate();
    }

    public final void setViewLineHeight(int i) {
        int fontMetricsInt;
        if (i >= 0 && i != (fontMetricsInt = getPaint().getFontMetricsInt(null))) {
            setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.uik.DescTextView", "com_ss_android_ugc_aweme_commercialize_uikit_DescTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final SpannableString LJIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(StringsKt__StringsKt.trimEnd((CharSequence) str).toString());
        sb.append(' ');
        String strRelease = StringBuilderCache.release(sb);
        if (this.b) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(' ');
            strRelease = StringBuilderCache.release(sb2);
        }
        SpannableString spannableString = new SpannableString(strRelease);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, getImageSpan(), strRelease.length() - 1, strRelease.length(), 33);
        return spannableString;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DescTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String LJJ(int i, String str) {
        int i2 = i;
        TextPaint paint = getPaint();
        if (i2 < 0) {
            i2 = 0;
        }
        StaticLayout staticLayout = new StaticLayout(str, paint, i2, Layout.Alignment.ALIGN_CENTER, getLineSpacingMultiplier(), getLineSpacingExtra(), getIncludeFontPadding());
        String strSubstring = str.substring(staticLayout.getLineStart(getMaxLines() - 1), staticLayout.getLineEnd(getMaxLines() - 1));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        SpannableString spannableStringLJIL;
        int size = View.MeasureSpec.getSize(i);
        String string = getText().toString();
        TextPaint paint = getPaint();
        if (size < 0) {
            i3 = 0;
        } else {
            i3 = size;
        }
        if (new StaticLayout(string, paint, i3, Layout.Alignment.ALIGN_CENTER, getLineSpacingMultiplier(), getLineSpacingExtra(), getIncludeFontPadding()).getLineCount() < getMaxLines()) {
            spannableStringLJIL = LJIL(getText().toString());
        } else {
            if (size > getSpanWidth() + getPaint().measureText(LJJ(size, getText().toString()))) {
                spannableStringLJIL = LJIL(getText().toString());
            } else {
                StringBuilder sb = StringBuilderCache.get();
                String string2 = getText().toString();
                TextPaint paint2 = getPaint();
                if (size < 0) {
                    i4 = 0;
                } else {
                    i4 = size;
                }
                String strSubstring = string2.substring(0, new StaticLayout(string2, paint2, i4, Layout.Alignment.ALIGN_CENTER, getLineSpacingMultiplier(), getLineSpacingExtra(), getIncludeFontPadding()).getLineStart(getMaxLines() - 1));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                String string3 = getText().toString();
                int dotWidth = ((size - getDotWidth()) - getSpanWidth()) - 3;
                String strLJJ = LJJ(size, string3);
                TextPaint paint3 = getPaint();
                if (dotWidth <= 0) {
                    dotWidth = 0;
                }
                StaticLayout staticLayout = new StaticLayout(strLJJ, paint3, dotWidth, Layout.Alignment.ALIGN_CENTER, getLineSpacingMultiplier(), getLineSpacingExtra(), getIncludeFontPadding());
                int lineStart = staticLayout.getLineStart(0);
                int lineEnd = staticLayout.getLineEnd(0);
                StringBuilder sb2 = StringBuilderCache.get();
                String strSubstring2 = LJJ(size, string3).substring(lineStart, lineEnd);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb2.append(strSubstring2);
                sb2.append(this.a);
                sb.append(StringBuilderCache.release(sb2));
                spannableStringLJIL = LJIL(StringBuilderCache.release(sb));
            }
        }
        setText(spannableStringLJIL);
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DescTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "...";
        this.c = R.drawable.__res_0x7f08170f;
        this.d = "";
        setViewLineHeight((int) UIUtils.dip2Px(context, 20.0f));
        this.e = 4.0f;
    }
}
