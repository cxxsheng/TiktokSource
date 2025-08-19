package com.ss.android.ugc.aweme.emoji.emojichoose;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes29.dex */
public final class BgColorParams implements Serializable {
    public final int dark;
    public final boolean disableModifyIndicatorDarkColor;
    public final int light;
    public final boolean needCustomDark;
    public final boolean needCustomLight;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.needCustomLight), Boolean.valueOf(this.needCustomDark), Boolean.valueOf(this.disableModifyIndicatorDarkColor), Integer.valueOf(this.light), Integer.valueOf(this.dark)};
    }

    public final BgColorParams copy(boolean z, boolean z2, boolean z3, int i, int i2) {
        return new BgColorParams(z, z2, z3, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BgColorParams) {
            return CheckNpe.checkEqual(((BgColorParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BgColorParams:%s,%s,%s,%s,%s", LIZ());
    }

    public final int getDark() {
        return this.dark;
    }

    public final boolean getDisableModifyIndicatorDarkColor() {
        return this.disableModifyIndicatorDarkColor;
    }

    public final int getLight() {
        return this.light;
    }

    public final boolean getNeedCustomDark() {
        return this.needCustomDark;
    }

    public final boolean getNeedCustomLight() {
        return this.needCustomLight;
    }

    public BgColorParams() {
        this(false, false, false, 0, 0);
    }

    public BgColorParams(boolean z, boolean z2, boolean z3, int i, int i2) {
        this.needCustomLight = z;
        this.needCustomDark = z2;
        this.disableModifyIndicatorDarkColor = z3;
        this.light = i;
        this.dark = i2;
    }
}
