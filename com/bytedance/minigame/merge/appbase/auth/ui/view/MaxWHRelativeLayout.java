package com.bytedance.minigame.merge.appbase.auth.ui.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public final class MaxWHRelativeLayout extends RelativeLayout {
    public int mMaxHeight;
    public int mMaxWidth;

    public boolean com_bytedance_minigame_merge_appbase_auth_ui_view_MaxWHRelativeLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_auth_ui_view_MaxWHRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public MaxWHRelativeLayout(Context context) {
        super(context);
    }

    public MaxWHRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void setMaxWidthAndHeight(int i, int i2) {
        this.mMaxWidth = i;
        this.mMaxHeight = i2;
        requestLayout();
    }

    public static boolean com_bytedance_minigame_merge_appbase_auth_ui_view_MaxWHRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MaxWHRelativeLayout maxWHRelativeLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(maxWHRelativeLayout.com_bytedance_minigame_merge_appbase_auth_ui_view_MaxWHRelativeLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, maxWHRelativeLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.v.MaxWHRelativeLayout", "com_bytedance_minigame_merge_appbase_auth_ui_view_MaxWHRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = this.mMaxWidth;
        if (i3 > 0 && size > i3) {
            size = i3;
        }
        int i4 = this.mMaxHeight;
        if (i4 > 0 && size2 > i4) {
            size2 = i4;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
    }

    public MaxWHRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
