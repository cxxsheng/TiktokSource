package com.bytedance.ies.ugc.aweme.cube.experiments;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes26.dex */
public final class CubeFontFamily {

    @SerializedName("assetFont")
    public final String[] assetFonts;

    @SerializedName("fileFont")
    public final String[] fileFonts;

    public final String[] getAssetFonts() {
        return this.assetFonts;
    }

    public final String[] getFileFonts() {
        return this.fileFonts;
    }
}
