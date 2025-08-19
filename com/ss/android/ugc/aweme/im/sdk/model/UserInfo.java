package com.ss.android.ugc.aweme.im.sdk.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;

/* loaded from: classes45.dex */
public final class UserInfo extends BaseResponse {

    @SerializedName("data")
    public List<? extends IMUser> a;

    @SerializedName("owner_sec_uid")
    public String b;

    @SerializedName("next_req_count")
    public Integer c;

    public final List<IMUser> getData() {
        return this.a;
    }

    public final String getOwnerSecUid() {
        return this.b;
    }
}
