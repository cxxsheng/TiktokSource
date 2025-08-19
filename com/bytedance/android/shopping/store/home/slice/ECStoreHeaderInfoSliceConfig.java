package com.bytedance.android.shopping.store.home.slice;

import X.C600490Na8;
import com.bytedance.android.shopping.store.slicecard.dto.ShopSliceItemConfig;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECStoreHeaderInfoSliceConfig implements Serializable {
    public static final C600490Na8 Companion = new Object() { // from class: X.0Na8
    };

    @SerializedName("slice_item_actions")
    public Map<String, ? extends Object> sliceItemActions;

    @SerializedName("slice_item_config")
    public ShopSliceItemConfig sliceItemConfig;

    @SerializedName("slice_item_extra")
    public Map<String, ? extends Object> sliceItemExtra;

    @SerializedName("slice_item_states")
    public Map<String, ? extends Object> sliceItemStates;

    public final Map<String, Object> getSliceItemActions() {
        return this.sliceItemActions;
    }

    public final ShopSliceItemConfig getSliceItemConfig() {
        return this.sliceItemConfig;
    }

    public final Map<String, Object> getSliceItemExtra() {
        return this.sliceItemExtra;
    }

    public final Map<String, Object> getSliceItemStates() {
        return this.sliceItemStates;
    }

    public final void setSliceItemActions(Map<String, ? extends Object> map) {
        this.sliceItemActions = map;
    }

    public final void setSliceItemConfig(ShopSliceItemConfig shopSliceItemConfig) {
        this.sliceItemConfig = shopSliceItemConfig;
    }

    public final void setSliceItemExtra(Map<String, ? extends Object> map) {
        this.sliceItemExtra = map;
    }

    public final void setSliceItemStates(Map<String, ? extends Object> map) {
        this.sliceItemStates = map;
    }
}
