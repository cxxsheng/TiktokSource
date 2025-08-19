package com.bytedance.android.shopping.anchorv4.topnav;

import com.bytedance.android.ecom.arch.slice.ISlice;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes53.dex */
public final class TopNavVO implements Serializable {

    @SerializedName("config")
    public final Config config;

    @SerializedName("slices")
    public final List<ISlice> slices;

    public final Config getConfig() {
        return this.config;
    }

    public final List<ISlice> getSlices() {
        return this.slices;
    }

    public TopNavVO() {
        this(null, null);
    }

    public final ISlice getTopSlice() {
        List<ISlice> list = this.slices;
        if (list != null) {
            return (ISlice) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    public final Boolean isDisplayShareTouchPoint() {
        Object obj;
        Map<String, Object> data;
        ISlice topSlice = getTopSlice();
        if (topSlice != null && (data = topSlice.getData()) != null) {
            obj = data.get("display_share_touch_point");
        } else {
            obj = null;
        }
        if (!(obj instanceof Boolean)) {
            return null;
        }
        return (Boolean) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TopNavVO(Config config, List<? extends ISlice> list) {
        this.config = config;
        this.slices = list;
    }
}
