package com.tt.miniapp.video.patchad;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.AdContainerService;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.video.TTVideoView;
import com.tt.miniapp.video.plugin.base.IVideoPlugin;
import defpackage.v2;

/* loaded from: classes43.dex */
public abstract class PatchAdVideoView extends TTVideoView implements PatchAdVideoCallback {
    public boolean com_tt_miniapp_video_patchad_PatchAdVideoView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.video.TTVideoView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_video_patchad_PatchAdVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.video.TTVideoView
    public PatchAdVideoController getVideoController() {
        return (PatchAdVideoController) super.getVideoController();
    }

    @Override // com.tt.miniapp.video.TTVideoView
    public void onInitVideoController(VideoModelWrap videoModelWrap) {
        super.onInitVideoController(videoModelWrap);
        IVideoPlugin iVideoPluginCreateVideoAdPlugin = ((AdContainerService) this.mAppContext.getService(AdContainerService.class)).createVideoAdPlugin(this);
        if (iVideoPluginCreateVideoAdPlugin != null) {
            getVideoController().addPlugin(iVideoPluginCreateVideoAdPlugin);
        }
    }

    public PatchAdVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PatchAdVideoView(MiniAppContext miniAppContext, Context context) {
        super(miniAppContext, context);
    }

    public static boolean com_tt_miniapp_video_patchad_PatchAdVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PatchAdVideoView patchAdVideoView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(patchAdVideoView.com_tt_miniapp_video_patchad_PatchAdVideoView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, patchAdVideoView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.pat7.PatchAdVideoView", "com_tt_miniapp_video_patchad_PatchAdVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public PatchAdVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
