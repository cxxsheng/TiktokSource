package com.bytedance.minigame.merge.appbase.service.shortcut.dialog;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.helper.AlertDialogHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class MaxWHLayout extends RelativeLayout {
    public float mMaxHeight;
    public float mMaxWidth;

    public boolean com_bytedance_minigame_merge_appbase_service_shortcut_dialog_MaxWHLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_service_shortcut_dialog_MaxWHLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private void initConfig() {
        int[] adjustWidthAndHeight = AlertDialogHelper.getAdjustWidthAndHeight(getContext(), false);
        if (adjustWidthAndHeight != null && adjustWidthAndHeight.length == 2) {
            this.mMaxWidth = UIUtils.dip2Px(getContext(), adjustWidthAndHeight[0]);
            this.mMaxHeight = UIUtils.dip2Px(getContext(), adjustWidthAndHeight[1]);
        }
    }

    public MaxWHLayout(Context context) {
        this(context, null);
    }

    public MaxWHLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean com_bytedance_minigame_merge_appbase_service_shortcut_dialog_MaxWHLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MaxWHLayout maxWHLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(maxWHLayout.com_bytedance_minigame_merge_appbase_service_shortcut_dialog_MaxWHLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, maxWHLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.di.MaxWHLayout", "com_bytedance_minigame_merge_appbase_service_shortcut_dialog_MaxWHLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        float f = size;
        float f2 = this.mMaxHeight;
        if (f > f2) {
            size = (int) f2;
        }
        float f3 = size2;
        float f4 = this.mMaxWidth;
        if (f3 > f4) {
            size2 = (int) f4;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, mode2), View.MeasureSpec.makeMeasureSpec(size, mode));
    }

    public MaxWHLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initConfig();
    }
}
