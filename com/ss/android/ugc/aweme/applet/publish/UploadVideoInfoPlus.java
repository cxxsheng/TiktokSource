package com.ss.android.ugc.aweme.applet.publish;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UploadVideoInfoPlus implements Serializable {

    @SerializedName("cover_uri")
    public String cover_uri;

    @SerializedName("vid")
    public String vid;

    @SerializedName("video_height")
    public Integer video_height;

    @SerializedName("video_type")
    public Integer video_type;

    @SerializedName("video_width")
    public Integer video_width;

    public final UploadVideoInfoPlus copy(String str, String str2, Integer num, Integer num2, Integer num3) {
        return new UploadVideoInfoPlus(str, str2, num, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadVideoInfoPlus)) {
            return false;
        }
        UploadVideoInfoPlus uploadVideoInfoPlus = (UploadVideoInfoPlus) obj;
        return Intrinsics.areEqual(this.cover_uri, uploadVideoInfoPlus.cover_uri) && Intrinsics.areEqual(this.vid, uploadVideoInfoPlus.vid) && Intrinsics.areEqual(this.video_type, uploadVideoInfoPlus.video_type) && Intrinsics.areEqual(this.video_width, uploadVideoInfoPlus.video_width) && Intrinsics.areEqual(this.video_height, uploadVideoInfoPlus.video_height);
    }

    public int hashCode() {
        String str = this.cover_uri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.vid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.video_type;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.video_width;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.video_height;
        return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadVideoInfoPlus(cover_uri=");
        sb.append(this.cover_uri);
        sb.append(", vid=");
        sb.append(this.vid);
        sb.append(", video_type=");
        sb.append(this.video_type);
        sb.append(", video_width=");
        sb.append(this.video_width);
        sb.append(", video_height=");
        sb.append(this.video_height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCover_uri() {
        return this.cover_uri;
    }

    public final String getVid() {
        return this.vid;
    }

    public final Integer getVideo_height() {
        return this.video_height;
    }

    public final Integer getVideo_type() {
        return this.video_type;
    }

    public final Integer getVideo_width() {
        return this.video_width;
    }

    public UploadVideoInfoPlus() {
        this("", "", 0, 0, 0);
    }

    public final void setCover_uri(String str) {
        this.cover_uri = str;
    }

    public final void setVid(String str) {
        this.vid = str;
    }

    public final void setVideo_height(Integer num) {
        this.video_height = num;
    }

    public final void setVideo_type(Integer num) {
        this.video_type = num;
    }

    public final void setVideo_width(Integer num) {
        this.video_width = num;
    }

    public UploadVideoInfoPlus(String str, String str2, Integer num, Integer num2, Integer num3) {
        this.cover_uri = str;
        this.vid = str2;
        this.video_type = num;
        this.video_width = num2;
        this.video_height = num3;
    }
}
