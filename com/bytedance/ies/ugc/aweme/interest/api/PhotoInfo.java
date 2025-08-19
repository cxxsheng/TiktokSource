package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PhotoInfo implements Serializable {

    @SerializedName("download")
    public final UrlStruct download;

    @SerializedName("origin")
    public final UrlStruct origin;

    @SerializedName("thumb")
    public final UrlStruct thumb;

    public final PhotoInfo copy(UrlStruct urlStruct, UrlStruct urlStruct2, UrlStruct urlStruct3) {
        return new PhotoInfo(urlStruct, urlStruct2, urlStruct3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhotoInfo)) {
            return false;
        }
        PhotoInfo photoInfo = (PhotoInfo) obj;
        return Intrinsics.areEqual(this.download, photoInfo.download) && Intrinsics.areEqual(this.origin, photoInfo.origin) && Intrinsics.areEqual(this.thumb, photoInfo.thumb);
    }

    public int hashCode() {
        UrlStruct urlStruct = this.download;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
        UrlStruct urlStruct2 = this.origin;
        int iHashCode2 = (iHashCode + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31;
        UrlStruct urlStruct3 = this.thumb;
        return iHashCode2 + (urlStruct3 != null ? urlStruct3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoInfo(download=");
        sb.append(this.download);
        sb.append(", origin=");
        sb.append(this.origin);
        sb.append(", thumb=");
        sb.append(this.thumb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlStruct getDownload() {
        return this.download;
    }

    public final UrlStruct getOrigin() {
        return this.origin;
    }

    public final UrlStruct getThumb() {
        return this.thumb;
    }

    public PhotoInfo() {
        this(null, null, null);
    }

    public PhotoInfo(UrlStruct urlStruct, UrlStruct urlStruct2, UrlStruct urlStruct3) {
        this.download = urlStruct;
        this.origin = urlStruct2;
        this.thumb = urlStruct3;
    }
}
