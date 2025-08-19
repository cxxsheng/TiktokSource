package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class InspireItemViewConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("item_effect_extra_info")
    public int itemEffectExtraInfo;

    @SerializedName("item_view_strategy")
    public int itemViewStrategy;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.itemViewStrategy), Integer.valueOf(this.itemEffectExtraInfo)};
    }

    public final InspireItemViewConfig copy(boolean z, int i, int i2) {
        return new InspireItemViewConfig(z, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InspireItemViewConfig) {
            return CheckNpe.checkEqual(((InspireItemViewConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InspireItemViewConfig:%s,%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getItemEffectExtraInfo() {
        return this.itemEffectExtraInfo;
    }

    public final int getItemViewStrategy() {
        return this.itemViewStrategy;
    }

    public InspireItemViewConfig() {
        this(false, 0, 0);
    }

    public final void setItemEffectExtraInfo(int i) {
        this.itemEffectExtraInfo = i;
    }

    public final void setItemViewStrategy(int i) {
        this.itemViewStrategy = i;
    }

    public InspireItemViewConfig(boolean z, int i, int i2) {
        this.enable = z;
        this.itemViewStrategy = i;
        this.itemEffectExtraInfo = i2;
    }
}
