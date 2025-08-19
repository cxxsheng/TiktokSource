package com.ss.android.ugc.aweme.widget;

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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MaxLinesEllipsizeEndTextView extends MentionTextView {
    public int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13710t;
    public ImageSpan u;
    public Function0<Unit> v;
    public boolean w;
    public float x;

    public final ImageSpan getEndImageSpan() {
        return this.u;
    }

    public final String getEndText() {
        return this.s;
    }

    public final Function0<Unit> getMEndTextCallBack() {
        return this.v;
    }

    public final boolean getMisLongDesc() {
        return this.f13710t;
    }

    public final boolean getOptLineBreak() {
        return this.w;
    }

    public final float getTextViewWidth() {
        return this.x;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b3, code lost:
    
        if (getText().charAt(r9 - 1) == '\n') goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b5, code lost:
    
        r9 = r9 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b7, code lost:
    
        if (r9 <= 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bf, code lost:
    
        if (r8.charAt(r9 - 1) == 65279) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c1, code lost:
    
        r4 = r9 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cd, code lost:
    
        if (getText().charAt(r4) != 8230) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cf, code lost:
    
        r9 = r4;
     */
    /* JADX WARN: Path cross not found for [B:27:0x00b5, B:29:0x00b9], limit reached: 56 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00bf -> B:27:0x00b5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII() {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.widget.MaxLinesEllipsizeEndTextView.LJJIII():void");
    }

    public final void setEndImageSpan(ImageSpan imageSpan) {
        this.u = imageSpan;
    }

    public final void setEndText(String str) {
        this.s = str;
    }

    public final void setMEndTextCallBack(Function0<Unit> function0) {
        this.v = function0;
    }

    public final void setMisLongDesc(boolean z) {
        this.f13710t = z;
    }

    public final void setOptLineBreak(boolean z) {
        this.w = z;
    }

    public final void setTextViewWidth(float f) {
        this.x = f;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.max1", "com_ss_android_ugc_aweme_widget_MaxLinesEllipsizeEndTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxLinesEllipsizeEndTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.r = -1;
        this.x = -1.0f;
    }

    @Override // com.ss.android.ugc.aweme.views.MentionTextView, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        try {
            super.onMeasure(i, i2);
            this.x = getMeasuredWidth();
            if (this.r < 0) {
                Layout layout = getLayout();
                if (layout.getLineCount() > getMaxLines()) {
                    this.f13710t = true;
                    this.r = layout.getLineVisibleEnd(getMaxLines() - 1);
                    LJJIII();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.max1", "omea", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }
}
