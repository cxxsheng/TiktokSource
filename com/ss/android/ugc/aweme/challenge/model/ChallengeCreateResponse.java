package com.ss.android.ugc.aweme.challenge.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes22.dex */
public class ChallengeCreateResponse {

    @SerializedName("challenge_id")
    public long challengeId;

    @SerializedName("challenge_name")
    public String challengeName;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    public final long LIZ() {
        return this.challengeId;
    }

    public final String LIZIZ() {
        return this.challengeName;
    }

    public final int LIZJ() {
        return this.statusCode;
    }

    public final void LIZLLL() {
        this.statusCode = 10000001;
    }
}
