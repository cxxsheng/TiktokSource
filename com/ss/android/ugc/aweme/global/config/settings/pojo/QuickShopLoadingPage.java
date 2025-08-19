package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class QuickShopLoadingPage {

    @SerializedName("background_url")
    public String backgroundUrl;

    @SerializedName("text_pic_url")
    public String textPicUrl;

    public String getBackgroundUrl() throws NullValueException {
        String str = this.backgroundUrl;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getTextPicUrl() throws NullValueException {
        String str = this.textPicUrl;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
