package com.bytedance.locallife.aweme.groupon.container.impl.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyC2BffRequestParam {

    @SerializedName("enable")
    public final int enable;

    @SerializedName("type")
    public final String type;

    public final NearbyC2BffRequestParam copy(int i, String str) {
        return new NearbyC2BffRequestParam(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyC2BffRequestParam)) {
            return false;
        }
        NearbyC2BffRequestParam nearbyC2BffRequestParam = (NearbyC2BffRequestParam) obj;
        return this.enable == nearbyC2BffRequestParam.enable && Intrinsics.areEqual(this.type, nearbyC2BffRequestParam.type);
    }

    public int hashCode() {
        int i = this.enable * 31;
        String str = this.type;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2BffRequestParam(enable=");
        sb.append(this.enable);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getEnable() {
        return this.enable;
    }

    public final String getType() {
        return this.type;
    }

    public NearbyC2BffRequestParam() {
        this(0, "dito");
    }

    public NearbyC2BffRequestParam(int i, String str) {
        this.enable = i;
        this.type = str;
    }
}
