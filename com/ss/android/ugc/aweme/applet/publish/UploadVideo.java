package com.ss.android.ugc.aweme.applet.publish;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class UploadVideo implements Serializable {

    @SerializedName("duration")
    public final double duration;

    @SerializedName("thumb_uri")
    public final String thumbUri;

    @SerializedName("vid")
    public final String vid;

    @SerializedName("video_height")
    public final int videoHeight;

    @SerializedName("video_width")
    public final int videoWidth;

    @SerializedName("vname")
    public final String vname;

    public final Object[] LIZ() {
        return new Object[]{this.vid, this.vname, this.thumbUri, Double.valueOf(this.duration), Integer.valueOf(this.videoWidth), Integer.valueOf(this.videoHeight)};
    }

    public final UploadVideo copy(String vid, String vname, String thumbUri, double d, int i, int i2) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(vname, "vname");
        Intrinsics.checkNotNullParameter(thumbUri, "thumbUri");
        return new UploadVideo(vid, vname, thumbUri, d, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UploadVideo) {
            return CheckNpe.checkEqual(((UploadVideo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UploadVideo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final double getDuration() {
        return this.duration;
    }

    public final String getThumbUri() {
        return this.thumbUri;
    }

    public final String getVid() {
        return this.vid;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    public final String getVname() {
        return this.vname;
    }

    public UploadVideo() {
        this("", "", "", 0.0d, 0, 0);
    }

    public UploadVideo(String vid, String vname, String thumbUri, double d, int i, int i2) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(vname, "vname");
        Intrinsics.checkNotNullParameter(thumbUri, "thumbUri");
        this.vid = vid;
        this.vname = vname;
        this.thumbUri = thumbUri;
        this.duration = d;
        this.videoWidth = i;
        this.videoHeight = i2;
    }
}
