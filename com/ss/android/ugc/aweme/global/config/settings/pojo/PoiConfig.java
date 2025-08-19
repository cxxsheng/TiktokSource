package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class PoiConfig {

    @SerializedName("poi_detail")
    public String poiDetail;

    public String getPoiDetail() throws NullValueException {
        String str = this.poiDetail;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
