package com.bytedance.locallife.aweme.groupon.guesslike.data;

import X.C987080bgV;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Video;

/* loaded from: classes17.dex */
public final class GuessLikeBizData {

    @SerializedName("ad_data")
    public GuessLikeAdData adData;

    @SerializedName("aweme_id")
    public String aid;

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("detail_request_message")
    public String detailRequestMessage;

    @SerializedName("feed_back_extra_param")
    public String feedBackExtraParam;

    @SerializedName("feed_card_update_req")
    public String feedCardUpdateReq;

    @SerializedName("high_light")
    public final C987080bgV highLightStyle;

    @SerializedName("is_webcasting")
    public boolean isWebcasting;

    @SerializedName("poi_brand")
    public String poiBrand;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("room_id")
    public String roomId;

    @SerializedName("room_play")
    public GuessLikeRoomPlayInfo roomPlay;

    @SerializedName("save_data")
    public JsonObject saveData;

    @SerializedName("type_code_l1")
    public String typeCodeL1;

    @SerializedName("type_code_l2")
    public String typeCodeL2;

    @SerializedName("type_code_l3")
    public String typeCodeL3;

    @SerializedName("video_id")
    public String videoId;

    @SerializedName("video_play")
    public Video videoPlay;

    public final GuessLikeAdData getAdData() {
        return this.adData;
    }

    public final String getAid() {
        return this.aid;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getDetailRequestMessage() {
        return this.detailRequestMessage;
    }

    public final String getFeedBackExtraParam() {
        return this.feedBackExtraParam;
    }

    public final String getFeedCardUpdateReq() {
        return this.feedCardUpdateReq;
    }

    public final C987080bgV getHighLightStyle() {
        return this.highLightStyle;
    }

    public final String getPoiBrand() {
        return this.poiBrand;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final GuessLikeRoomPlayInfo getRoomPlay() {
        return this.roomPlay;
    }

    public final JsonObject getSaveData() {
        return this.saveData;
    }

    public final String getTypeCodeL1() {
        return this.typeCodeL1;
    }

    public final String getTypeCodeL2() {
        return this.typeCodeL2;
    }

    public final String getTypeCodeL3() {
        return this.typeCodeL3;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final Video getVideoPlay() {
        return this.videoPlay;
    }

    public final boolean isWebcasting() {
        return this.isWebcasting;
    }

    public final void setAdData(GuessLikeAdData guessLikeAdData) {
        this.adData = guessLikeAdData;
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setDetailRequestMessage(String str) {
        this.detailRequestMessage = str;
    }

    public final void setFeedBackExtraParam(String str) {
        this.feedBackExtraParam = str;
    }

    public final void setFeedCardUpdateReq(String str) {
        this.feedCardUpdateReq = str;
    }

    public final void setPoiBrand(String str) {
        this.poiBrand = str;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setRoomPlay(GuessLikeRoomPlayInfo guessLikeRoomPlayInfo) {
        this.roomPlay = guessLikeRoomPlayInfo;
    }

    public final void setSaveData(JsonObject jsonObject) {
        this.saveData = jsonObject;
    }

    public final void setTypeCodeL1(String str) {
        this.typeCodeL1 = str;
    }

    public final void setTypeCodeL2(String str) {
        this.typeCodeL2 = str;
    }

    public final void setTypeCodeL3(String str) {
        this.typeCodeL3 = str;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public final void setVideoPlay(Video video) {
        this.videoPlay = video;
    }

    public final void setWebcasting(boolean z) {
        this.isWebcasting = z;
    }
}
