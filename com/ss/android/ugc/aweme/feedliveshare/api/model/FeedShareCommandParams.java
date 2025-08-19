package com.ss.android.ugc.aweme.feedliveshare.api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedShareCommandParams implements Serializable {

    @SerializedName("challenge_id")
    public String challengeId;

    @SerializedName("favorite_user_id")
    public String favoriteUserId;

    @SerializedName("feed_type_content")
    public String feedTypeContent;

    @SerializedName("guest_sliding_off")
    public Integer guestSlidingOff;

    @SerializedName("host_sec_user_id")
    public String hostSecUserId;

    @SerializedName("host_sliding_off")
    public Integer hostSlidingOff;

    @SerializedName("host_user_id")
    public String hostUserId;

    @SerializedName("mix_id")
    public String mixId;

    @SerializedName("profile_user_id")
    public String profileUserId;

    @SerializedName("room_id")
    public String roomId;

    @SerializedName("search_word")
    public String searchWord;

    @SerializedName("version")
    public int version;

    @SerializedName("room_provider")
    public int roomProvider = 1;

    @SerializedName("feed_type")
    public int feedType = AwemeListPanelParams.ShareFeedStreamType.RECOMMEND.getValue();

    @Deprecated(message = "后续服务端使用加密uid")
    public static /* synthetic */ void getHostUserId$annotations() {
    }

    public final String getChallengeId() {
        return this.challengeId;
    }

    public final String getFavoriteUserId() {
        return this.favoriteUserId;
    }

    public final int getFeedType() {
        return this.feedType;
    }

    public final String getFeedTypeContent() {
        return this.feedTypeContent;
    }

    public final Integer getGuestSlidingOff() {
        return this.guestSlidingOff;
    }

    public final String getHostSecUserId() {
        return this.hostSecUserId;
    }

    public final Integer getHostSlidingOff() {
        return this.hostSlidingOff;
    }

    public final String getHostUserId() {
        return this.hostUserId;
    }

    public final String getMixId() {
        return this.mixId;
    }

    public final String getProfileUserId() {
        return this.profileUserId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final int getRoomProvider() {
        return this.roomProvider;
    }

    public final String getSearchWord() {
        return this.searchWord;
    }

    public final int getVersion() {
        return this.version;
    }

    public final void setChallengeId(String str) {
        this.challengeId = str;
    }

    public final void setFavoriteUserId(String str) {
        this.favoriteUserId = str;
    }

    public final void setFeedType(int i) {
        this.feedType = i;
    }

    public final void setFeedTypeContent(String str) {
        this.feedTypeContent = str;
    }

    public final void setGuestSlidingOff(Integer num) {
        this.guestSlidingOff = num;
    }

    public final void setHostSecUserId(String str) {
        this.hostSecUserId = str;
    }

    public final void setHostSlidingOff(Integer num) {
        this.hostSlidingOff = num;
    }

    public final void setHostUserId(String str) {
        this.hostUserId = str;
    }

    public final void setMixId(String str) {
        this.mixId = str;
    }

    public final void setProfileUserId(String str) {
        this.profileUserId = str;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setRoomProvider(int i) {
        this.roomProvider = i;
    }

    public final void setSearchWord(String str) {
        this.searchWord = str;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    public final FeedShareCommandParams buildCommonFeedTypeChangedParams(int i, String str) {
        FeedShareCommandParams feedShareCommandParams = new FeedShareCommandParams();
        feedShareCommandParams.roomId = str;
        feedShareCommandParams.roomProvider = this.roomProvider;
        feedShareCommandParams.hostUserId = this.hostUserId;
        feedShareCommandParams.hostSecUserId = this.hostSecUserId;
        feedShareCommandParams.version = this.version;
        feedShareCommandParams.feedType = i;
        feedShareCommandParams.hostSlidingOff = this.hostSlidingOff;
        feedShareCommandParams.guestSlidingOff = this.guestSlidingOff;
        return feedShareCommandParams;
    }

    public final FeedShareCommandParams buildCommonSyncParams(int i, String str, String str2) {
        FeedShareCommandParams feedShareCommandParams = new FeedShareCommandParams();
        feedShareCommandParams.roomId = str2;
        feedShareCommandParams.roomProvider = this.roomProvider;
        feedShareCommandParams.version = i;
        feedShareCommandParams.hostUserId = this.hostUserId;
        feedShareCommandParams.hostSecUserId = str;
        feedShareCommandParams.hostSlidingOff = this.hostSlidingOff;
        feedShareCommandParams.guestSlidingOff = this.guestSlidingOff;
        return feedShareCommandParams;
    }

    public final FeedShareCommandParams buildCommonRoomTypeChangedParams(String hostSecUserId, int i, String str) {
        Intrinsics.checkNotNullParameter(hostSecUserId, "hostSecUserId");
        FeedShareCommandParams feedShareCommandParams = new FeedShareCommandParams();
        feedShareCommandParams.roomId = str;
        feedShareCommandParams.roomProvider = this.roomProvider;
        feedShareCommandParams.version = this.version;
        feedShareCommandParams.hostUserId = this.hostUserId;
        feedShareCommandParams.hostSecUserId = hostSecUserId;
        feedShareCommandParams.feedType = i;
        feedShareCommandParams.hostSlidingOff = this.hostSlidingOff;
        feedShareCommandParams.guestSlidingOff = this.guestSlidingOff;
        return feedShareCommandParams;
    }
}
