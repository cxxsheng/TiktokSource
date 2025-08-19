package com.ss.android.ugc.aweme.feed.cocreate.panel.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class GetCoCreatorListResponse extends BaseResponse implements Serializable {

    @SerializedName("has_more")
    public Boolean hasMore;

    @SerializedName("user_info_list")
    public List<CoCreatorStruct> userInfoList;

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final List<CoCreatorStruct> getUserInfoList() {
        return this.userInfoList;
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setUserInfoList(List<CoCreatorStruct> list) {
        this.userInfoList = list;
    }
}
