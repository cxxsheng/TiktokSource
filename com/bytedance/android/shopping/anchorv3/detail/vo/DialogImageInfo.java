package com.bytedance.android.shopping.anchorv3.detail.vo;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class DialogImageInfo implements Serializable {

    @SerializedName("close_image")
    public ECUrlModel closeStatusImage;

    @SerializedName("open_image")
    public ECUrlModel openStatusImage;

    public final ECUrlModel getCloseStatusImage() {
        return this.closeStatusImage;
    }

    public final ECUrlModel getOpenStatusImage() {
        return this.openStatusImage;
    }

    public final void setCloseStatusImage(ECUrlModel eCUrlModel) {
        this.closeStatusImage = eCUrlModel;
    }

    public final void setOpenStatusImage(ECUrlModel eCUrlModel) {
        this.openStatusImage = eCUrlModel;
    }
}
