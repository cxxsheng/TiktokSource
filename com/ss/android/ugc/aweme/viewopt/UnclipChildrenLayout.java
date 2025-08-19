package com.ss.android.ugc.aweme.viewopt;

import X.C0XNL;
import X.C818160VwR;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.UnclipChildrenLayoutCheckOpt;
import defpackage.v2;
import kotlin.Lazy;

/* loaded from: classes12.dex */
public final class UnclipChildrenLayout extends FrameLayout {
    public static final /* synthetic */ int a = 0;

    public static class LarkMeException extends RuntimeException {
        public LarkMeException() {
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie21.UnclipChildrenLayout", "com_ss_android_ugc_aweme_viewopt_UnclipChildrenLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Lazy lazy = UnclipChildrenLayoutCheckOpt.LIZ;
        if (((Number) UnclipChildrenLayoutCheckOpt.LIZ.getValue()).intValue() == 1 && (getParent() instanceof RelativeLayout) && (layoutParams instanceof FrameLayout.LayoutParams)) {
            throw new LarkMeException();
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
            return;
        }
        super.setLayoutParams(layoutParams);
    }
}
