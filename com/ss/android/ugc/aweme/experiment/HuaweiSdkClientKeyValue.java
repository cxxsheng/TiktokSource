package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HuaweiSdkClientKeyValue {
    public final String api_key;
    public final String client_secret;

    public final HuaweiSdkClientKeyValue copy(String str, String str2) {
        return new HuaweiSdkClientKeyValue(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HuaweiSdkClientKeyValue)) {
            return false;
        }
        HuaweiSdkClientKeyValue huaweiSdkClientKeyValue = (HuaweiSdkClientKeyValue) obj;
        return Intrinsics.areEqual(this.client_secret, huaweiSdkClientKeyValue.client_secret) && Intrinsics.areEqual(this.api_key, huaweiSdkClientKeyValue.api_key);
    }

    public int hashCode() {
        String str = this.client_secret;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.api_key;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HuaweiSdkClientKeyValue(client_secret=");
        sb.append(this.client_secret);
        sb.append(", api_key=");
        sb.append(this.api_key);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getApi_key() {
        return this.api_key;
    }

    public final String getClient_secret() {
        return this.client_secret;
    }

    public HuaweiSdkClientKeyValue() {
        this("", "");
    }

    public HuaweiSdkClientKeyValue(String str, String str2) {
        this.client_secret = str;
        this.api_key = str2;
    }
}
