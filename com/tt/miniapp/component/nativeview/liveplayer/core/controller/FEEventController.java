package com.tt.miniapp.component.nativeview.liveplayer.core.controller;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFECustomEvent;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEEvents;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.mp.LivePlayerMpEvent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes43.dex */
public abstract class FEEventController extends AuditLivePlayerController {

    /* loaded from: classes30.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ITTLivePlayer.PlayerState.values().length];
            try {
                iArr[ITTLivePlayer.PlayerState.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.liv16.co.con2.FEEventController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ITTLivePlayer.PlayerState.STOPPED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.com3.na.liv16.co.con2.FEEventController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ITTLivePlayer.PlayerState.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.com3.na.liv16.co.con2.FEEventController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ITTLivePlayer.PlayerState.FETCHING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.com3.na.liv16.co.con2.FEEventController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ITTLivePlayer.PlayerState.STALLING.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.m.com3.na.liv16.co.con2.FEEventController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ITTLivePlayer.PlayerState.STREAM_DRY_UP.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.tt.m.com3.na.liv16.co.con2.FEEventController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ITTLivePlayer.PlayerState.REQUEST_PLAY_URL_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.tt.m.com3.na.liv16.co.con2.FEEventController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onCompletion() {
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onStallEnd() {
        super.onStallEnd();
        getMMpLogger().onEndStuck();
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onStallStart() {
        super.onStallStart();
        getMMpLogger().onStuck();
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.AuditLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void release() {
        super.release();
        dispatchFEEvent(new LivePlayerFEEvents.OnLivePlayerDestroy());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FEEventController(MiniAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.AuditLivePlayerController
    public void auditNoPast(String str) {
        super.auditNoPast(str);
        dispatchFEEvent(new LivePlayerFEEvents.OnLivePayerStateChanged(2201));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.AuditLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void pause(LivePlayerFEAction livePlayerFEAction) {
        super.pause(livePlayerFEAction);
        dispatchFEEvent(new LivePlayerFECustomEvent(livePlayerFEAction));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.AuditLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void play(LivePlayerFEAction livePlayerFEAction) {
        super.play(livePlayerFEAction);
        dispatchFEEvent(new LivePlayerFECustomEvent(livePlayerFEAction));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.AuditLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void stop(LivePlayerFEAction livePlayerFEAction) {
        super.stop(livePlayerFEAction);
        dispatchFEEvent(new LivePlayerFECustomEvent(livePlayerFEAction));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController
    public void exitFullScreen(LivePlayerFEAction livePlayerFEAction) {
        super.exitFullScreen(livePlayerFEAction);
        if (livePlayerFEAction != null) {
            dispatchFEEvent(new LivePlayerFECustomEvent(livePlayerFEAction));
        }
        dispatchFEEvent(new LivePlayerFEEvents.OnLivePlayerFullscreenChange(getMFullScreen(), 1));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onFirstFrame(boolean z) {
        super.onFirstFrame(z);
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#onFirstFrame ");
            sb.append(z);
            BdpLogger.d("FEEventController", StringBuilderCache.release(sb));
        }
        if (z) {
            dispatchFEEvent(new LivePlayerFEEvents.OnLivePlayerFirstFrame());
        }
        getMMpLogger().onFirstFrame();
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onPlayStateChanged(ITTLivePlayer.PlayerState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.onPlayStateChanged(state);
        switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
            case 1:
                dispatchFEEvent(new LivePlayerFEEvents.OnLivePayerStateChanged(2004));
                break;
            case 2:
                dispatchFEEvent(new LivePlayerFEEvents.OnLivePlayerPause());
                break;
            case 3:
                dispatchFEEvent(new LivePlayerFEEvents.OnLivePlayerCompleted());
                break;
            case 4:
                dispatchFEEvent(new LivePlayerFEEvents.OnLivePayerStateChanged(2007));
                break;
            case 5:
                dispatchFEEvent(new LivePlayerFEEvents.OnLivePayerStateChanged(2007));
                break;
            case 6:
                dispatchFEEvent(new LivePlayerFEEvents.OnLivePayerStateChanged(-2301));
                break;
            case 7:
                dispatchFEEvent(new LivePlayerFEEvents.OnLivePayerStateChanged(2202));
                break;
        }
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onError(ITTLivePlayer.LiveError error) throws JSONException {
        Intrinsics.checkNotNullParameter(error, "error");
        super.onError(error);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error code = ");
        sb.append(error.getCode());
        sb.append("，info = ");
        sb.append(error.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", ");
        sb2.append(error.getInfo());
        String strRelease2 = StringBuilderCache.release(sb2);
        dispatchFEEvent(new LivePlayerFEEvents.OnLivePlayerError(21100, 50, "F", strRelease2));
        LivePlayerMpEvent.MpParamsBuilder mpParamsBuilder = new LivePlayerMpEvent.MpParamsBuilder();
        mpParamsBuilder.src(getPlayUrl());
        mpParamsBuilder.errCode(21100);
        mpParamsBuilder.errorCode(50);
        mpParamsBuilder.errorType("F");
        mpParamsBuilder.errMsg(strRelease2);
        mpParamsBuilder.code(error.getCode());
        getMMpLogger().onPlayError(new LivePlayerMpEvent("mp_live_player_error", mpParamsBuilder.build()));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onVideoSizeChanged(int i, int i2) {
        super.onVideoSizeChanged(i, i2);
        dispatchFEEvent(new LivePlayerFEEvents.OnLivePayerStateChanged(2009));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController
    public void enterFullScreen(int i, LivePlayerFEAction livePlayerFEAction) {
        super.enterFullScreen(i, livePlayerFEAction);
        if (livePlayerFEAction != null) {
            dispatchFEEvent(new LivePlayerFECustomEvent(livePlayerFEAction));
        }
        MediaService mediaService = (MediaService) getMMiniAppContext().getService(MediaService.class);
        dispatchFEEvent(new LivePlayerFEEvents.OnLivePlayerFullscreenChange(getMFullScreen(), mediaService.getActivityScreenOrientation(mediaService.convertDirectionAngle2ScreenOrientation(i))));
    }
}
