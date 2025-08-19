package com.bytedance.env.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GeckoConfig {

    @SerializedName("envLane")
    public String LIZ;

    @SerializedName("accessKeyType")
    public AccessKeyType accessKeyType;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeckoConfig(accessKeyType=");
        sb.append(this.accessKeyType);
        sb.append(", envLane=");
        sb.append(this.LIZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final AccessKeyType getAccessKeyType() {
        return this.accessKeyType;
    }

    public final String getEnvLane() {
        return this.LIZ;
    }

    public GeckoConfig() {
        this(AccessKeyType.INHOUSE, "");
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final boolean equals(Object obj) {
        Object obj2;
        if (!(obj instanceof GeckoConfig)) {
            obj2 = null;
        } else {
            obj2 = obj;
        }
        GeckoConfig geckoConfig = (GeckoConfig) obj2;
        if (geckoConfig != null) {
            if (this.accessKeyType == geckoConfig.accessKeyType && Intrinsics.areEqual(this.LIZ, geckoConfig.LIZ)) {
                return true;
            }
            return false;
        }
        return super.equals(obj);
    }

    public GeckoConfig(AccessKeyType accessKeyType, String str) {
        this.accessKeyType = accessKeyType;
        this.LIZ = str;
    }
}
