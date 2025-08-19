package com.bytedance.android.livesdk.livecommerce.playback.model;

import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ReplayCards;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.model.response.ECPromotionCampaign;
import com.bytedance.android.ec.model.response.ECRitTag;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ExplainPlaybackFinalParams implements Serializable {
    public final Serializable aweme;
    public final List<ECPromotionCampaign> campaignList;
    public final List<ECRitTag> commentaryTags;
    public final ECPromotion ecPromotion;
    public final ReplayCards replayCards;
    public final String replayViewCnt;
    public final Long replayViewNum;
    public final String roomSchema;
    public final long serverTime;
    public final Serializable userInfo;
    public final String v3EventsAdditions;
    public ExplainPlaybackVideoInfo videoInfo;
    public final ECReplayVideo videoInfoV2;

    public final ExplainPlaybackFinalParams copy(ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, String str, ECPromotion eCPromotion, List<ECRitTag> list, List<? extends ECPromotionCampaign> list2, long j, String str2, Serializable serializable, Serializable serializable2, ReplayCards replayCards, String str3, Long l) {
        return new ExplainPlaybackFinalParams(explainPlaybackVideoInfo, eCReplayVideo, str, eCPromotion, list, list2, j, str2, serializable, serializable2, replayCards, str3, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExplainPlaybackFinalParams)) {
            return false;
        }
        ExplainPlaybackFinalParams explainPlaybackFinalParams = (ExplainPlaybackFinalParams) obj;
        return Intrinsics.areEqual(this.videoInfo, explainPlaybackFinalParams.videoInfo) && Intrinsics.areEqual(this.videoInfoV2, explainPlaybackFinalParams.videoInfoV2) && Intrinsics.areEqual(this.v3EventsAdditions, explainPlaybackFinalParams.v3EventsAdditions) && Intrinsics.areEqual(this.ecPromotion, explainPlaybackFinalParams.ecPromotion) && Intrinsics.areEqual(this.commentaryTags, explainPlaybackFinalParams.commentaryTags) && Intrinsics.areEqual(this.campaignList, explainPlaybackFinalParams.campaignList) && this.serverTime == explainPlaybackFinalParams.serverTime && Intrinsics.areEqual(this.roomSchema, explainPlaybackFinalParams.roomSchema) && Intrinsics.areEqual(this.userInfo, explainPlaybackFinalParams.userInfo) && Intrinsics.areEqual(this.aweme, explainPlaybackFinalParams.aweme) && Intrinsics.areEqual(this.replayCards, explainPlaybackFinalParams.replayCards) && Intrinsics.areEqual(this.replayViewCnt, explainPlaybackFinalParams.replayViewCnt) && Intrinsics.areEqual(this.replayViewNum, explainPlaybackFinalParams.replayViewNum);
    }

    public int hashCode() {
        ExplainPlaybackVideoInfo explainPlaybackVideoInfo = this.videoInfo;
        int iHashCode = (explainPlaybackVideoInfo == null ? 0 : explainPlaybackVideoInfo.hashCode()) * 31;
        ECReplayVideo eCReplayVideo = this.videoInfoV2;
        int iHashCode2 = (iHashCode + (eCReplayVideo == null ? 0 : eCReplayVideo.hashCode())) * 31;
        String str = this.v3EventsAdditions;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ECPromotion eCPromotion = this.ecPromotion;
        int iHashCode4 = (iHashCode3 + (eCPromotion == null ? 0 : eCPromotion.hashCode())) * 31;
        List<ECRitTag> list = this.commentaryTags;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<ECPromotionCampaign> list2 = this.campaignList;
        int iHashCode6 = list2 == null ? 0 : list2.hashCode();
        long j = this.serverTime;
        int i = (((iHashCode5 + iHashCode6) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.roomSchema;
        int iHashCode7 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        Serializable serializable = this.userInfo;
        int iHashCode8 = (iHashCode7 + (serializable == null ? 0 : serializable.hashCode())) * 31;
        Serializable serializable2 = this.aweme;
        int iHashCode9 = (iHashCode8 + (serializable2 == null ? 0 : serializable2.hashCode())) * 31;
        ReplayCards replayCards = this.replayCards;
        int iHashCode10 = (iHashCode9 + (replayCards == null ? 0 : replayCards.hashCode())) * 31;
        String str3 = this.replayViewCnt;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.replayViewNum;
        return iHashCode11 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "ExplainPlaybackFinalParams(videoInfo=" + this.videoInfo + ", videoInfoV2=" + this.videoInfoV2 + ", v3EventsAdditions=" + this.v3EventsAdditions + ", ecPromotion=" + this.ecPromotion + ", commentaryTags=" + this.commentaryTags + ", campaignList=" + this.campaignList + ", serverTime=" + this.serverTime + ", roomSchema=" + this.roomSchema + ", userInfo=" + this.userInfo + ", aweme=" + this.aweme + ", replayCards=" + this.replayCards + ", replayViewCnt=" + this.replayViewCnt + ", replayViewNum=" + this.replayViewNum + ')';
    }

    public final Serializable getAweme() {
        return this.aweme;
    }

    public final List<ECPromotionCampaign> getCampaignList() {
        return this.campaignList;
    }

    public final List<ECRitTag> getCommentaryTags() {
        return this.commentaryTags;
    }

    public final ECPromotion getEcPromotion() {
        return this.ecPromotion;
    }

    public final ReplayCards getReplayCards() {
        return this.replayCards;
    }

    public final String getReplayViewCnt() {
        return this.replayViewCnt;
    }

    public final Long getReplayViewNum() {
        return this.replayViewNum;
    }

    public final String getRoomSchema() {
        return this.roomSchema;
    }

    public final long getServerTime() {
        return this.serverTime;
    }

    public final Serializable getUserInfo() {
        return this.userInfo;
    }

    public final String getV3EventsAdditions() {
        return this.v3EventsAdditions;
    }

    public final ExplainPlaybackVideoInfo getVideoInfo() {
        return this.videoInfo;
    }

    public final ECReplayVideo getVideoInfoV2() {
        return this.videoInfoV2;
    }

    public final void setVideoInfo(ExplainPlaybackVideoInfo explainPlaybackVideoInfo) {
        this.videoInfo = explainPlaybackVideoInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExplainPlaybackFinalParams(ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, String str, ECPromotion eCPromotion, List<ECRitTag> list, List<? extends ECPromotionCampaign> list2, long j, String str2, Serializable serializable, Serializable serializable2, ReplayCards replayCards, String str3, Long l) {
        this.videoInfo = explainPlaybackVideoInfo;
        this.videoInfoV2 = eCReplayVideo;
        this.v3EventsAdditions = str;
        this.ecPromotion = eCPromotion;
        this.commentaryTags = list;
        this.campaignList = list2;
        this.serverTime = j;
        this.roomSchema = str2;
        this.userInfo = serializable;
        this.aweme = serializable2;
        this.replayCards = replayCards;
        this.replayViewCnt = str3;
        this.replayViewNum = l;
    }
}
