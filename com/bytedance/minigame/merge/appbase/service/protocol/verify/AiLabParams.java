package com.bytedance.minigame.merge.appbase.service.protocol.verify;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AiLabParams {
    public String busi_type;
    public String merchant_app_id;
    public String merchant_id;
    public String mode;
    public String scene;
    public String source;
    public String uid;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiLabParams{merchant_id='");
        sb.append(this.merchant_id);
        sb.append('\'');
        sb.append(", merchant_app_id='");
        sb.append(this.merchant_app_id);
        sb.append('\'');
        sb.append(", source='");
        sb.append(this.source);
        sb.append('\'');
        sb.append(", busi_type='");
        sb.append(this.busi_type);
        sb.append('\'');
        sb.append(", uid='");
        sb.append(this.uid);
        sb.append('\'');
        sb.append(", scene='");
        sb.append(this.scene);
        sb.append('\'');
        sb.append(", mode='");
        sb.append(this.mode);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public AiLabParams(JSONObject jSONObject) {
        this.merchant_id = jSONObject.optString("merchant_id");
        this.merchant_app_id = jSONObject.optString("merchant_app_id");
        this.busi_type = jSONObject.optString("busi_type");
        this.source = jSONObject.optString("source");
        this.uid = jSONObject.optString("uid");
        this.scene = jSONObject.optString(Scene.SCENE_SERVICE);
        this.mode = jSONObject.optString("mode");
    }
}
