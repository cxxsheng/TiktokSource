package com.ss.android.ugc.aweme.widget;

import X.C0XNL;
import X.C0Y0G;
import X.C563940LxN;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.SearchTabTextView;
import defpackage.v2;

/* loaded from: classes45.dex */
public class SearchAccessibleTabTextView extends SearchTabTextView {
    @Override // com.ss.android.ugc.aweme.discover.ui.SearchTabTextView, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.SearchAccessibleTabTextView", "com_ss_android_ugc_aweme_widget_SearchAccessibleTabTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SearchAccessibleTabTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (SearchTabAccessibilityOpt.LIZ()) {
            ViewCompat.setAccessibilityDelegate(this, new C563940LxN());
        } else {
            C0Y0G.LIZ(this);
        }
    }
}
