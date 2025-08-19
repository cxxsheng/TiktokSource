package com.bytedance.android.livesdk.player.dropframe;

import X.C907460Zc5;
import X.C907470Zc6;
import Y.AObjectS160S0100000_22;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class DropFrameServiceImpl implements IDropFrameService {
    public static final C907470Zc6 Companion = new Object() { // from class: X.0Zc6
    };
    public WeakReference<ILivePlayerClient> currentCreatedPlayer;
    public final Observer<Integer> dropframeIntervalStrategyObserver;
    public final Observer<Integer> dropframeMinframeStrategyObserver;
    public final C907460Zc5 playerEventObserver;

    public final WeakReference<ILivePlayerClient> getCurrentCreatedPlayer() {
        return this.currentCreatedPlayer;
    }

    public final Observer<Integer> getDropframeIntervalStrategyObserver() {
        return this.dropframeIntervalStrategyObserver;
    }

    public final Observer<Integer> getDropframeMinframeStrategyObserver() {
        return this.dropframeMinframeStrategyObserver;
    }

    @Override // com.bytedance.android.livesdk.player.dropframe.IDropFrameService
    public void init() {
        registerPlayerCreateEvent();
    }

    private final void registerPlayerCreateEvent() {
        LivePlayer.playerService().registerPlayerEventObserver(this.playerEventObserver);
    }

    public final ILivePlayerClient getPlayerClient() {
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient == null) {
            WeakReference<ILivePlayerClient> weakReference = this.currentCreatedPlayer;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return currentClient;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Zc5] */
    public DropFrameServiceImpl() {
        ServiceManager.registerService(IDropFrameService.class, this);
        this.playerEventObserver = new ILivePlayerEventObserver() { // from class: X.0Zc5
            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onRelease() {
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStallEnd() {
                ILivePlayerEventObserver.DefaultImpls.onStallEnd(this);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStallStart() {
                ILivePlayerEventObserver.DefaultImpls.onStallStart(this);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStreamTrafficOverUsed(ILivePlayerClient iLivePlayerClient) {
                ILivePlayerEventObserver.DefaultImpls.onStreamTrafficOverUsed(this, iLivePlayerClient);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZIZ(State curState) {
                Intrinsics.checkNotNullParameter(curState, "curState");
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZLLL(LivePlayerClient player) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZJ(ILivePlayerClient player) {
                Intrinsics.checkNotNullParameter(player, "player");
                this.LIZ.setCurrentCreatedPlayer(new WeakReference<>(player));
                this.LIZ.observeIntervalStrategy(player.getLifecycleOwner());
                this.LIZ.observeMinframeStrategy(player.getLifecycleOwner());
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LJ(ILivePlayerClient iLivePlayerClient, JSONObject jSONObject) {
                ILivePlayerEventObserver.DefaultImpls.LIZIZ(iLivePlayerClient, jSONObject);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStreamPreparePlay(ILivePlayerClient iLivePlayerClient, LiveRequest liveRequest) {
                ILivePlayerEventObserver.DefaultImpls.onStreamPreparePlay(this, iLivePlayerClient, liveRequest);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZ(State state, String str, C0ZP4 c0zp4) {
                ILivePlayerEventObserver.DefaultImpls.LIZ(state, str, c0zp4);
            }
        };
        this.dropframeIntervalStrategyObserver = new AObjectS160S0100000_22(this, 117);
        this.dropframeMinframeStrategyObserver = new AObjectS160S0100000_22(this, 118);
    }

    public final void setCurrentCreatedPlayer(WeakReference<ILivePlayerClient> weakReference) {
        this.currentCreatedPlayer = weakReference;
    }

    public final void handleMinframe(int i) {
        setDropFrame(-2, -2, i);
    }

    public final void handleInterval(int i) {
        if (i == -1) {
            setDropFrame(0, -1, -2);
        } else {
            if (i < 0) {
                return;
            }
            setDropFrame(1, i, -2);
        }
    }

    public final void observeIntervalStrategy(LifecycleOwner lifecycleOwner) {
        LiveData factor$default;
        int iIntValue;
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService == null || (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "liveplayer_drop_frame_interval", -1, false, false, 12, null)) == null || lifecycleOwner == null) {
            return;
        }
        Integer num = (Integer) factor$default.getValue();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -2;
        }
        handleInterval(iIntValue);
        factor$default.observeForever(this.dropframeIntervalStrategyObserver);
    }

    public final void observeMinframeStrategy(LifecycleOwner lifecycleOwner) {
        LiveData factor$default;
        int iIntValue;
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService == null || (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "liveplayer_drop_frame_min_framerate", 0, false, false, 12, null)) == null || lifecycleOwner == null) {
            return;
        }
        Integer num = (Integer) factor$default.getValue();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        handleMinframe(iIntValue);
        factor$default.observeForever(this.dropframeMinframeStrategyObserver);
    }

    @Override // com.bytedance.android.livesdk.player.dropframe.IDropFrameService
    public void setDropFrame(int i, int i2, int i3) {
        ILivePlayerClient playerClient = getPlayerClient();
        if (playerClient != null) {
            playerClient.setDropFrame(i, i2, i3);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDropFrame -> enable=");
        sb.append(i);
        sb.append("，interval=");
        sb.append(i2);
        sb.append(",minfr=");
        sb.append(i3);
        ALogger.d("DropFrameServiceImpl", StringBuilderCache.release(sb));
    }
}
