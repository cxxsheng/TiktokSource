package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class DetailImageStruct implements Serializable {

    @SerializedName("more_info")
    public final DetailMoreInfo detailMoreInfo;

    @SerializedName("image")
    public final ECUrlModel image;

    @SerializedName("show_height")
    public final Integer showHeight;

    @SerializedName("pic_type")
    public final String size;

    public final DetailMoreInfo getDetailMoreInfo() {
        return this.detailMoreInfo;
    }

    public final ECUrlModel getImage() {
        return this.image;
    }

    public final Integer getShowHeight() {
        return this.showHeight;
    }

    public final String getSize() {
        return this.size;
    }
}
