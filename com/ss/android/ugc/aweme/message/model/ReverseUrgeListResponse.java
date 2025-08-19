package com.ss.android.ugc.aweme.message.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.Required;
import java.util.List;

/* loaded from: classes22.dex */
public class ReverseUrgeListResponse extends BaseResponse {

    @SerializedName("total")
    @Required
    public long total;

    @SerializedName("urge_list")
    public List<? extends UrgeUserStruct> urgeList;

    public final List<UrgeUserStruct> LJJLIIIJLJLI() {
        return this.urgeList;
    }
}
