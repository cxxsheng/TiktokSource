package com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class ImageXConfig {
    public final String LIZ;
    public final String LIZIZ;
    public final AuthTokenConfig LIZJ;
    public final JSONObject LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageXConfig)) {
            return false;
        }
        ImageXConfig imageXConfig = (ImageXConfig) obj;
        return Intrinsics.areEqual(this.LIZ, imageXConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, imageXConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, imageXConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, imageXConfig.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        JSONObject jSONObject = this.LIZLLL;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageXConfig(domain=");
        sb.append(this.LIZ);
        sb.append(", storeKey=");
        sb.append(this.LIZIZ);
        sb.append(", authTokenConfig=");
        sb.append(this.LIZJ);
        sb.append(", extConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ImageXConfig(String domain, String storeKey, AuthTokenConfig authTokenConfig, JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        domain = (i & 1) != 0 ? "" : domain;
        jSONObject = (i & 8) != 0 ? null : jSONObject;
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(storeKey, "storeKey");
        Intrinsics.checkNotNullParameter(authTokenConfig, "authTokenConfig");
        this.LIZ = domain;
        this.LIZIZ = storeKey;
        this.LIZJ = authTokenConfig;
        this.LIZLLL = jSONObject;
    }
}
