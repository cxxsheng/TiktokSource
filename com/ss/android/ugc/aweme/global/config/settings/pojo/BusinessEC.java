package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes22.dex */
public class BusinessEC {

    @SerializedName("page_eshop_toolbox")
    public String pageEshopToolbox;

    @SerializedName("page_home")
    public String pageHome;

    public String getPageEshopToolbox() throws NullValueException {
        String str = this.pageEshopToolbox;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getPageHome() throws NullValueException {
        String str = this.pageHome;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
