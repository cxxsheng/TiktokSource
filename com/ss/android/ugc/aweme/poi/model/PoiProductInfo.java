package com.ss.android.ugc.aweme.poi.model;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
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

    @SerializedName("url")
    public String url;

    @SerializedName("url_title")
    public String urlTitle;

    public boolean isDcd() {
        if (this.style == 1) {
            return true;
        }
        return false;
    }

    public String getMoreTitle() {
        if (isMoreTitleEmpty()) {
            return "";
        }
        return this.moreStruct.getTitle();
    }

    public String getMoreUrl() {
        if (isMoreUrlEmpty()) {
            return "";
        }
        return this.moreStruct.getUrl();
    }

    public boolean isSPU() {
        if (this.style == 3) {
            return true;
        }
        return false;
    }

    public boolean isValidStyle() {
        int i = this.style;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public int getSize() {
        if (CollectionUtils.isEmpty(this.products)) {
            return 0;
        }
        return this.products.size();
    }

    public boolean isMoreTitleEmpty() {
        PoiSpu poiSpu = this.moreStruct;
        if (poiSpu != null && !TextUtils.isEmpty(poiSpu.getTitle())) {
            return false;
        }
        return true;
    }

    public boolean isMoreUrlEmpty() {
        PoiSpu poiSpu = this.moreStruct;
        if (poiSpu != null && !TextUtils.isEmpty(poiSpu.getUrl())) {
            return false;
        }
        return true;
    }
}
