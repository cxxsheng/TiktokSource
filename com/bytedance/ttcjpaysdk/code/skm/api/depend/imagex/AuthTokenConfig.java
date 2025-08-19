package com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AuthTokenConfig {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AuthTokenConfig) {
            return CheckNpe.checkEqual(((AuthTokenConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AuthTokenConfig:%s,%s,%s,%s", LIZ());
    }

    public AuthTokenConfig(String accessKey, String secretKey, String sessionToken, String serviceId) {
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        this.LIZ = accessKey;
        this.LIZIZ = secretKey;
        this.LIZJ = sessionToken;
        this.LIZLLL = serviceId;
    }
}
