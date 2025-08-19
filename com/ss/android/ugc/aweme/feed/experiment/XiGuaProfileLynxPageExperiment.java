package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;

@SettingsKey("aweme_to_xigua_profile_use_lynx")
/* loaded from: classes15.dex */
public final class XiGuaProfileLynxPageExperiment {

    @Group
    public static final Config LIZ = new Config();

    public static final class Config {

        @SerializedName("enabled")
        public int enabled;

        @SerializedName("url")
        public String url;

        public final int getEnabled() {
            return this.enabled;
        }

        public final String getUrl() {
            return this.url;
        }

        public final void setEnabled(int i) {
            this.enabled = i;
        }

        public final void setUrl(String str) {
            this.url = str;
        }
    }
}
