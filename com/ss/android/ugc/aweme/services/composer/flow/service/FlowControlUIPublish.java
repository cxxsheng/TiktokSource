package com.ss.android.ugc.aweme.services.composer.flow.service;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public abstract class FlowControlUIPublish extends FrameLayout {
    public boolean com_ss_android_ugc_aweme_services_composer_flow_service_FlowControlUIPublish__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public abstract void handleUIAction(IFlowControlUIPublishAction iFlowControlUIPublishAction);

    public abstract void handleUIState(IFlowControlUIPublishState iFlowControlUIPublishState);

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_services_composer_flow_service_FlowControlUIPublish_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowControlUIPublish(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowControlUIPublish(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_ss_android_ugc_aweme_services_composer_flow_service_FlowControlUIPublish_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FlowControlUIPublish flowControlUIPublish, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(flowControlUIPublish.com_ss_android_ugc_aweme_services_composer_flow_service_FlowControlUIPublish__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, flowControlUIPublish);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.com13.flo.se.FlowControlUIPublish", "com_ss_android_ugc_aweme_services_composer_flow_service_FlowControlUIPublish_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowControlUIPublish(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
