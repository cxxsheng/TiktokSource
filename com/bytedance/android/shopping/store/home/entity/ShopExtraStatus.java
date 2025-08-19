package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes45.dex */
public final class ShopExtraStatus implements Serializable {

    @SerializedName("extra_status_type")
    public Integer extraStatusType;

    @SerializedName("tag_list")
    public List<? extends ECUrlModel> tagList;

    public final Integer getExtraStatusType() {
        return this.extraStatusType;
    }

    public final List<ECUrlModel> getTagList() {
        return this.tagList;
    }

    public final void setExtraStatusType(Integer num) {
        this.extraStatusType = num;
    }

    public final void setTagList(List<? extends ECUrlModel> list) {
        this.tagList = list;
    }
}
