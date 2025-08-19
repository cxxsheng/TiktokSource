package com.bytedance.minigame.webglgame.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class StarkWebGLFileInfoLegacy implements Serializable {

    @SerializedName("download_link")
    public String downloadLink = "";

    @SerializedName("filename")
    public String filename = "";

    @SerializedName("md5")
    public String md5 = "";

    @SerializedName("size")
    public long size;

    public final String getDownloadLink() {
        return this.downloadLink;
    }

    public final String getFilename() {
        return this.filename;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final long getSize() {
        return this.size;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    public final void setDownloadLink(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.downloadLink = str;
    }

    public final void setFilename(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filename = str;
    }

    public final void setMd5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.md5 = str;
    }
}
