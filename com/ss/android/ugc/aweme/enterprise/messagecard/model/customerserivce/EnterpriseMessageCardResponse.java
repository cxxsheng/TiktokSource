package com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EnterpriseMessageCardResponse implements Serializable {

    @SerializedName("status_code")
    public final String statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("template")
    public final String template;

    @SerializedName("toast")
    public final String toast;

    public final EnterpriseMessageCardResponse copy(String str, String str2, String str3, String str4) {
        return new EnterpriseMessageCardResponse(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterpriseMessageCardResponse)) {
            return false;
        }
        EnterpriseMessageCardResponse enterpriseMessageCardResponse = (EnterpriseMessageCardResponse) obj;
        return Intrinsics.areEqual(this.statusCode, enterpriseMessageCardResponse.statusCode) && Intrinsics.areEqual(this.statusMsg, enterpriseMessageCardResponse.statusMsg) && Intrinsics.areEqual(this.template, enterpriseMessageCardResponse.template) && Intrinsics.areEqual(this.toast, enterpriseMessageCardResponse.toast);
    }

    public int hashCode() {
        String str = this.statusCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.statusMsg;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.template;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.toast;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseMessageCardResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", template=");
        sb.append(this.template);
        sb.append(", toast=");
        sb.append(this.toast);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final String getTemplate() {
        return this.template;
    }

    public final String getToast() {
        return this.toast;
    }

    public EnterpriseMessageCardResponse() {
        this(null, null, null, null);
    }

    public EnterpriseMessageCardResponse(String str, String str2, String str3, String str4) {
        this.statusCode = str;
        this.statusMsg = str2;
        this.template = str3;
        this.toast = str4;
    }
}
