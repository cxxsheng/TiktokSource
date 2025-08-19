package com.bytedance.locallife.aweme.groupon.container.impl.preload;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes17.dex */
public final class ClientAiFeedCardInfo implements Serializable {

    @SerializedName("delay_time")
    public final int delayTime;

    @SerializedName("need_preload")
    public final Boolean needPreload;

    @SerializedName("poi_id_list")
    public final List<String> poiList;

    @SerializedName("product_id_list")
    public final List<String> productList;

    public final int getDelayTime() {
        return this.delayTime;
    }

    public final Boolean getNeedPreload() {
        return this.needPreload;
    }

    public final List<String> getPoiList() {
        return this.poiList;
    }

    public final List<String> getProductList() {
        return this.productList;
    }
}
