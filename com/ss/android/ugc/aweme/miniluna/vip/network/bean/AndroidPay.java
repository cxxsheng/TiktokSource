package com.ss.android.ugc.aweme.miniluna.vip.network.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class AndroidPay {

    @SerializedName("pay_data")
    public String payData;

    @SerializedName("pay_data_type")
    public String payDataType;

    @SerializedName("pay_type")
    public String payType;

    public final AndroidPay copy(String str, String str2, String str3) {
        return new AndroidPay(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AndroidPay)) {
            return false;
        }
        AndroidPay androidPay = (AndroidPay) obj;
        return Intrinsics.areEqual(this.payData, androidPay.payData) && Intrinsics.areEqual(this.payDataType, androidPay.payDataType) && Intrinsics.areEqual(this.payType, androidPay.payType);
    }

    public int hashCode() {
        String str = this.payData;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.payDataType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.payType;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AndroidPay(payData=");
        sb.append(this.payData);
        sb.append(", payDataType=");
        sb.append(this.payDataType);
        sb.append(", payType=");
        sb.append(this.payType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPayData() {
        return this.payData;
    }

    public final String getPayDataType() {
        return this.payDataType;
    }

    public final String getPayType() {
        return this.payType;
    }

    public AndroidPay() {
        this(null, null, null);
    }

    public final void setPayData(String str) {
        this.payData = str;
    }

    public final void setPayDataType(String str) {
        this.payDataType = str;
    }

    public final void setPayType(String str) {
        this.payType = str;
    }

    public AndroidPay(String str, String str2, String str3) {
        this.payData = str;
        this.payDataType = str2;
        this.payType = str3;
    }
}
