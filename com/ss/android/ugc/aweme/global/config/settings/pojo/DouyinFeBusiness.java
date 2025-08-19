package com.ss.android.ugc.aweme.global.config.settings.pojo;

import android.text.TextUtils;
import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes33.dex */
public class DouyinFeBusiness {

    @SerializedName("ad_push")
    public String adPush;

    @SerializedName("aggregation_tab")
    public String aggregationTab;

    @SerializedName("brand_tab")
    public String brandTab;

    public String getAdPush() {
        if (TextUtils.isEmpty(this.adPush)) {
            return "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Fdouyin_falcon%2Fad%2Fad_push%3Fhide_nav_bar%3D1&hide_nav_bar=1";
        }
        return this.adPush;
    }

    public String getAggregationTab() throws NullValueException {
        String str = this.aggregationTab;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getBrandTab() throws NullValueException {
        String str = this.brandTab;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
