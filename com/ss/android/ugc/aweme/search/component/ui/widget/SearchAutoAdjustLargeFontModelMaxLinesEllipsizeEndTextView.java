package com.ss.android.ugc.aweme.search.component.ui.widget;

import X.C08WU;
import X.C0XNL;
import X.C2140808Kd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import defpackage.v2;
import kotlin.Pair;

/* loaded from: classes45.dex */
public final class SearchAutoAdjustLargeFontModelMaxLinesEllipsizeEndTextView extends MaxLinesEllipsizeEndTextView {
    @Override // com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView, com.ss.android.ugc.aweme.views.MentionTextView, X.C1210990hVe, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.w.SearchAutoAdjustLargeFontModelMaxLinesEllipsizeEndTextView", "com_ss_android_ugc_aweme_search_component_ui_widget_SearchAutoAdjustLargeFontModelMaxLinesEllipsizeEndTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SearchAutoAdjustLargeFontModelMaxLinesEllipsizeEndTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextSize(int i, float f) {
        Pair pairLIZLLL = C08WU.LIZLLL(f, i);
        super.setTextSize(((Number) pairLIZLLL.getFirst()).intValue(), ((Number) pairLIZLLL.getSecond()).floatValue());
    }

    public SearchAutoAdjustLargeFontModelMaxLinesEllipsizeEndTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C2140808Kd.LIZ(this, attributeSet);
    }
}
