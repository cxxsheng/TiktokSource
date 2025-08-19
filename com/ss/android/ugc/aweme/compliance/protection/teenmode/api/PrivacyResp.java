package com.ss.android.ugc.aweme.compliance.protection.teenmode.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PrivacyResp {

    @SerializedName("data")
    public final PrivacyData data;

    @SerializedName("errcode")
    public final int errCode;

    @SerializedName("message")
    public final String message;

    public final PrivacyResp copy(String str, PrivacyData privacyData, int i) {
        return new PrivacyResp(str, privacyData, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivacyResp)) {
            return false;
        }
        PrivacyResp privacyResp = (PrivacyResp) obj;
        return Intrinsics.areEqual(this.message, privacyResp.message) && Intrinsics.areEqual(this.data, privacyResp.data) && this.errCode == privacyResp.errCode;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PrivacyData privacyData = this.data;
        return ((iHashCode + (privacyData != null ? privacyData.hashCode() : 0)) * 31) + this.errCode;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacyResp(message=");
        sb.append(this.message);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", errCode=");
        sb.append(this.errCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PrivacyData getData() {
        return this.data;
    }

    public final int getErrCode() {
        return this.errCode;
    }

    public final String getMessage() {
        return this.message;
    }

    public PrivacyResp() {
        this(null, null, 0);
    }

    public PrivacyResp(String str, PrivacyData privacyData, int i) {
        this.message = str;
        this.data = privacyData;
        this.errCode = i;
    }
}
