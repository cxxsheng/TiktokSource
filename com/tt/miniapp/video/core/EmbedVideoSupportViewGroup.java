package com.tt.miniapp.video.core;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class EmbedVideoSupportViewGroup extends VideoGestureSupportViewGroup {
    public boolean com_tt_miniapp_video_core_EmbedVideoSupportViewGroup__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.video.core.VideoGestureSupportViewGroup, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_video_core_EmbedVideoSupportViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbedVideoSupportViewGroup(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Integer determinedScrollDirection;
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        if (ev.getAction() == 0) {
            return zDispatchTouchEvent;
        }
        Integer determinedScrollDirection2 = getDeterminedScrollDirection();
        if ((determinedScrollDirection2 != null && determinedScrollDirection2.intValue() == 2 && !getEnableVerticalGesture()) || ((determinedScrollDirection = getDeterminedScrollDirection()) != null && determinedScrollDirection.intValue() == 1 && !getEnableHorizontalGesture())) {
            return false;
        }
        return zDispatchTouchEvent;
    }

    public static boolean com_tt_miniapp_video_core_EmbedVideoSupportViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(EmbedVideoSupportViewGroup embedVideoSupportViewGroup, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(embedVideoSupportViewGroup.com_tt_miniapp_video_core_EmbedVideoSupportViewGroup__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, embedVideoSupportViewGroup);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.co.EmbedVideoSupportViewGroup", "com_tt_miniapp_video_core_EmbedVideoSupportViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
