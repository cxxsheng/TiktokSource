package com.bytedance.minigame.merge.app.miniapp.core.event;

import X.C472780IZd;
import android.os.Bundle;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGameEventDispatcherManager {
    public static volatile boolean isInit;
    public static final MiniGameEventDispatcherManager INSTANCE = new MiniGameEventDispatcherManager();
    public static final ConcurrentHashMap<String, MiniGameEventDispatcher> eventDispatchers = new ConcurrentHashMap<>();
    public static final MiniGameEventDispatcherManager$processLifeListener$1 processLifeListener = new ProcessStatusListener() { // from class: com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventDispatcherManager$processLifeListener$1
        @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
        public void onAlive(ProcessMonitor monitor) {
            Intrinsics.checkNotNullParameter(monitor, "monitor");
        }

        @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
        public void onDied(List<String> lastAppIds, ProcessMonitor monitor) {
            Intrinsics.checkNotNullParameter(lastAppIds, "lastAppIds");
            Intrinsics.checkNotNullParameter(monitor, "monitor");
            for (String str : lastAppIds) {
                Bundle bundle = new Bundle();
                bundle.putString("mp_id", str);
                MiniGameEventDispatcherManager miniGameEventDispatcherManager = MiniGameEventDispatcherManager.INSTANCE;
                miniGameEventDispatcherManager.dispatch(str, "on_game_process_killed", bundle);
                miniGameEventDispatcherManager.destroyMiniAppEventDispatcher(str);
            }
        }
    };

    public static /* synthetic */ void getProcessLifeListener$annotations() {
    }

    private final void init() {
        if (isInit) {
            return;
        }
        isInit = true;
        MiniGameLaunchInfoPool.LIZ(processLifeListener);
    }

    public final MiniGameEventDispatcher createMiniAppEventDispatcher(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        init();
        MiniGameEventDispatcher miniGameEventDispatcher = new MiniGameEventDispatcher(appId);
        eventDispatchers.put(appId, miniGameEventDispatcher);
        return miniGameEventDispatcher;
    }

    public final void destroyMiniAppEventDispatcher(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_GAME_LIVE_OPT_CONFIG.toString());
        if (jSONObjectLIZIZ != null && jSONObjectLIZIZ.optBoolean("enable_game_live_opt")) {
            return;
        }
        eventDispatchers.remove(appId);
    }

    public final Bundle dispatch(String appId, String event, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(event, "event");
        MiniGameEventDispatcher miniGameEventDispatcher = eventDispatchers.get(appId);
        if (miniGameEventDispatcher != null) {
            return miniGameEventDispatcher.dispatch(event, bundle);
        }
        return null;
    }
}
