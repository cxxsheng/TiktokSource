package com.ss.android.ugc.aweme.minigame_impl.merge.abtest.experiment;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

@ABKey("unity_game_env_preload_delay")
/* loaded from: classes.dex */
public final class BdpUnityGamePreloadDelayAb {
    public static final BdpUnityGamePreloadDelayAb INSTANCE = new BdpUnityGamePreloadDelayAb();

    public final int unityGamePreloadDelayTs() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("unity_game_env_preload_delay");
        int iOptInt = 1000;
        if (settingJson != null) {
            iOptInt = settingJson.optInt("delay_millis", 1000);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload delay: ");
        sb.append(iOptInt);
        sb.append(' ');
        BdpLogger.i("BdpUnityGamePreloadDelayAb", StringBuilderCache.release(sb));
        return iOptInt;
    }
}
