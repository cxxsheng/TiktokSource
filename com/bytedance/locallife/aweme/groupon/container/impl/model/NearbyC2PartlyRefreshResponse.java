package com.bytedance.locallife.aweme.groupon.container.impl.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes17.dex */
public final class NearbyC2PartlyRefreshResponse extends BaseResponse {

    @SerializedName("feed_update_info")
    public List<FeedUpdateInfo> a;

    @SerializedName("feed_saas_update_info")
    public List<FeedSaasUpdateInfo> b;

    public final List<FeedSaasUpdateInfo> LJJLIIIJLJLI() {
        return this.b;
    }

    public final List<FeedUpdateInfo> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }
}
