package com.ss.android.ugc.aweme.welfare.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ResponseToJs implements Serializable {

    @SerializedName("err_msg")
    public final String errorMessage;

    @SerializedName("code")
    public final Integer responseCode;

    @SerializedName("sunshine")
    public final String sunshineValue;

    public final ResponseToJs copy(Integer num, String str, String str2) {
        return new ResponseToJs(num, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResponseToJs)) {
            return false;
        }
        ResponseToJs responseToJs = (ResponseToJs) obj;
        return Intrinsics.areEqual(this.responseCode, responseToJs.responseCode) && Intrinsics.areEqual(this.errorMessage, responseToJs.errorMessage) && Intrinsics.areEqual(this.sunshineValue, responseToJs.sunshineValue);
    }

    public int hashCode() {
        Integer num = this.responseCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sunshineValue;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResponseToJs(responseCode=");
        sb.append(this.responseCode);
        sb.append(", errorMessage=");
        sb.append(this.errorMessage);
        sb.append(", sunshineValue=");
        sb.append(this.sunshineValue);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final Integer getResponseCode() {
        return this.responseCode;
    }

    public final String getSunshineValue() {
        return this.sunshineValue;
    }

    public ResponseToJs() {
        this(0, "", "0");
    }

    public ResponseToJs(Integer num, String str, String str2) {
        this.responseCode = num;
        this.errorMessage = str;
        this.sunshineValue = str2;
    }
}
