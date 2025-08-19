package com.ss.android.ugc.aweme.friends.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes.dex */
public final class ThirdPartyUserList extends BaseResponse {

    @SerializedName("next_cursor")
    public int cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    @SerializedName("user_list")
    public final List<User> userList;

    /* JADX WARN: Multi-variable type inference failed */
    public ThirdPartyUserList(int i, boolean z, List<? extends User> list, LogPbBean logPbBean) {
        this.cursor = i;
        this.hasMore = z;
        this.userList = list;
        this.logPb = logPbBean;
    }
}
