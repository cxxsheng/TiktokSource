package com.ss.android.ugc.aweme.widget;

import X.C08WU;
import X.C0XNL;
import X.C2140808Kd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SearchAutoAdjustLargeFontModelAccessibleTabTextView extends SearchAccessibleTabTextView {
    @Override // com.ss.android.ugc.aweme.widget.SearchAccessibleTabTextView, com.ss.android.ugc.aweme.discover.ui.SearchTabTextView, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.SearchAutoAdjustLargeFontModelAccessibleTabTextView", "com_ss_android_ugc_aweme_widget_SearchAutoAdjustLargeFontModelAccessibleTabTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAutoAdjustLargeFontModelAccessibleTabTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C2140808Kd.LIZ(this, attributeSet);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextSize(int i, float f) {
        Pair pairLIZLLL = C08WU.LIZLLL(f, i);
        super.setTextSize(((Number) pairLIZLLL.getFirst()).intValue(), ((Number) pairLIZLLL.getSecond()).floatValue());
    }
}
