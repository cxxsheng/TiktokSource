package com.bytedance.bdp.live.livecontainer.sonicgame;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes25.dex */
public final class AuthResult {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AuthResult) {
            return CheckNpe.checkEqual(((AuthResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AuthResult:%s,%s,%s", LIZ());
    }

    public final String getAuthResult() {
        return this.LIZIZ;
    }

    public final String getAuthScope() {
        return this.LIZJ;
    }

    public final boolean isFirstGrant() {
        return this.LIZ;
    }

    public AuthResult(boolean z, String str, String str2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
