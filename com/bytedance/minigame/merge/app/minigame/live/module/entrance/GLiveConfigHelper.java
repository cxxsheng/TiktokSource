package com.bytedance.minigame.merge.app.minigame.live.module.entrance;

import X.C472780IZd;
import X.C485420Iu1;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GLiveConfigHelper {
    public volatile JSONObject mHostCfgJson;
    public volatile JSONObject mSdkCfgJson;
    public final GameLiveServiceImpl service;

    private final void aSyncLoadData() {
        BdpPool.runOnAsyncIfMain(new ALambdaS842S0100000_11(this, 318));
    }

    public final JSONObject getCfgFromHostFirst() {
        JSONObject jSONObject = this.mHostCfgJson;
        if (jSONObject == null) {
            return C472780IZd.LIZIZ(GameSettings.BDP_GAME_LIVE_CONFIG.toString());
        }
        return jSONObject;
    }

    public GLiveConfigHelper(GameLiveServiceImpl service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
        aSyncLoadData();
    }

    public final JSONObject getJson(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObjectLIZLLL = this.mSdkCfgJson;
        if (jSONObjectLIZLLL == null) {
            this.service.getAppContext().getApplicationContext();
            jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_GAME_LIVE_CONFIG);
            if (jSONObjectLIZLLL == null) {
                jSONObjectLIZLLL = new JSONObject();
            }
        }
        return jSONObjectLIZLLL.optJSONObject(key);
    }

    public final int getInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObjectLIZLLL = this.mSdkCfgJson;
        if (jSONObjectLIZLLL == null) {
            this.service.getAppContext().getApplicationContext();
            jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_GAME_LIVE_CONFIG);
            if (jSONObjectLIZLLL == null) {
                jSONObjectLIZLLL = new JSONObject();
            }
        }
        return jSONObjectLIZLLL.optInt(key, i);
    }

    public final long getLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObjectLIZLLL = this.mSdkCfgJson;
        if (jSONObjectLIZLLL == null) {
            this.service.getAppContext().getApplicationContext();
            jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_GAME_LIVE_CONFIG);
            if (jSONObjectLIZLLL == null) {
                jSONObjectLIZLLL = new JSONObject();
            }
        }
        return jSONObjectLIZLLL.optLong(key, j);
    }

    public final String getString(String key, String def) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(def, "def");
        JSONObject jSONObjectLIZLLL = this.mSdkCfgJson;
        if (jSONObjectLIZLLL == null) {
            this.service.getAppContext().getApplicationContext();
            jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_GAME_LIVE_CONFIG);
            if (jSONObjectLIZLLL == null) {
                jSONObjectLIZLLL = new JSONObject();
            }
        }
        String strOptString = jSONObjectLIZLLL.optString(key, def);
        Intrinsics.checkNotNullExpressionValue(strOptString, "sdkJson.optString(key, def)");
        return strOptString;
    }
}
