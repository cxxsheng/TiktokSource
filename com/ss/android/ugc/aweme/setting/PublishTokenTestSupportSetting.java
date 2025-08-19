package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

@SettingsKey("publish_token_support_test")
/* loaded from: classes21.dex */
public interface PublishTokenTestSupportSetting {

    @Group
    public static final PublishTokenTestSupportConfig VALUE = null;

    /* renamed from: com.ss.android.ugc.aweme.setting.PublishTokenTestSupportSetting$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static PublishTokenTestSupportConfig getValue() {
            return (PublishTokenTestSupportConfig) SettingsManager.getInstance().getValueSafely("publish_token_support_test", PublishTokenTestSupportConfig.class, PublishTokenTestSupportSetting.VALUE);
        }
    }

    public static class PublishTokenTestSupportConfig {

        @SerializedName("drillConfig")
        public JsonElement drillConfig;

        @SerializedName("payload")
        public JsonElement payload;

        @SerializedName("tokenType")
        public String tokenType = "";

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PublishTokenTestSupportConfig{tokenType='");
            sb.append(this.tokenType);
            sb.append('\'');
            sb.append(", payload='");
            sb.append(this.payload);
            sb.append('\'');
            sb.append(", drillConfig='");
            sb.append(this.drillConfig);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }
}
