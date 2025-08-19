package com.bytedance.im.core.client;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RequestZTInfo {
    public final String clientCert;
    public final String clientData;
    public final String iterVersion;
    public final String reePublicKey;
    public final String token;

    public final RequestZTInfo copy(String str, String str2, String str3, String str4, String str5) {
        return new RequestZTInfo(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestZTInfo)) {
            return false;
        }
        RequestZTInfo requestZTInfo = (RequestZTInfo) obj;
        return Intrinsics.areEqual(this.token, requestZTInfo.token) && Intrinsics.areEqual(this.clientCert, requestZTInfo.clientCert) && Intrinsics.areEqual(this.clientData, requestZTInfo.clientData) && Intrinsics.areEqual(this.reePublicKey, requestZTInfo.reePublicKey) && Intrinsics.areEqual(this.iterVersion, requestZTInfo.iterVersion);
    }

    public int hashCode() {
        String str = this.token;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.clientCert;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clientData;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.reePublicKey;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.iterVersion;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestZTInfo(token=");
        sb.append(this.token);
        sb.append(", clientCert=");
        sb.append(this.clientCert);
        sb.append(", clientData=");
        sb.append(this.clientData);
        sb.append(", reePublicKey=");
        sb.append(this.reePublicKey);
        sb.append(", iterVersion=");
        sb.append(this.iterVersion);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getClientCert() {
        return this.clientCert;
    }

    public final String getClientData() {
        return this.clientData;
    }

    public final String getIterVersion() {
        return this.iterVersion;
    }

    public final String getReePublicKey() {
        return this.reePublicKey;
    }

    public final String getToken() {
        return this.token;
    }

    public RequestZTInfo(String str, String str2, String str3, String str4, String str5) {
        this.token = str;
        this.clientCert = str2;
        this.clientData = str3;
        this.reePublicKey = str4;
        this.iterVersion = str5;
    }
}
