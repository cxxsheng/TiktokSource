package com.bytedance.android.shopping.anchorv4.dto.business;

import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.shopping.anchorv4.dto.PendantContainer;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class GalleryPendants implements Serializable {

    @SerializedName("config")
    public final GalleryConfig config;

    @SerializedName("lynx_pendant_container")
    public final PendantContainer lynxs;

    @SerializedName("slices")
    public final List<ISlice> slices;

    public final GalleryConfig getConfig() {
        return this.config;
    }

    public final PendantContainer getLynxs() {
        return this.lynxs;
    }

    public final List<ISlice> getSlices() {
        return this.slices;
    }

    public GalleryPendants() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GalleryPendants(GalleryConfig galleryConfig, List<? extends ISlice> list, PendantContainer pendantContainer) {
        this.config = galleryConfig;
        this.slices = list;
        this.lynxs = pendantContainer;
    }
}
