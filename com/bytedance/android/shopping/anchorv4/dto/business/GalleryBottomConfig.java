package com.bytedance.android.shopping.anchorv4.dto.business;

import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes53.dex */
public final class GalleryBottomConfig implements Serializable {

    @SerializedName("add_cart_toast")
    public final IAction addCartToast;

    @SerializedName("visibility")
    public final Map<String, GallerySliceVisibilityConfig> visibility;

    public final IAction getAddCartToast() {
        return this.addCartToast;
    }

    public final Map<String, GallerySliceVisibilityConfig> getVisibility() {
        return this.visibility;
    }

    public GalleryBottomConfig() {
        this(null, null);
    }

    public GalleryBottomConfig(Map<String, GallerySliceVisibilityConfig> map, IAction iAction) {
        this.visibility = map;
        this.addCartToast = iAction;
    }
}
