package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes33.dex */
public final class BdpVideoMountSecurityMoneyConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("dialog_schema")
    public final String schema = "aweme://lynxview_popup?gravity=center&url=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fopen%2Fability%2Fdistribute%2Fmp_search_page_douyin%2Fpages%2Ftip_dialog%2Ftemplate.js&width_percent=100&height_percent=100&mask_bg_color=0000003C&mix_container_type=annie";

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getSchema() {
        return this.schema;
    }
}
