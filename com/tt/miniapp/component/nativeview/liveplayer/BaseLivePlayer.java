package com.tt.miniapp.component.nativeview.liveplayer;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.BdpLivePlayerService;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ILivePlayerDns;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.nativeview.liveplayer.core.base.IFEEventDispatcher;
import com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback;
import com.tt.miniapp.component.nativeview.liveplayer.core.controller.PluginLivePlayerController;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.ILivePlayerPluginEvent;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction;
import com.tt.miniapp.component.nativeview.liveplayer.core.plugin.LPAuditPlugin;
import com.tt.miniapp.component.nativeview.liveplayer.core.plugin.LPCastPlugin;
import com.tt.miniapp.component.nativeview.liveplayer.core.plugin.LPLoadingPlugin;
import com.tt.miniapp.component.nativeview.liveplayer.core.plugin.LPWaterMarkPlugin;
import com.tt.miniapp.component.nativeview.liveplayer.util.LivePlayerUtil;
import com.tt.miniapp.liveplayer.dns.LivePlayerDnsManager;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class BaseLivePlayer extends RelativeLayout {
    public boolean mFullscreen;
    public PluginLivePlayerController mLivePlayerController;
    public final MiniAppContext mMiniAppContext;
    public Integer mZIndex;

    public boolean com_tt_miniapp_component_nativeview_liveplayer_BaseLivePlayer__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_liveplayer_BaseLivePlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final boolean getMFullscreen() {
        return this.mFullscreen;
    }

    public final MiniAppContext getMMiniAppContext() {
        return this.mMiniAppContext;
    }

    public final Integer getMZIndex() {
        return this.mZIndex;
    }

    public final Integer getZIndex() {
        return this.mZIndex;
    }

    public PluginLivePlayerController createLivePlayerController() {
        return new PluginLivePlayerController(this.mMiniAppContext);
    }

    public final void release() {
        getMLivePlayerController().release();
    }

    public final PluginLivePlayerController getMLivePlayerController() {
        PluginLivePlayerController pluginLivePlayerController = this.mLivePlayerController;
        if (pluginLivePlayerController != null) {
            return pluginLivePlayerController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLivePlayerController");
        return null;
    }

    public final String getPlayUrl() {
        return getMLivePlayerController().getPlayUrl();
    }

    public final boolean isFullScreen() {
        return getMLivePlayerController().isFullScreen();
    }

    public final boolean isPlaying() {
        return getMLivePlayerController().isPlaying();
    }

    private final void initController() {
        setMLivePlayerController(createLivePlayerController());
        PluginLivePlayerController mLivePlayerController = getMLivePlayerController();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        mLivePlayerController.initMediaView(context, this);
        registerPlugins();
    }

    public boolean onBackPressed() {
        if (getMLivePlayerController().onBackPressed()) {
            return true;
        }
        if (getMLivePlayerController().isFullScreen()) {
            exitFullScreen(LivePlayerFEAction.EXIT_FULLSCREEN_BY_BACK_BUTTON);
            return true;
        }
        return false;
    }

    public void initView() {
        initController();
        ILivePlayerDns livePlayerDnsOptimizer = ((BdpLivePlayerService) BdpManager.getInst().getService(BdpLivePlayerService.class)).getLivePlayerDnsOptimizer(getContext());
        if (livePlayerDnsOptimizer != null) {
            LivePlayerDnsManager.Companion companion = LivePlayerDnsManager.Companion;
            if (!companion.getInstance().hasBind()) {
                companion.getInstance().bindLifeCycle(this.mMiniAppContext, livePlayerDnsOptimizer);
            }
        }
    }

    private final void registerPlugins() {
        PluginLivePlayerController mLivePlayerController = getMLivePlayerController();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        mLivePlayerController.addPlugin(new LPAuditPlugin(context));
        PluginLivePlayerController mLivePlayerController2 = getMLivePlayerController();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        mLivePlayerController2.addPlugin(new LPWaterMarkPlugin(context2));
        PluginLivePlayerController mLivePlayerController3 = getMLivePlayerController();
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        mLivePlayerController3.addPlugin(new LPCastPlugin(context3));
        PluginLivePlayerController mLivePlayerController4 = getMLivePlayerController();
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        mLivePlayerController4.addPlugin(new LPLoadingPlugin(context4));
    }

    public final void setMFullscreen(boolean z) {
        this.mFullscreen = z;
    }

    public final void setMZIndex(Integer num) {
        this.mZIndex = num;
    }

    public final void exitFullScreen(LivePlayerFEAction livePlayerFEAction) {
        getMLivePlayerController().exitFullScreen(livePlayerFEAction);
    }

    public void pause(LivePlayerFEAction livePlayerFEAction) {
        getMLivePlayerController().pause(livePlayerFEAction);
    }

    public void play(LivePlayerFEAction livePlayerFEAction) {
        getMLivePlayerController().play(livePlayerFEAction);
    }

    public final void setLivePlayerCallback(ILivePlayerCallback iLivePlayerCallback) {
        getMLivePlayerController().setLivePlayerCallback(iLivePlayerCallback);
    }

    public final void setMLivePlayerController(PluginLivePlayerController pluginLivePlayerController) {
        Intrinsics.checkNotNullParameter(pluginLivePlayerController, "<set-?>");
        this.mLivePlayerController = pluginLivePlayerController;
    }

    public final void setZIndex(int i) {
        this.mZIndex = Integer.valueOf(i);
    }

    public void stop(LivePlayerFEAction livePlayerFEAction) {
        getMLivePlayerController().stop(livePlayerFEAction);
    }

    public void auditNoPast(String auditText) {
        Intrinsics.checkNotNullParameter(auditText, "auditText");
        getMLivePlayerController().auditNoPast(auditText);
    }

    public final void dispatchFEEvent(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getMLivePlayerController().dispatchFEEvent(event);
    }

    public final void notifyPluginEvent(ILivePlayerPluginEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getMLivePlayerController().notifyLivePlayerPluginEvent(event);
    }

    public final void setEventDispatcher(IFEEventDispatcher eventDispatcher) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        getMLivePlayerController().setEventDispatcher(eventDispatcher);
    }

    public final void dispatchFEEvent(LivePlayerFEAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        getMLivePlayerController().dispatchFEEvent(action);
    }

    public void setHidden(boolean z) {
        if (z) {
            if (getVisibility() == 0) {
                setVisibility(8);
                getMLivePlayerController().stop(LivePlayerFEAction.STOP_BY_HIDDEN);
                return;
            }
            return;
        }
        setVisibility(0);
    }

    public final void enterFullScreen(int i, LivePlayerFEAction livePlayerFEAction) {
        getMLivePlayerController().enterFullScreen(i, livePlayerFEAction);
    }

    public void setMute(boolean z, LivePlayerFEAction livePlayerFEAction) {
        getMLivePlayerController().setMuted(z, livePlayerFEAction);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLivePlayer(Context context, MiniAppContext mMiniAppContext) {
        super(context);
        Intrinsics.checkNotNullParameter(mMiniAppContext, "mMiniAppContext");
        this.mMiniAppContext = mMiniAppContext;
    }

    public static boolean com_tt_miniapp_component_nativeview_liveplayer_BaseLivePlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BaseLivePlayer baseLivePlayer, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(baseLivePlayer.com_tt_miniapp_component_nativeview_liveplayer_BaseLivePlayer__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, baseLivePlayer);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.liv16.BaseLivePlayer", "com_tt_miniapp_component_nativeview_liveplayer_BaseLivePlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDisPlayMode(String objectFitStr, String orientationStr) {
        Intrinsics.checkNotNullParameter(objectFitStr, "objectFitStr");
        Intrinsics.checkNotNullParameter(orientationStr, "orientationStr");
        PluginLivePlayerController mLivePlayerController = getMLivePlayerController();
        LivePlayerUtil livePlayerUtil = LivePlayerUtil.INSTANCE;
        mLivePlayerController.setDisplayMode(new ITTLivePlayer.DisplayMode(livePlayerUtil.convertObjectFit(objectFitStr), livePlayerUtil.convertDisplayOrientation(orientationStr)));
    }

    public void setPlayUrl(String url, BdpNetHeaders headers) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        getMLivePlayerController().setPlayUrl(url, headers.toMap(false, true));
    }

    public void setPlayUrl(String url, BdpNetHeaders headers, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        getMLivePlayerController().setPlayUrl(url, headers.toMap(false, true), jSONObject);
    }
}
