package com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar;

import X.C0XNL;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.style.LineHeightSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ExcludeFontPaddingTextView extends DmtTextView {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.ExcludeFontPaddingTextView", "com_ss_android_ugc_aweme_search_entrance_poi_search_searchbar_ExcludeFontPaddingTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExcludeFontPaddingTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        SpannableStringBuilder spannableStringBuilder;
        if (charSequence == null) {
            spannableStringBuilder = null;
        } else {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.setSpan(new LineHeightSpan() { // from class: X.0479
                @Override // android.text.style.LineHeightSpan
                public final void chooseHeight(CharSequence text, int i, int i2, int i3, int i4, Paint.FontMetricsInt fm) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    Intrinsics.checkNotNullParameter(fm, "fm");
                    Rect rect = new Rect();
                    this.a.getPaint().getTextBounds(text.toString(), 0, text.length(), rect);
                    int i5 = fm.descent - fm.ascent;
                    int iMax = Math.max((int) this.a.getTextSize(), rect.bottom - rect.top);
                    int iAbs = Math.abs(fm.ascent - rect.top);
                    int i6 = fm.descent - rect.bottom;
                    int i7 = (i5 - iMax) / 2;
                    if (i7 < Math.min(iAbs, i6)) {
                        fm.ascent += i7;
                        fm.descent -= i7;
                    } else if (iAbs < i6) {
                        int i8 = rect.top;
                        fm.ascent = i8;
                        fm.descent = iMax + i8;
                    } else {
                        int i9 = rect.bottom;
                        fm.descent = i9;
                        fm.ascent = i9 - iMax;
                    }
                }
            }, 0, charSequence.length(), 33);
        }
        super.setText(spannableStringBuilder, bufferType);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExcludeFontPaddingTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setIncludeFontPadding(false);
    }
}
