package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UploadMediaInfo implements Serializable {

    @SerializedName("media_type")
    public final int mediaType;

    @SerializedName("uri")
    public final String uri;

    public final UploadMediaInfo copy(int i, String str) {
        return new UploadMediaInfo(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadMediaInfo)) {
            return false;
        }
        UploadMediaInfo uploadMediaInfo = (UploadMediaInfo) obj;
        return this.mediaType == uploadMediaInfo.mediaType && Intrinsics.areEqual(this.uri, uploadMediaInfo.uri);
    }

    public int hashCode() {
        int i = this.mediaType * 31;
        String str = this.uri;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadMediaInfo(mediaType=");
        sb.append(this.mediaType);
        sb.append(", uri=");
        sb.append(this.uri);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final String getUri() {
        return this.uri;
    }

    public UploadMediaInfo() {
        this(0, null);
    }

    public UploadMediaInfo(int i, String str) {
        this.mediaType = i;
        this.uri = str;
    }
}
