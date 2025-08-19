package com.bytedance.android.shopping.anchorv4.dto.business;

import com.bytedance.android.ecom.arch.slice.ISlice;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class GalleryBottom implements Serializable {

    @SerializedName("config")
    public final GalleryBottomConfig config;

    @SerializedName("slices")
    public final List<ISlice> slices;

    public final GalleryBottomConfig getConfig() {
        return this.config;
    }

    public final List<ISlice> getSlices() {
        return this.slices;
    }

    public GalleryBottom() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GalleryBottom(GalleryBottomConfig galleryBottomConfig, List<? extends ISlice> list) {
        this.config = galleryBottomConfig;
        this.slices = list;
    }
}
