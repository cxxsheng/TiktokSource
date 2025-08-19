package com.ss.android.ugc.aweme.chsi_auth;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class InfoCheckResponse implements Serializable {

    @SerializedName("check_pass")
    public final boolean checkResult;

    @SerializedName("check_unpass_msg")
    public final String failureMsg;

    public final InfoCheckResponse copy(boolean z, String str) {
        return new InfoCheckResponse(z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfoCheckResponse)) {
            return false;
        }
        InfoCheckResponse infoCheckResponse = (InfoCheckResponse) obj;
        return this.checkResult == infoCheckResponse.checkResult && Intrinsics.areEqual(this.failureMsg, infoCheckResponse.failureMsg);
    }

    public int hashCode() {
        int i = (this.checkResult ? 1231 : 1237) * 31;
        String str = this.failureMsg;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfoCheckResponse(checkResult=");
        sb.append(this.checkResult);
        sb.append(", failureMsg=");
        sb.append(this.failureMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCheckResult() {
        return this.checkResult;
    }

    public final String getFailureMsg() {
        return this.failureMsg;
    }

    public InfoCheckResponse() {
        this(false, null);
    }

    public InfoCheckResponse(boolean z, String str) {
        this.checkResult = z;
        this.failureMsg = str;
    }
}
