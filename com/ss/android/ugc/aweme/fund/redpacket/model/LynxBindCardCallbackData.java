package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LynxBindCardCallbackData implements Serializable {

    @SerializedName("code")
    public final int code;

    @SerializedName("member_biz_order_no")
    public final String memberBizOrderNo;

    @SerializedName("sign_no")
    public final String signNo;

    @SerializedName("token")
    public final String token;

    public final LynxBindCardCallbackData copy(int i, String str, String str2, String str3) {
        return new LynxBindCardCallbackData(i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LynxBindCardCallbackData)) {
            return false;
        }
        LynxBindCardCallbackData lynxBindCardCallbackData = (LynxBindCardCallbackData) obj;
        return this.code == lynxBindCardCallbackData.code && Intrinsics.areEqual(this.signNo, lynxBindCardCallbackData.signNo) && Intrinsics.areEqual(this.token, lynxBindCardCallbackData.token) && Intrinsics.areEqual(this.memberBizOrderNo, lynxBindCardCallbackData.memberBizOrderNo);
    }

    public int hashCode() {
        int i = this.code * 31;
        String str = this.signNo;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.token;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.memberBizOrderNo;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxBindCardCallbackData(code=");
        sb.append(this.code);
        sb.append(", signNo=");
        sb.append(this.signNo);
        sb.append(", token=");
        sb.append(this.token);
        sb.append(", memberBizOrderNo=");
        sb.append(this.memberBizOrderNo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMemberBizOrderNo() {
        return this.memberBizOrderNo;
    }

    public final String getSignNo() {
        return this.signNo;
    }

    public final String getToken() {
        return this.token;
    }

    public LynxBindCardCallbackData() {
        this(0, null, null, null);
    }

    public final boolean isSuccess() {
        if (1 == this.code) {
            return true;
        }
        return false;
    }

    public LynxBindCardCallbackData(int i, String str, String str2, String str3) {
        this.code = i;
        this.signNo = str;
        this.token = str2;
        this.memberBizOrderNo = str3;
    }
}
