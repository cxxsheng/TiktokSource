package com.ss.android.ugc.aweme.share.command;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class SchemaDetail implements Serializable {
    public static int HAS_APPOINTMENT = 1;
    public static int NO_APPOINTMENT;

    @SerializedName("ai_search_info")
    public CommandAiSearchInfo aiSearchInfo;

    @SerializedName("long_article")
    public CommandArticleInfo articleInfo;

    @SerializedName("author_username")
    public String authorUserName;

    @SerializedName("backpack")
    public BackPack backPackData;

    @SerializedName("conversation_cell_info")
    public ConversationCellInfoStruct chatInfo;

    @SerializedName("cf_status")
    public int closeFriendStatus;

    @SerializedName("collect_info")
    public CommandCollectionFolder collectInfo;

    @SerializedName("coupon_info")
    public CouponInfo couponInfo;

    @SerializedName("together_live_info")
    public FeedLiveShareCommandStruct feedLiveShareCommandStruct;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("forward_username")
    public String forwardUserName;

    @SerializedName("goods")
    public CommandGood goods;

    @SerializedName("is_friend")
    public boolean isFriend;

    @SerializedName("is_item_visible")
    public boolean isItemVisible;

    @SerializedName("kol_window_name")
    public String kolWindowName;

    @SerializedName("live_room_data")
    public String liveRoomData;

    @SerializedName("long_video")
    public CommandTransLongVideoStruct longVideo;

    @SerializedName("microapp_share_info")
    public CommandTransMicroAppShareInfo microAppShareInfo;

    @SerializedName("mix_name")
    public String mixName;

    @SerializedName("poi_goods_share_info")
    public CommandPoiGoods poiGoodsShareInfo;

    @SerializedName("poi_share_info")
    public CommandPoi poiShareInfo;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("secret")
    public int secret;

    @SerializedName("series_name")
    public String seriesName;

    @SerializedName("sticker_name")
    public String stickerName;

    @SerializedName("challenge")
    public CommandTransChallenge transChallenge;

    @SerializedName("circle")
    public CommandTransCircle transCircle;

    @SerializedName("mix")
    public CommandTransMix transMix;

    @SerializedName("series")
    public CommandTransPlaylet transPlaylet;

    @SerializedName("sticker")
    public CommandTransSticker transSticker;

    @SerializedName("avatar_url")
    public UrlModel userAvartar;

    @SerializedName("user_id")
    public String userId;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public CommandTransVideo video;

    @SerializedName("vs_pro")
    public CommandTransVsProStruct vsPro;

    @SerializedName("live_username")
    public String liveUserName = "";

    @SerializedName("user_nickname")
    public String nickName = "";

    @SerializedName("music_title")
    public String musicTitle = "";

    @SerializedName("poi_name")
    public String poiName = "";

    @SerializedName("has_appointment")
    public int hasAppointment = NO_APPOINTMENT;

    @SerializedName("poi_rank_name")
    public String poiRankName = "";

    @SerializedName("goods_name")
    public String goodsName = "";

    @SerializedName("trends_title")
    public String trendsTitle = "";

    @SerializedName("template_title")
    public String templateTitle = "";

    public CommandAiSearchInfo getAiSearchInfo() {
        return this.aiSearchInfo;
    }

    public CommandArticleInfo getArticleInfo() {
        return this.articleInfo;
    }

    public String getAuthorUserName() {
        return this.authorUserName;
    }

    public BackPack getBackPackData() {
        return this.backPackData;
    }

    public ConversationCellInfoStruct getChatInfo() {
        return this.chatInfo;
    }

    public int getCloseFriendStatus() {
        return this.closeFriendStatus;
    }

    public CommandCollectionFolder getCollectInfo() {
        return this.collectInfo;
    }

    public FeedLiveShareCommandStruct getFeedLiveShareCommandStruct() {
        return this.feedLiveShareCommandStruct;
    }

    public int getFollowStatus() {
        return this.followStatus;
    }

    public String getForwardUserName() {
        return this.forwardUserName;
    }

    public CommandGood getGoods() {
        return this.goods;
    }

    public String getGoodsName() {
        return this.goodsName;
    }

    public int getHasAppointment() {
        return this.hasAppointment;
    }

    public String getKolWindowName() {
        return this.kolWindowName;
    }

    public String getLiveRoomData() {
        return this.liveRoomData;
    }

    public String getLiveUserName() {
        return this.liveUserName;
    }

    public CommandTransLongVideoStruct getLongVideo() {
        return this.longVideo;
    }

    public CommandTransMicroAppShareInfo getMicroAppShareInfo() {
        return this.microAppShareInfo;
    }

    public String getMixName() {
        return this.mixName;
    }

    public String getMusicTitle() {
        return this.musicTitle;
    }

    public String getNickName() {
        return this.nickName;
    }

    public CommandPoiGoods getPoiGoodsShareInfo() {
        return this.poiGoodsShareInfo;
    }

    public String getPoiName() {
        return this.poiName;
    }

    public String getPoiRankName() {
        return this.poiRankName;
    }

    public CommandPoi getPoiShareInfo() {
        return this.poiShareInfo;
    }

    public String getSecUid() {
        return this.secUid;
    }

    public int getSecret() {
        return this.secret;
    }

    public String getSeriesName() {
        return this.seriesName;
    }

    public String getStickerName() {
        return this.stickerName;
    }

    public String getTemplateTitle() {
        return this.templateTitle;
    }

    public CommandTransChallenge getTransChallenge() {
        return this.transChallenge;
    }

    public CommandTransCircle getTransCircle() {
        return this.transCircle;
    }

    public CommandTransMix getTransMix() {
        return this.transMix;
    }

    public CommandTransPlaylet getTransPlaylet() {
        return this.transPlaylet;
    }

    public CommandTransSticker getTransSticker() {
        return this.transSticker;
    }

    public String getTrendsTitle() {
        return this.trendsTitle;
    }

    public UrlModel getUserAvartar() {
        return this.userAvartar;
    }

    public String getUserId() {
        return this.userId;
    }

    public CommandTransVideo getVideo() {
        return this.video;
    }

    public CommandTransVsProStruct getVsPro() {
        return this.vsPro;
    }

    public boolean isFriend() {
        return this.isFriend;
    }

    public boolean isItemVisible() {
        return this.isItemVisible;
    }

    public void setBackPackData(BackPack backPack) {
        this.backPackData = backPack;
    }

    public void setCloseFriendStatus(int i) {
        this.closeFriendStatus = i;
    }

    public void setCollectInfo(CommandCollectionFolder commandCollectionFolder) {
        this.collectInfo = commandCollectionFolder;
    }

    public void setFeedLiveShareCommandStruct(FeedLiveShareCommandStruct feedLiveShareCommandStruct) {
        this.feedLiveShareCommandStruct = feedLiveShareCommandStruct;
    }

    public void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public void setGoods(CommandGood commandGood) {
        this.goods = commandGood;
    }

    public void setGoodsName(String str) {
        this.goodsName = str;
    }

    public void setHasAppointment(int i) {
        this.hasAppointment = i;
    }

    public void setIsFriend(boolean z) {
        this.isFriend = z;
    }

    public void setItemVisible(boolean z) {
        this.isItemVisible = z;
    }

    public void setLiveUserName(String str) {
        this.liveUserName = str;
    }

    public void setLongVideo(CommandTransLongVideoStruct commandTransLongVideoStruct) {
        this.longVideo = commandTransLongVideoStruct;
    }

    public void setMicroAppShareInfo(CommandTransMicroAppShareInfo commandTransMicroAppShareInfo) {
        this.microAppShareInfo = commandTransMicroAppShareInfo;
    }

    public void setMusicTitle(String str) {
        this.musicTitle = str;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setPoiGoodsShareInfo(CommandPoiGoods commandPoiGoods) {
        this.poiGoodsShareInfo = commandPoiGoods;
    }

    public void setPoiName(String str) {
        this.poiName = str;
    }

    public void setPoiShareInfo(CommandPoi commandPoi) {
        this.poiShareInfo = commandPoi;
    }

    public void setSecUid(String str) {
        this.secUid = str;
    }

    public void setSecret(int i) {
        this.secret = i;
    }

    public void setSeriesName(String str) {
        this.seriesName = str;
    }

    public void setTransChallenge(CommandTransChallenge commandTransChallenge) {
        this.transChallenge = commandTransChallenge;
    }

    public void setTransPlaylet(CommandTransPlaylet commandTransPlaylet) {
        this.transPlaylet = commandTransPlaylet;
    }

    public void setTrendsTitle(String str) {
        this.trendsTitle = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setVideo(CommandTransVideo commandTransVideo) {
        this.video = commandTransVideo;
    }
}
