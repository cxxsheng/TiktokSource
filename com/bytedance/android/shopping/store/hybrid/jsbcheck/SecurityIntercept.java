package com.bytedance.android.shopping.store.hybrid.jsbcheck;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SecurityIntercept {
    public final String jsbName;
    public final String limitParamKey;
    public final String limitParamValue;

    public final SecurityIntercept copy(String str, String str2, String str3) {
        return new SecurityIntercept(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SecurityIntercept)) {
            return false;
        }
        SecurityIntercept securityIntercept = (SecurityIntercept) obj;
        return Intrinsics.areEqual(this.jsbName, securityIntercept.jsbName) && Intrinsics.areEqual(this.limitParamKey, securityIntercept.limitParamKey) && Intrinsics.areEqual(this.limitParamValue, securityIntercept.limitParamValue);
    }

    public int hashCode() {
        String str = this.jsbName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.limitParamKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.limitParamValue;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SecurityIntercept(jsbName=");
        sb.append(this.jsbName);
        sb.append(", limitParamKey=");
        sb.append(this.limitParamKey);
        sb.append(", limitParamValue=");
        sb.append(this.limitParamValue);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJsbName() {
        return this.jsbName;
    }

    public final String getLimitParamKey() {
        return this.limitParamKey;
    }

    public final String getLimitParamValue() {
        return this.limitParamValue;
    }

    public SecurityIntercept(String str, String str2, String str3) {
        this.jsbName = str;
        this.limitParamKey = str2;
        this.limitParamValue = str3;
    }
}
