package com.ss.android.ecom.pigeon.user.dto;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PigeonParticipatorInfo {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final int LJI;
    public final Map<String, String> LJII;
    public final boolean LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ), this.LJFF, Integer.valueOf(this.LJI), this.LJII, Boolean.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PigeonParticipatorInfo) {
            return CheckNpe.checkEqual(((PigeonParticipatorInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PigeonParticipatorInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String getAvatar() {
        return this.LIZ;
    }

    public final Map<String, String> getExtend() {
        return this.LJII;
    }

    public final String getGroupBizId() {
        return this.LJFF;
    }

    public final String getNickName() {
        return this.LIZIZ;
    }

    public final String getParticipatorBizId() {
        return this.LIZLLL;
    }

    public final int getParticipatorRoleType() {
        return this.LJ;
    }

    public final long getPigeonId() {
        return this.LIZJ;
    }

    public final boolean isSelf() {
        return this.LJIIIIZZ;
    }

    public PigeonParticipatorInfo(String avatar, String nickName, long j, String participatorBizId, int i, String groupBizId, int i2, Map<String, String> extend, boolean z) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(participatorBizId, "participatorBizId");
        Intrinsics.checkNotNullParameter(groupBizId, "groupBizId");
        Intrinsics.checkNotNullParameter(extend, "extend");
        this.LIZ = avatar;
        this.LIZIZ = nickName;
        this.LIZJ = j;
        this.LIZLLL = participatorBizId;
        this.LJ = i;
        this.LJFF = groupBizId;
        this.LJI = i2;
        this.LJII = extend;
        this.LJIIIIZZ = z;
    }
}
