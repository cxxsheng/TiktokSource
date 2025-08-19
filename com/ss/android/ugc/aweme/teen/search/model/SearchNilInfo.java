package com.ss.android.ugc.aweme.teen.search.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class SearchNilInfo implements Serializable {

    @SerializedName("is_load_more")
    public String isLoadMore;

    @SerializedName("search_nil_item")
    public String nilItem;

    @SerializedName("search_nil_type")
    public Integer nilType;

    @SerializedName("text_type")
    public Integer textType;

    public final String getNilItem() {
        return this.nilItem;
    }

    public final Integer getNilType() {
        return this.nilType;
    }

    public final Integer getTextType() {
        return this.textType;
    }

    public final String isLoadMore() {
        return this.isLoadMore;
    }

    public final void setLoadMore(String str) {
        this.isLoadMore = str;
    }

    public final void setNilItem(String str) {
        this.nilItem = str;
    }

    public final void setNilType(Integer num) {
        this.nilType = num;
    }

    public final void setTextType(Integer num) {
        this.textType = num;
    }
}
