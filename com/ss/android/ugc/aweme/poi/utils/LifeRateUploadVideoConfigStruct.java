package com.ss.android.ugc.aweme.poi.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LifeRateUploadVideoConfigStruct implements Serializable {

    @SerializedName("auth_token")
    public final VideoToken auth;

    public final LifeRateUploadVideoConfigStruct copy(VideoToken videoToken) {
        return new LifeRateUploadVideoConfigStruct(videoToken);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LifeRateUploadVideoConfigStruct) && Intrinsics.areEqual(this.auth, ((LifeRateUploadVideoConfigStruct) obj).auth);
    }

    public int hashCode() {
        VideoToken videoToken = this.auth;
        if (videoToken == null) {
            return 0;
        }
        return videoToken.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeRateUploadVideoConfigStruct(auth=");
        sb.append(this.auth);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VideoToken getAuth() {
        return this.auth;
    }

    public LifeRateUploadVideoConfigStruct() {
        this(null);
    }

    public LifeRateUploadVideoConfigStruct(VideoToken videoToken) {
        this.auth = videoToken;
    }
}
