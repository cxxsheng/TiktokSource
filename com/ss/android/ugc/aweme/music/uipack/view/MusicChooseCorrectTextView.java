package com.ss.android.ugc.aweme.music.uipack.view;

import X.C0XNL;
import X.C2381809Ev;
import android.content.Context;
import android.content.res.Resources;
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
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class MusicChooseCorrectTextView extends DmtTextView {
    public int a;
    public List<String> b;
    public List<Integer> c;
    public List<? extends ClickableSpan> d;
    public int e;

    public final void LJIL() throws Resources.NotFoundException {
        String strRelease;
        if (this.a > 0 && !C2381809Ev.LIZ(this.b) && !C2381809Ev.LIZ(this.c)) {
            List<String> list = this.b;
            Intrinsics.checkNotNull(list);
            int size = list.size();
            List<Integer> list2 = this.c;
            Intrinsics.checkNotNull(list2);
            if (size == list2.size()) {
                List<String> list3 = this.b;
                Intrinsics.checkNotNull(list3);
                int size2 = list3.size();
                Object[] objArr = new Object[size2];
                List<String> list4 = this.b;
                Intrinsics.checkNotNull(list4);
                int size3 = list4.size();
                for (int i = 0; i < size3; i++) {
                    List<String> list5 = this.b;
                    Intrinsics.checkNotNull(list5);
                    objArr[i] = list5.get(i);
                }
                String string = getResources().getString(this.a, Arrays.copyOf(objArr, size2));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (this.e > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    String strSubstring = string.substring(0, this.e);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append("...");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = string;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease);
                List<Integer> list6 = this.c;
                Intrinsics.checkNotNull(list6);
                int size4 = list6.size();
                int length = 0;
                for (int i2 = 0; i2 < size4; i2++) {
                    List<String> list7 = this.b;
                    Intrinsics.checkNotNull(list7);
                    String str = list7.get(i2);
                    List<Integer> list8 = this.c;
                    Intrinsics.checkNotNull(list8);
                    int iIntValue = list8.get(i2).intValue();
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, str, length, false, 4, (Object) null);
                    if (str.length() + iIndexOf$default > strRelease.length() - 3) {
                        length = strRelease.length();
                    } else {
                        length = str.length() + iIndexOf$default;
                    }
                    if (iIndexOf$default < length) {
                        List<? extends ClickableSpan> list9 = this.d;
                        Intrinsics.checkNotNull(list9);
                        if (list9.get(i2) != null) {
                            List<? extends ClickableSpan> list10 = this.d;
                            Intrinsics.checkNotNull(list10);
                            spannableStringBuilder.setSpan(list10.get(i2), iIndexOf$default, length, 33);
                            setMovementMethod(LinkMovementMethod.getInstance());
                        }
                        spannableStringBuilder.setSpan(new ColorBoldSpan(iIntValue), iIndexOf$default, length, 33);
                    }
                }
                setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
            }
        }
    }

    public static final class ColorBoldSpan extends StyleSpan {
        public final int a;

        public ColorBoldSpan(int i) {
            super(1);
            this.a = i;
        }

        @Override // android.text.style.StyleSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint textPaint) {
            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
            super.updateDrawState(textPaint);
            textPaint.setColor(this.a);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.MusicChooseCorrectTextView", "com_ss_android_ugc_aweme_music_uipack_view_MusicChooseCorrectTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MusicChooseCorrectTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = -1;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        super.onMeasure(i, i2);
        if (this.e < 0) {
            if (getLayout().getLineCount() > getMaxLines()) {
                this.e = r2.getLineVisibleEnd(getMaxLines() - 1) - 1;
                LJIL();
            }
        }
    }

    public final void LJJ(int i, List<String> list, List<Integer> list2, List<? extends ClickableSpan> list3) throws Resources.NotFoundException {
        int size;
        int size2;
        this.a = i;
        this.b = list;
        this.c = list2;
        this.d = list3;
        if (C2381809Ev.LIZ(list)) {
            size = 0;
        } else {
            List<String> list4 = this.b;
            Intrinsics.checkNotNull(list4);
            size = list4.size();
        }
        if (C2381809Ev.LIZ(this.c)) {
            size2 = 0;
        } else {
            List<Integer> list5 = this.c;
            Intrinsics.checkNotNull(list5);
            size2 = list5.size();
        }
        int iMin = Math.min(size, size2);
        if (iMin > 0) {
            List<String> list6 = this.b;
            Intrinsics.checkNotNull(list6);
            this.b = list6.subList(0, iMin);
            List<Integer> list7 = this.c;
            Intrinsics.checkNotNull(list7);
            this.c = list7.subList(0, iMin);
            List<? extends ClickableSpan> list8 = this.d;
            Intrinsics.checkNotNull(list8);
            this.d = list8.subList(0, iMin);
        }
        LJIL();
    }
}
