package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes17.dex */
public class UrlModel {

    @SerializedName("height")
    public Integer height;

    @SerializedName("uri")
    public String uri;

    @SerializedName("url_key")
    public String urlKey;

    @SerializedName("url_list")
    public List<String> urlList = new ArrayList();

    @SerializedName("width")
    public Integer width;

    public List<String> getUrlList() {
        return this.urlList;
    }

    public Integer getHeight() throws NullValueException {
        Integer num = this.height;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public String getUri() throws NullValueException {
        String str = this.uri;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getUrlKey() throws NullValueException {
        String str = this.urlKey;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Integer getWidth() throws NullValueException {
        Integer num = this.width;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }
}
