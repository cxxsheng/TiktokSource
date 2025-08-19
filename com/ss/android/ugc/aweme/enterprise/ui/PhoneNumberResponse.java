package com.ss.android.ugc.aweme.enterprise.ui;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PhoneNumberResponse implements Serializable {

    @SerializedName("mobile")
    public final String mobile;

    @SerializedName("status_code")
    public final String statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final PhoneNumberResponse copy(String str, String str2, String mobile) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        return new PhoneNumberResponse(str, str2, mobile);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhoneNumberResponse)) {
            return false;
        }
        PhoneNumberResponse phoneNumberResponse = (PhoneNumberResponse) obj;
        return Intrinsics.areEqual(this.statusCode, phoneNumberResponse.statusCode) && Intrinsics.areEqual(this.statusMsg, phoneNumberResponse.statusMsg) && Intrinsics.areEqual(this.mobile, phoneNumberResponse.mobile);
    }

    public int hashCode() {
        String str = this.statusCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.statusMsg;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.mobile.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhoneNumberResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", mobile=");
        sb.append(this.mobile);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public PhoneNumberResponse() {
        this(null, null, "");
    }

    public PhoneNumberResponse(String str, String str2, String mobile) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        this.statusCode = str;
        this.statusMsg = str2;
        this.mobile = mobile;
    }
}
