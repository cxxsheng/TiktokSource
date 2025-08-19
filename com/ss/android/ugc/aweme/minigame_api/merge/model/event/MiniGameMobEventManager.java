package com.ss.android.ugc.aweme.minigame_api.merge.model.event;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameManager;
import com.ss.android.ugc.aweme.minigame_api.merge.utils.MiniGameEventUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class MiniGameMobEventManager {
    public static volatile MiniGameMobEventManager miniAppManager;
    public List<String> appids = new ArrayList();

    public static MiniGameMobEventManager inst() {
        if (miniAppManager == null) {
            synchronized (MiniGameManager.class) {
                if (miniAppManager == null) {
                    miniAppManager = new MiniGameMobEventManager();
                }
            }
        }
        return miniAppManager;
    }

    public void onMiniGameMobEvent(MiniGameMobEvent miniGameMobEvent) throws JSONException {
        boolean z;
        if (miniGameMobEvent != null && (miniGameMobEvent.getParams() instanceof Aweme)) {
            Aweme aweme = (Aweme) miniGameMobEvent.getParams();
            boolean zLJJJJL = CommonAdDataBaseUtils.LJJJJL(aweme);
            if (CommonAdDataBaseUtils.LJIIIZ(aweme) == 2) {
                z = true;
            } else {
                z = false;
            }
            Map<String, String> eventParamMap = MiniGameEventUtils.INSTANCE.getEventParamMap(aweme, zLJJJJL, z, miniGameMobEvent.getEventType(), miniGameMobEvent.getLaunchFrom());
            JSONObject extra = miniGameMobEvent.getExtra();
            try {
                for (String str : eventParamMap.keySet()) {
                    extra.putOpt(str, eventParamMap.get(str));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min14.me.mo.ev.min123", "omigame", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("MiniGameMobEventManager", "reportMiniGameEvent error", e);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportMiniGameEvent: ");
            sb.append(miniGameMobEvent.getLaunchFrom());
            sb.append(" eventName: ");
            sb.append(miniGameMobEvent.getEventName());
            BdpLogger.d("MiniGameMobEventManager", StringBuilderCache.release(sb));
            BdpAppEvent.Builder builder = BdpAppEvent.builder(miniGameMobEvent.getEventName(), null);
            builder.addKVJsonObject(extra);
            builder.build().flush();
        }
    }
}
