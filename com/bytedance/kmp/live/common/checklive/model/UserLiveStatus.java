package com.bytedance.kmp.live.common.checklive.model;

import X.C0EHW;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class UserLiveStatus {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserLiveStatus)) {
            return false;
        }
        UserLiveStatus userLiveStatus = (UserLiveStatus) obj;
        return Intrinsics.areEqual(this.LIZ, userLiveStatus.LIZ) && Intrinsics.areEqual(this.LIZIZ, userLiveStatus.LIZIZ) && Intrinsics.areEqual(this.LIZJ, userLiveStatus.LIZJ) && Intrinsics.areEqual(this.LIZLLL, userLiveStatus.LIZLLL) && Intrinsics.areEqual(this.LJ, userLiveStatus.LJ) && Intrinsics.areEqual(this.LJFF, userLiveStatus.LJFF);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public static final class Companion {
        public final KSerializer<UserLiveStatus> serializer() {
            return C0EHW.LIZ;
        }
    }

    public UserLiveStatus() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = 0L;
        this.LIZLLL = "0";
        this.LJ = 0;
        this.LJFF = null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" userId ");
        sb.append(this.LIZ);
        sb.append(" room_id ");
        sb.append(this.LIZJ);
        sb.append(" liveStatus ");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public UserLiveStatus(int i, Long l, String str, Long l2, String str2, Integer num, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EHW.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = 0L;
        } else {
            this.LIZJ = l2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = "0";
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = 0;
        } else {
            this.LJ = num;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str3;
        }
    }
}
