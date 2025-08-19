package com.bytedance.android.livesdk.livecommerce.promotionlist.model;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class LivePromotionPageHintData implements Serializable {

    @SerializedName("apply_resp")
    public final JsonObject applyResp;

    public final JsonObject getApplyResp() {
        return this.applyResp;
    }
}
