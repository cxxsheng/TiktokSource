package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECAskExplainResponse extends ECApiData implements Serializable {

    @SerializedName("ask_explain_status")
    public final String askExplainStatus;

    @SerializedName("user_count")
    public final int userCount;

    public final ECAskExplainResponse copy(String str, int i) {
        return new ECAskExplainResponse(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECAskExplainResponse)) {
            return false;
        }
        ECAskExplainResponse eCAskExplainResponse = (ECAskExplainResponse) obj;
        return Intrinsics.areEqual(this.askExplainStatus, eCAskExplainResponse.askExplainStatus) && this.userCount == eCAskExplainResponse.userCount;
    }

    public int hashCode() {
        String str = this.askExplainStatus;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.userCount;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECAskExplainResponse(askExplainStatus=");
        sb.append(this.askExplainStatus);
        sb.append(", userCount=");
        sb.append(this.userCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAskExplainStatus() {
        return this.askExplainStatus;
    }

    public final int getUserCount() {
        return this.userCount;
    }

    public ECAskExplainResponse() {
        this(null, 0);
    }

    public ECAskExplainResponse(String str, int i) {
        this.askExplainStatus = str;
        this.userCount = i;
    }
}
