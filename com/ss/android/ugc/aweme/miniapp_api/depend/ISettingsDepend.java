package com.ss.android.ugc.aweme.miniapp_api.depend;

import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface ISettingsDepend {
    boolean enableDisplayFavoriteMiniapp();

    boolean enableDisplayFavoriteMinigame();

    boolean enablePreloadEmptyProcess();

    boolean enablePreloadLynxMini();

    boolean enablePreloadMini();

    boolean enableUseHostClassLoader();

    JSONObject getBdpXScreenConfig();

    JSONObject getCommonHostAbConfig();

    JSONObject getPluginConfig();

    JSONObject getPreloadMiniappConfig();

    long getSettingDelayTime();
}
