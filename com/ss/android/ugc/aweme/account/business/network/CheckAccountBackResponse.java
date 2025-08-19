package com.ss.android.ugc.aweme.account.business.network;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CheckAccountBackResponse implements Serializable {

    @SerializedName("BaseResp")
    public BaseResp baseResp;

    @SerializedName("data")
    public CheckAccountBackData data;

    public final CheckAccountBackResponse copy(CheckAccountBackData checkAccountBackData, BaseResp baseResp) {
        return new CheckAccountBackResponse(checkAccountBackData, baseResp);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckAccountBackResponse)) {
            return false;
        }
        CheckAccountBackResponse checkAccountBackResponse = (CheckAccountBackResponse) obj;
        return Intrinsics.areEqual(this.data, checkAccountBackResponse.data) && Intrinsics.areEqual(this.baseResp, checkAccountBackResponse.baseResp);
    }

    public int hashCode() {
        CheckAccountBackData checkAccountBackData = this.data;
        int iHashCode = (checkAccountBackData == null ? 0 : checkAccountBackData.hashCode()) * 31;
        BaseResp baseResp = this.baseResp;
        return iHashCode + (baseResp != null ? baseResp.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckAccountBackResponse(data=");
        sb.append(this.data);
        sb.append(", baseResp=");
        sb.append(this.baseResp);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BaseResp getBaseResp() {
        return this.baseResp;
    }

    public final CheckAccountBackData getData() {
        return this.data;
    }

    public CheckAccountBackResponse() {
        this(null, null);
    }

    public final void setBaseResp(BaseResp baseResp) {
        this.baseResp = baseResp;
    }

    public final void setData(CheckAccountBackData checkAccountBackData) {
        this.data = checkAccountBackData;
    }

    public CheckAccountBackResponse(CheckAccountBackData checkAccountBackData, BaseResp baseResp) {
        this.data = checkAccountBackData;
        this.baseResp = baseResp;
    }
}
