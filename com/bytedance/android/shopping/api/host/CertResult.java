package com.bytedance.android.shopping.api.host;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CertResult {
    public final CertStatus LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CertResult)) {
            return false;
        }
        CertResult certResult = (CertResult) obj;
        return Intrinsics.areEqual(this.LIZ, certResult.LIZ) && this.LIZIZ == certResult.LIZIZ && Intrinsics.areEqual(this.LIZJ, certResult.LIZJ) && Intrinsics.areEqual(this.LIZLLL, certResult.LIZLLL) && Intrinsics.areEqual(this.LJ, certResult.LJ);
    }

    public final int hashCode() {
        CertStatus certStatus = this.LIZ;
        int iHashCode = (((certStatus == null ? 0 : certStatus.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.LJ;
        return iHashCode3 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CertResult(status=");
        sb.append(this.LIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZJ);
        sb.append(", ticket=");
        sb.append(this.LIZLLL);
        sb.append(", extraData=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getErrorCode() {
        return this.LIZIZ;
    }

    public final CertStatus getStatus() {
        return this.LIZ;
    }

    public CertResult(CertStatus certStatus, int i, String str, String str2, JSONObject jSONObject) {
        this.LIZ = certStatus;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = jSONObject;
    }
}
