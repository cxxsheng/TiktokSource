package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class CommerceShoppingCartDetail implements Serializable {

    @SerializedName("alliance_open_status")
    public final Integer allianceOpenStatus;

    @SerializedName("has_shopping_cart_authority")
    public final Boolean hasShoppingCartAuthority;

    @SerializedName("is_limited")
    public final Boolean isLimited;

    @SerializedName("pid_bind")
    public final List<ShoppingCartPidBind> pidBinds;

    @SerializedName("shopping_cart_schema")
    public final List<ShoppingCartSchema> shoppingCartSchemas;

    @SerializedName("status_code")
    public final Integer statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final CommerceShoppingCartDetail copy(Integer num, String str, Boolean bool, List<ShoppingCartPidBind> list, Boolean bool2, Integer num2, List<ShoppingCartSchema> list2) {
        return new CommerceShoppingCartDetail(num, str, bool, list, bool2, num2, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommerceShoppingCartDetail)) {
            return false;
        }
        CommerceShoppingCartDetail commerceShoppingCartDetail = (CommerceShoppingCartDetail) obj;
        return Intrinsics.areEqual(this.statusCode, commerceShoppingCartDetail.statusCode) && Intrinsics.areEqual(this.statusMsg, commerceShoppingCartDetail.statusMsg) && Intrinsics.areEqual(this.hasShoppingCartAuthority, commerceShoppingCartDetail.hasShoppingCartAuthority) && Intrinsics.areEqual(this.pidBinds, commerceShoppingCartDetail.pidBinds) && Intrinsics.areEqual(this.isLimited, commerceShoppingCartDetail.isLimited) && Intrinsics.areEqual(this.allianceOpenStatus, commerceShoppingCartDetail.allianceOpenStatus) && Intrinsics.areEqual(this.shoppingCartSchemas, commerceShoppingCartDetail.shoppingCartSchemas);
    }

    public int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.statusMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.hasShoppingCartAuthority;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<ShoppingCartPidBind> list = this.pidBinds;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool2 = this.isLimited;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num2 = this.allianceOpenStatus;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<ShoppingCartSchema> list2 = this.shoppingCartSchemas;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceShoppingCartDetail(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", hasShoppingCartAuthority=");
        sb.append(this.hasShoppingCartAuthority);
        sb.append(", pidBinds=");
        sb.append(this.pidBinds);
        sb.append(", isLimited=");
        sb.append(this.isLimited);
        sb.append(", allianceOpenStatus=");
        sb.append(this.allianceOpenStatus);
        sb.append(", shoppingCartSchemas=");
        sb.append(this.shoppingCartSchemas);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAllianceOpenStatus() {
        return this.allianceOpenStatus;
    }

    public final Boolean getHasShoppingCartAuthority() {
        return this.hasShoppingCartAuthority;
    }

    public final List<ShoppingCartPidBind> getPidBinds() {
        return this.pidBinds;
    }

    public final List<ShoppingCartSchema> getShoppingCartSchemas() {
        return this.shoppingCartSchemas;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final Boolean isLimited() {
        return this.isLimited;
    }

    public CommerceShoppingCartDetail() {
        this(null, null, Boolean.FALSE, null, Boolean.FALSE, 0, null);
    }

    public CommerceShoppingCartDetail(Integer num, String str, Boolean bool, List<ShoppingCartPidBind> list, Boolean bool2, Integer num2, List<ShoppingCartSchema> list2) {
        this.statusCode = num;
        this.statusMsg = str;
        this.hasShoppingCartAuthority = bool;
        this.pidBinds = list;
        this.isLimited = bool2;
        this.allianceOpenStatus = num2;
        this.shoppingCartSchemas = list2;
    }
}
