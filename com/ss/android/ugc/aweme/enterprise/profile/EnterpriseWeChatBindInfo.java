package com.ss.android.ugc.aweme.enterprise.profile;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EnterpriseWeChatBindInfo implements Serializable {

    @SerializedName("is_bind_wechat")
    public final Boolean isBind;

    @SerializedName("jump_type")
    public final Integer jumpType;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final EnterpriseWeChatBindInfo copy(Boolean bool, Integer num, String str, int i, String str2) {
        return new EnterpriseWeChatBindInfo(bool, num, str, i, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterpriseWeChatBindInfo)) {
            return false;
        }
        EnterpriseWeChatBindInfo enterpriseWeChatBindInfo = (EnterpriseWeChatBindInfo) obj;
        return Intrinsics.areEqual(this.isBind, enterpriseWeChatBindInfo.isBind) && Intrinsics.areEqual(this.jumpType, enterpriseWeChatBindInfo.jumpType) && Intrinsics.areEqual(this.jumpUrl, enterpriseWeChatBindInfo.jumpUrl) && this.statusCode == enterpriseWeChatBindInfo.statusCode && Intrinsics.areEqual(this.statusMsg, enterpriseWeChatBindInfo.statusMsg);
    }

    public int hashCode() {
        Boolean bool = this.isBind;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.jumpType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.jumpUrl;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.statusCode) * 31;
        String str2 = this.statusMsg;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseWeChatBindInfo(isBind=");
        sb.append(this.isBind);
        sb.append(", jumpType=");
        sb.append(this.jumpType);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getJumpType() {
        return this.jumpType;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final Boolean isBind() {
        return this.isBind;
    }

    public EnterpriseWeChatBindInfo() {
        this(null, null, null, 0, null);
    }

    public EnterpriseWeChatBindInfo(Boolean bool, Integer num, String str, int i, String str2) {
        this.isBind = bool;
        this.jumpType = num;
        this.jumpUrl = str;
        this.statusCode = i;
        this.statusMsg = str2;
    }
}
