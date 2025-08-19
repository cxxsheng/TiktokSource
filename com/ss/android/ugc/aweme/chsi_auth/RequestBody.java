package com.ss.android.ugc.aweme.chsi_auth;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RequestBody implements Serializable {

    @SerializedName("educational_background_info")
    public final EducationalBackgroundStruct educationalBackgroundInfo;

    @SerializedName("is_buyer_user")
    public final Boolean isBuyerUser;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("request_additional_params")
    public final String requestAdditionalParams;

    @SerializedName("users")
    public final List<UserInfo> users;

    public final RequestBody copy(String str, String str2, Boolean bool, List<UserInfo> list, EducationalBackgroundStruct educationalBackgroundStruct) {
        return new RequestBody(str, str2, bool, list, educationalBackgroundStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestBody)) {
            return false;
        }
        RequestBody requestBody = (RequestBody) obj;
        return Intrinsics.areEqual(this.productId, requestBody.productId) && Intrinsics.areEqual(this.requestAdditionalParams, requestBody.requestAdditionalParams) && Intrinsics.areEqual(this.isBuyerUser, requestBody.isBuyerUser) && Intrinsics.areEqual(this.users, requestBody.users) && Intrinsics.areEqual(this.educationalBackgroundInfo, requestBody.educationalBackgroundInfo);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.requestAdditionalParams;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isBuyerUser;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<UserInfo> list = this.users;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        EducationalBackgroundStruct educationalBackgroundStruct = this.educationalBackgroundInfo;
        return iHashCode4 + (educationalBackgroundStruct != null ? educationalBackgroundStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestBody(productId=");
        sb.append(this.productId);
        sb.append(", requestAdditionalParams=");
        sb.append(this.requestAdditionalParams);
        sb.append(", isBuyerUser=");
        sb.append(this.isBuyerUser);
        sb.append(", users=");
        sb.append(this.users);
        sb.append(", educationalBackgroundInfo=");
        sb.append(this.educationalBackgroundInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final EducationalBackgroundStruct getEducationalBackgroundInfo() {
        return this.educationalBackgroundInfo;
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

    public RequestBody() {
        this(null, null, null, null, null);
    }

    public RequestBody(String str, String str2, Boolean bool, List<UserInfo> list, EducationalBackgroundStruct educationalBackgroundStruct) {
        this.productId = str;
        this.requestAdditionalParams = str2;
        this.isBuyerUser = bool;
        this.users = list;
        this.educationalBackgroundInfo = educationalBackgroundStruct;
    }
}
