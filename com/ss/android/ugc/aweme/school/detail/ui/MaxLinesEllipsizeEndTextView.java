package com.ss.android.ugc.aweme.school.detail.ui;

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
import com.ss.android.ugc.aweme.view.CommentTextView;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MaxLinesEllipsizeEndTextView extends CommentTextView {
    public Function0<Unit> A;
    public int v;
    public String w;
    public Integer x;
    public boolean y;
    public ImageSpan z;

    public final ImageSpan getEndImageSpan() {
        return this.z;
    }

    public final String getEndText() {
        return this.w;
    }

    public final Function0<Unit> getEndTextCallBack() {
        return this.A;
    }

    public final boolean getMisLongDesc() {
        return this.y;
    }

    public final Integer getTextColorId() {
        return this.x;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI() {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.school.detail.ui.MaxLinesEllipsizeEndTextView.LJJI():void");
    }

    public final void setEndImageSpan(ImageSpan imageSpan) {
        this.z = imageSpan;
    }

    public final void setEndText(String str) {
        this.w = str;
    }

    public final void setEndTextCallBack(Function0<Unit> function0) {
        this.A = function0;
    }

    public final void setMisLongDesc(boolean z) {
        this.y = z;
    }

    public final void setTextColorId(Integer num) {
        this.x = num;
    }

    public final void setClickEndTextCallBack(Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.A = callBack;
    }

    @Override // com.ss.android.ugc.aweme.view.CommentTextView, X.C1210990hVe, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.de.ui.max1", "com_ss_android_ugc_aweme_school_detail_ui_MaxLinesEllipsizeEndTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MaxLinesEllipsizeEndTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.v = -1;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.v = -1;
    }

    @Override // com.ss.android.ugc.aweme.view.CommentTextView, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        try {
            super.onMeasure(i, i2);
            if (this.v < 0) {
                Layout layout = getLayout();
                if (layout.getLineCount() > getMaxLines()) {
                    this.y = true;
                    this.v = layout.getLineVisibleEnd(getMaxLines() - 1);
                    LJJI();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.de.ui.max1", "omea", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }
}
