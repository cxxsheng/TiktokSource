package com.bytedance.ott.cast.entity.play;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes44.dex */
public final class CoverInfo {

    @SerializedName("width")
    public int LIZIZ;

    @SerializedName("height")
    public int LIZJ;

    @SerializedName("cover_url")
    public String LIZ = "";

    @SerializedName("blur_url")
    public String LIZLLL = "";

    @SerializedName("blur_default_color")
    public String LJ = "";

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final String getBlurDefaultColor() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverInfo(coverUrl=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(", blurUrl=");
        sb.append(this.LIZLLL);
        sb.append(", blurDefaultColor=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJ(String str) {
        this.LIZLLL = str;
    }

    public final void LJFF(String str) {
        this.LIZ = str;
    }

    public final void LJI(int i) {
        this.LIZJ = i;
    }

    public final void LJII(int i) {
        this.LIZIZ = i;
    }

    public final void setBlurDefaultColor(String str) {
        this.LJ = str;
    }
}
