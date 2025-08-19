package com.bytedance.bpea.entry.api.location.sdk;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LocationCertCheckResult {
    public final int code;
    public final String msg;
    public final LocationParams params;

    public final LocationCertCheckResult copy(int i, String str, LocationParams locationParams) {
        return new LocationCertCheckResult(i, str, locationParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationCertCheckResult)) {
            return false;
        }
        LocationCertCheckResult locationCertCheckResult = (LocationCertCheckResult) obj;
        return this.code == locationCertCheckResult.code && Intrinsics.areEqual(this.msg, locationCertCheckResult.msg) && Intrinsics.areEqual(this.params, locationCertCheckResult.params);
    }

    public int hashCode() {
        int i = this.code * 31;
        String str = this.msg;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        LocationParams locationParams = this.params;
        return iHashCode + (locationParams != null ? locationParams.hashCode() : 0);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final LocationParams getParams() {
        return this.params;
    }

    public final boolean isEmptyCert() {
        if (this.code == -1000) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationCheckResult(code=");
        sb.append(this.code);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", isEmptyCert=");
        sb.append(isEmptyCert());
        sb.append(", params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public LocationCertCheckResult(int i, String str, LocationParams locationParams) {
        this.code = i;
        this.msg = str;
        this.params = locationParams;
    }
}
