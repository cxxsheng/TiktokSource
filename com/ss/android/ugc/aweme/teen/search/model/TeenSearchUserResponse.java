package com.ss.android.ugc.aweme.teen.search.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchApiResult;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes22.dex */
public final class TeenSearchUserResponse extends TeenSearchApiResult {

    @SerializedName("type")
    public int a;

    @SerializedName("user_list")
    public List<? extends User> b;

    @SerializedName("cursor")
    public int c;

    @SerializedName("has_more")
    public boolean d;

    @SerializedName("myself_user_id")
    public String e = "";

    @SerializedName("input_keyword")
    public String f = "";

    @SerializedName("search_nil_info")
    public SearchNilInfo g;

    public final int getCursor() {
        return this.c;
    }

    public final boolean getHasMore() {
        return this.d;
    }

    public final List<User> getUserList() {
        return this.b;
    }

    public final void setUserListRequestId() {
        String imprId;
        List<? extends User> list;
        LogPbBean logPb = getLogPb();
        if (logPb != null && (imprId = logPb.getImprId()) != null && imprId.length() != 0 && (list = this.b) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((User) it.next()).setRequestId(imprId);
            }
        }
    }
}
