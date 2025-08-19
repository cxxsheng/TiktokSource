package com.ss.android.ugc.aweme.creation;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Basic {

    @SerializedName("owner_android")
    public final String ownerAndroid;

    @SerializedName("owner_ios")
    public final String ownerIos;

    @SerializedName("test_env_prefix")
    public final String testEnvPrefix;

    public final Basic copy(String str, String str2, String str3) {
        return new Basic(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Basic)) {
            return false;
        }
        Basic basic = (Basic) obj;
        return Intrinsics.areEqual(this.testEnvPrefix, basic.testEnvPrefix) && Intrinsics.areEqual(this.ownerIos, basic.ownerIos) && Intrinsics.areEqual(this.ownerAndroid, basic.ownerAndroid);
    }

    public int hashCode() {
        String str = this.testEnvPrefix;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ownerIos;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ownerAndroid;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Basic(testEnvPrefix=");
        sb.append(this.testEnvPrefix);
        sb.append(", ownerIos=");
        sb.append(this.ownerIos);
        sb.append(", ownerAndroid=");
        sb.append(this.ownerAndroid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getOwnerAndroid() {
        return this.ownerAndroid;
    }

    public final String getOwnerIos() {
        return this.ownerIos;
    }

    public final String getTestEnvPrefix() {
        return this.testEnvPrefix;
    }

    public Basic(String str, String str2, String str3) {
        this.testEnvPrefix = str;
        this.ownerIos = str2;
        this.ownerAndroid = str3;
    }
}
