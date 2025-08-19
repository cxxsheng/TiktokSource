package com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EnterpriseMessageCardRequest implements Serializable {

    @SerializedName("api")
    public final String api;

    @SerializedName("card_id")
    public final String cardId;

    @SerializedName("conv_short_id")
    public final String convShortId;

    @SerializedName("message_id")
    public final String messageId;

    @SerializedName("sec_from_uid")
    public final String secFromUid;

    @SerializedName("value")
    public final String value;

    public final EnterpriseMessageCardRequest copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new EnterpriseMessageCardRequest(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterpriseMessageCardRequest)) {
            return false;
        }
        EnterpriseMessageCardRequest enterpriseMessageCardRequest = (EnterpriseMessageCardRequest) obj;
        return Intrinsics.areEqual(this.secFromUid, enterpriseMessageCardRequest.secFromUid) && Intrinsics.areEqual(this.convShortId, enterpriseMessageCardRequest.convShortId) && Intrinsics.areEqual(this.cardId, enterpriseMessageCardRequest.cardId) && Intrinsics.areEqual(this.messageId, enterpriseMessageCardRequest.messageId) && Intrinsics.areEqual(this.api, enterpriseMessageCardRequest.api) && Intrinsics.areEqual(this.value, enterpriseMessageCardRequest.value);
    }

    public int hashCode() {
        String str = this.secFromUid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.convShortId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cardId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.messageId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.api;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.value;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseMessageCardRequest(secFromUid=");
        sb.append(this.secFromUid);
        sb.append(", convShortId=");
        sb.append(this.convShortId);
        sb.append(", cardId=");
        sb.append(this.cardId);
        sb.append(", messageId=");
        sb.append(this.messageId);
        sb.append(", api=");
        sb.append(this.api);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getApi() {
        return this.api;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final String getConvShortId() {
        return this.convShortId;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getSecFromUid() {
        return this.secFromUid;
    }

    public final String getValue() {
        return this.value;
    }

    public EnterpriseMessageCardRequest() {
        this(null, null, null, null, null, null);
    }

    public EnterpriseMessageCardRequest(String str, String str2, String str3, String str4, String str5, String str6) {
        this.secFromUid = str;
        this.convShortId = str2;
        this.cardId = str3;
        this.messageId = str4;
        this.api = str5;
        this.value = str6;
    }
}
