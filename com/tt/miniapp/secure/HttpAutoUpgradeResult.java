package com.tt.miniapp.secure;

import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class HttpAutoUpgradeResult {
    public final long costTime;
    public String errMsg;
    public String errType;
    public final String httpsUrl;
    public final boolean isSuccess;
    public final BdpNetResponse netResponse;

    public final HttpAutoUpgradeResult copy(String httpsUrl, boolean z, long j, BdpNetResponse bdpNetResponse, String str, String str2) {
        Intrinsics.checkNotNullParameter(httpsUrl, "httpsUrl");
        return new HttpAutoUpgradeResult(httpsUrl, z, j, bdpNetResponse, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpAutoUpgradeResult)) {
            return false;
        }
        HttpAutoUpgradeResult httpAutoUpgradeResult = (HttpAutoUpgradeResult) obj;
        return Intrinsics.areEqual(this.httpsUrl, httpAutoUpgradeResult.httpsUrl) && this.isSuccess == httpAutoUpgradeResult.isSuccess && this.costTime == httpAutoUpgradeResult.costTime && Intrinsics.areEqual(this.netResponse, httpAutoUpgradeResult.netResponse) && Intrinsics.areEqual(this.errType, httpAutoUpgradeResult.errType) && Intrinsics.areEqual(this.errMsg, httpAutoUpgradeResult.errMsg);
    }

    public int hashCode() {
        int iHashCode = this.httpsUrl.hashCode() * 31;
        int i = this.isSuccess ? 1231 : 1237;
        long j = this.costTime;
        int i2 = (((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        BdpNetResponse bdpNetResponse = this.netResponse;
        int iHashCode2 = (i2 + (bdpNetResponse == null ? 0 : bdpNetResponse.hashCode())) * 31;
        String str = this.errType;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errMsg;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HttpAutoUpgradeResult(httpsUrl=");
        sb.append(this.httpsUrl);
        sb.append(", isSuccess=");
        sb.append(this.isSuccess);
        sb.append(", costTime=");
        sb.append(this.costTime);
        sb.append(", netResponse=");
        sb.append(this.netResponse);
        sb.append(", errType=");
        sb.append(this.errType);
        sb.append(", errMsg=");
        sb.append(this.errMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCostTime() {
        return this.costTime;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final String getErrType() {
        return this.errType;
    }

    public final String getHttpsUrl() {
        return this.httpsUrl;
    }

    public final BdpNetResponse getNetResponse() {
        return this.netResponse;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public final void setErrMsg(String str) {
        this.errMsg = str;
    }

    public final void setErrType(String str) {
        this.errType = str;
    }

    public HttpAutoUpgradeResult(String httpsUrl, boolean z, long j, BdpNetResponse bdpNetResponse, String str, String str2) {
        Intrinsics.checkNotNullParameter(httpsUrl, "httpsUrl");
        this.httpsUrl = httpsUrl;
        this.isSuccess = z;
        this.costTime = j;
        this.netResponse = bdpNetResponse;
        this.errType = str;
        this.errMsg = str2;
    }
}
