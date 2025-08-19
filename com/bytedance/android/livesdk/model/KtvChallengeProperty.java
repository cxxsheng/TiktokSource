package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class KtvChallengeProperty {

    @SerializedName("challenge_duration")
    public long challengeDuration;

    @SerializedName("challenge_status")
    public boolean challengeStatus;

    @SerializedName("challenge_target")
    public long challengeTarget;

    @SerializedName("challenge_type")
    public int challengeType;

    public final long getChallengeDuration() {
        return this.challengeDuration;
    }

    public final boolean getChallengeStatus() {
        return this.challengeStatus;
    }

    public final long getChallengeTarget() {
        return this.challengeTarget;
    }

    public final int getChallengeType() {
        return this.challengeType;
    }

    public final void setChallengeDuration(long j) {
        this.challengeDuration = j;
    }

    public final void setChallengeStatus(boolean z) {
        this.challengeStatus = z;
    }

    public final void setChallengeTarget(long j) {
        this.challengeTarget = j;
    }

    public final void setChallengeType(int i) {
        this.challengeType = i;
    }
}
