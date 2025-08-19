package com.bytedance.minigame.merge.bdpplatform.service.interaction;

import com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpInteractionGameServiceImpl implements BdpBaseGameService {
    @Override // com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService
    public JSONObject createInteractionGameConfig(String str) {
        return null;
    }

    @Override // com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService
    public long getGameEngineMinVersion(int i, String str) {
        return -1L;
    }

    @Override // com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService
    public int getGameTechType(int i, String str) {
        return i;
    }

    @Override // com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService
    public boolean isInGameEngineChangeConfig(String str) {
        return false;
    }

    @Override // com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService
    public boolean isInteractionGame(String str) {
        return false;
    }

    @Override // com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService
    public void registerInteractionGame(String str) {
    }
}
