package com.ss.android.ugc.aweme.privacy.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EllipsizeLayout extends LinearLayout {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.v.EllipsizeLayout", "com_ss_android_ugc_aweme_privacy_view_EllipsizeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        int measuredWidth;
        boolean z;
        boolean z2 = true;
        int i3 = 0;
        if (getOrientation() == 0 && View.MeasureSpec.getMode(i) == 1073741824) {
            int childCount = getChildCount();
            TextView textView = null;
            boolean z3 = false;
            int measuredWidth2 = 0;
            for (int i4 = 0; i4 < childCount && !z3; i4++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TextView) {
                        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        if (textView2.getEllipsize() != null) {
                            if (textView == null) {
                                textView2.setMaxWidth(UserPublishActiveness.INVALID_VALUE);
                                textView = textView2;
                            } else {
                                z3 = true;
                            }
                        }
                    }
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    if (layoutParams2.weight > 0.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z3 |= z;
                    measureChildWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, 0, i2, 0);
                    measuredWidth2 += viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin;
                }
            }
            if (textView != null && measuredWidth2 != 0) {
                z2 = false;
            }
            boolean z4 = z3 | z2;
            int size = View.MeasureSpec.getSize(i);
            if (!z4 && measuredWidth2 > size) {
                if (textView != null) {
                    measuredWidth = textView.getMeasuredWidth();
                } else {
                    measuredWidth = 0;
                }
                int i5 = measuredWidth - (measuredWidth2 - size);
                if (i5 >= 0) {
                    i3 = i5;
                }
                if (textView != null) {
                    textView.setMaxWidth(i3);
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
