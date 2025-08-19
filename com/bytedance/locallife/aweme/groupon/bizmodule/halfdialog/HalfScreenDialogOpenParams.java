package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.google.gson.annotations.SerializedName;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class HalfScreenDialogOpenParams {

    @SerializedName("diamond_update_info")
    public String diamondUpdateInfo;

    @SerializedName("guide_context")
    public NearbyBottomDialogStruct guideContext;

    @SerializedName("render_completed_params")
    public JSONObject renderCompletedParams;

    public final String getDiamondUpdateInfo() {
        return this.diamondUpdateInfo;
    }

    public final NearbyBottomDialogStruct getGuideContext() {
        return this.guideContext;
    }

    public final JSONObject getRenderCompletedParams() {
        return this.renderCompletedParams;
    }

    public HalfScreenDialogOpenParams() {
        this(null, "", null);
    }

    public final void setDiamondUpdateInfo(String str) {
        this.diamondUpdateInfo = str;
    }

    public final void setGuideContext(NearbyBottomDialogStruct nearbyBottomDialogStruct) {
        this.guideContext = nearbyBottomDialogStruct;
    }

    public final void setRenderCompletedParams(JSONObject jSONObject) {
        this.renderCompletedParams = jSONObject;
    }

    public HalfScreenDialogOpenParams(NearbyBottomDialogStruct nearbyBottomDialogStruct, String str, JSONObject jSONObject) {
        this.guideContext = nearbyBottomDialogStruct;
        this.diamondUpdateInfo = str;
        this.renderCompletedParams = jSONObject;
    }
}
