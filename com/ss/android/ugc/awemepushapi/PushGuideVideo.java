package com.ss.android.ugc.awemepushapi;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class PushGuideVideo implements Serializable {

    @SerializedName("height")
    public Float videoHeight;

    @SerializedName("width")
    public Float videoWidth;

    @SerializedName("url")
    public String videoUrl = "";

    @SerializedName("file_name")
    public String videoFileName = "";

    public final String getVideoFileName() {
        return this.videoFileName;
    }

    public final Float getVideoHeight() {
        return this.videoHeight;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final Float getVideoWidth() {
        return this.videoWidth;
    }

    public PushGuideVideo() {
        Float fValueOf = Float.valueOf(0.0f);
        this.videoWidth = fValueOf;
        this.videoHeight = fValueOf;
    }

    public final void setVideoFileName(String str) {
        this.videoFileName = str;
    }

    public final void setVideoHeight(Float f) {
        this.videoHeight = f;
    }

    public final void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public final void setVideoWidth(Float f) {
        this.videoWidth = f;
    }
}
