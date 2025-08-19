package com.ss.android.ugc.aweme.discover.model;

import X.InterfaceC1183860gnt;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes15.dex */
public class SearchUserList extends SearchApiResult implements InterfaceC1183860gnt {

    @SerializedName("cursor")
    public int cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("type")
    public int type;

    @SerializedName("user_list")
    public List<SearchUser> userList;

    public final int getCursor() {
        return this.cursor;
    }

    public final List<SearchUser> getUserList() {
        return this.userList;
    }

    @Override // X.InterfaceC1183860gnt
    public final boolean hasMore() {
        return this.hasMore;
    }

    @Override // X.InterfaceC1183860gnt
    public final int getListCount() {
        List<SearchUser> list = this.userList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setUserList(List<SearchUser> list) {
        this.userList = list;
    }
}
