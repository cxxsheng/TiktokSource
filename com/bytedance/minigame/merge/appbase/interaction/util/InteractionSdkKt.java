package com.bytedance.minigame.merge.appbase.interaction.util;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractionSdkKt {
    public static final boolean createMiniGameProxy(SchemaInfo schemaInfo) {
        JSONObject interactiveConfig;
        if (schemaInfo == null || (interactiveConfig = getInteractiveConfig(schemaInfo)) == null || interactiveConfig.optInt("interaction_game_proxy", 1) == 1) {
            return true;
        }
        return false;
    }

    public static final JSONObject getInteractiveConfig(SchemaInfo schemaInfo) {
        JSONObject bdpLog;
        if (schemaInfo != null && (bdpLog = schemaInfo.getBdpLog()) != null) {
            return bdpLog.optJSONObject("_key_interactive");
        }
        return null;
    }

    public static final boolean isInteractionGame(SchemaInfo schemaInfo) {
        String appId;
        BdpBaseGameService bdpBaseGameService = (BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class);
        if (bdpBaseGameService != null) {
            if (schemaInfo != null) {
                appId = schemaInfo.getAppId();
            } else {
                appId = null;
            }
            return bdpBaseGameService.isInteractionGame(appId);
        }
        return false;
    }

    public static final boolean openGameUseInteractionSdk(SchemaInfo schemaInfo) {
        String appId;
        BdpBaseGameService bdpBaseGameService = (BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class);
        if (bdpBaseGameService != null) {
            if (schemaInfo != null) {
                appId = schemaInfo.getAppId();
            } else {
                appId = null;
            }
            return bdpBaseGameService.isInteractionGame(appId);
        }
        return false;
    }
}
