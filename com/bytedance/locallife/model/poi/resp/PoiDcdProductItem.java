package com.bytedance.locallife.model.poi.resp;

import java.io.Serializable;

/* loaded from: classes32.dex */
public class PoiDcdProductItem implements Serializable {
    public String poiId;
    public PoiProductInfo productInfo;

    public String getSpSource() {
        PoiProductInfo poiProductInfo = this.productInfo;
        if (poiProductInfo == null) {
            return "";
        }
        return poiProductInfo.supplierSource;
    }

    public PoiDcdProductItem(PoiProductInfo poiProductInfo, String str) {
        this.productInfo = poiProductInfo;
        this.poiId = str;
    }
}
