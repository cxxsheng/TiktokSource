package com.ss.android.ugc.aweme.discover.component;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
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
public final class LetterSpacingTextView extends DmtTextView {
    public float a;
    public boolean b;
    public CharSequence c;

    @Override // android.widget.TextView
    public float getLetterSpacing() {
        return this.a;
    }

    public final boolean getSidesWithLetterSpacing() {
        return this.b;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public CharSequence getText() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0093 A[LOOP:1: B:20:0x007a->B:27:0x0093, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070 A[EDGE_INSN: B:39:0x0070->B:16:0x0070 BREAK  A[LOOP:1: B:20:0x007a->B:27:0x0093], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL() {
        /*
            r9 = this;
            java.lang.CharSequence r0 = r9.c
            if (r0 == 0) goto L9f
            float r1 = r9.a
            r0 = 0
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            r0 = 841731191(0x322bcc77, float:1.0E-8)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L9f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r4 = " "
            r5.<init>(r4)
            java.lang.CharSequence r0 = r9.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r3 = r0.length()
            r2 = 0
            r1 = 0
        L25:
            if (r1 >= r3) goto L3b
            java.lang.CharSequence r0 = r9.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            char r0 = r0.charAt(r1)
            r5.append(r0)
            int r1 = r1 + 1
            if (r1 >= r3) goto L25
            r5.append(r4)
            goto L25
        L3b:
            android.text.SpannableString r7 = new android.text.SpannableString
            java.lang.String r0 = r5.toString()
            r7.<init>(r0)
            java.lang.String r0 = r5.toString()
            int r1 = r0.length()
            r0 = 1
            if (r1 <= r0) goto L70
            java.lang.String r0 = r5.toString()
            int r8 = r0.length()
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r2, r8)
            r6 = 2
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.step(r0, r6)
            int r5 = r0.getFirst()
            int r4 = r0.getLast()
            int r3 = r0.getStep()
            if (r3 <= 0) goto L76
            if (r5 <= r4) goto L7a
        L70:
            android.widget.TextView$BufferType r0 = android.widget.TextView.BufferType.SPANNABLE
            super.setText(r7, r0)
            return
        L76:
            if (r3 >= 0) goto L70
            if (r4 > r5) goto L70
        L7a:
            if (r5 == 0) goto L95
            int r0 = r8 + (-1)
            if (r5 == r0) goto L95
            float r1 = r9.a
            r0 = 4
            float r0 = (float) r0
        L84:
            float r1 = r1 * r0
        L85:
            android.text.style.ScaleXSpan r2 = new android.text.style.ScaleXSpan
            r2.<init>(r1)
            int r1 = r5 + 1
            r0 = 33
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(r7, r2, r5, r1, r0)
            if (r5 == r4) goto L70
            int r5 = r5 + r3
            goto L7a
        L95:
            boolean r0 = r9.b
            if (r0 == 0) goto L9d
            float r1 = r9.a
            float r0 = (float) r6
            goto L84
        L9d:
            r1 = 0
            goto L85
        L9f:
            java.lang.CharSequence r1 = r9.c
            android.widget.TextView$BufferType r0 = android.widget.TextView.BufferType.NORMAL
            super.setText(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.component.LetterSpacingTextView.LJIL():void");
    }

    @Override // android.widget.TextView
    public void setLetterSpacing(float f) {
        this.a = f;
        LJIL();
    }

    public final void setSidesWithLetterSpacing(boolean z) {
        this.b = z;
        LJIL();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com3.LetterSpacingTextView", "com_ss_android_ugc_aweme_discover_component_LetterSpacingTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LetterSpacingTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView
    public final void setText(CharSequence text, TextView.BufferType type) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        this.c = text;
        LJIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LetterSpacingTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.textViewStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f0400d9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0408bc, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c56}, R.attr.textViewStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
        this.b = typedArrayObtainStyledAttributes.getBoolean(2, true);
        typedArrayObtainStyledAttributes.recycle();
        LJIL();
    }
}
