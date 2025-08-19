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
public class FollowFeedTagGroup extends LinearLayout {
    public FollowFeedTagGroup() {
        throw null;
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new20.ui.FollowFeedTagGroup", "com_ss_android_ugc_aweme_newfollow_ui_FollowFeedTagGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FollowFeedTagGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setOrientation(0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        if (childCount > 1) {
            int measuredWidth = getMeasuredWidth();
            int measuredWidth2 = 0;
            for (int i3 = 1; i3 < childCount; i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                    measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, i2);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    measuredWidth2 += viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getVisibility() == 8) {
                return;
            }
            measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
            int measuredWidth3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredWidth();
            int i4 = marginLayoutParams2.leftMargin;
            int i5 = marginLayoutParams2.rightMargin;
            if (measuredWidth3 + i4 + i5 + measuredWidth2 < measuredWidth) {
                return;
            }
            measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, View.MeasureSpec.makeMeasureSpec(((measuredWidth - measuredWidth2) - i4) - i5, 1073741824), i2);
        }
    }
}
