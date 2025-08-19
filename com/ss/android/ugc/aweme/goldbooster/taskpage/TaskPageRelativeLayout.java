package com.ss.android.ugc.aweme.goldbooster.taskpage;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import defpackage.v2;

/* loaded from: classes12.dex */
public final class TaskPageRelativeLayout extends RelativeLayout {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.tas1.TaskPageRelativeLayout", "com_ss_android_ugc_aweme_goldbooster_taskpage_TaskPageRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTranslationX:");
        sb.append(f);
        sb.append(" , stack = ");
        sb.append(Log.getStackTraceString(new Throwable()));
        ALog.e("TaskPageRelativeLayout", StringBuilderCache.release(sb));
    }

    public TaskPageRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
