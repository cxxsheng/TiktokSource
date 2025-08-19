package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class PromotionCategoryImage implements Serializable {

    @SerializedName("default_image")
    public ECUrlModel defaultImage;

    @SerializedName("selected_image")
    public ECUrlModel selectedImage;

    public final ECUrlModel getDefaultImage() {
        return this.defaultImage;
    }

    public final ECUrlModel getSelectedImage() {
        return this.selectedImage;
    }

    public final void setDefaultImage(ECUrlModel eCUrlModel) {
        this.defaultImage = eCUrlModel;
    }

    public final void setSelectedImage(ECUrlModel eCUrlModel) {
        this.selectedImage = eCUrlModel;
    }
}
