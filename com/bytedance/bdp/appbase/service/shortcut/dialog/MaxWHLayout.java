package com.bytedance.bdp.appbase.service.shortcut.dialog;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.helper.AlertDialogHelper;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class MaxWHLayout extends RelativeLayout {
    public float a;
    public float b;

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
                CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.di.MaxWHLayout", "com_bytedance_bdp_appbase_service_shortcut_dialog_MaxWHLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MaxWHLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int[] adjustWidthAndHeight = AlertDialogHelper.getAdjustWidthAndHeight(getContext(), false);
        if (adjustWidthAndHeight != null && adjustWidthAndHeight.length == 2) {
            this.a = UIUtils.dip2Px(getContext(), adjustWidthAndHeight[0]);
            this.b = UIUtils.dip2Px(getContext(), adjustWidthAndHeight[1]);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        float f = size;
        float f2 = this.b;
        if (f > f2) {
            size = (int) f2;
        }
        float f3 = size2;
        float f4 = this.a;
        if (f3 > f4) {
            size2 = (int) f4;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, mode2), View.MeasureSpec.makeMeasureSpec(size, mode));
    }
}
