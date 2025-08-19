package com.ss.android.ugc.aweme.sticker.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class PoiCardStruct implements Serializable {

    @SerializedName("is_show")
    public Integer isShow;

    @SerializedName("url")
    public String url;

    public Integer getIsShow() {
        return this.isShow;
    }

    public String getUrl() {
        return this.url;
    }

    public void setIsShow(Integer num) {
        this.isShow = num;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
