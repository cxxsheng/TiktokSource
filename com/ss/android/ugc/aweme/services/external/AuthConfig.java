package com.ss.android.ugc.aweme.services.external;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AuthConfig {
    public final String accessKey;
    public final String domain;
    public final String secretKey;
    public final String spaceName;
    public final String token;

    private Object[] getObjects() {
        return new Object[]{this.accessKey, this.secretKey, this.token, this.spaceName, this.domain};
    }

    public final AuthConfig copy(String accessKey, String secretKey, String token, String spaceName, String domain) {
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(spaceName, "spaceName");
        Intrinsics.checkNotNullParameter(domain, "domain");
        return new AuthConfig(accessKey, secretKey, token, spaceName, domain);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AuthConfig) {
            return CheckNpe.checkEqual(((AuthConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AuthConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final String getSecretKey() {
        return this.secretKey;
    }

    public final String getSpaceName() {
        return this.spaceName;
    }

    public final String getToken() {
        return this.token;
    }

    public AuthConfig(String accessKey, String secretKey, String token, String spaceName, String domain) {
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(spaceName, "spaceName");
        Intrinsics.checkNotNullParameter(domain, "domain");
        this.accessKey = accessKey;
        this.secretKey = secretKey;
        this.token = token;
        this.spaceName = spaceName;
        this.domain = domain;
    }
}
