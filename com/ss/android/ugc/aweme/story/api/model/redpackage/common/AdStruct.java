package com.ss.android.ugc.aweme.story.api.model.redpackage.common;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes40.dex */
public class AdStruct implements Serializable {

    @SerializedName("ad_name")
    public String adName;

    @SerializedName("ad_id")
    public long id;

    @SerializedName("is_high_level")
    public boolean isHighLevel;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("pic_url")
    public List<UrlModel> picUrlList;

    public String getAdName() {
        return this.adName;
    }

    public long getId() {
        return this.id;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public List<UrlModel> getPicUrlList() {
        return this.picUrlList;
    }

    public boolean isHighLevel() {
        return this.isHighLevel;
    }

    public AdStruct setAdName(String str) {
        this.adName = str;
        return this;
    }

    public AdStruct setHighLevel(boolean z) {
        this.isHighLevel = z;
        return this;
    }

    public AdStruct setId(long j) {
        this.id = j;
        return this;
    }

    public AdStruct setJumpUrl(String str) {
        this.jumpUrl = str;
        return this;
    }

    public AdStruct setPicUrlList(List<UrlModel> list) {
        this.picUrlList = list;
        return this;
    }
}
