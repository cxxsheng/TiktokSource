package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SecurityToastConfigRequest {

    @SerializedName("biz_id")
    public final Long bizId;

    @SerializedName("conv_short_id")
    public final Long conversationShortId;

    @SerializedName("conv_type")
    public final Long conversionType;

    @SerializedName("dialog_code")
    public final String dialogCode;

    @SerializedName("extra_data")
    public final String extra;

    @SerializedName("opposite_user_id")
    public final String oppositeUserId;

    public final SecurityToastConfigRequest copy(Long l, Long l2, Long l3, String str, String str2, String str3) {
        return new SecurityToastConfigRequest(l, l2, l3, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SecurityToastConfigRequest)) {
            return false;
        }
        SecurityToastConfigRequest securityToastConfigRequest = (SecurityToastConfigRequest) obj;
        return Intrinsics.areEqual(this.bizId, securityToastConfigRequest.bizId) && Intrinsics.areEqual(this.conversionType, securityToastConfigRequest.conversionType) && Intrinsics.areEqual(this.conversationShortId, securityToastConfigRequest.conversationShortId) && Intrinsics.areEqual(this.oppositeUserId, securityToastConfigRequest.oppositeUserId) && Intrinsics.areEqual(this.dialogCode, securityToastConfigRequest.dialogCode) && Intrinsics.areEqual(this.extra, securityToastConfigRequest.extra);
    }

    public int hashCode() {
        Long l = this.bizId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.conversionType;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.conversationShortId;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.oppositeUserId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.dialogCode;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extra;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SecurityToastConfigRequest(bizId=");
        sb.append(this.bizId);
        sb.append(", conversionType=");
        sb.append(this.conversionType);
        sb.append(", conversationShortId=");
        sb.append(this.conversationShortId);
        sb.append(", oppositeUserId=");
        sb.append(this.oppositeUserId);
        sb.append(", dialogCode=");
        sb.append(this.dialogCode);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getBizId() {
        return this.bizId;
    }

    public final Long getConversationShortId() {
        return this.conversationShortId;
    }

    public final Long getConversionType() {
        return this.conversionType;
    }

    public final String getDialogCode() {
        return this.dialogCode;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getOppositeUserId() {
        return this.oppositeUserId;
    }

    public SecurityToastConfigRequest() {
        this(0L, 0L, 0L, "", "", "");
    }

    public SecurityToastConfigRequest(Long l, Long l2, Long l3, String str, String str2, String str3) {
        this.bizId = l;
        this.conversionType = l2;
        this.conversationShortId = l3;
        this.oppositeUserId = str;
        this.dialogCode = str2;
        this.extra = str3;
    }
}
