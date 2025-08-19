package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public class BrandBillboard implements Serializable {

    @SerializedName("category_list")
    public List<BrandCategory> categoryList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public List<BrandCategory> getCategoryList() {
        return this.categoryList;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCategoryList(List<BrandCategory> list) {
        this.categoryList = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
