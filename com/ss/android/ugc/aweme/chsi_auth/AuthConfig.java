package com.ss.android.ugc.aweme.chsi_auth;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AuthConfig implements Serializable {

    @SerializedName("bottom_bar")
    public final AuthConfigEntity bottomBar;

    public final AuthConfig copy(AuthConfigEntity authConfigEntity) {
        return new AuthConfig(authConfigEntity);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AuthConfig) && Intrinsics.areEqual(this.bottomBar, ((AuthConfig) obj).bottomBar);
    }

    public int hashCode() {
        AuthConfigEntity authConfigEntity = this.bottomBar;
        if (authConfigEntity == null) {
            return 0;
        }
        return authConfigEntity.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthConfig(bottomBar=");
        sb.append(this.bottomBar);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AuthConfigEntity getBottomBar() {
        return this.bottomBar;
    }

    public AuthConfig() {
        this(null);
    }

    public AuthConfig(AuthConfigEntity authConfigEntity) {
        this.bottomBar = authConfigEntity;
    }
}
