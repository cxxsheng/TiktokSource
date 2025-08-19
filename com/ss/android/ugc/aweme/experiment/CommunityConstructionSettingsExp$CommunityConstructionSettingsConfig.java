package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes.dex */
public final class CommunityConstructionSettingsExp$CommunityConstructionSettingsConfig {

    @SerializedName("schema")
    public final String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public CommunityConstructionSettingsExp$CommunityConstructionSettingsConfig() {
        this("https://aweme.snssdk.com/falcon/fe_douyin_security_react/review_center/?hide_nav_bar=1", "社区评审团");
    }

    public CommunityConstructionSettingsExp$CommunityConstructionSettingsConfig(String str, String str2) {
        this.schema = str;
        this.title = str2;
    }
}
