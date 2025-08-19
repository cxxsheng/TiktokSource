package com.ss.android.ugc.aweme.feed.recommend.list.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import java.util.List;

/* loaded from: classes44.dex */
public final class FamiliarRecommendUserListResponse extends BaseResponse {

    @SerializedName("has_more")
    public Boolean a;

    @SerializedName("cursor")
    public Long b;

    @SerializedName("user_list")
    public List<FriendRecommendLabelUserStruct> c;

    @SerializedName("count")
    public Integer d;

    @SerializedName("item_id")
    public String e;
    public Boolean f;

    public final Integer LJJLIIIJLJLI() {
        return this.d;
    }

    public final List<FriendRecommendLabelUserStruct> LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public FamiliarRecommendUserListResponse() {
        Boolean bool = Boolean.FALSE;
        this.a = bool;
        this.b = 0L;
        this.d = 0;
        this.e = "";
        this.f = bool;
    }

    public final void LJJLIIJ(Integer num) {
        this.d = num;
    }

    public final void LJJLJ(String str) {
        this.e = str;
    }

    public final void LJJLJLI(List<FriendRecommendLabelUserStruct> list) {
        this.c = list;
    }
}
