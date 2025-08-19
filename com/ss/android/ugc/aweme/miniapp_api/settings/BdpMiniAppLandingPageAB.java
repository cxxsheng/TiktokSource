package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("iron_man_landing_v2_display_config")
/* loaded from: classes36.dex */
public final class BdpMiniAppLandingPageAB {
    public static final BdpMiniAppLandingPageAB INSTANCE = new BdpMiniAppLandingPageAB();

    @Group
    public static final BdpMiniAppLandingPageConfig VALUE = new BdpMiniAppLandingPageConfig(null, null, null, null);

    public static final class BdpMiniAppLandingPageConfig {

        @SerializedName("disable_config")
        public JsonObject disableConfig;

        @SerializedName("jump_config")
        public JsonObject jumpConfig;

        @SerializedName("android_lynx_height")
        public JsonObject lynxHeight;

        @SerializedName("schema")
        public String schema;

        public final BdpMiniAppLandingPageConfig copy(JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3, String str) {
            return new BdpMiniAppLandingPageConfig(jsonObject, jsonObject2, jsonObject3, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BdpMiniAppLandingPageConfig)) {
                return false;
            }
            BdpMiniAppLandingPageConfig bdpMiniAppLandingPageConfig = (BdpMiniAppLandingPageConfig) obj;
            return Intrinsics.areEqual(this.disableConfig, bdpMiniAppLandingPageConfig.disableConfig) && Intrinsics.areEqual(this.jumpConfig, bdpMiniAppLandingPageConfig.jumpConfig) && Intrinsics.areEqual(this.lynxHeight, bdpMiniAppLandingPageConfig.lynxHeight) && Intrinsics.areEqual(this.schema, bdpMiniAppLandingPageConfig.schema);
        }

        public int hashCode() {
            JsonObject jsonObject = this.disableConfig;
            int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
            JsonObject jsonObject2 = this.jumpConfig;
            int iHashCode2 = (iHashCode + (jsonObject2 == null ? 0 : jsonObject2.hashCode())) * 31;
            JsonObject jsonObject3 = this.lynxHeight;
            int iHashCode3 = (iHashCode2 + (jsonObject3 == null ? 0 : jsonObject3.hashCode())) * 31;
            String str = this.schema;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BdpMiniAppLandingPageConfig(disableConfig=");
            sb.append(this.disableConfig);
            sb.append(", jumpConfig=");
            sb.append(this.jumpConfig);
            sb.append(", lynxHeight=");
            sb.append(this.lynxHeight);
            sb.append(", schema=");
            sb.append(this.schema);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final JsonObject getDisableConfig() {
            return this.disableConfig;
        }

        public final JsonObject getJumpConfig() {
            return this.jumpConfig;
        }

        public final JsonObject getLynxHeight() {
            return this.lynxHeight;
        }

        public final String getSchema() {
            return this.schema;
        }

        public BdpMiniAppLandingPageConfig() {
            this(null, null, null, null);
        }

        public final void setDisableConfig(JsonObject jsonObject) {
            this.disableConfig = jsonObject;
        }

        public final void setJumpConfig(JsonObject jsonObject) {
            this.jumpConfig = jsonObject;
        }

        public final void setLynxHeight(JsonObject jsonObject) {
            this.lynxHeight = jsonObject;
        }

        public final void setSchema(String str) {
            this.schema = str;
        }

        public BdpMiniAppLandingPageConfig(JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3, String str) {
            this.disableConfig = jsonObject;
            this.jumpConfig = jsonObject2;
            this.lynxHeight = jsonObject3;
            this.schema = str;
        }
    }

    public final BdpMiniAppLandingPageConfig getVALUE() {
        return VALUE;
    }

    public final String getSchema() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        BdpMiniAppLandingPageConfig bdpMiniAppLandingPageConfig = VALUE;
        BdpMiniAppLandingPageConfig bdpMiniAppLandingPageConfig2 = (BdpMiniAppLandingPageConfig) settingsManager.getValueSafely("iron_man_landing_v2_display_config", BdpMiniAppLandingPageConfig.class, bdpMiniAppLandingPageConfig);
        if (bdpMiniAppLandingPageConfig2 != null) {
            bdpMiniAppLandingPageConfig = bdpMiniAppLandingPageConfig2;
        }
        String schema = bdpMiniAppLandingPageConfig.getSchema();
        if (schema == null) {
            return "";
        }
        return schema;
    }

    public final int getDisableConfigForEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SettingsManager settingsManager = SettingsManager.getInstance();
        BdpMiniAppLandingPageConfig bdpMiniAppLandingPageConfig = VALUE;
        BdpMiniAppLandingPageConfig bdpMiniAppLandingPageConfig2 = (BdpMiniAppLandingPageConfig) settingsManager.getValueSafely("iron_man_landing_v2_display_config", BdpMiniAppLandingPageConfig.class, bdpMiniAppLandingPageConfig);
        if (bdpMiniAppLandingPageConfig2 != null) {
            bdpMiniAppLandingPageConfig = bdpMiniAppLandingPageConfig2;
        }
        JsonObject disableConfig = bdpMiniAppLandingPageConfig.getDisableConfig();
        if (disableConfig == null || !disableConfig.has(enterFrom)) {
            return 0;
        }
        return disableConfig.get(enterFrom).getAsInt();
    }

    public final boolean getJumpConfigForEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SettingsManager settingsManager = SettingsManager.getInstance();
        BdpMiniAppLandingPageConfig bdpMiniAppLandingPageConfig = VALUE;
        BdpMiniAppLandingPageConfig bdpMiniAppLandingPageConfig2 = (BdpMiniAppLandingPageConfig) settingsManager.getValueSafely("iron_man_landing_v2_display_config", BdpMiniAppLandingPageConfig.class, bdpMiniAppLandingPageConfig);
        if (bdpMiniAppLandingPageConfig2 != null) {
            bdpMiniAppLandingPageConfig = bdpMiniAppLandingPageConfig2;
        }
        JsonObject jumpConfig = bdpMiniAppLandingPageConfig.getJumpConfig();
        if (jumpConfig == null || !jumpConfig.has(enterFrom)) {
            return false;
        }
        return jumpConfig.get(enterFrom).getAsBoolean();
    }

    public final int getLynxHeightConfigForEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SettingsManager settingsManager = SettingsManager.getInstance();
        BdpMiniAppLandingPageConfig bdpMiniAppLandingPageConfig = VALUE;
        BdpMiniAppLandingPageConfig bdpMiniAppLandingPageConfig2 = (BdpMiniAppLandingPageConfig) settingsManager.getValueSafely("iron_man_landing_v2_display_config", BdpMiniAppLandingPageConfig.class, bdpMiniAppLandingPageConfig);
        if (bdpMiniAppLandingPageConfig2 != null) {
            bdpMiniAppLandingPageConfig = bdpMiniAppLandingPageConfig2;
        }
        JsonObject lynxHeight = bdpMiniAppLandingPageConfig.getLynxHeight();
        if (lynxHeight == null || !lynxHeight.has(enterFrom)) {
            return 0;
        }
        return lynxHeight.get(enterFrom).getAsInt();
    }
}
