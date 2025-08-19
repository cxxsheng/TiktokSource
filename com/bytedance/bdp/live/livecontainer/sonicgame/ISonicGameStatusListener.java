package com.bytedance.bdp.live.livecontainer.sonicgame;

import com.bytedance.bdp.live.livecontainer.base.ILivePluginStatusListener;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface ISonicGameStatusListener extends ILivePluginStatusListener {
    void onGameConfigLoad(JSONObject jSONObject);
}
