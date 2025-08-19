package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ParticipantDiffInfo {

    @SerializedName("user_id")
    public final Long LIZ;

    @SerializedName("sort_order")
    public final Long LIZIZ;

    @SerializedName("role")
    public final Integer LIZJ;

    @SerializedName(MiPushMessage.KEY_ALIAS)
    public final String LIZLLL;

    @SerializedName("sec_uid")
    public final String LJ;

    @SerializedName("blocked")
    public final Integer LJFF;

    @SerializedName("block_deadline")
    public final Long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParticipantDiffInfo)) {
            return false;
        }
        ParticipantDiffInfo participantDiffInfo = (ParticipantDiffInfo) obj;
        return Intrinsics.areEqual(this.LIZ, participantDiffInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, participantDiffInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, participantDiffInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, participantDiffInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, participantDiffInfo.LJ) && Intrinsics.areEqual(this.LJFF, participantDiffInfo.LJFF) && Intrinsics.areEqual(this.LJI, participantDiffInfo.LJI);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l3 = this.LJI;
        return iHashCode6 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParticipantDiffInfo(userId=");
        sb.append(this.LIZ);
        sb.append(", sortOrder=");
        sb.append(this.LIZIZ);
        sb.append(", role=");
        sb.append(this.LIZJ);
        sb.append(", alias=");
        sb.append(this.LIZLLL);
        sb.append(", secUid=");
        sb.append(this.LJ);
        sb.append(", blocked=");
        sb.append(this.LJFF);
        sb.append(", blockDeadline=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Long LIZIZ() {
        return this.LJI;
    }

    public final Integer LIZJ() {
        return this.LJFF;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final Long LJFF() {
        return this.LIZIZ;
    }

    public final Long LJI() {
        return this.LIZ;
    }

    public ParticipantDiffInfo(Long l, Long l2, Integer num, String str, String str2, Integer num2, Long l3) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = num;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = num2;
        this.LJI = l3;
    }
}
