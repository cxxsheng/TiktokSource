package com.ss.android.ugc.aweme.im.sdk.widget;

import X.C0XNL;
import X.C1740710vI2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class BadgeTextView extends DmtTextView {
    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView
    public final boolean skipHook() {
        return true;
    }

    public BadgeTextView(Context context) {
        super(context);
    }

    public static String getBadgeNumber(int i) {
        if (i <= 0) {
            return null;
        }
        if (i > 99) {
            return "99+";
        }
        return String.valueOf(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.BadgeTextView", "com_ss_android_ugc_aweme_im_sdk_widget_BadgeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setBadgeCount(int i) {
        int iMin = Math.min(i, 99);
        String badgeNumber = getBadgeNumber(iMin);
        setContentDescription(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114272, String.valueOf(iMin)));
        setText(badgeNumber);
    }

    public BadgeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (charSequence != null && !charSequence.toString().equalsIgnoreCase("0")) {
            setVisibility(0);
        } else {
            setVisibility(8);
        }
        super.setText(charSequence, bufferType);
    }
}
