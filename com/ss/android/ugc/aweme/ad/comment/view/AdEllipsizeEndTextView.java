package com.ss.android.ugc.aweme.ad.comment.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.MentionTextView;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AdEllipsizeEndTextView extends MentionTextView {
    public int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f8472t;
    public boolean u;
    public Function0<Unit> v;
    public float w;
    public boolean x;

    public final boolean getEllipsizeEnable() {
        return this.x;
    }

    public final String getEndText() {
        return this.s;
    }

    public final Function0<Unit> getMEndTextCallBack() {
        return this.v;
    }

    public final boolean getMisLongDesc() {
        return this.u;
    }

    public final Integer getTextColorId() {
        return this.f8472t;
    }

    public final float getTextViewWidth() {
        return this.w;
    }

    public final void setEllipsizeEnable(boolean z) {
        this.x = z;
    }

    public final void setEndText(String str) {
        this.s = str;
    }

    public final void setMEndTextCallBack(Function0<Unit> function0) {
        this.v = function0;
    }

    public final void setMisLongDesc(boolean z) {
        this.u = z;
    }

    public final void setTextColorId(Integer num) {
        this.f8472t = num;
    }

    public final void setTextViewWidth(float f) {
        this.w = f;
    }

    public final void setClickEndTextCallBack(Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.v = callBack;
    }

    @Override // com.ss.android.ugc.aweme.views.MentionTextView, X.C1210990hVe, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.com4.v.AdEllipsizeEndTextView", "com_ss_android_ugc_aweme_ad_comment_view_AdEllipsizeEndTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.r = -1;
    }

    public AdEllipsizeEndTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = -1;
        this.w = -1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIII(int r8, java.lang.CharSequence r9) {
        /*
            r7 = this;
            java.lang.CharSequence r6 = kotlin.text.StringsKt.reversed(r9)
            java.lang.String r5 = ""
            r4 = 0
            r3 = 0
            r2 = 0
        L9:
            int r0 = r6.length()
            if (r4 >= r0) goto L63
            char r1 = r6.charAt(r4)
            r0 = 128(0x80, float:1.794E-43)
            if (r1 >= r0) goto L61
            r0 = 1
        L18:
            int r8 = r8 - r0
            r0 = 93
            if (r1 != r0) goto L5e
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r3 = 1
        L2c:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r0)
        L3a:
            r0 = 91
            if (r1 != r0) goto L55
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper.LIZIZ(r5)
            if (r0 == 0) goto L54
            int r8 = r8 + 4
        L54:
            r3 = 0
        L55:
            int r2 = r2 + 1
            if (r8 > 0) goto L5b
            if (r3 == 0) goto L63
        L5b:
            int r4 = r4 + 1
            goto L9
        L5e:
            if (r3 == 0) goto L3a
            goto L2c
        L61:
            r0 = 2
            goto L18
        L63:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.comment.view.AdEllipsizeEndTextView.LJJIII(int, java.lang.CharSequence):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d5, code lost:
    
        if (getText().charAt(r13 - 1) == '\n') goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d7, code lost:
    
        r13 = r13 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d9, code lost:
    
        if (r13 <= 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e1, code lost:
    
        if (r12.charAt(r13 - 1) == 65279) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e3, code lost:
    
        r3 = r13 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ef, code lost:
    
        if (getText().charAt(r3) != 8230) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f1, code lost:
    
        r13 = r3;
     */
    /* JADX WARN: Path cross not found for [B:33:0x00d7, B:35:0x00db], limit reached: 78 */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0164  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00e1 -> B:33:0x00d7). Please report as a decompilation issue!!! */
    @Override // com.ss.android.ugc.aweme.views.MentionTextView, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r19, int r20) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.comment.view.AdEllipsizeEndTextView.onMeasure(int, int):void");
    }
}
