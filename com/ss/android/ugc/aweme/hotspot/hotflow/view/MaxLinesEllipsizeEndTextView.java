package com.ss.android.ugc.aweme.hotspot.hotflow.view;

import X.C0XNL;
import android.content.Context;
import android.text.Layout;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.views.MentionTextView;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MaxLinesEllipsizeEndTextView extends MentionTextView {
    public Function0<Unit> A;
    public float B;
    public Function1<? super Integer, Unit> C;
    public int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10417t;
    public Integer u;
    public Integer v;
    public boolean w;
    public ImageSpan x;
    public Integer y;
    public Function0<Unit> z;

    @Override // com.ss.android.ugc.aweme.views.MentionTextView
    public void setMaxSize(int i) {
    }

    public final Integer getEndImageSize() {
        return this.y;
    }

    public final ImageSpan getEndImageSpan() {
        return this.x;
    }

    public final String getEndText() {
        return this.s;
    }

    public final Integer getEndTextColorId() {
        return this.u;
    }

    public final Function1<Integer, Unit> getLineCountCallback() {
        return this.C;
    }

    public final Function0<Unit> getMEndTextCallBack() {
        return this.z;
    }

    public final int getMaxLength() {
        return this.r;
    }

    public final boolean getMisLongDesc() {
        return this.w;
    }

    public final Function0<Unit> getNormalTextCallBack() {
        return this.A;
    }

    public final Integer getTextColorId() {
        return this.v;
    }

    public final float getTextViewWidth() {
        return this.B;
    }

    public final void LJJIIJ() {
        if (this.r < 0) {
            Layout layout = getLayout();
            if (layout.getLineCount() > getMaxLines()) {
                this.w = true;
                this.r = layout.getLineVisibleEnd(getMaxLines() - 1);
                LJJIIJZLJL();
            } else {
                if (getMaxLines() != 100) {
                    return;
                }
                this.r = layout.getLineVisibleEnd(layout.getLineCount() - 1);
                setMaxLines(getLineCount());
                LJJIIJZLJL();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dd, code lost:
    
        if (getText().charAt(r13 - 1) != '\n') goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00df, code lost:
    
        r13 = r13 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e1, code lost:
    
        if (r13 <= 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e9, code lost:
    
        if (r12.charAt(r13 - 1) == 65279) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00eb, code lost:
    
        r7 = r13 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f7, code lost:
    
        if (getText().charAt(r7) != 8230) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f9, code lost:
    
        r13 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0101, code lost:
    
        r10 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0102, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, "c.s.a.u.aw.hot.hot2.v.max1", "getOptLineBreakSequence", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00e9 -> B:38:0x00df). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL() {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.hotflow.view.MaxLinesEllipsizeEndTextView.LJJIIJZLJL():void");
    }

    public final void setEndImageSize(Integer num) {
        this.y = num;
    }

    public final void setEndImageSpan(ImageSpan imageSpan) {
        this.x = imageSpan;
    }

    public final void setEndText(String str) {
        this.s = str;
    }

    public final void setEndTextBold(boolean z) {
        this.f10417t = z;
    }

    public final void setEndTextColorId(Integer num) {
        this.u = num;
    }

    public final void setLineCountCallback(Function1<? super Integer, Unit> function1) {
        this.C = function1;
    }

    public final void setMEndTextCallBack(Function0<Unit> function0) {
        this.z = function0;
    }

    public final void setMaxLength(int i) {
        this.r = i;
    }

    public final void setMisLongDesc(boolean z) {
        this.w = z;
    }

    public final void setNormalTextCallBack(Function0<Unit> function0) {
        this.A = function0;
    }

    public final void setTextColorId(Integer num) {
        this.v = num;
    }

    public final void setTextViewWidth(float f) {
        this.B = f;
    }

    public final void setClickEndTextCallBack(Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.z = callBack;
    }

    public final void setClickNormalTextCallBack(Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.A = callBack;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot2.v.max1", "com_ss_android_ugc_aweme_hotspot_hotflow_view_MaxLinesEllipsizeEndTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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

    public MaxLinesEllipsizeEndTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = -1;
        this.B = -1.0f;
    }

    @Override // com.ss.android.ugc.aweme.views.MentionTextView, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        try {
            super.onMeasure(i, i2);
            this.B = getMeasuredWidth();
            Function1<? super Integer, Unit> function1 = this.C;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(getLayout().getLineCount()));
            }
            LJJIIJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot2.v.max1", "omea", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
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
            if (r1 >= r0) goto L5e
            int r8 = r8 + (-1)
            r0 = 93
            if (r1 != r0) goto L60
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
            int r8 = r8 + (-2)
        L60:
            if (r3 == 0) goto L3a
            goto L2c
        L63:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.hotflow.view.MaxLinesEllipsizeEndTextView.LJJIII(int, java.lang.CharSequence):int");
    }
}
