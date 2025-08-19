package com.bytedance.bdp.bdpbase.service.interaction.game;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpBaseGameService extends IBdpService {
    JSONObject createInteractionGameConfig(String str);

    long getGameEngineMinVersion(int i, String str);

    int getGameTechType(int i, String str);

    boolean isInGameEngineChangeConfig(String str);

    boolean isInteractionGame(String str);

    void registerInteractionGame(String str);
}
