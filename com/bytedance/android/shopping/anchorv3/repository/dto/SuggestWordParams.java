package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class SuggestWordParams implements Serializable {

    @SerializedName("challenge_id")
    public final String challengeId;

    @SerializedName("extra_info")
    public final ExtraInfo extraInfo;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final String reason;

    public final String getChallengeId() {
        return this.challengeId;
    }

    public final ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public final String getReason() {
        return this.reason;
    }
}
