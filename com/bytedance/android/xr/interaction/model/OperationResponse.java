package com.bytedance.android.xr.interaction.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OperationResponse implements Serializable {

    @SerializedName("server_version")
    public Long serverVersion;

    public final OperationResponse copy(Long l) {
        return new OperationResponse(l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OperationResponse) && Intrinsics.areEqual(this.serverVersion, ((OperationResponse) obj).serverVersion);
    }

    public int hashCode() {
        Long l = this.serverVersion;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OperationResponse(serverVersion=");
        sb.append(this.serverVersion);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getServerVersion() {
        return this.serverVersion;
    }

    public OperationResponse() {
        this(null);
    }

    public final void setServerVersion(Long l) {
        this.serverVersion = l;
    }

    public OperationResponse(Long l) {
        this.serverVersion = l;
    }
}
