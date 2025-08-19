package com.bytedance.ies.uikit.dialog;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ListView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes23.dex */
public class RecycleListView extends ListView {
    public boolean mRecycleOnMeasure;

    public boolean com_bytedance_ies_uikit_dialog_RecycleListView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_dialog_RecycleListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public boolean recycleOnMeasure() {
        return this.mRecycleOnMeasure;
    }

    public RecycleListView(Context context) {
        super(context);
        this.mRecycleOnMeasure = true;
    }

    public RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRecycleOnMeasure = true;
    }

    public static boolean com_bytedance_ies_uikit_dialog_RecycleListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RecycleListView recycleListView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(recycleListView.com_bytedance_ies_uikit_dialog_RecycleListView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, recycleListView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.di.RecycleListView", "com_bytedance_ies_uikit_dialog_RecycleListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public RecycleListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mRecycleOnMeasure = true;
    }
}
