package com.tt.miniapp.audio.module;

import com.bytedance.bdp.bdpbase.util.JsonUtils;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AudioStateModule {
    public int audioId;
    public boolean autoplay;
    public String miniAppId;
    public boolean obeyMuteSwitch;
    public float playbackRate;
    public String shareMode;
    public float volume;

    public abstract String toJSONStr();

    public AudioStateModule(String str) {
        this.playbackRate = 1.0f;
        JSONObject jSONObjectSafeToJsonObj = JsonUtils.safeToJsonObj(str);
        this.audioId = jSONObjectSafeToJsonObj.optInt("audioId");
        this.obeyMuteSwitch = jSONObjectSafeToJsonObj.optBoolean("obeyMuteSwitch");
        this.autoplay = jSONObjectSafeToJsonObj.optBoolean("autoplay");
        this.volume = (float) jSONObjectSafeToJsonObj.optDouble("volume");
        this.playbackRate = (float) jSONObjectSafeToJsonObj.optDouble("playbackRate", 1.0d);
        this.shareMode = jSONObjectSafeToJsonObj.optString("shareMode");
    }
}
