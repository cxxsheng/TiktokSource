package com.ss.android.ugc.aweme.commerce.service.models;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class PdtImgModel implements Serializable {

    @SerializedName("pdt_img_first")
    public List<? extends UrlModel> firstTag;

    @SerializedName("pdt_img_second")
    public String second;

    @SerializedName("pdt_img_third")
    public String third;

    public final List<UrlModel> getFirstTag() {
        return this.firstTag;
    }

    public final String getSecond() {
        return this.second;
    }

    public final String getThird() {
        return this.third;
    }

    public final void setFirstTag(List<? extends UrlModel> list) {
        this.firstTag = list;
    }

    public final void setSecond(String str) {
        this.second = str;
    }

    public final void setThird(String str) {
        this.third = str;
    }
}
