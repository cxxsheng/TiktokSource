package com.bytedance.android.shopping.store.repository.dto;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class DividingLineDTO implements Serializable {

    @SerializedName("image")
    public ECUrlModel image;

    @SerializedName("top_bar_title_image")
    public ECUrlModel topBarTitleImage;

    public final ECUrlModel getImage() {
        return this.image;
    }

    public final ECUrlModel getTopBarTitleImage() {
        return this.topBarTitleImage;
    }

    public final void setImage(ECUrlModel eCUrlModel) {
        this.image = eCUrlModel;
    }

    public final void setTopBarTitleImage(ECUrlModel eCUrlModel) {
        this.topBarTitleImage = eCUrlModel;
    }
}
