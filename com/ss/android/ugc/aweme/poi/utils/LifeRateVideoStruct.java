package com.ss.android.ugc.aweme.poi.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.UrlStruct;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LifeRateVideoStruct implements Serializable {

    @SerializedName("cover")
    public final UrlStruct cover;

    @SerializedName("duration")
    public final int duration;

    @SerializedName("height")
    public final int height;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("video_id")
    public final String videoId;

    @SerializedName("width")
    public final int width;

    public final LifeRateVideoStruct copy(String str, int i, int i2, int i3, UrlStruct urlStruct, String str2) {
        return new LifeRateVideoStruct(str, i, i2, i3, urlStruct, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeRateVideoStruct)) {
            return false;
        }
        LifeRateVideoStruct lifeRateVideoStruct = (LifeRateVideoStruct) obj;
        return Intrinsics.areEqual(this.videoId, lifeRateVideoStruct.videoId) && this.width == lifeRateVideoStruct.width && this.height == lifeRateVideoStruct.height && this.duration == lifeRateVideoStruct.duration && Intrinsics.areEqual(this.cover, lifeRateVideoStruct.cover) && Intrinsics.areEqual(this.path, lifeRateVideoStruct.path);
    }

    public int hashCode() {
        String str = this.videoId;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.width) * 31) + this.height) * 31) + this.duration) * 31;
        UrlStruct urlStruct = this.cover;
        int iHashCode2 = (iHashCode + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        String str2 = this.path;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeRateVideoStruct(videoId=");
        sb.append(this.videoId);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlStruct getCover() {
        return this.cover;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final int getWidth() {
        return this.width;
    }

    public LifeRateVideoStruct() {
        this(null, 0, 0, 0, null, null);
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public LifeRateVideoStruct(String str, int i, int i2, int i3, UrlStruct urlStruct, String str2) {
        this.videoId = str;
        this.width = i;
        this.height = i2;
        this.duration = i3;
        this.cover = urlStruct;
        this.path = str2;
    }
}
