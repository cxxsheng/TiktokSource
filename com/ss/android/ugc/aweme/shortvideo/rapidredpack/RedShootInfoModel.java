package com.ss.android.ugc.aweme.shortvideo.rapidredpack;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes9.dex */
public final class RedShootInfoModel {

    @SerializedName("actual_award_num")
    public final int actualAwardNum;

    @SerializedName("coefficient")
    public final float coefficient;

    @SerializedName("is_red_pack")
    public final boolean isRedPack;

    @SerializedName("limit_award_num")
    public final int limitAwardNum;

    @SerializedName("minimum_award_num")
    public final int minimumAwardNum;

    @SerializedName("sticker_type")
    public final int stickerType = -1;

    @SerializedName("toast")
    public final String toast = "";

    @SerializedName("challenge_task_key")
    public final String challengeTaskKey = "";

    public final int getActualAwardNum() {
        return this.actualAwardNum;
    }

    public final String getChallengeTaskKey() {
        return this.challengeTaskKey;
    }

    public final float getCoefficient() {
        return this.coefficient;
    }

    public final int getLimitAwardNum() {
        return this.limitAwardNum;
    }

    public final int getMinimumAwardNum() {
        return this.minimumAwardNum;
    }

    public final int getStickerType() {
        return this.stickerType;
    }

    public final String getToast() {
        return this.toast;
    }

    public final boolean isRedPack() {
        return this.isRedPack;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedShootInfoModel(isRedPack=");
        sb.append(this.isRedPack);
        sb.append(", minimumAwardNum=");
        sb.append(this.minimumAwardNum);
        sb.append(", limitAwardNum=");
        sb.append(this.limitAwardNum);
        sb.append(", actualAwardNum=");
        sb.append(this.actualAwardNum);
        sb.append(", coefficient=");
        sb.append(this.coefficient);
        sb.append(", stickerType=");
        sb.append(this.stickerType);
        sb.append(", toast='");
        sb.append(this.toast);
        sb.append("', challengeTaskKey='");
        sb.append(this.challengeTaskKey);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }
}
