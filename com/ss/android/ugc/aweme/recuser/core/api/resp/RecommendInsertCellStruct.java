package com.ss.android.ugc.aweme.recuser.core.api.resp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes33.dex */
public final class RecommendInsertCellStruct implements Serializable {

    @SerializedName("offset")
    public final int insertIndex;

    @SerializedName("insert_list")
    public List<? extends User> userList;

    public final int getInsertIndex() {
        return this.insertIndex;
    }

    public final List<User> getUserList() {
        return this.userList;
    }

    public final void setUserList(List<? extends User> list) {
        this.userList = list;
    }
}
