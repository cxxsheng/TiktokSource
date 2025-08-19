package com.ss.android.ugc.aweme.discover.model.global;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class ChallengeInfo implements Serializable {

    @SerializedName("follow_number")
    public final long followNumber;

    @SerializedName("is_favorited")
    public final int isFavorited;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.followNumber), Integer.valueOf(this.isFavorited)};
    }

    public final ChallengeInfo copy(long j, int i) {
        return new ChallengeInfo(j, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChallengeInfo) {
            return CheckNpe.checkEqual(((ChallengeInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ChallengeInfo:%s,%s", LIZ());
    }

    public final long getFollowNumber() {
        return this.followNumber;
    }

    public final int isFavorited() {
        return this.isFavorited;
    }

    public ChallengeInfo() {
        this(0L, 999);
    }

    public ChallengeInfo(long j, int i) {
        this.followNumber = j;
        this.isFavorited = i;
    }
}
