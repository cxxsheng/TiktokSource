package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import X.C1676310tcA;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedDirectPlayCardInfo implements Serializable {

    @SerializedName("mp_id")
    public String appId;
    public String cardId;

    @SerializedName("content_ids")
    public ArrayList<String> contentList;

    @SerializedName("desc")
    public String desc;

    @SerializedName("feed_game_channel")
    public Integer feedGameChannel;

    @SerializedName("feed_game_id")
    public Long feedGameId;
    public long firstFrameTime;

    @SerializedName("game_ad_type")
    public int gameAdType;

    @SerializedName(Scene.SCENE_SERVICE)
    public Integer gameScene = -1;

    @SerializedName("get_feed_count")
    public Integer getFeedCount;

    @SerializedName("is_internal_flow")
    public Boolean isFeedInner;

    @SerializedName("is_inner_jump")
    public boolean isInnerJump;
    public Boolean isLandScape;

    @SerializedName("is_soft_ad")
    public Boolean isSoftAd;

    @SerializedName("is_subscribed")
    public Boolean isSubscribed;

    @SerializedName("is_test_user")
    public Boolean isTestUser;
    public Boolean isUnityNativeGame;

    @SerializedName("joy_stick_url")
    public String joyUrl;

    @SerializedName("jump_icon")
    public String jumpIcon;

    @SerializedName("jump_schema")
    public String jumpSchema;

    @SerializedName("material_id")
    public Long materialId;

    @SerializedName("mp_name")
    public String mpName;
    public long preLaunchTime;

    @SerializedName("schema")
    public String schema;
    public long startSceneTime;

    @SerializedName("timeout_sec")
    public Integer timeoutSec;

    public final String getAppId() {
        return this.appId;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final ArrayList<String> getContentList() {
        return this.contentList;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final Integer getFeedGameChannel() {
        return this.feedGameChannel;
    }

    public final Long getFeedGameId() {
        return this.feedGameId;
    }

    public final long getFirstFrameTime() {
        return this.firstFrameTime;
    }

    public final int getGameAdType() {
        return this.gameAdType;
    }

    public final Integer getGameScene() {
        return this.gameScene;
    }

    public final Integer getGetFeedCount() {
        return this.getFeedCount;
    }

    public final String getJoyUrl() {
        return this.joyUrl;
    }

    public final String getJumpIcon() {
        return this.jumpIcon;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final Long getMaterialId() {
        return this.materialId;
    }

    public final String getMpName() {
        return this.mpName;
    }

    public final long getPreLaunchTime() {
        return this.preLaunchTime;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final long getStartSceneTime() {
        return this.startSceneTime;
    }

    public final Integer getTimeoutSec() {
        return this.timeoutSec;
    }

    public final Boolean isFeedInner() {
        return this.isFeedInner;
    }

    public final boolean isInnerJump() {
        return this.isInnerJump;
    }

    public final Boolean isLandScape() {
        return this.isLandScape;
    }

    public final Boolean isSoftAd() {
        return this.isSoftAd;
    }

    public final Boolean isSubscribed() {
        return this.isSubscribed;
    }

    public final Boolean isTestUser() {
        return this.isTestUser;
    }

    public final Boolean isUnityNativeGame() {
        return this.isUnityNativeGame;
    }

    public FeedDirectPlayCardInfo() {
        Boolean bool = Boolean.FALSE;
        this.isSubscribed = bool;
        this.feedGameId = 0L;
        this.getFeedCount = 1;
        this.isTestUser = bool;
        this.feedGameChannel = 1;
        this.materialId = 0L;
        this.isFeedInner = bool;
        this.preLaunchTime = -1L;
        this.firstFrameTime = -1L;
        this.startSceneTime = -1L;
    }

    public String toString() {
        return "FeedDirectPlayCardInfo(appId=" + this.appId + ", mpName=" + this.mpName + ", desc=" + this.desc + ", schema=" + this.schema + ", joyUrl=" + this.joyUrl + ", gameScene=" + this.gameScene + ", isSubscribed=" + this.isSubscribed + ", contentList=" + this.contentList + ", cardId=" + this.cardId + ", feedGameId=" + this.feedGameId + ", getFeedCount=" + this.getFeedCount + ", isTestUser=" + this.isTestUser + ", isLandScape=" + this.isLandScape + ", isUnityNativeGame=" + this.isUnityNativeGame + ')';
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setContentList(ArrayList<String> arrayList) {
        this.contentList = arrayList;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setFeedGameChannel(Integer num) {
        this.feedGameChannel = num;
    }

    public final void setFeedGameId(Long l) {
        this.feedGameId = l;
    }

    public final void setFeedInner(Boolean bool) {
        this.isFeedInner = bool;
    }

    public final void setFirstFrameTime(long j) {
        this.firstFrameTime = j;
    }

    public final void setGameAdType(int i) {
        this.gameAdType = i;
    }

    public final void setGameScene(Integer num) {
        this.gameScene = num;
    }

    public final void setGetFeedCount(Integer num) {
        this.getFeedCount = num;
    }

    public final void setInnerJump(boolean z) {
        this.isInnerJump = z;
    }

    public final void setJoyUrl(String str) {
        this.joyUrl = str;
    }

    public final void setJumpIcon(String str) {
        this.jumpIcon = str;
    }

    public final void setJumpSchema(String str) {
        this.jumpSchema = str;
    }

    public final void setLandScape(Boolean bool) {
        this.isLandScape = bool;
    }

    public final void setMaterialId(Long l) {
        this.materialId = l;
    }

    public final void setMpName(String str) {
        this.mpName = str;
    }

    public final void setPreLaunchTime(long j) {
        this.preLaunchTime = j;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSoftAd(Boolean bool) {
        this.isSoftAd = bool;
    }

    public final void setStartSceneTime(long j) {
        this.startSceneTime = j;
    }

    public final void setSubscribed(Boolean bool) {
        this.isSubscribed = bool;
    }

    public final void setTestUser(Boolean bool) {
        this.isTestUser = bool;
    }

    public final void setTimeoutSec(Integer num) {
        this.timeoutSec = num;
    }

    public final void setUnityNativeGame(Boolean bool) {
        this.isUnityNativeGame = bool;
    }

    public final void copyReloadData(FeedDirectPlayCardInfo oldFeedDirectPlayCardInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(oldFeedDirectPlayCardInfo, "oldFeedDirectPlayCardInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("copyReloadData: curPlayCardInfo=");
        sb.append(this);
        sb.append(", oldPlayCardInfo=");
        sb.append(oldFeedDirectPlayCardInfo);
        C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
        Boolean bool = this.isLandScape;
        Boolean bool2 = Boolean.TRUE;
        boolean z2 = false;
        if (!Intrinsics.areEqual(bool, bool2) && !Intrinsics.areEqual(oldFeedDirectPlayCardInfo.isLandScape, bool2)) {
            z = false;
        } else {
            z = true;
        }
        this.isLandScape = Boolean.valueOf(z);
        if (Intrinsics.areEqual(this.isUnityNativeGame, bool2) || Intrinsics.areEqual(oldFeedDirectPlayCardInfo.isUnityNativeGame, bool2)) {
            z2 = true;
        }
        this.isUnityNativeGame = Boolean.valueOf(z2);
    }
}
