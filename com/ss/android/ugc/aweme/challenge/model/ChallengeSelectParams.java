package com.ss.android.ugc.aweme.challenge.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.LiveCircleItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChallengeSelectParams {
    public final long anchorId;
    public final boolean canShowLiveCircle;
    public final Challenge currentSelectChallenge;
    public final LiveCircleItem currentSelectLiveCircle;
    public final String entranceType;
    public final String functionType;
    public final boolean isLiving;
    public final String liveType;
    public final String recommendId;
    public final String roomId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChallengeSelectParams)) {
            return false;
        }
        ChallengeSelectParams challengeSelectParams = (ChallengeSelectParams) obj;
        return Intrinsics.areEqual(this.roomId, challengeSelectParams.roomId) && Intrinsics.areEqual(this.currentSelectChallenge, challengeSelectParams.currentSelectChallenge) && Intrinsics.areEqual(this.currentSelectLiveCircle, challengeSelectParams.currentSelectLiveCircle) && this.isLiving == challengeSelectParams.isLiving && Intrinsics.areEqual(this.entranceType, challengeSelectParams.entranceType) && Intrinsics.areEqual(this.recommendId, challengeSelectParams.recommendId) && this.canShowLiveCircle == challengeSelectParams.canShowLiveCircle && this.anchorId == challengeSelectParams.anchorId && Intrinsics.areEqual(this.liveType, challengeSelectParams.liveType) && Intrinsics.areEqual(this.functionType, challengeSelectParams.functionType);
    }

    public final int hashCode() {
        String str = this.roomId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Challenge challenge = this.currentSelectChallenge;
        int iHashCode2 = (iHashCode + (challenge == null ? 0 : challenge.hashCode())) * 31;
        LiveCircleItem liveCircleItem = this.currentSelectLiveCircle;
        int iHashCode3 = (((((iHashCode2 + (liveCircleItem == null ? 0 : liveCircleItem.hashCode())) * 31) + (this.isLiving ? 1231 : 1237)) * 31) + this.entranceType.hashCode()) * 31;
        String str2 = this.recommendId;
        int iHashCode4 = (((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.canShowLiveCircle ? 1231 : 1237)) * 31;
        long j = this.anchorId;
        return ((((iHashCode4 + ((int) (j ^ (j >>> 32)))) * 31) + this.liveType.hashCode()) * 31) + this.functionType.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChallengeSelectParams(roomId=");
        sb.append(this.roomId);
        sb.append(", currentSelectChallenge=");
        sb.append(this.currentSelectChallenge);
        sb.append(", currentSelectLiveCircle=");
        sb.append(this.currentSelectLiveCircle);
        sb.append(", isLiving=");
        sb.append(this.isLiving);
        sb.append(", entranceType=");
        sb.append(this.entranceType);
        sb.append(", recommendId=");
        sb.append(this.recommendId);
        sb.append(", canShowLiveCircle=");
        sb.append(this.canShowLiveCircle);
        sb.append(", anchorId=");
        sb.append(this.anchorId);
        sb.append(", liveType=");
        sb.append(this.liveType);
        sb.append(", functionType=");
        sb.append(this.functionType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.anchorId;
    }

    public final boolean LIZIZ() {
        return this.canShowLiveCircle;
    }

    public final Challenge LIZJ() {
        return this.currentSelectChallenge;
    }

    public final LiveCircleItem LIZLLL() {
        return this.currentSelectLiveCircle;
    }

    public final String LJ() {
        return this.entranceType;
    }

    public final String LJFF() {
        return this.functionType;
    }

    public final String LJI() {
        return this.liveType;
    }

    public final String LJII() {
        return this.recommendId;
    }

    public final String LJIIIIZZ() {
        return this.roomId;
    }

    public final boolean LJIIIZ() {
        return this.isLiving;
    }

    public ChallengeSelectParams(String str, Challenge challenge, boolean z, String entranceType, boolean z2) {
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        this.roomId = str;
        this.currentSelectChallenge = challenge;
        this.currentSelectLiveCircle = null;
        this.isLiving = z;
        this.entranceType = entranceType;
        this.recommendId = "";
        this.canShowLiveCircle = z2;
        this.anchorId = 0L;
        this.liveType = "";
        this.functionType = "";
    }
}
