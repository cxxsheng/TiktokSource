package com.bytedance.android.shopping.anchorv4.topbanner;

import com.bytedance.android.ecom.arch.slice.ISlice;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes53.dex */
public final class TopBannerVO implements Serializable {

    @SerializedName("slices")
    public final List<ISlice> slices;

    public final List<ISlice> getSlices() {
        return this.slices;
    }

    public TopBannerVO() {
        this(null);
    }

    public final ISlice getSlice() {
        List<ISlice> list = this.slices;
        if (list != null) {
            return (ISlice) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TopBannerVO(List<? extends ISlice> list) {
        this.slices = list;
    }
}
