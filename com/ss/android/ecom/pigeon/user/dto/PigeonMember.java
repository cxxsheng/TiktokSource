package com.ss.android.ecom.pigeon.user.dto;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonMember {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final long LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final String LJI;
    public final boolean LJII;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), this.LJI, Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PigeonMember) {
            return CheckNpe.checkEqual(((PigeonMember) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PigeonMember:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public PigeonMember(String alias, String bizRole, int i, long j, String groupSymbol, int i2, boolean z, String conversationId) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(bizRole, "bizRole");
        Intrinsics.checkNotNullParameter(groupSymbol, "groupSymbol");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = j;
        this.LIZIZ = alias;
        this.LIZJ = i;
        this.LIZLLL = bizRole;
        this.LJ = groupSymbol;
        this.LJFF = i2;
        this.LJI = conversationId;
        this.LJII = z;
    }
}
