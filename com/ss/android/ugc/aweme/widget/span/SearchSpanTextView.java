package com.ss.android.ugc.aweme.widget.span;

import X.C0XNL;
import X.C2207708e8;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;

/* loaded from: classes45.dex */
public class SearchSpanTextView extends DmtTextView {
    public int a;
    public String b;
    public List<C2207708e8> c;

    public SearchSpanTextView() {
        throw null;
    }

    public final void LJIL() {
        String strRelease;
        boolean z;
        if (this.c.size() > 0 && !CollectionUtils.isEmpty(this.c)) {
            int size = this.c.size();
            String str = this.b;
            if (this.a > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str.substring(0, this.a));
                sb.append("...");
                strRelease = StringBuilderCache.release(sb);
                z = true;
            } else {
                strRelease = str;
                z = false;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease);
            int length = 0;
            for (int i = 0; i < size; i++) {
                C2207708e8 c2207708e8 = this.c.get(i);
                String str2 = c2207708e8.LIZ;
                int i2 = c2207708e8.LIZIZ;
                int iIndexOf = str.indexOf(str2, length);
                length = str2.length() + iIndexOf;
                int length2 = strRelease.length();
                if (z) {
                    length2 -= 3;
                }
                if (length > length2) {
                    length = strRelease.length();
                }
                if (iIndexOf < length && iIndexOf >= 0 && length >= 0) {
                    ClickableSpan clickableSpan = c2207708e8.LIZJ;
                    if (clickableSpan != null) {
                        spannableStringBuilder.setSpan(clickableSpan, iIndexOf, length, 33);
                        setMovementMethod(LinkMovementMethod.getInstance());
                    }
                    spannableStringBuilder.setSpan(new ColorBoldSpan(c2207708e8.LIZLLL, i2), iIndexOf, length, 33);
                }
            }
            setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        }
    }

    public static class ColorBoldSpan extends StyleSpan {
        public final int a;

        @Override // android.text.style.StyleSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(this.a);
        }

        public ColorBoldSpan(int i, int i2) {
            super(i);
            this.a = i2;
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.spa.SearchSpanTextView", "com_ss_android_ugc_aweme_widget_span_SearchSpanTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SearchSpanTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.a < 0) {
            if (getLayout().getLineCount() > getMaxLines()) {
                this.a = r2.getLineVisibleEnd(getMaxLines() - 1) - 1;
                LJIL();
            }
        }
    }
}
