package com.bytedance.ies.im.core.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RebootMiscModel implements Serializable {

    @SerializedName("im_token")
    public final String imToken;

    @SerializedName("is_active_x")
    public final boolean isActiveX;

    @SerializedName("rec_hello_time")
    public final Long recHelloTime;

    public final RebootMiscModel copy(boolean z, String str, Long l) {
        return new RebootMiscModel(z, str, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RebootMiscModel)) {
            return false;
        }
        RebootMiscModel rebootMiscModel = (RebootMiscModel) obj;
        return this.isActiveX == rebootMiscModel.isActiveX && Intrinsics.areEqual(this.imToken, rebootMiscModel.imToken) && Intrinsics.areEqual(this.recHelloTime, rebootMiscModel.recHelloTime);
    }

    public int hashCode() {
        int i = (this.isActiveX ? 1231 : 1237) * 31;
        String str = this.imToken;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.recHelloTime;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RebootMiscModel(isActiveX=");
        sb.append(this.isActiveX);
        sb.append(", imToken=");
        sb.append(this.imToken);
        sb.append(", recHelloTime=");
        sb.append(this.recHelloTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getImToken() {
        return this.imToken;
    }

    public final Long getRecHelloTime() {
        return this.recHelloTime;
    }

    public final boolean isActiveX() {
        return this.isActiveX;
    }

    public RebootMiscModel() {
        this(false, null, -1L);
    }

    public RebootMiscModel(boolean z, String str, Long l) {
        this.isActiveX = z;
        this.imToken = str;
        this.recHelloTime = l;
    }
}
