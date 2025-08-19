package com.bytedance.locallife.poi.newdetail.component;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class PoiDetailPageSwitchData implements Serializable {

    @SerializedName("poi_loading_mode")
    public final int poiLoadingMode;

    @SerializedName("poi_skin_mode")
    public final int poiSkinMode;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.poiLoadingMode), Integer.valueOf(this.poiSkinMode)};
    }

    public final PoiDetailPageSwitchData copy(int i, int i2) {
        return new PoiDetailPageSwitchData(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiDetailPageSwitchData) {
            return CheckNpe.checkEqual(((PoiDetailPageSwitchData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiDetailPageSwitchData:%s,%s", LIZ());
    }

    public final int getPoiLoadingMode() {
        return this.poiLoadingMode;
    }

    public final int getPoiSkinMode() {
        return this.poiSkinMode;
    }

    public PoiDetailPageSwitchData() {
        this(0, 0);
    }

    public PoiDetailPageSwitchData(int i, int i2) {
        this.poiLoadingMode = i;
        this.poiSkinMode = i2;
    }
}
