package com.ss.android.ugc.aweme.challenge.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.LiveCircleItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public class LiveUserJoinedCircleListResponse {

    @SerializedName("data")
    public UserJoinedCircleResponseData data;

    @SerializedName("status_code")
    public int statusCode;

    public static class UserJoinedCircleResponseData {

        @SerializedName("joined_circle_info")
        public List<LiveCircleItem> joinedCircleList;
    }

    public final List<LiveCircleItem> LIZ() {
        if (this.statusCode != 0) {
            return new ArrayList(0);
        }
        UserJoinedCircleResponseData userJoinedCircleResponseData = this.data;
        if (userJoinedCircleResponseData == null) {
            return new ArrayList(0);
        }
        return userJoinedCircleResponseData.joinedCircleList;
    }
}
