package com.ss.android.ugc.aweme.ml.feature.portrait.user_profile;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;

/* loaded from: classes36.dex */
public final class SmartUserProfileConfig extends SmartSceneConfig {

    @SerializedName("extra_config")
    public JsonObject extraConfig;

    public final JsonObject getExtraConfig() {
        return this.extraConfig;
    }

    public SmartUserProfileConfig() {
        setResultToPortrait(2);
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{extraConfig:");
        sb.append(FormatExtensionKtKt.toJSONString(this.extraConfig));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setExtraConfig(JsonObject jsonObject) {
        this.extraConfig = jsonObject;
    }
}
