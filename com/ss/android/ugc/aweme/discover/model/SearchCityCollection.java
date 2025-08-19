package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchCityCollection implements Serializable {

    @SerializedName("collection_id")
    public String collectionId;

    @SerializedName("video_cnt_display")
    public String countDisplay;

    @SerializedName("first_aweme_index")
    public int firstAwemeIndex;

    @SerializedName("id_list")
    public String idList;

    @SerializedName("img_url")
    public String imageUrl;

    @SerializedName("name")
    public String name;

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final String getCountDisplay() {
        return this.countDisplay;
    }

    public final int getFirstAwemeIndex() {
        return this.firstAwemeIndex;
    }

    public final String getIdList() {
        return this.idList;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final void setCollectionId(String str) {
        this.collectionId = str;
    }

    public final void setCountDisplay(String str) {
        this.countDisplay = str;
    }

    public final void setFirstAwemeIndex(int i) {
        this.firstAwemeIndex = i;
    }

    public final void setIdList(String str) {
        this.idList = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setName(String str) {
        this.name = str;
    }
}
