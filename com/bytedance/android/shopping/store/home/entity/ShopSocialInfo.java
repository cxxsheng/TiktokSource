package com.bytedance.android.shopping.store.home.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ShopSocialInfo implements Serializable {

    @SerializedName("show_type")
    public Integer showType;

    @SerializedName("video_infos")
    public List<ShopHeaderVideoInfo> videoInfos;

    @SerializedName("works_num")
    public Integer worksNum;

    @SerializedName("works_num_text")
    public List<String> worksNumString;

    public final Integer getShowType() {
        return this.showType;
    }

    public final List<ShopHeaderVideoInfo> getVideoInfos() {
        return this.videoInfos;
    }

    public final Integer getWorksNum() {
        return this.worksNum;
    }

    public final List<String> getWorksNumString() {
        return this.worksNumString;
    }

    public final void setShowType(Integer num) {
        this.showType = num;
    }

    public final void setVideoInfos(List<ShopHeaderVideoInfo> list) {
        this.videoInfos = list;
    }

    public final void setWorksNum(Integer num) {
        this.worksNum = num;
    }

    public final void setWorksNumString(List<String> list) {
        this.worksNumString = list;
    }
}
