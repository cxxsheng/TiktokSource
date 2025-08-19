package com.bytedance.android.shopping.api.mall.feed;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes45.dex */
public final class ECMallFeedSplitRenderConfig implements Serializable {

    @SerializedName("cached_data_enable")
    public boolean cachedDataEnable;

    @SerializedName("size_map")
    public Map<String, ? extends Object> sizeMap;

    @SerializedName("secondary_data_post_immediately")
    public boolean secondaryDataPostImmediately = true;

    @SerializedName("real_data_enable")
    public boolean realDataEnable = true;

    public final boolean getCachedDataEnable() {
        return this.cachedDataEnable;
    }

    public final boolean getRealDataEnable() {
        return this.realDataEnable;
    }

    public final boolean getSecondaryDataPostImmediately() {
        return this.secondaryDataPostImmediately;
    }

    public final Map<String, Object> getSizeMap() {
        return this.sizeMap;
    }

    public final void setCachedDataEnable(boolean z) {
        this.cachedDataEnable = z;
    }

    public final void setRealDataEnable(boolean z) {
        this.realDataEnable = z;
    }

    public final void setSecondaryDataPostImmediately(boolean z) {
        this.secondaryDataPostImmediately = z;
    }

    public final void setSizeMap(Map<String, ? extends Object> map) {
        this.sizeMap = map;
    }

    public final Integer sizeOf(String str) {
        Object obj;
        Number number;
        if (this.sizeMap != null && (!r0.isEmpty()) && str != null && str.length() > 0) {
            Map<String, ? extends Object> map = this.sizeMap;
            if (map != null) {
                obj = map.get(str);
            } else {
                obj = null;
            }
            if (!(obj instanceof Number) || (number = (Number) obj) == null) {
                return null;
            }
            Integer numValueOf = Integer.valueOf(number.intValue());
            if (numValueOf.intValue() > 0) {
                return numValueOf;
            }
        }
        return null;
    }
}
