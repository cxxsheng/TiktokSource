package com.ss.android.ugc.aweme.widget;

import X.C0XNL;
import X.InterfaceC850770XIy;
import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.settings.CustomEllipsisTextViewSettings;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CustomEllipsisTextView extends DmtTextView {
    public boolean a;
    public boolean b;
    public CharSequence c;
    public boolean d;
    public final float[] e;
    public final SpannableStringBuilder f;
    public final Lazy g;

    public final InterfaceC850770XIy getCustomEllipsisSpan() {
        return null;
    }

    public final void setCustomEllipsisSpan(InterfaceC850770XIy interfaceC850770XIy) {
    }

    public final boolean getDisableEllipsis() {
        return this.a;
    }

    public final boolean getEnableBreakWord() {
        return this.b;
    }

    @Override // android.view.View
    public final void requestLayout() {
        super.requestLayout();
    }

    private final SpannableStringBuilder getMSpannableStringBuilder() {
        return (SpannableStringBuilder) this.g.getValue();
    }

    public final void setEnableBreakWord(boolean z) {
        this.b = z;
    }

    private final void setTextBySelf(CharSequence charSequence) {
        this.d = true;
        setText(charSequence);
        this.d = false;
    }

    public final void setDisableEllipsis(boolean z) {
        TextUtils.TruncateAt truncateAt;
        this.a = z;
        if (z) {
            truncateAt = null;
        } else {
            truncateAt = TextUtils.TruncateAt.END;
        }
        setEllipsize(truncateAt);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.a) {
            ((Boolean) CustomEllipsisTextViewSettings.LIZ.getValue()).booleanValue();
        }
        super.onDraw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.CustomEllipsisTextView", "com_ss_android_ugc_aweme_widget_CustomEllipsisTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomEllipsisTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new float[]{0.0f};
        this.f = new SpannableStringBuilder();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(672));
        if (this.c == null) {
            this.c = "";
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        if (!this.b) {
            super.onMeasure(i, i2);
            return;
        }
        int i3 = getLayoutParams().width;
        super.onMeasure(i, i2);
        getLayoutParams().width = getMeasuredWidth();
        float measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        this.f.clear();
        this.f.clearSpans();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i5 < getMaxLines()) {
            if (i5 == 0) {
                CharSequence charSequence = this.c;
                if (charSequence == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fullText");
                    charSequence = null;
                }
                float size = 0.0f;
                if (charSequence instanceof Spanned) {
                    Object[] spans = ((Spanned) charSequence).getSpans(i4, charSequence.length(), ReplacementSpan.class);
                    Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                    size = 0.0f;
                    for (Object obj : spans) {
                        ReplacementSpan replacementSpan = (ReplacementSpan) obj;
                        Spanned spanned = (Spanned) charSequence;
                        CharSequence charSequence2 = charSequence;
                        size += replacementSpan.getSize(getPaint(), charSequence2, spanned.getSpanStart(replacementSpan), spanned.getSpanEnd(replacementSpan), getPaint().getFontMetricsInt());
                    }
                }
                f = measuredWidth - size;
            } else {
                f = measuredWidth;
            }
            CharSequence charSequence3 = this.c;
            if (charSequence3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fullText");
                charSequence3 = null;
            }
            CharSequence charSequence4 = charSequence3;
            int iBreakText = getPaint().breakText(charSequence4, i6, charSequence3.length(), true, f, this.e) + i6;
            if (iBreakText < charSequence4.length()) {
                float fMeasureText = this.e[i4];
                while (iBreakText < charSequence4.length()) {
                    int i7 = iBreakText + 1;
                    fMeasureText += getPaint().measureText(charSequence4, iBreakText, i7);
                    if (fMeasureText > f) {
                        break;
                    } else {
                        iBreakText = i7;
                    }
                }
            }
            SpannableStringBuilder spannableStringBuilder = this.f;
            CharSequence charSequence5 = this.c;
            if (charSequence5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fullText");
                charSequence5 = null;
            }
            CharSequence charSequenceSubSequence = charSequence5.subSequence(i6, iBreakText);
            spannableStringBuilder.append(charSequenceSubSequence);
            if (charSequenceSubSequence instanceof Spanned) {
                int length = spannableStringBuilder.length();
                int length2 = length - charSequenceSubSequence.length();
                Object[] spans2 = spannableStringBuilder.getSpans(length2, length, Object.class);
                Intrinsics.checkNotNull(spans2);
                for (Object obj2 : spans2) {
                    spannableStringBuilder.removeSpan(obj2);
                    Spanned spanned2 = (Spanned) charSequenceSubSequence;
                    spannableStringBuilder.setSpan(obj2, spanned2.getSpanStart(obj2) + length2, spanned2.getSpanEnd(obj2) + length2, spanned2.getSpanFlags(obj2));
                }
            }
            CharSequence charSequence6 = this.c;
            if (charSequence6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fullText");
                charSequence6 = null;
            }
            if (iBreakText >= charSequence6.length()) {
                break;
            }
            i5++;
            this.f.append('\n');
            i6 = iBreakText;
            i4 = 0;
        }
        setTextBySelf(this.f);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        getLayoutParams().width = i3;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (!this.d) {
            if (charSequence == null) {
                charSequence = "";
            }
            this.c = charSequence;
        }
    }
}
