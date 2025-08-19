package com.tt.miniapp.component.nativeview.liveplayer;

import X.C0XNL;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntity;
import com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel;
import com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModelUpdater;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapp.view.webcore.BaseWebView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class CommonLivePlayer extends BaseLivePlayer {
    public final LivePlayerComponent mComponent;
    public final LivePlayerModel mModel;
    public final AbsoluteLayout mParent;
    public boolean mResumePlayOnViewResume;

    public boolean com_tt_miniapp_component_nativeview_liveplayer_CommonLivePlayer__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_liveplayer_CommonLivePlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final AbsoluteLayout getAbsoluteParent() {
        return this.mParent;
    }

    public final LivePlayerComponent getMComponent() {
        return this.mComponent;
    }

    public final LivePlayerModel getMModel() {
        return this.mModel;
    }

    public final AbsoluteLayout getMParent() {
        return this.mParent;
    }

    public String getLivePlayerId() {
        return String.valueOf(this.mComponent.getComponentId());
    }

    public void onViewResume() {
        if (this.mResumePlayOnViewResume) {
            play(LivePlayerFEAction.PLAY_BY_PAGE_RESUME);
            this.mResumePlayOnViewResume = false;
        }
    }

    public void onViewDestroy() {
        if (getMLivePlayerController().isFullScreen()) {
            exitFullScreen(LivePlayerFEAction.EXIT_FULLSCREEN_BY_DESTROY);
        }
        release();
    }

    public void onViewPause() {
        if (getMLivePlayerController().isPlaying()) {
            stop(LivePlayerFEAction.STOP_BY_PAUSE);
            this.mResumePlayOnViewResume = true;
        }
    }

    private final void updateLivePlayer(LivePlayerModel livePlayerModel) {
        if (livePlayerModel.hasHidden) {
            setHidden(livePlayerModel.hidden);
        }
        if (livePlayerModel.hasHidden && !livePlayerModel.hidden) {
            getMLivePlayerController().updateLivePlayerAndShowState(this.mModel);
        }
    }

    private final void setLayout(LivePlayerModel livePlayerModel) {
        boolean zIsRenderInBrowserEnabled;
        BaseWebView webView;
        if (getMLivePlayerController().isFullScreen()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (!(layoutParams instanceof AbsoluteLayout.LayoutParams)) {
            return;
        }
        WebViewManager.IRender webViewRuntime = this.mComponent.getWebViewRuntime();
        if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null) {
            zIsRenderInBrowserEnabled = webView.isRenderInBrowserEnabled();
        } else {
            zIsRenderInBrowserEnabled = false;
        }
        ComponentPositionEntity componentPositionEntity = livePlayerModel.position;
        if (componentPositionEntity != null && !zIsRenderInBrowserEnabled) {
            int i = componentPositionEntity.left;
            int i2 = componentPositionEntity.top;
            int webScrollX = i - this.mParent.getWebScrollX();
            int webScrollY = i2 - this.mParent.getWebScrollY();
            layoutParams.height = componentPositionEntity.height;
            layoutParams.width = componentPositionEntity.width;
            AbsoluteLayout.LayoutParams layoutParams2 = (AbsoluteLayout.LayoutParams) layoutParams;
            layoutParams2.x = webScrollX;
            layoutParams2.y = webScrollY;
        }
        if (livePlayerModel.hasFixed) {
            ((AbsoluteLayout.LayoutParams) layoutParams).isFixed = livePlayerModel.fixed;
        }
        if (livePlayerModel.hasZIndex) {
            int i3 = livePlayerModel.zIndex;
            ((AbsoluteLayout.LayoutParams) layoutParams).zIndex = i3;
            setZIndex(i3);
        }
        requestLayout();
    }

    public void updateModel(LivePlayerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        setLayout(model);
        if (!getMLivePlayerController().isAuditPassed()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live component{");
            sb.append(this.mComponent.getComponentId());
            sb.append("} audit no pass, url = ");
            sb.append(getMLivePlayerController().getPlayUrl());
            BdpLogger.e("CommonLivePlayer", StringBuilderCache.release(sb));
            return;
        }
        LivePlayerModelUpdater.INSTANCE.updateModel(this.mModel, model);
        updateLivePlayer(this.mModel);
    }

    public static boolean com_tt_miniapp_component_nativeview_liveplayer_CommonLivePlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CommonLivePlayer commonLivePlayer, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(commonLivePlayer.com_tt_miniapp_component_nativeview_liveplayer_CommonLivePlayer__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, commonLivePlayer);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.liv16.CommonLivePlayer", "com_tt_miniapp_component_nativeview_liveplayer_CommonLivePlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonLivePlayer(AbsoluteLayout mParent, LivePlayerComponent mComponent, LivePlayerModel mModel) {
        super(mParent.getContext(), mComponent.getMiniAppContext());
        Intrinsics.checkNotNullParameter(mParent, "mParent");
        Intrinsics.checkNotNullParameter(mComponent, "mComponent");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        this.mParent = mParent;
        this.mComponent = mComponent;
        this.mModel = mModel;
    }
}
