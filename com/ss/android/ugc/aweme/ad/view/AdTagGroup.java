package com.ss.android.ugc.aweme.ad.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdTagGroup extends ViewGroup {
    public final int a;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.v.AdTagGroup", "com_ss_android_ugc_aweme_ad_view_AdTagGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTagList(String[] list) {
        Intrinsics.checkNotNullParameter(list, "list");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        for (String str : list) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-2, -2));
            frameLayout.setPadding(UnitUtils.dp2px(4.0d), UnitUtils.dp2px(2.0d), UnitUtils.dp2px(4.0d), UnitUtils.dp2px(2.0d));
            frameLayout.setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f080a17));
            TextView textView = new TextView(getContext());
            textView.setText(str);
            textView.setLines(1);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060097));
            textView.setTextSize(12.0f);
            frameLayout.addView(textView);
            addView(frameLayout);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdTagGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UnitUtils.dp2px(4.0d);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        int measuredWidth;
        measureChildren(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = 0;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0 && mode != 1073741824) {
                size = 0;
            } else {
                size = View.MeasureSpec.getSize(i);
            }
        } else {
            int size3 = View.MeasureSpec.getSize(i);
            int childCount = getChildCount();
            size = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                if (i3 == 0) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() >= size3) {
                        break;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(0, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight());
                    measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                    size += measuredWidth;
                } else {
                    int measuredWidth2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + size;
                    int i4 = this.a;
                    if (measuredWidth2 + i4 >= size3) {
                        break;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i4 + size, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + size + this.a, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight());
                    size += this.a;
                    measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                    size += measuredWidth;
                }
            }
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0 || mode2 == 1073741824) {
                size2 = View.MeasureSpec.getSize(i2);
            }
        } else {
            int childCount2 = getChildCount();
            int iMax = 0;
            for (int i5 = 0; i5 < childCount2; i5++) {
                iMax = Math.max(iMax, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).getMeasuredHeight());
            }
            size2 = iMax;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int childCount2 = 0;
        int measuredWidth = 0;
        while (true) {
            if (childCount2 < childCount) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, childCount2);
                if (childCount2 == 0) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() >= i3) {
                        break;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(0, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight());
                    measuredWidth += viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                    childCount2++;
                } else {
                    int measuredWidth2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + measuredWidth;
                    int i5 = this.a;
                    if (measuredWidth2 + i5 >= i3) {
                        break;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i5 + measuredWidth, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + measuredWidth + this.a, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight());
                    measuredWidth += this.a;
                    measuredWidth += viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                    childCount2++;
                }
            } else {
                childCount2 = getChildCount() - 1;
                break;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewsInLayout(this, childCount2 + 1, (getChildCount() - childCount2) - 1);
    }
}
