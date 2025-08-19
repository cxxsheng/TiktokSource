package com.ixigua.videomanage.view;

import X.C0XNL;
import X.C1345760l11;
import X.InterfaceC1350180l89;
import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import defpackage.v2;

/* loaded from: classes38.dex */
public class CreateMultiLineEllipsizeTextView extends AppCompatTextView {
    public int a;
    public int b;
    public CharSequence c;
    public CharSequence d;
    public boolean e;

    public final void LJIJJLI() {
        this.e = true;
        CharSequence charSequence = this.d;
        if (charSequence == null) {
            super.setText(this.c, TextView.BufferType.SPANNABLE);
        } else {
            super.setText(charSequence, TextView.BufferType.SPANNABLE);
        }
    }

    public final void LJIL() {
        super.setMaxLines(LJIJJ(this.b, this, this.c).getLineCount() + 1);
        super.setText(this.c, TextView.BufferType.SPANNABLE);
        this.e = false;
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        this.a = i;
        super.setMaxLines(i);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setOriginAndBestFitText(CharSequence charSequence) {
        int i;
        this.e = false;
        this.c = charSequence;
        InterfaceC1350180l89 interfaceC1350180l89LIZ = C1345760l11.LIZ();
        getContext();
        getTextSize();
        SpannableString spannableStringLIZ = interfaceC1350180l89LIZ.LIZ(charSequence);
        if (spannableStringLIZ != null && (i = this.b) > 0) {
            StaticLayout staticLayoutLJIJJ = LJIJJ(i, this, spannableStringLIZ);
            int lineCount = staticLayoutLJIJJ.getLineCount();
            int i2 = this.a;
            if (lineCount > i2) {
                this.c = spannableStringLIZ;
                int lineEnd = staticLayoutLJIJJ.getLineEnd(i2 - 1);
                int lineStart = staticLayoutLJIJJ.getLineStart(this.a - 1);
                if (lineEnd < spannableStringLIZ.length() && lineStart >= 0) {
                    CharSequence charSequenceSubSequence = spannableStringLIZ.subSequence(0, staticLayoutLJIJJ.getLineEnd(1));
                    this.d = charSequenceSubSequence;
                    super.setText(charSequenceSubSequence);
                    this.e = true;
                    return;
                }
                super.setText(spannableStringLIZ);
                return;
            }
            super.setText(spannableStringLIZ);
            return;
        }
        super.setText(spannableStringLIZ);
    }

    public CreateMultiLineEllipsizeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int screenWidth = UIUtils.getScreenWidth(getContext());
        this.a = 1;
        this.b = screenWidth;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d5  */
    @Override // android.widget.TextView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setText(java.lang.CharSequence r13, android.widget.TextView.BufferType r14) {
        /*
            r12 = this;
            X.0l89 r0 = X.C1345760l11.LIZ()
            r12.getContext()
            r12.getTextSize()
            android.text.SpannableString r8 = r0.LIZ(r13)
            if (r8 == 0) goto Ldf
            int r0 = r12.b
            if (r0 <= 0) goto Ldf
            android.text.StaticLayout r2 = LJIJJ(r0, r12, r8)
            int r1 = r2.getLineCount()
            int r0 = r12.a
            if (r1 <= r0) goto Ldb
            int r0 = r0 + (-1)
            int r3 = r2.getLineEnd(r0)
            int r0 = r12.a
            int r0 = r0 + (-1)
            int r1 = r2.getLineStart(r0)
            int r0 = r8.length()
            if (r3 >= r0) goto Ld7
            int r0 = r3 + (-3)
            if (r0 <= 0) goto Ld7
            if (r1 < 0) goto Ld7
            int r0 = r12.a
            int r0 = r0 + (-1)
            int r7 = r2.getLineStart(r0)
            int r6 = r2.getLineEnd(r0)
            android.text.SpannableStringBuilder r5 = new android.text.SpannableStringBuilder
            java.lang.String r0 = "..."
            r5.<init>(r0)
            java.lang.String r0 = ""
            r5.append(r0)
            android.text.TextPaint r4 = r12.getPaint()
            int r9 = r2.getWidth()
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            r3 = 0
            if (r0 != 0) goto Ld5
            if (r4 != 0) goto L78
            int r2 = r5.length()
        L67:
            int r6 = r6 - r2
            java.lang.CharSequence r1 = r8.subSequence(r3, r6)
            android.text.SpannableStringBuilder r0 = new android.text.SpannableStringBuilder
            r0.<init>(r1)
            r0.append(r5)
            super.setText(r0, r14)
            return
        L78:
            if (r7 >= 0) goto L7b
            r7 = 0
        L7b:
            int r0 = r8.length()
            if (r6 <= r0) goto L9c
            int r2 = r8.length()
        L85:
            if (r2 <= r7) goto Ld5
            float r11 = android.text.Layout.getDesiredWidth(r5, r4)
            r0 = 0
            float r11 = r11 + r0
            float r1 = android.text.Layout.getDesiredWidth(r8, r7, r2, r4)
            float r0 = (float) r9
            float r10 = java.lang.Math.max(r1, r0)
            int r0 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r0 < 0) goto L9e
            int r2 = r2 - r7
            goto L67
        L9c:
            r2 = r6
            goto L85
        L9e:
            float r9 = r10 - r1
            java.lang.String r1 = "line.separator"
            java.lang.String r0 = "\n"
            java.lang.String r1 = java.lang.System.getProperty(r1, r0)
            java.lang.CharSequence r0 = r8.subSequence(r7, r2)
            java.lang.String r0 = r0.toString()
            boolean r0 = r0.endsWith(r1)
            if (r0 == 0) goto Ld1
            int r0 = r1.length()
            int r1 = r2 - r0
        Lbc:
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 >= 0) goto Ld3
            int r1 = r1 + (-1)
            if (r1 <= r7) goto Ld3
            int r0 = r8.length()
            if (r1 >= r0) goto Ld3
            float r0 = android.text.Layout.getDesiredWidth(r8, r7, r1, r4)
            float r9 = r10 - r0
            goto Lbc
        Ld1:
            r1 = r2
            goto Lbc
        Ld3:
            int r2 = r2 - r1
            goto L67
        Ld5:
            r2 = 0
            goto L67
        Ld7:
            super.setText(r8, r14)
            return
        Ldb:
            super.setText(r8, r14)
            return
        Ldf:
            super.setText(r8, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.videomanage.view.CreateMultiLineEllipsizeTextView.setText(java.lang.CharSequence, android.widget.TextView$BufferType):void");
    }

    public static StaticLayout LJIJJ(int i, TextView textView, CharSequence charSequence) {
        return new StaticLayout(charSequence, textView.getPaint(), i, Layout.Alignment.ALIGN_NORMAL, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), true);
    }
}
