package com.bytedance.locallife.model.poi.resp;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes32.dex */
public class PoiProductInfo implements Serializable {

    @SerializedName("poi_customer_entry")
    public PoiSpu moreStruct;

    @SerializedName("products")
    public List<PoiProduct> products;

    @SerializedName("display_style")
    public int style;

    @SerializedName("supplier_id")
    public String supplierId;

    @SerializedName("sp_source")
    public String supplierSource;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public String getMoreUrl() {
        if (isMoreUrlEmpty()) {
            return "";
        }
        return this.moreStruct.getUrl();
    }

    public boolean isValidStyle() {
        int i = this.style;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public int getSize() {
        List<PoiProduct> list = this.products;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.products.size();
    }

    public boolean isMoreUrlEmpty() {
        PoiSpu poiSpu = this.moreStruct;
        if (poiSpu != null && !TextUtils.isEmpty(poiSpu.getUrl())) {
            return false;
        }
        return true;
    }
}
