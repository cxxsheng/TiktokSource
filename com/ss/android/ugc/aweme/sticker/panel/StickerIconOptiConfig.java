package com.ss.android.ugc.aweme.sticker.panel;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes31.dex */
public final class StickerIconOptiConfig {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("format")
    public final boolean LIZIZ;

    @SerializedName("logic")
    public final boolean LIZJ;

    @SerializedName("dynamic")
    public final boolean LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StickerIconOptiConfig) {
            return CheckNpe.checkEqual(((StickerIconOptiConfig) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerIconOptiConfig:%s,%s,%s,%s", LIZJ());
    }

    public final boolean getDynamicImg() {
        return this.LIZLLL;
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final boolean getFormatOpti() {
        return this.LIZIZ;
    }

    public final boolean getLogicOpti() {
        return this.LIZJ;
    }

    public StickerIconOptiConfig() {
        this(false, false, false, false);
    }

    public final boolean LIZ() {
        if (this.LIZ && this.LIZLLL) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (this.LIZ && this.LIZJ) {
            return true;
        }
        return false;
    }

    public StickerIconOptiConfig(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
