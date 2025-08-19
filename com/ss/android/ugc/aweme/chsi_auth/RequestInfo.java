package com.ss.android.ugc.aweme.chsi_auth;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RequestInfo implements Serializable {

    @SerializedName("is_buyer_user")
    public final Boolean isBuyerUser;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("request_additional_params")
    public final String requestAdditionalParams;

    @SerializedName("users")
    public final List<UserInfo> users;

    public final RequestInfo copy(String str, String str2, Boolean bool, List<UserInfo> list) {
        return new RequestInfo(str, str2, bool, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestInfo)) {
            return false;
        }
        RequestInfo requestInfo = (RequestInfo) obj;
        return Intrinsics.areEqual(this.productId, requestInfo.productId) && Intrinsics.areEqual(this.requestAdditionalParams, requestInfo.requestAdditionalParams) && Intrinsics.areEqual(this.isBuyerUser, requestInfo.isBuyerUser) && Intrinsics.areEqual(this.users, requestInfo.users);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.requestAdditionalParams;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isBuyerUser;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<UserInfo> list = this.users;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestInfo(productId=");
        sb.append(this.productId);
        sb.append(", requestAdditionalParams=");
        sb.append(this.requestAdditionalParams);
        sb.append(", isBuyerUser=");
        sb.append(this.isBuyerUser);
        sb.append(", users=");
        sb.append(this.users);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getRequestAdditionalParams() {
        return this.requestAdditionalParams;
    }

    public final List<UserInfo> getUsers() {
        return this.users;
    }

    public final Boolean isBuyerUser() {
        return this.isBuyerUser;
    }

    public RequestInfo() {
        this(null, null, null, null);
    }

    public RequestInfo(String str, String str2, Boolean bool, List<UserInfo> list) {
        this.productId = str;
        this.requestAdditionalParams = str2;
        this.isBuyerUser = bool;
        this.users = list;
    }
}
