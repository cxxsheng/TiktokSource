package com.ss.android.ugc.aweme.im.sdk.chatprofile.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes23.dex */
public final class MemberLimitDataResponse extends BaseResponse implements Serializable {

    @SerializedName("module_items")
    public List<ChooseMemberLimitData> menuList;

    public final List<ChooseMemberLimitData> getMenuList() {
        return this.menuList;
    }

    public final void setMenuList(List<ChooseMemberLimitData> list) {
        this.menuList = list;
    }
}
