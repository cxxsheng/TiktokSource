package com.ss.android.ugc.aweme.im.service.model.incentivechat;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes31.dex */
public final class IndicatorInfo implements Serializable {

    @SerializedName("cool_down_style")
    public int coolDownStyle;

    @SerializedName("activate_style")
    public int inactivateStyle;

    @SerializedName("show_style")
    public int showStyle;

    @SerializedName("suppression_style")
    public int suppressionStyle;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.coolDownStyle), Integer.valueOf(this.inactivateStyle), Integer.valueOf(this.showStyle), Integer.valueOf(this.suppressionStyle)};
    }

    public final IndicatorInfo copy(int i, int i2, int i3, int i4) {
        return new IndicatorInfo(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IndicatorInfo) {
            return CheckNpe.checkEqual(((IndicatorInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("IndicatorInfo:%s,%s,%s,%s", LIZ());
    }

    public final int getCoolDownStyle() {
        return this.coolDownStyle;
    }

    public final int getInactivateStyle() {
        return this.inactivateStyle;
    }

    public final int getShowStyle() {
        return this.showStyle;
    }

    public final int getSuppressionStyle() {
        return this.suppressionStyle;
    }

    public IndicatorInfo() {
        this(0, 0, 0, 0);
    }

    public final void setCoolDownStyle(int i) {
        this.coolDownStyle = i;
    }

    public final void setInactivateStyle(int i) {
        this.inactivateStyle = i;
    }

    public final void setShowStyle(int i) {
        this.showStyle = i;
    }

    public final void setSuppressionStyle(int i) {
        this.suppressionStyle = i;
    }

    public IndicatorInfo(int i, int i2, int i3, int i4) {
        this.coolDownStyle = i;
        this.inactivateStyle = i2;
        this.showStyle = i3;
        this.suppressionStyle = i4;
    }
}
