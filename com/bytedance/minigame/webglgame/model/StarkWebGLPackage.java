package com.bytedance.minigame.webglgame.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StarkWebGLPackage implements Serializable {

    @SerializedName("enable_debug")
    public boolean enableDebug;

    @SerializedName("orientation")
    public int orientation;

    @SerializedName("size")
    public long size;

    @SerializedName("using_package_url")
    public Boolean usingPackageUrl;

    @SerializedName("index")
    public String index = "";

    @SerializedName("url")
    public String url = "";

    @SerializedName("md5")
    public String md5 = "";

    @SerializedName("debug_url")
    public String debugUrl = "";

    public final String getDebugUrl() {
        return this.debugUrl;
    }

    public final boolean getEnableDebug() {
        return this.enableDebug;
    }

    public final String getIndex() {
        return this.index;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final long getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Boolean getUsingPackageUrl() {
        return this.usingPackageUrl;
    }

    public final boolean isValid() {
        if (!TextUtils.isEmpty(this.index) && !TextUtils.isEmpty(this.url) && !TextUtils.isEmpty(this.md5)) {
            return true;
        }
        return false;
    }

    public final void setEnableDebug(boolean z) {
        this.enableDebug = z;
    }

    public final void setOrientation(int i) {
        this.orientation = i;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    public final void setUsingPackageUrl(Boolean bool) {
        this.usingPackageUrl = bool;
    }

    public final void setDebugUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.debugUrl = str;
    }

    public final void setIndex(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.index = str;
    }

    public final void setMd5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.md5 = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }
}
