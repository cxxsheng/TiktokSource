package com.bytedance.android.shopping.anchorv4.bottomnav;

import com.bytedance.android.ecom.arch.slice.ISlice;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class BottomNavVO implements Serializable {

    @SerializedName("slices")
    public final List<ISlice> slices;

    public final List<ISlice> getSlices() {
        return this.slices;
    }

    public BottomNavVO() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BottomNavVO(List<? extends ISlice> list) {
        this.slices = list;
    }
}
