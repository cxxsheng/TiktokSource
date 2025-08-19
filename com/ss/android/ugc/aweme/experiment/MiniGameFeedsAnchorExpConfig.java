package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes33.dex */
public final class MiniGameFeedsAnchorExpConfig {

    @SerializedName("anime_time")
    public final int animeTime;

    @SerializedName("btn_enable")
    public final boolean btnEnable;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("icon_change")
    public final boolean iconChange;

    @SerializedName("style")
    public final int style;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.btnEnable), Boolean.valueOf(this.iconChange), Integer.valueOf(this.animeTime), Integer.valueOf(this.style)};
    }

    public final MiniGameFeedsAnchorExpConfig copy(boolean z, boolean z2, boolean z3, int i, int i2) {
        return new MiniGameFeedsAnchorExpConfig(z, z2, z3, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MiniGameFeedsAnchorExpConfig) {
            return CheckNpe.checkEqual(((MiniGameFeedsAnchorExpConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MiniGameFeedsAnchorExpConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final int getAnimeTime() {
        return this.animeTime;
    }

    public final boolean getBtnEnable() {
        return this.btnEnable;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getIconChange() {
        return this.iconChange;
    }

    public final int getStyle() {
        return this.style;
    }

    public MiniGameFeedsAnchorExpConfig() {
        this(false, false, false, 0, 0);
    }

    public MiniGameFeedsAnchorExpConfig(boolean z, boolean z2, boolean z3, int i, int i2) {
        this.enable = z;
        this.btnEnable = z2;
        this.iconChange = z3;
        this.animeTime = i;
        this.style = i2;
    }
}
