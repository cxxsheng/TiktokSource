package com.ss.android.ugc.aweme.playable.ad3dvideo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AlphaVideoFileModel implements Serializable {

    @SerializedName("landscape")
    public final AlphaVideoOrientationConfig landscape;

    @SerializedName("portrait")
    public final AlphaVideoOrientationConfig portrait;

    public final AlphaVideoFileModel copy(AlphaVideoOrientationConfig alphaVideoOrientationConfig, AlphaVideoOrientationConfig alphaVideoOrientationConfig2) {
        return new AlphaVideoFileModel(alphaVideoOrientationConfig, alphaVideoOrientationConfig2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlphaVideoFileModel)) {
            return false;
        }
        AlphaVideoFileModel alphaVideoFileModel = (AlphaVideoFileModel) obj;
        return Intrinsics.areEqual(this.portrait, alphaVideoFileModel.portrait) && Intrinsics.areEqual(this.landscape, alphaVideoFileModel.landscape);
    }

    public int hashCode() {
        AlphaVideoOrientationConfig alphaVideoOrientationConfig = this.portrait;
        int iHashCode = (alphaVideoOrientationConfig == null ? 0 : alphaVideoOrientationConfig.hashCode()) * 31;
        AlphaVideoOrientationConfig alphaVideoOrientationConfig2 = this.landscape;
        return iHashCode + (alphaVideoOrientationConfig2 != null ? alphaVideoOrientationConfig2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlphaVideoFileModel(portrait=");
        sb.append(this.portrait);
        sb.append(", landscape=");
        sb.append(this.landscape);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AlphaVideoOrientationConfig getLandscape() {
        return this.landscape;
    }

    public final AlphaVideoOrientationConfig getPortrait() {
        return this.portrait;
    }

    public AlphaVideoFileModel() {
        this(null, null);
    }

    public AlphaVideoFileModel(AlphaVideoOrientationConfig alphaVideoOrientationConfig, AlphaVideoOrientationConfig alphaVideoOrientationConfig2) {
        this.portrait = alphaVideoOrientationConfig;
        this.landscape = alphaVideoOrientationConfig2;
    }
}
