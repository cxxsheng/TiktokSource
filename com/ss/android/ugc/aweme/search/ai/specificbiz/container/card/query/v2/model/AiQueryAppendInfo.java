package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class AiQueryAppendInfo implements Serializable {
    public transient UrlModel a;

    @SerializedName("bounding_box")
    public AiQueryBoundingBox boundingBox;

    @SerializedName("rotate_image_info")
    public UrlModel rotateImageInfo;

    public final AiQueryBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    public final UrlModel getRotateImageInfo() {
        return this.rotateImageInfo;
    }

    public final UrlModel getUpdateImageInfo() {
        return this.a;
    }

    public final void setBoundingBox(AiQueryBoundingBox aiQueryBoundingBox) {
        this.boundingBox = aiQueryBoundingBox;
    }

    public final void setRotateImageInfo(UrlModel urlModel) {
        this.rotateImageInfo = urlModel;
    }

    public final void setUpdateImageInfo(UrlModel urlModel) {
        this.a = urlModel;
    }
}
