package com.bytedance.caijing.sdk.infra.base.api.sec;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class CertInfo {
    public final String alg;
    public final String dn;
    public final long endTs;
    public final String pubKey;
    public final String sn;
    public final long startTs;
    public final String version;

    public final CertInfo copy(String str, String str2, String str3, long j, long j2, String str4, String str5) {
        return new CertInfo(str, str2, str3, j, j2, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CertInfo)) {
            return false;
        }
        CertInfo certInfo = (CertInfo) obj;
        return Intrinsics.areEqual(this.dn, certInfo.dn) && Intrinsics.areEqual(this.sn, certInfo.sn) && Intrinsics.areEqual(this.version, certInfo.version) && this.startTs == certInfo.startTs && this.endTs == certInfo.endTs && Intrinsics.areEqual(this.alg, certInfo.alg) && Intrinsics.areEqual(this.pubKey, certInfo.pubKey);
    }

    public int hashCode() {
        String str = this.dn;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sn;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.version;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        long j = this.startTs;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.endTs;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str4 = this.alg;
        int iHashCode4 = (i2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.pubKey;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CertInfo(dn=");
        sb.append(this.dn);
        sb.append(", sn=");
        sb.append(this.sn);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", startTs=");
        sb.append(this.startTs);
        sb.append(", endTs=");
        sb.append(this.endTs);
        sb.append(", alg=");
        sb.append(this.alg);
        sb.append(", pubKey=");
        sb.append(this.pubKey);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAlg() {
        return this.alg;
    }

    public final String getDn() {
        return this.dn;
    }

    public final long getEndTs() {
        return this.endTs;
    }

    public final String getPubKey() {
        return this.pubKey;
    }

    public final String getSn() {
        return this.sn;
    }

    public final long getStartTs() {
        return this.startTs;
    }

    public final String getVersion() {
        return this.version;
    }

    public CertInfo(String str, String str2, String str3, long j, long j2, String str4, String str5) {
        this.dn = str;
        this.sn = str2;
        this.version = str3;
        this.startTs = j;
        this.endTs = j2;
        this.alg = str4;
        this.pubKey = str5;
    }
}
