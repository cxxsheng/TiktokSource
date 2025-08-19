package com.tt.miniapp.component.nativeview.layout;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes23.dex */
public class MaxWHLinearLayout extends LinearLayout {
    public float mMaxHeight;
    public float mMaxWidth;

    public boolean com_tt_miniapp_component_nativeview_layout_MaxWHLinearLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_layout_MaxWHLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private void initStyle() {
        int iDip2Px;
        Context context = getContext();
        if (ResUtils.getResources().getConfiguration().orientation == 2) {
            iDip2Px = (int) UIUtils.dip2Px(context, ResUtils.getResources().getInteger(R.integer.__res_0x7f0b009c));
        } else {
            iDip2Px = -1;
        }
        this.mMaxWidth = iDip2Px;
        this.mMaxHeight = (int) (DevicesUtil.getScreenHeight(context) * 0.6f);
    }

    public void setMaxHeight(float f) {
        this.mMaxHeight = f;
    }

    public void setMaxWidth(float f) {
        this.mMaxWidth = f;
    }

    public MaxWHLinearLayout(Context context) {
        super(context);
        initStyle();
    }

    public MaxWHLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initStyle();
    }

    public static boolean com_tt_miniapp_component_nativeview_layout_MaxWHLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MaxWHLinearLayout maxWHLinearLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(maxWHLinearLayout.com_tt_miniapp_component_nativeview_layout_MaxWHLinearLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, maxWHLinearLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.lay.MaxWHLinearLayout", "com_tt_miniapp_component_nativeview_layout_MaxWHLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        float f = this.mMaxWidth;
        if (f > 0.0f && size > f) {
            size = (int) f;
        }
        float f2 = this.mMaxHeight;
        if (f2 > 0.0f && size2 > f2) {
            size2 = (int) f2;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
    }

    public MaxWHLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initStyle();
    }
}
