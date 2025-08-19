package com.bytedance.ies.ugc.aweme.learning.cache;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.learning.model.LearnAssembleResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LearningNewFeedCacheData {

    @SerializedName("cur_user_id")
    public String curUserId;

    @SerializedName("did_response")
    public LearnAssembleResponse didResponse;

    @SerializedName("last_time")
    public Long lastTime;

    @SerializedName("uid_response")
    public LearnAssembleResponse uidResponse;

    public final LearningNewFeedCacheData copy(String str, LearnAssembleResponse learnAssembleResponse, LearnAssembleResponse learnAssembleResponse2, Long l) {
        return new LearningNewFeedCacheData(str, learnAssembleResponse, learnAssembleResponse2, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LearningNewFeedCacheData)) {
            return false;
        }
        LearningNewFeedCacheData learningNewFeedCacheData = (LearningNewFeedCacheData) obj;
        return Intrinsics.areEqual(this.curUserId, learningNewFeedCacheData.curUserId) && Intrinsics.areEqual(this.uidResponse, learningNewFeedCacheData.uidResponse) && Intrinsics.areEqual(this.didResponse, learningNewFeedCacheData.didResponse) && Intrinsics.areEqual(this.lastTime, learningNewFeedCacheData.lastTime);
    }

    public int hashCode() {
        String str = this.curUserId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LearnAssembleResponse learnAssembleResponse = this.uidResponse;
        int iHashCode2 = (iHashCode + (learnAssembleResponse == null ? 0 : learnAssembleResponse.hashCode())) * 31;
        LearnAssembleResponse learnAssembleResponse2 = this.didResponse;
        int iHashCode3 = (iHashCode2 + (learnAssembleResponse2 == null ? 0 : learnAssembleResponse2.hashCode())) * 31;
        Long l = this.lastTime;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LearningNewFeedCacheData(curUserId=");
        sb.append(this.curUserId);
        sb.append(", uidResponse=");
        sb.append(this.uidResponse);
        sb.append(", didResponse=");
        sb.append(this.didResponse);
        sb.append(", lastTime=");
        sb.append(this.lastTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCurUserId() {
        return this.curUserId;
    }

    public final LearnAssembleResponse getDidResponse() {
        return this.didResponse;
    }

    public final Long getLastTime() {
        return this.lastTime;
    }

    public final LearnAssembleResponse getUidResponse() {
        return this.uidResponse;
    }

    public LearningNewFeedCacheData() {
        this(GeckoXAdapter.INVALID_BUCKET_ID, null, null, null);
    }

    public final void setCurUserId(String str) {
        this.curUserId = str;
    }

    public final void setDidResponse(LearnAssembleResponse learnAssembleResponse) {
        this.didResponse = learnAssembleResponse;
    }

    public final void setLastTime(Long l) {
        this.lastTime = l;
    }

    public final void setUidResponse(LearnAssembleResponse learnAssembleResponse) {
        this.uidResponse = learnAssembleResponse;
    }

    public final void updateDidData(LearnAssembleResponse learnAssembleResponse) {
        this.didResponse = learnAssembleResponse;
        this.lastTime = Long.valueOf(System.currentTimeMillis());
    }

    public final void updateUidData(String str, LearnAssembleResponse learnAssembleResponse) {
        this.curUserId = str;
        this.uidResponse = learnAssembleResponse;
        this.lastTime = Long.valueOf(System.currentTimeMillis());
    }

    public LearningNewFeedCacheData(String str, LearnAssembleResponse learnAssembleResponse, LearnAssembleResponse learnAssembleResponse2, Long l) {
        this.curUserId = str;
        this.uidResponse = learnAssembleResponse;
        this.didResponse = learnAssembleResponse2;
        this.lastTime = l;
    }
}
