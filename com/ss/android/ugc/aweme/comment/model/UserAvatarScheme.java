package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class UserAvatarScheme implements Serializable {

    @SerializedName("url_common_data")
    public String commonData;

    @SerializedName("avatar_schema_list")
    public List<String> schemeList;

    public final String getCommonData() {
        return this.commonData;
    }

    public final List<String> getSchemeList() {
        return this.schemeList;
    }

    public final void setCommonData(String str) {
        this.commonData = str;
    }

    public final void setSchemeList(List<String> list) {
        this.schemeList = list;
    }
}
