package com.ss.android.ugc.aweme.discover.model.commodity.select;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class PicConfig implements Serializable {

    @SerializedName("size")
    public PicSize picSize;

    @SerializedName("pic_url")
    public PicUrl picUrl;

    public final PicSize getPicSize() {
        return this.picSize;
    }

    public final PicUrl getPicUrl() {
        return this.picUrl;
    }

    public final void setPicSize(PicSize picSize) {
        this.picSize = picSize;
    }

    public final void setPicUrl(PicUrl picUrl) {
        this.picUrl = picUrl;
    }
}
