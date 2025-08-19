package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public class UgLoginBanner {

    @SerializedName("resource_url")
    public UrlModel resourceUrl;

    @SerializedName("text")
    public String text;

    public UrlModel getResourceUrl() throws NullValueException {
        UrlModel urlModel = this.resourceUrl;
        if (urlModel != null) {
            return urlModel;
        }
        throw new NullValueException();
    }

    public String getText() throws NullValueException {
        String str = this.text;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
