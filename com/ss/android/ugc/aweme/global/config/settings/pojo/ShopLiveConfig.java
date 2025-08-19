package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public class ShopLiveConfig {

    @SerializedName("merch_picker_url")
    public String merchPickerUrl;

    public String getMerchPickerUrl() throws NullValueException {
        String str = this.merchPickerUrl;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
