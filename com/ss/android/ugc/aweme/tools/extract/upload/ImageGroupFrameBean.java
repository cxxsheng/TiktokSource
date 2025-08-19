package com.ss.android.ugc.aweme.tools.extract.upload;

import X.C754270Tba;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItemCropInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImageGroupFrameBean {
    public static final C754270Tba Companion = new Object() { // from class: X.0Tba
    };

    @SerializedName("crop")
    public FrameItemCropInfo cropInfo;

    @SerializedName("height")
    public final int height;

    @SerializedName("idx")
    public final int idx;

    @SerializedName("isCropped")
    public final boolean isCropped;

    @SerializedName("rotate")
    public final Float rotate;

    @SerializedName("type")
    public final String type;

    @SerializedName("uri")
    public final String uri;

    @SerializedName("width")
    public final int width;

    public final FrameItemCropInfo getCropInfo() {
        return this.cropInfo;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getIdx() {
        return this.idx;
    }

    public final Float getRotate() {
        return this.rotate;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUri() {
        return this.uri;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isCropped() {
        return this.isCropped;
    }

    public final void setCropInfo(FrameItemCropInfo frameItemCropInfo) {
        this.cropInfo = frameItemCropInfo;
    }

    public ImageGroupFrameBean(String uri, int i, int i2, String type, int i3, boolean z, FrameItemCropInfo frameItemCropInfo, Float f) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(type, "type");
        this.uri = uri;
        this.height = i;
        this.width = i2;
        this.type = type;
        this.idx = i3;
        this.isCropped = z;
        this.cropInfo = frameItemCropInfo;
        this.rotate = f;
    }
}
