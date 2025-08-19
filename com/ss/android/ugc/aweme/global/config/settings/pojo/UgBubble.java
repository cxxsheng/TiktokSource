package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes47.dex */
public class UgBubble {

    @SerializedName("resource_url")
    public UrlModel resourceUrl;

    @SerializedName("seconds")
    public Integer seconds;

    @SerializedName("text")
    public String text;

    public UrlModel getResourceUrl() throws NullValueException {
        UrlModel urlModel = this.resourceUrl;
        if (urlModel != null) {
            return urlModel;
        }
        throw new NullValueException();
    }

    public Integer getSeconds() throws NullValueException {
        Integer num = this.seconds;
        if (num != null) {
            return num;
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
