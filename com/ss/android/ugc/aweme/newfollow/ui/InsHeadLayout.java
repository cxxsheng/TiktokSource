package com.ss.android.ugc.aweme.newfollow.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class InsHeadLayout extends LinearLayout {
    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new20.ui.InsHeadLayout", "com_ss_android_ugc_aweme_newfollow_ui_InsHeadLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public InsHeadLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, -1);
        setOrientation(0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        if (childCount <= 1 || (measuredWidth = getMeasuredWidth()) == 0 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).getVisibility() == 8) {
            return;
        }
        int i3 = 0;
        int measuredWidth2 = 0;
        do {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, i2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                measuredWidth2 += viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            }
            i3++;
        } while (i3 < childCount);
        if (measuredWidth2 > measuredWidth) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.measure(View.MeasureSpec.makeMeasureSpec(Math.max(measuredWidth - (measuredWidth2 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredWidth()), 0), Integer.MIN_VALUE), LinearLayout.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams().height));
        }
    }
}
