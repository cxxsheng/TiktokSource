package com.bytedance.android.window.shop.repository.api;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ForceInsertInfo implements Serializable {

    @SerializedName("promotionIds")
    public String promotionIds;

    @SerializedName(Scene.SCENE_SERVICE)
    public Integer scene;

    public final String getPromotionIds() {
        return this.promotionIds;
    }

    public final Integer getScene() {
        return this.scene;
    }

    public final String serializeAsJson() {
        String json = GsonUtil.toJson(this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void setPromotionIds(String str) {
        this.promotionIds = str;
    }

    public final void setScene(Integer num) {
        this.scene = num;
    }
}
