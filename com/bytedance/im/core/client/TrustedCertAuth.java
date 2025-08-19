package com.bytedance.im.core.client;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class TrustedCertAuth {
    public final String iterVersion;
    public final String sdkCert;
    public final String tsSign;

    public final TrustedCertAuth copy(String str, String str2, String str3) {
        return new TrustedCertAuth(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrustedCertAuth)) {
            return false;
        }
        TrustedCertAuth trustedCertAuth = (TrustedCertAuth) obj;
        return Intrinsics.areEqual(this.sdkCert, trustedCertAuth.sdkCert) && Intrinsics.areEqual(this.tsSign, trustedCertAuth.tsSign) && Intrinsics.areEqual(this.iterVersion, trustedCertAuth.iterVersion);
    }

    public int hashCode() {
        String str = this.sdkCert;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tsSign;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iterVersion;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrustedCertAuth(sdkCert=");
        sb.append(this.sdkCert);
        sb.append(", tsSign=");
        sb.append(this.tsSign);
        sb.append(", iterVersion=");
        sb.append(this.iterVersion);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getIterVersion() {
        return this.iterVersion;
    }

    public final String getSdkCert() {
        return this.sdkCert;
    }

    public final String getTsSign() {
        return this.tsSign;
    }

    public TrustedCertAuth(String str, String str2, String str3) {
        this.sdkCert = str;
        this.tsSign = str2;
        this.iterVersion = str3;
    }
}
