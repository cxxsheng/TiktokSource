package com.bytedance.android.shopping.store.home.entity;

import X.C600670NaQ;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ECShopMediaInfoModuleDTO implements Serializable {

    @SerializedName("live_info")
    public C600670NaQ liveInfo;

    @SerializedName("show_type")
    public Integer showType;

    @SerializedName("video_infos")
    public List<ShopHeaderVideoInfo> videoInfos;

    public final C600670NaQ getLiveInfo() {
        return this.liveInfo;
    }

    public final Integer getShowType() {
        return this.showType;
    }

    public final List<ShopHeaderVideoInfo> getVideoInfos() {
        return this.videoInfos;
    }

    public final void setLiveInfo(C600670NaQ c600670NaQ) {
        this.liveInfo = c600670NaQ;
    }

    public final void setShowType(Integer num) {
        this.showType = num;
    }

    public final void setVideoInfos(List<ShopHeaderVideoInfo> list) {
        this.videoInfos = list;
    }
}
