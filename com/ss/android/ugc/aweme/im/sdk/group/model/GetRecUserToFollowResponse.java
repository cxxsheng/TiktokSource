package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class GetRecUserToFollowResponse implements Serializable {

    @SerializedName("recommend_user_list")
    public List<? extends IMUser> recommendUserList;

    public final List<IMUser> getRecommendUserList() {
        return this.recommendUserList;
    }

    public final void setRecommendUserList(List<? extends IMUser> list) {
        this.recommendUserList = list;
    }
}
