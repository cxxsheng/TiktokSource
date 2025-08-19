package com.ss.android.ugc.aweme.feed.danmaku.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes14.dex */
public final class DanmakuExtraStruct {

    @SerializedName("bubble_search_schema")
    public String bubbleSearchSchema;

    @SerializedName("logo")
    public String logo;

    @SerializedName("nickname")
    public String nickname;

    @SerializedName("style_list")
    public List<DanmakuRichStyle> richStyleList;

    @SerializedName("pendant_id")
    public Integer stickerId;

    @SerializedName("pendant_material_id")
    public Integer stickerMaterialId;

    public final String getBubbleSearchSchema() {
        return this.bubbleSearchSchema;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final List<DanmakuRichStyle> getRichStyleList() {
        return this.richStyleList;
    }

    public final Integer getStickerId() {
        return this.stickerId;
    }

    public final Integer getStickerMaterialId() {
        return this.stickerMaterialId;
    }

    public final void setBubbleSearchSchema(String str) {
        this.bubbleSearchSchema = str;
    }

    public final void setLogo(String str) {
        this.logo = str;
    }

    public final void setNickname(String str) {
        this.nickname = str;
    }

    public final void setRichStyleList(List<DanmakuRichStyle> list) {
        this.richStyleList = list;
    }

    public final void setStickerId(Integer num) {
        this.stickerId = num;
    }

    public final void setStickerMaterialId(Integer num) {
        this.stickerMaterialId = num;
    }
}
