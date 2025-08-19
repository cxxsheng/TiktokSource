package com.ss.android.ugc.aweme.ml.feature.portrait.nearline;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SolariaNearLineRequestBody implements Serializable {

    @SerializedName("client_info")
    public final SolariaNearLineClientInfo clientInfo;

    public final SolariaNearLineRequestBody copy(SolariaNearLineClientInfo solariaNearLineClientInfo) {
        return new SolariaNearLineRequestBody(solariaNearLineClientInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SolariaNearLineRequestBody) && Intrinsics.areEqual(this.clientInfo, ((SolariaNearLineRequestBody) obj).clientInfo);
    }

    public int hashCode() {
        SolariaNearLineClientInfo solariaNearLineClientInfo = this.clientInfo;
        if (solariaNearLineClientInfo == null) {
            return 0;
        }
        return solariaNearLineClientInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SolariaNearLineRequestBody(clientInfo=");
        sb.append(this.clientInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SolariaNearLineClientInfo getClientInfo() {
        return this.clientInfo;
    }

    public SolariaNearLineRequestBody() {
        this(null);
    }

    public SolariaNearLineRequestBody(SolariaNearLineClientInfo solariaNearLineClientInfo) {
        this.clientInfo = solariaNearLineClientInfo;
    }
}
