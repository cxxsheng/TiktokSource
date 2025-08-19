package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes13.dex */
public final class LPPConfigResponse extends BaseResponse implements Serializable {

    @SerializedName("data_hash")
    public String dataHash;

    @SerializedName("effective_list")
    public List<String> effectiveList;

    @SerializedName("panel_configs")
    public List<LongPressPanelConfig> longPressPanelConfigs;

    public final String getDataHash() {
        return this.dataHash;
    }

    public final List<String> getEffectiveList() {
        return this.effectiveList;
    }

    public final List<LongPressPanelConfig> getLongPressPanelConfigs() {
        return this.longPressPanelConfigs;
    }

    public final void setDataHash(String str) {
        this.dataHash = str;
    }

    public final void setEffectiveList(List<String> list) {
        this.effectiveList = list;
    }

    public final void setLongPressPanelConfigs(List<LongPressPanelConfig> list) {
        this.longPressPanelConfigs = list;
    }
}
