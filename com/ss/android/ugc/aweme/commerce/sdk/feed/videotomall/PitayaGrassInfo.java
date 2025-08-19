package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public final class PitayaGrassInfo implements Serializable {

    @SerializedName("gid")
    public final String gid;

    @SerializedName("implicit_interest_lvl")
    public final Integer implicitInterestLvl;

    @SerializedName("trigger_source")
    public final List<String> list;

    @SerializedName("pitaya_alg_info")
    public final PitayaAlgInfo pitayaAlgInfo;

    @SerializedName("pitaya_param")
    public final String pitayaParam;

    @SerializedName("products")
    public final List<List<ProductInfo>> products;

    @SerializedName("should_req_buz_intention")
    public final Boolean shouldReqBuzIntention;

    public final String getGid() {
        return this.gid;
    }

    public final Integer getImplicitInterestLvl() {
        return this.implicitInterestLvl;
    }

    public final List<String> getList() {
        return this.list;
    }

    public final PitayaAlgInfo getPitayaAlgInfo() {
        return this.pitayaAlgInfo;
    }

    public final String getPitayaParam() {
        return this.pitayaParam;
    }

    public final List<List<ProductInfo>> getProducts() {
        return this.products;
    }

    public final Boolean getShouldReqBuzIntention() {
        return this.shouldReqBuzIntention;
    }
}
