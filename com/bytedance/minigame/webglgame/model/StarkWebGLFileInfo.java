package com.bytedance.minigame.webglgame.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StarkWebGLFileInfo implements Serializable {

    @SerializedName("filename")
    public String filename;

    @SerializedName("md5")
    public String md5;

    @SerializedName("minTmgVersion")
    public int minTmgVersion;

    @SerializedName("preloadMinTmgVersion")
    public int preloadMinTmgVersion;

    @SerializedName("url")
    public String url;

    public final String getFilename() {
        return this.filename;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final int getMinTmgVersion() {
        return this.minTmgVersion;
    }

    public final int getPreloadMinTmgVersion() {
        return this.preloadMinTmgVersion;
    }

    public final String getUrl() {
        return this.url;
    }

    public StarkWebGLFileInfo() {
        this("", "", "", 0, 0);
    }

    public final void setMinTmgVersion(int i) {
        this.minTmgVersion = i;
    }

    public final void setPreloadMinTmgVersion(int i) {
        this.preloadMinTmgVersion = i;
    }

    public final void setFilename(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filename = str;
    }

    public final void setMd5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.md5 = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public StarkWebGLFileInfo(String url, String md5, String filename, int i, int i2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(filename, "filename");
        this.url = url;
        this.md5 = md5;
        this.filename = filename;
        this.minTmgVersion = i;
        this.preloadMinTmgVersion = i2;
    }
}
