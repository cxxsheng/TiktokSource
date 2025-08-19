package com.ss.android.ugc.aweme.miniluna.vip.network.bean;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes17.dex */
public final class Assets {

    @SerializedName("asset_infos")
    public List<? extends JsonElement> assetInfoList;

    public final List<JsonElement> getAssetInfoList() {
        return this.assetInfoList;
    }

    public final void setAssetInfoList(List<? extends JsonElement> list) {
        this.assetInfoList = list;
    }
}
