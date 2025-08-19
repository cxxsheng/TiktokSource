package com.tt.miniapp.component.nativeview.liveplayer.core.controller;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerPluginEvent;
import com.tt.miniapp.component.nativeview.liveplayer.core.widget.PluginMediaLivePlayerLayout;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class PluginLivePlayerController extends FEEventController {
    public PluginMediaLivePlayerLayout _mediaViewLayout;
    public Context mContext;
    public PluginMediaLivePlayerLayout mMediaViewLayout;

    /* loaded from: classes30.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ITTLivePlayer.PlayerState.values().length];
            try {
                iArr[ITTLivePlayer.PlayerState.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.liv16.co.con2.PluginLivePlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ITTLivePlayer.PlayerState.STALLING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.com3.na.liv16.co.con2.PluginLivePlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ITTLivePlayer.PlayerState.FETCHING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.com3.na.liv16.co.con2.PluginLivePlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ITTLivePlayer.PlayerState.STOPPED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.com3.na.liv16.co.con2.PluginLivePlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost
    public MiniAppContext getHostMiniAppContext() {
        return getMMiniAppContext();
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost
    public Context getContext() {
        Context context = this.mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            return null;
        }
        return context;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost
    public VideoGestureSupportViewGroup getPluginMainContainer() {
        PluginMediaLivePlayerLayout pluginMediaLivePlayerLayout = this.mMediaViewLayout;
        if (pluginMediaLivePlayerLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMediaViewLayout");
            pluginMediaLivePlayerLayout = null;
        }
        return pluginMediaLivePlayerLayout.getPluginContainer();
    }

    public final boolean onBackPressed() {
        return notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(601, null));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onCompletion() {
        super.onCompletion();
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(108, null));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onLivePlayerPrepared() {
        super.onLivePlayerPrepared();
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(101, null));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onStallEnd() {
        super.onStallEnd();
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(103, null));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onStallStart() {
        super.onStallStart();
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(102, null));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.AuditLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void release() {
        super.release();
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(114, null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluginLivePlayerController(MiniAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController
    public void exitFullScreen(LivePlayerFEAction livePlayerFEAction) {
        super.exitFullScreen(livePlayerFEAction);
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(202, null));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onResolutionDegrade(String str) {
        super.onResolutionDegrade(str);
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(112, null));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onSeiUpdate(String str) {
        super.onSeiUpdate(str);
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(110, null));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.AuditLivePlayerController
    public void auditNoPast(String str) {
        super.auditNoPast(str);
        Bundle bundle = new Bundle();
        bundle.putString("AUDIT_TEXT", str);
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(702, bundle));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onError(ITTLivePlayer.LiveError error) throws JSONException {
        Intrinsics.checkNotNullParameter(error, "error");
        super.onError(error);
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(113, null));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onFirstFrame(boolean z) {
        super.onFirstFrame(z);
        Bundle bundle = new Bundle();
        bundle.putBoolean("FIRST_FRAME", z);
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(109, bundle));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController
    public void updateLivePlayerAndShowState(LivePlayerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.updateLivePlayerAndShowState(model);
        Bundle bundle = new Bundle();
        bundle.putSerializable("MODEL_SHOW_STATE", model);
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(701, bundle));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onPlayStateChanged(ITTLivePlayer.PlayerState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.onPlayStateChanged(state);
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("PLAYER_STATE", state);
                    notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(107, bundle));
                    return;
                }
                notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(106, null));
                return;
            }
            notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(105, null));
            return;
        }
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(104, null));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onVideoSizeChanged(int i, int i2) {
        super.onVideoSizeChanged(i, i2);
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(111, null));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController
    public void enterFullScreen(int i, LivePlayerFEAction livePlayerFEAction) {
        super.enterFullScreen(i, livePlayerFEAction);
        Bundle bundle = new Bundle();
        bundle.putInt("SCREEN_ORIENTATION", i);
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(201, bundle));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost
    public void execCommand(int i, LivePlayerFEAction livePlayerFEAction) {
        switch (i) {
            case 2007:
                play(livePlayerFEAction);
                break;
            case 2008:
                pause(livePlayerFEAction);
                break;
            case 2009:
                stop(livePlayerFEAction);
                break;
            case 2010:
                exitFullScreen(livePlayerFEAction);
                break;
        }
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.AuditLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void setMuted(boolean z, LivePlayerFEAction livePlayerFEAction) {
        super.setMuted(z, livePlayerFEAction);
        Bundle bundle = new Bundle();
        bundle.putBoolean("MUTE_STATE", z);
        notifyLivePlayerPluginEvent(new LivePlayerPluginEvent(301, bundle));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost
    public void execCommand(LivePlayerPluginEvent event, LivePlayerFEAction livePlayerFEAction) {
        Bundle args;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 2011 && (args = event.getArgs()) != null) {
            enterFullScreen(args.getInt("SCREEN_ORIENTATION", -1), livePlayerFEAction);
        }
    }

    public void initMediaView(Context context, ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.mContext = context;
        if (this._mediaViewLayout == null) {
            PluginMediaLivePlayerLayout pluginMediaLivePlayerLayout = new PluginMediaLivePlayerLayout(context);
            this._mediaViewLayout = pluginMediaLivePlayerLayout;
            Intrinsics.checkNotNull(pluginMediaLivePlayerLayout);
            this.mMediaViewLayout = pluginMediaLivePlayerLayout;
        }
        PluginMediaLivePlayerLayout pluginMediaLivePlayerLayout2 = this.mMediaViewLayout;
        PluginMediaLivePlayerLayout pluginMediaLivePlayerLayout3 = null;
        if (pluginMediaLivePlayerLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMediaViewLayout");
            pluginMediaLivePlayerLayout2 = null;
        }
        setLivePlayerView(pluginMediaLivePlayerLayout2.getLivePlayerTextureView());
        PluginMediaLivePlayerLayout pluginMediaLivePlayerLayout4 = this.mMediaViewLayout;
        if (pluginMediaLivePlayerLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMediaViewLayout");
        } else {
            pluginMediaLivePlayerLayout3 = pluginMediaLivePlayerLayout4;
        }
        rootView.addView(pluginMediaLivePlayerLayout3, new ViewGroup.LayoutParams(-1, -1));
    }
}
