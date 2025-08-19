package com.ss.android.ugc.aweme.chsi_auth;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AuthConfigEntity implements Serializable {

    @SerializedName("url_regular")
    public final String urlRegular;

    public final AuthConfigEntity copy(String str) {
        return new AuthConfigEntity(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AuthConfigEntity) && Intrinsics.areEqual(this.urlRegular, ((AuthConfigEntity) obj).urlRegular);
    }

    public int hashCode() {
        String str = this.urlRegular;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthConfigEntity(urlRegular=");
        sb.append(this.urlRegular);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getUrlRegular() {
        return this.urlRegular;
    }

    public AuthConfigEntity() {
        this(null);
    }

    public AuthConfigEntity(String str) {
        this.urlRegular = str;
    }
}
