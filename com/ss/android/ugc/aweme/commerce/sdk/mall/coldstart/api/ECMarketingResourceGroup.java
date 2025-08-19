package com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes48.dex */
public final class ECMarketingResourceGroup implements Serializable {

    @SerializedName("animations")
    public final List<ECMarketingAnimationModel> animationList;

    @SerializedName("images")
    public final List<ECMarketingImageModel> imageList;

    @SerializedName("templates")
    public final List<ECMarketingTemplateModel> templateList;

    public final List<ECMarketingAnimationModel> getAnimationList() {
        return this.animationList;
    }

    public final List<ECMarketingImageModel> getImageList() {
        return this.imageList;
    }

    public final List<ECMarketingTemplateModel> getTemplateList() {
        return this.templateList;
    }
}
