package com.ss.android.ugc.aweme.setting.ab;

import O.O;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacySettingExplainTextStruct {

    @SerializedName("browsing_recording_setting_text")
    public String browsingRecordingSettingText;

    @SerializedName("favorite_on_item_setting_text")
    public String favoriteOnItemSettingText;

    @SerializedName("friend_comment_setting_text")
    public String friendCommentSettingText;

    @SerializedName("gamecp_player_rank_download_tips")
    public String gamecpDownloadTips;

    @SerializedName("gamecp_player_rank_prop_tips")
    public String gamecpPropTips;

    @SerializedName("live_distribute_on_item_setting_text")
    public String liveDistributeOnItemSettingText;

    @SerializedName("new_recommend_to_familiar_setting_text")
    public String newRecommendToFamiliarSettingText;

    @SerializedName("recommend_goods_to_friend")
    public String recommendGoodsToFriendSettingText;

    @SerializedName("recommend_to_familiar_setting_text")
    public String recommendToFamiliarSettingText;

    @SerializedName("recommend_to_familiar_setting_title")
    public String recommendToFamiliarSettingTitle;

    @SerializedName("secret_first_step_setting_text")
    public String secretFirstStepSettingText;

    @SerializedName("secret_first_step_setting_text_story2")
    public String secretFirstStepSettingTextStory2;

    @SerializedName("secret_second_step_setting_text")
    public String secretSecondStepSettingText;

    @SerializedName("secret_to_public_setting_text")
    public String secretToPublicSettingText;

    @SerializedName("secret_to_public_setting_text_story2")
    public String secretToPublicSettingTextStory2;

    @SerializedName("send_message_tips")
    public String sendMessageTips;

    @SerializedName("show_active_status_setting_text")
    public String showActiveStatusSettingText;

    @SerializedName("show_in_nearby_setting_text")
    public String showInNearbySettingText;

    public final PrivacySettingExplainTextStruct copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18) {
        return new PrivacySettingExplainTextStruct(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivacySettingExplainTextStruct)) {
            return false;
        }
        PrivacySettingExplainTextStruct privacySettingExplainTextStruct = (PrivacySettingExplainTextStruct) obj;
        return Intrinsics.areEqual(this.friendCommentSettingText, privacySettingExplainTextStruct.friendCommentSettingText) && Intrinsics.areEqual(this.browsingRecordingSettingText, privacySettingExplainTextStruct.browsingRecordingSettingText) && Intrinsics.areEqual(this.showActiveStatusSettingText, privacySettingExplainTextStruct.showActiveStatusSettingText) && Intrinsics.areEqual(this.showInNearbySettingText, privacySettingExplainTextStruct.showInNearbySettingText) && Intrinsics.areEqual(this.recommendToFamiliarSettingText, privacySettingExplainTextStruct.recommendToFamiliarSettingText) && Intrinsics.areEqual(this.newRecommendToFamiliarSettingText, privacySettingExplainTextStruct.newRecommendToFamiliarSettingText) && Intrinsics.areEqual(this.secretToPublicSettingText, privacySettingExplainTextStruct.secretToPublicSettingText) && Intrinsics.areEqual(this.secretToPublicSettingTextStory2, privacySettingExplainTextStruct.secretToPublicSettingTextStory2) && Intrinsics.areEqual(this.secretFirstStepSettingText, privacySettingExplainTextStruct.secretFirstStepSettingText) && Intrinsics.areEqual(this.secretFirstStepSettingTextStory2, privacySettingExplainTextStruct.secretFirstStepSettingTextStory2) && Intrinsics.areEqual(this.secretSecondStepSettingText, privacySettingExplainTextStruct.secretSecondStepSettingText) && Intrinsics.areEqual(this.favoriteOnItemSettingText, privacySettingExplainTextStruct.favoriteOnItemSettingText) && Intrinsics.areEqual(this.liveDistributeOnItemSettingText, privacySettingExplainTextStruct.liveDistributeOnItemSettingText) && Intrinsics.areEqual(this.recommendToFamiliarSettingTitle, privacySettingExplainTextStruct.recommendToFamiliarSettingTitle) && Intrinsics.areEqual(this.sendMessageTips, privacySettingExplainTextStruct.sendMessageTips) && Intrinsics.areEqual(this.recommendGoodsToFriendSettingText, privacySettingExplainTextStruct.recommendGoodsToFriendSettingText) && Intrinsics.areEqual(this.gamecpPropTips, privacySettingExplainTextStruct.gamecpPropTips) && Intrinsics.areEqual(this.gamecpDownloadTips, privacySettingExplainTextStruct.gamecpDownloadTips);
    }

    public int hashCode() {
        String str = this.friendCommentSettingText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.browsingRecordingSettingText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.showActiveStatusSettingText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.showInNearbySettingText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.recommendToFamiliarSettingText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.newRecommendToFamiliarSettingText;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.secretToPublicSettingText;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.secretToPublicSettingTextStory2;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.secretFirstStepSettingText;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.secretFirstStepSettingTextStory2;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.secretSecondStepSettingText;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.favoriteOnItemSettingText;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.liveDistributeOnItemSettingText;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.recommendToFamiliarSettingTitle;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.sendMessageTips;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.recommendGoodsToFriendSettingText;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.gamecpPropTips;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.gamecpDownloadTips;
        return iHashCode17 + (str18 != null ? str18.hashCode() : 0);
    }

    public String toString() {
        return O.C("PrivacySettingExplainTextStruct(friendCommentSettingText=", this.friendCommentSettingText, ", browsingRecordingSettingText=", this.browsingRecordingSettingText, ", showActiveStatusSettingText=", this.showActiveStatusSettingText, ", showInNearbySettingText=", this.showInNearbySettingText, ", recommendToFamiliarSettingText=", this.recommendToFamiliarSettingText, ", newRecommendToFamiliarSettingText=", this.newRecommendToFamiliarSettingText, ", secretToPublicSettingText=", this.secretToPublicSettingText, ", secretToPublicSettingTextStory2=", this.secretToPublicSettingTextStory2, ", secretFirstStepSettingText=", this.secretFirstStepSettingText, ", secretFirstStepSettingTextStory2=", this.secretFirstStepSettingTextStory2, ", secretSecondStepSettingText=", this.secretSecondStepSettingText, ", favoriteOnItemSettingText=", this.favoriteOnItemSettingText, ", liveDistributeOnItemSettingText=", this.liveDistributeOnItemSettingText, ", recommendToFamiliarSettingTitle=", this.recommendToFamiliarSettingTitle, ", sendMessageTips=", this.sendMessageTips, ", recommendGoodsToFriendSettingText=", this.recommendGoodsToFriendSettingText, ", gamecpPropTips=", this.gamecpPropTips, ", gamecpDownloadTips=", this.gamecpDownloadTips, ')');
    }

    public final String getBrowsingRecordingSettingText() {
        return this.browsingRecordingSettingText;
    }

    public final String getFavoriteOnItemSettingText() {
        return this.favoriteOnItemSettingText;
    }

    public final String getFriendCommentSettingText() {
        return this.friendCommentSettingText;
    }

    public final String getGamecpDownloadTips() {
        return this.gamecpDownloadTips;
    }

    public final String getGamecpPropTips() {
        return this.gamecpPropTips;
    }

    public final String getLiveDistributeOnItemSettingText() {
        return this.liveDistributeOnItemSettingText;
    }

    public final String getNewRecommendToFamiliarSettingText() {
        return this.newRecommendToFamiliarSettingText;
    }

    public final String getRecommendGoodsToFriendSettingText() {
        return this.recommendGoodsToFriendSettingText;
    }

    public final String getRecommendToFamiliarSettingText() {
        return this.recommendToFamiliarSettingText;
    }

    public final String getRecommendToFamiliarSettingTitle() {
        return this.recommendToFamiliarSettingTitle;
    }

    public final String getSecretFirstStepSettingText() {
        return this.secretFirstStepSettingText;
    }

    public final String getSecretFirstStepSettingTextStory2() {
        return this.secretFirstStepSettingTextStory2;
    }

    public final String getSecretSecondStepSettingText() {
        return this.secretSecondStepSettingText;
    }

    public final String getSecretToPublicSettingText() {
        return this.secretToPublicSettingText;
    }

    public final String getSecretToPublicSettingTextStory2() {
        return this.secretToPublicSettingTextStory2;
    }

    public final String getSendMessageTips() {
        return this.sendMessageTips;
    }

    public final String getShowActiveStatusSettingText() {
        return this.showActiveStatusSettingText;
    }

    public final String getShowInNearbySettingText() {
        return this.showInNearbySettingText;
    }

    public PrivacySettingExplainTextStruct() {
        this("设置后，他人仍可以评论你的作品，但只能看到他互关朋友的评论，因此你收到的点赞和评论可能会减少。", "开启后，可以知道粉丝中谁看过你的作品。同时，你关注的人也会知道你看了 Ta 的作品。浏览记录仅在作品发布 7 天内可查看。", "关闭后，你将无法查看互关朋友的在线状态。同时，互关朋友也无法查看你的在线状态。", "关闭后，你的作品和直播将不会在同城页展示，你的评论、关注、点赞、投稿等也不会展示当前位置。", "关闭后，不会因为你们可能认识、或对方通讯录中存储了你的手机号码，而将你和你的内容推荐给对方。", "关闭后，不会因为你们可能认识、或对方通讯录中存储了你的手机号码，而把你和你的内容推荐给对方。此外，也不会把你的朋友推荐给你的其他朋友。", "任何人都能查看你的作品，也不需要你的批准即可关注你，请注意：待处理的关注请求会直接通过。", BrandService.INSTANCE.getString("任何人都能查看你的作品，也不需要你的批准即可关注你，且你最近发布的3条{social_brand}可能会被非朋友看到，待处理的关注请求会直接通过。"), "仅你的粉丝可以看到你的作品。关注请求需要经过你的批准。", BrandService.INSTANCE.getString("仅你的粉丝可以看到你的作品，你的朋友可以看到你的{social_brand}，关注请求需要经过你的批准。"), "请注意：你收到的点赞和评论可能会减少，因为陌生人将无法看到你的内容，但来自粉丝的互动不受影响。", "设置后，你作品的获赞和你的点赞将被隐藏，同时你也无法查看他人作品下的点赞。", "开启后，你正在看和看过的直播会推荐给互关朋友。", "把我推荐给可能认识的人", "主动发送的私信均可收到回复", "开启后，你买过和加购的商品可能在视频或直播中被推荐给互相关注的朋友。被推荐的商品会展示「朋友买过」标签，但不会展示你的信息。隐私敏感商品不会被推荐。", "若参与玩家榜排行，前10可获直播间内公告奖励。参与上榜后你的游戏道具消费数据将纳入活跃值统计范围，具体可查看《玩家榜说明》。", "若参与玩家榜排行，前10可获直播间内公告奖励。参与上榜后你的游戏下载、安装、激活、使用、消费等活跃行为将用于统计您的活跃值，具体可查看《玩家榜说明》。");
    }

    public final void setBrowsingRecordingSettingText(String str) {
        this.browsingRecordingSettingText = str;
    }

    public final void setFavoriteOnItemSettingText(String str) {
        this.favoriteOnItemSettingText = str;
    }

    public final void setFriendCommentSettingText(String str) {
        this.friendCommentSettingText = str;
    }

    public final void setGamecpDownloadTips(String str) {
        this.gamecpDownloadTips = str;
    }

    public final void setGamecpPropTips(String str) {
        this.gamecpPropTips = str;
    }

    public final void setLiveDistributeOnItemSettingText(String str) {
        this.liveDistributeOnItemSettingText = str;
    }

    public final void setNewRecommendToFamiliarSettingText(String str) {
        this.newRecommendToFamiliarSettingText = str;
    }

    public final void setRecommendGoodsToFriendSettingText(String str) {
        this.recommendGoodsToFriendSettingText = str;
    }

    public final void setRecommendToFamiliarSettingText(String str) {
        this.recommendToFamiliarSettingText = str;
    }

    public final void setRecommendToFamiliarSettingTitle(String str) {
        this.recommendToFamiliarSettingTitle = str;
    }

    public final void setSecretFirstStepSettingText(String str) {
        this.secretFirstStepSettingText = str;
    }

    public final void setSecretFirstStepSettingTextStory2(String str) {
        this.secretFirstStepSettingTextStory2 = str;
    }

    public final void setSecretSecondStepSettingText(String str) {
        this.secretSecondStepSettingText = str;
    }

    public final void setSecretToPublicSettingText(String str) {
        this.secretToPublicSettingText = str;
    }

    public final void setSecretToPublicSettingTextStory2(String str) {
        this.secretToPublicSettingTextStory2 = str;
    }

    public final void setSendMessageTips(String str) {
        this.sendMessageTips = str;
    }

    public final void setShowActiveStatusSettingText(String str) {
        this.showActiveStatusSettingText = str;
    }

    public final void setShowInNearbySettingText(String str) {
        this.showInNearbySettingText = str;
    }

    public PrivacySettingExplainTextStruct(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18) {
        this.friendCommentSettingText = str;
        this.browsingRecordingSettingText = str2;
        this.showActiveStatusSettingText = str3;
        this.showInNearbySettingText = str4;
        this.recommendToFamiliarSettingText = str5;
        this.newRecommendToFamiliarSettingText = str6;
        this.secretToPublicSettingText = str7;
        this.secretToPublicSettingTextStory2 = str8;
        this.secretFirstStepSettingText = str9;
        this.secretFirstStepSettingTextStory2 = str10;
        this.secretSecondStepSettingText = str11;
        this.favoriteOnItemSettingText = str12;
        this.liveDistributeOnItemSettingText = str13;
        this.recommendToFamiliarSettingTitle = str14;
        this.sendMessageTips = str15;
        this.recommendGoodsToFriendSettingText = str16;
        this.gamecpPropTips = str17;
        this.gamecpDownloadTips = str18;
    }
}
