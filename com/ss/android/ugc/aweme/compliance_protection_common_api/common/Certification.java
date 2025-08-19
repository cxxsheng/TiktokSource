package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes22.dex */
public final class Certification implements Serializable {

    @SerializedName("bracket")
    public final int ageBracket;

    @SerializedName("is_verified")
    public final boolean isVerified;

    @SerializedName("need_guardian_verify")
    public final boolean needGuardianVerify;

    @SerializedName("self_verify_ts")
    public final long selfVerifyTimestamp;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.ageBracket), Boolean.valueOf(this.needGuardianVerify), Long.valueOf(this.selfVerifyTimestamp), Boolean.valueOf(this.isVerified)};
    }

    public final Certification copy(int i, boolean z, long j, boolean z2) {
        return new Certification(i, z, j, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Certification) {
            return CheckNpe.checkEqual(((Certification) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Certification:%s,%s,%s,%s", getObjects());
    }

    public final int getAgeBracket() {
        return this.ageBracket;
    }

    public final boolean getNeedGuardianVerify() {
        return this.needGuardianVerify;
    }

    public final long getSelfVerifyTimestamp() {
        return this.selfVerifyTimestamp;
    }

    public final boolean isVerified() {
        return this.isVerified;
    }

    public Certification() {
        this(-1, false, 0L, false);
    }

    public Certification(int i, boolean z, long j, boolean z2) {
        this.ageBracket = i;
        this.needGuardianVerify = z;
        this.selfVerifyTimestamp = j;
        this.isVerified = z2;
    }
}
