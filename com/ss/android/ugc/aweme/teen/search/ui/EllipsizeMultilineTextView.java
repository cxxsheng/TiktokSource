package com.ss.android.ugc.aweme.teen.search.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EllipsizeMultilineTextView extends DmtTextView {
    public EllipsizeMultilineTextView() {
        throw null;
    }

    private final int getVisibleLength() {
        String strSubstring = getText().toString().substring(getLayout().getLineStart(0), getLayout().getLineEnd(getMaxLines() - 1));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring.length();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.ui.EllipsizeMultilineTextView", "com_ss_android_ugc_aweme_teen_search_ui_EllipsizeMultilineTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EllipsizeMultilineTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f1  */
    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r12, int r13) {
        /*
            r11 = this;
            super.onMeasure(r12, r13)
            int r0 = r11.getMaxLines()
            r4 = 1
            if (r0 <= r4) goto L6f
            android.text.TextUtils$TruncateAt r1 = r11.getEllipsize()
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.START
            if (r1 == r0) goto L1a
            android.text.TextUtils$TruncateAt r1 = r11.getEllipsize()
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.MIDDLE
            if (r1 != r0) goto L6f
        L1a:
            java.lang.CharSequence r0 = r11.getText()
            int r0 = r0.length()
            int r2 = r11.getVisibleLength()
            if (r0 <= r2) goto L6f
            java.lang.CharSequence r0 = r11.getText()
            java.lang.String r5 = r0.toString()
            r3 = 2
            int r2 = r2 - r3
            android.text.TextUtils$TruncateAt r0 = r11.getEllipsize()
            if (r0 != 0) goto Lf4
            r1 = -1
        L39:
            r0 = 0
            java.lang.String r7 = " ... "
            java.lang.String r6 = "substring(...)"
            if (r1 == r4) goto L90
            if (r1 != r3) goto L6c
            if (r5 == 0) goto Lf1
            if (r2 < r4) goto L6c
            int r0 = r5.length()
            if (r0 <= r2) goto L6c
            if (r2 != r4) goto L70
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r7)
            int r1 = r5.length()
            int r1 = r1 - r4
            int r0 = r5.length()
            java.lang.String r0 = r5.substring(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            r2.append(r0)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r2)
        L6c:
            r11.setText(r5)
        L6f:
            return
        L70:
            int r3 = r5.length()
            int r3 = r3 - r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            int r3 = r3 - r4
            int r0 = r5.length()
            java.lang.String r0 = r5.substring(r3, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            r1.append(r0)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L6c
        L90:
            if (r5 == 0) goto Lf1
            if (r2 < r4) goto L6c
            int r0 = r5.length()
            if (r0 <= r2) goto L6c
            r8 = 0
            if (r2 != r4) goto Lb3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r5.substring(r8, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            r1.append(r0)
            r1.append(r7)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L6c
        Lb3:
            int r0 = r5.length()
            double r0 = (double) r0
            r9 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r0 = r0 / r9
            double r0 = java.lang.Math.ceil(r0)
            int r4 = (int) r0
            int r3 = r5.length()
            int r3 = r3 - r2
            double r0 = (double) r3
            double r0 = r0 / r9
            double r1 = java.lang.Math.ceil(r0)
            int r0 = (int) r1
            int r3 = r3 - r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            int r0 = r4 - r0
            java.lang.String r0 = r5.substring(r8, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            r1.append(r0)
            r1.append(r7)
            int r4 = r4 + r3
            java.lang.String r0 = r5.substring(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            r1.append(r0)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L6c
        Lf1:
            r5 = r0
            goto L6c
        Lf4:
            int[] r1 = X.C1100004Bv.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.search.ui.EllipsizeMultilineTextView.onMeasure(int, int):void");
    }
}
