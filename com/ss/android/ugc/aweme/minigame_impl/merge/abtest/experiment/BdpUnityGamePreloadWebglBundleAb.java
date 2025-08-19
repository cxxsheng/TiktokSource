package com.ss.android.ugc.aweme.minigame_impl.merge.abtest.experiment;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

@ABKey("unity_game_preload_webgl_bundle")
/* loaded from: classes.dex */
public final class BdpUnityGamePreloadWebglBundleAb {
    public static final BdpUnityGamePreloadWebglBundleAb INSTANCE = new BdpUnityGamePreloadWebglBundleAb();

    public static int LIZ() {
        int iOptInt;
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("unity_game_preload_webgl_bundle");
        if (settingJson != null) {
            iOptInt = settingJson.optInt("delaySidebarPreloadMs", 0);
        } else {
            iOptInt = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delaySidebarPreloadMs: ");
        sb.append(iOptInt);
        sb.append(' ');
        BdpLogger.i("BdpUnityGamePreloadWebglBundleAb", StringBuilderCache.release(sb));
        return iOptInt;
    }

    public final int predefineJscCountLimit() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("unity_game_preload_webgl_bundle");
        int iOptInt = 2;
        if (settingJson != null) {
            iOptInt = settingJson.optInt("jscCountLimit", 2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jscCountLimit: ");
        sb.append(iOptInt);
        sb.append(' ');
        BdpLogger.i("BdpUnityGamePreloadWebglBundleAb", StringBuilderCache.release(sb));
        return iOptInt;
    }

    public final boolean preloadWebglBundle() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("unity_game_preload_webgl_bundle");
        int iOptInt = -1;
        if (settingJson != null) {
            iOptInt = settingJson.optInt("enable", -1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload bundle: ");
        sb.append(iOptInt);
        sb.append(' ');
        BdpLogger.i("BdpUnityGamePreloadWebglBundleAb", StringBuilderCache.release(sb));
        if (iOptInt == 1) {
            return true;
        }
        return false;
    }
}
