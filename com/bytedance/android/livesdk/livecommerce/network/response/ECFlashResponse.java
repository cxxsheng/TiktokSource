package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ECFlashResponse extends ECApiData implements Serializable {

    @SerializedName("is_auth")
    public int hasAuth;

    @SerializedName("last_category_cids")
    public String ids;

    @SerializedName("sku_auth")
    public boolean isNeedBarCode;

    @SerializedName("has_auth")
    public boolean isNewStyle;

    @SerializedName("is_open")
    public boolean isOpen;

    @SerializedName("last_sku_state")
    public int lastBarCodeState;

    @SerializedName("last_category_name")
    public String names;

    @SerializedName("last_properties")
    public Map<String, String> properties;

    @SerializedName("last_properties_multi")
    public Map<String, ? extends List<String>> properties_adapt_multi;

    @SerializedName("shop_id")
    public String shopId;

    public final ECFlashResponse copy(int i, boolean z, String str, String str2, String str3, Map<String, String> map, boolean z2, boolean z3, int i2, Map<String, ? extends List<String>> map2) {
        return new ECFlashResponse(i, z, str, str2, str3, map, z2, z3, i2, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECFlashResponse)) {
            return false;
        }
        ECFlashResponse eCFlashResponse = (ECFlashResponse) obj;
        return this.hasAuth == eCFlashResponse.hasAuth && this.isOpen == eCFlashResponse.isOpen && Intrinsics.areEqual(this.shopId, eCFlashResponse.shopId) && Intrinsics.areEqual(this.names, eCFlashResponse.names) && Intrinsics.areEqual(this.ids, eCFlashResponse.ids) && Intrinsics.areEqual(this.properties, eCFlashResponse.properties) && this.isNewStyle == eCFlashResponse.isNewStyle && this.isNeedBarCode == eCFlashResponse.isNeedBarCode && this.lastBarCodeState == eCFlashResponse.lastBarCodeState && Intrinsics.areEqual(this.properties_adapt_multi, eCFlashResponse.properties_adapt_multi);
    }

    public int hashCode() {
        int i = ((this.hasAuth * 31) + (this.isOpen ? 1231 : 1237)) * 31;
        String str = this.shopId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.names;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ids;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.properties;
        int iHashCode4 = (((((((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31) + (this.isNewStyle ? 1231 : 1237)) * 31) + (this.isNeedBarCode ? 1231 : 1237)) * 31) + this.lastBarCodeState) * 31;
        Map<String, ? extends List<String>> map2 = this.properties_adapt_multi;
        return iHashCode4 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECFlashResponse(hasAuth=");
        sb.append(this.hasAuth);
        sb.append(", isOpen=");
        sb.append(this.isOpen);
        sb.append(", shopId=");
        sb.append(this.shopId);
        sb.append(", names=");
        sb.append(this.names);
        sb.append(", ids=");
        sb.append(this.ids);
        sb.append(", properties=");
        sb.append(this.properties);
        sb.append(", isNewStyle=");
        sb.append(this.isNewStyle);
        sb.append(", isNeedBarCode=");
        sb.append(this.isNeedBarCode);
        sb.append(", lastBarCodeState=");
        sb.append(this.lastBarCodeState);
        sb.append(", properties_adapt_multi=");
        sb.append(this.properties_adapt_multi);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getHasAuth() {
        return this.hasAuth;
    }

    public final String getIds() {
        return this.ids;
    }

    public final int getLastBarCodeState() {
        return this.lastBarCodeState;
    }

    public final String getNames() {
        return this.names;
    }

    public final Map<String, String> getProperties() {
        return this.properties;
    }

    public final Map<String, List<String>> getProperties_adapt_multi() {
        return this.properties_adapt_multi;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final boolean isNeedBarCode() {
        return this.isNeedBarCode;
    }

    public final boolean isNewStyle() {
        return this.isNewStyle;
    }

    public final boolean isOpen() {
        return this.isOpen;
    }

    public ECFlashResponse() {
        this(0, false, null, null, null, null, false, false, 0, null);
    }

    public final void setHasAuth(int i) {
        this.hasAuth = i;
    }

    public final void setIds(String str) {
        this.ids = str;
    }

    public final void setLastBarCodeState(int i) {
        this.lastBarCodeState = i;
    }

    public final void setNames(String str) {
        this.names = str;
    }

    public final void setNeedBarCode(boolean z) {
        this.isNeedBarCode = z;
    }

    public final void setNewStyle(boolean z) {
        this.isNewStyle = z;
    }

    public final void setOpen(boolean z) {
        this.isOpen = z;
    }

    public final void setProperties(Map<String, String> map) {
        this.properties = map;
    }

    public final void setProperties_adapt_multi(Map<String, ? extends List<String>> map) {
        this.properties_adapt_multi = map;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public ECFlashResponse(int i, boolean z, String str, String str2, String str3, Map<String, String> map, boolean z2, boolean z3, int i2, Map<String, ? extends List<String>> map2) {
        this.hasAuth = i;
        this.isOpen = z;
        this.shopId = str;
        this.names = str2;
        this.ids = str3;
        this.properties = map;
        this.isNewStyle = z2;
        this.isNeedBarCode = z3;
        this.lastBarCodeState = i2;
        this.properties_adapt_multi = map2;
    }
}
