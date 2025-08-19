package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class UploadAIGCConfig {

    @SerializedName("imageHostName")
    public final String LIZ;

    @SerializedName("authorization2")
    public final STSAuthConfig LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadAIGCConfig)) {
            return false;
        }
        UploadAIGCConfig uploadAIGCConfig = (UploadAIGCConfig) obj;
        return Intrinsics.areEqual(this.LIZ, uploadAIGCConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, uploadAIGCConfig.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        STSAuthConfig sTSAuthConfig = this.LIZIZ;
        return iHashCode + (sTSAuthConfig != null ? sTSAuthConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadAIGCConfig(imageHostName=");
        sb.append(this.LIZ);
        sb.append(", authorization2=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final STSAuthConfig getAuthorization2() {
        return this.LIZIZ;
    }

    public final String getImageHostName() {
        return this.LIZ;
    }

    public UploadAIGCConfig() {
        this(null, null);
    }

    public UploadAIGCConfig(String str, STSAuthConfig sTSAuthConfig) {
        this.LIZ = str;
        this.LIZIZ = sTSAuthConfig;
    }
}
