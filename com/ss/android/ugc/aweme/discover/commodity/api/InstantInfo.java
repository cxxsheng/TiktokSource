package com.ss.android.ugc.aweme.discover.commodity.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class InstantInfo implements Serializable {

    @SerializedName("address_source")
    public final String addressSource;

    @SerializedName("cart_schema")
    public final String cartSchema;

    @SerializedName("instant_address")
    public final String instantAddress;

    public final InstantInfo copy(String str, String str2, String str3) {
        return new InstantInfo(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstantInfo)) {
            return false;
        }
        InstantInfo instantInfo = (InstantInfo) obj;
        return Intrinsics.areEqual(this.instantAddress, instantInfo.instantAddress) && Intrinsics.areEqual(this.addressSource, instantInfo.addressSource) && Intrinsics.areEqual(this.cartSchema, instantInfo.cartSchema);
    }

    public int hashCode() {
        String str = this.instantAddress;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.addressSource;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cartSchema;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InstantInfo(instantAddress=");
        sb.append(this.instantAddress);
        sb.append(", addressSource=");
        sb.append(this.addressSource);
        sb.append(", cartSchema=");
        sb.append(this.cartSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAddressSource() {
        return this.addressSource;
    }

    public final String getCartSchema() {
        return this.cartSchema;
    }

    public final String getInstantAddress() {
        return this.instantAddress;
    }

    public InstantInfo() {
        this("", "", "");
    }

    public InstantInfo(String str, String str2, String str3) {
        this.instantAddress = str;
        this.addressSource = str2;
        this.cartSchema = str3;
    }
}
