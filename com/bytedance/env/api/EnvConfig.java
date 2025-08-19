package com.bytedance.env.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class EnvConfig {

    @SerializedName("env")
    public EnvType LIZ;

    @SerializedName("lane")
    public String LIZIZ;

    @SerializedName("enabledBOE2")
    public boolean LIZJ;
    public final transient HashMap<String, String> LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnvConfig(env=");
        sb.append(this.LIZ);
        sb.append(", lane=");
        sb.append(this.LIZIZ);
        sb.append(", enabledBOE2=");
        sb.append(this.LIZJ);
        sb.append(", headers=");
        sb.append(this.LIZLLL);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final EnvType getEnv() {
        return this.LIZ;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public EnvConfig() {
        this(EnvType.PRODUCT, "prod", false, new HashMap());
    }

    public final boolean equals(Object obj) {
        Object obj2;
        if (!(obj instanceof EnvConfig)) {
            obj2 = null;
        } else {
            obj2 = obj;
        }
        EnvConfig envConfig = (EnvConfig) obj2;
        if (envConfig != null) {
            EnvType envType = this.LIZ;
            if (envType != EnvType.PRODUCT && envType != EnvType.CANARY) {
                if (envType == envConfig.LIZ && Intrinsics.areEqual(this.LIZIZ, envConfig.LIZIZ) && this.LIZJ == envConfig.LIZJ) {
                    return true;
                }
                return false;
            }
            if (envType == envConfig.LIZ) {
                return true;
            }
            return false;
        }
        return super.equals(obj);
    }

    public EnvConfig(EnvType envType, String str, boolean z, HashMap<String, String> map) {
        this.LIZ = envType;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = map;
    }
}
