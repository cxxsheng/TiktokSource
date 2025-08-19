package com.ss.android.ugc.aweme.miniluna.idl.vip;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import java.util.Map;
import kotlin.Lazy;

/* loaded from: classes42.dex */
public final class UpsellResponse extends LunaBaseResponse {

    @SerializedName("sell_vip_type")
    public String sellVipType;

    @SerializedName("upsell_infos")
    public Map<String, NetUpsellInfo> upsellInfoMap;

    public final String getSellVipType() {
        return this.sellVipType;
    }

    public final Map<String, NetUpsellInfo> getUpsellInfoMap() {
        return this.upsellInfoMap;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        Lazy lazy = JSONUtil.LIZ;
        return JSONUtil.LIZJ(this, "");
    }

    public final void setSellVipType(String str) {
        this.sellVipType = str;
    }

    public final void setUpsellInfoMap(Map<String, NetUpsellInfo> map) {
        this.upsellInfoMap = map;
    }
}
