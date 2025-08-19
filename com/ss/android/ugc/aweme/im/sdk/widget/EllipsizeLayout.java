package com.ss.android.ugc.aweme.im.sdk.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;

/* loaded from: classes12.dex */
public class EllipsizeLayout extends LinearLayout {
    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.EllipsizeLayout", "com_ss_android_ugc_aweme_im_sdk_widget_EllipsizeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public EllipsizeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        if (getOrientation() == 0 && View.MeasureSpec.getMode(i) == 1073741824) {
            int childCount = getChildCount();
            int i3 = 0;
            TextView textView = null;
            int i4 = 0;
            boolean z2 = false;
            int measuredWidth = 0;
            while (true) {
                z = true;
                if (i4 >= childCount || z2) {
                    break;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TextView) {
                        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        if (textView2.getEllipsize() != null) {
                            if (textView == null) {
                                textView2.setMaxWidth(UserPublishActiveness.INVALID_VALUE);
                                textView = textView2;
                            } else {
                                z2 = true;
                            }
                        }
                    }
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    if (layoutParams.weight <= 0.0f) {
                        z = false;
                    }
                    z2 |= z;
                    measureChildWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, 0, i2, 0);
                    measuredWidth += viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
                }
                i4++;
            }
            if (textView != null && measuredWidth != 0) {
                z = false;
            }
            boolean z3 = z2 | z;
            int size = View.MeasureSpec.getSize(i);
            if (!z3 && measuredWidth > size) {
                int measuredWidth2 = textView.getMeasuredWidth() - (measuredWidth - size);
                if (measuredWidth2 >= 0) {
                    i3 = measuredWidth2;
                }
                textView.setMaxWidth(i3);
            }
        }
        super.onMeasure(i, i2);
    }

    public EllipsizeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
    }
}
