package com.tt.miniapp.component.nativeview.liveplayer.bean;

import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntityBuilder;
import com.tt.miniapp.component.nativeview.api.ComponentSignatureEntityBuilder;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class LivePlayerModelBuilder {
    public LivePlayerModel data;
    public JSONObject jsonObject;

    public LivePlayerModel data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public LivePlayerModelBuilder(LivePlayerModel livePlayerModel) throws JSONException {
        this.data = livePlayerModel;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("renderType", livePlayerModel.renderType);
        this.jsonObject.put("livePlayerId", livePlayerModel.livePlayerId);
        this.jsonObject.put("livePlayerControlId", livePlayerModel.livePlayerControlId);
        this.jsonObject.put("webViewId", livePlayerModel.webViewId);
        this.jsonObject.put("data", livePlayerModel.data);
        this.jsonObject.put("hidden", livePlayerModel.hidden);
        this.jsonObject.put("autoplay", livePlayerModel.autoplay);
        this.jsonObject.put("src", livePlayerModel.src);
        this.jsonObject.put("objectFit", livePlayerModel.objectFit);
        this.jsonObject.put("orientation", livePlayerModel.orientation);
        this.jsonObject.put("muted", livePlayerModel.muted);
        this.jsonObject.put("position", new ComponentPositionEntityBuilder(livePlayerModel.position).jsonObject());
        this.jsonObject.put("zIndex", livePlayerModel.zIndex);
        this.jsonObject.put("fixed", livePlayerModel.fixed);
        this.jsonObject.put("signature", new ComponentSignatureEntityBuilder(livePlayerModel.signature).jsonObject());
        this.jsonObject.put("showCastingButton", livePlayerModel.showCastingButton);
        this.jsonObject.put("showLoading", livePlayerModel.showLoading);
        this.jsonObject.put("isAdComponent", livePlayerModel.isAdComponent);
        this.jsonObject.put("shareMode", livePlayerModel.shareMode);
    }

    public LivePlayerModelBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        LivePlayerModel livePlayerModel = new LivePlayerModel();
        this.data = livePlayerModel;
        livePlayerModel.renderType = (String) JsonFieldUtils.opt(jSONObject, true, "renderType", String.class, livePlayerModel.renderType, new JsonFieldConstraint[0]);
        LivePlayerModel livePlayerModel2 = this.data;
        livePlayerModel2.livePlayerId = (String) JsonFieldUtils.opt(jSONObject, true, "livePlayerId", String.class, livePlayerModel2.livePlayerId, new JsonFieldConstraint[0]);
        LivePlayerModel livePlayerModel3 = this.data;
        livePlayerModel3.livePlayerControlId = (String) JsonFieldUtils.opt(jSONObject, true, "livePlayerControlId", String.class, livePlayerModel3.livePlayerControlId, new JsonFieldConstraint[0]);
        LivePlayerModel livePlayerModel4 = this.data;
        Class cls = Integer.TYPE;
        livePlayerModel4.webViewId = ((Integer) JsonFieldUtils.opt(jSONObject, true, "webViewId", cls, Integer.valueOf(livePlayerModel4.webViewId), new JsonFieldConstraint[0])).intValue();
        LivePlayerModel livePlayerModel5 = this.data;
        livePlayerModel5.data = (String) JsonFieldUtils.opt(jSONObject, true, "data", String.class, livePlayerModel5.data, new JsonFieldConstraint[0]);
        LivePlayerModel livePlayerModel6 = this.data;
        Class cls2 = Boolean.TYPE;
        livePlayerModel6.hidden = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "hidden", cls2, Boolean.valueOf(livePlayerModel6.hidden), new JsonFieldConstraint[0])).booleanValue();
        LivePlayerModel livePlayerModel7 = this.data;
        livePlayerModel7.autoplay = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "autoplay", cls2, Boolean.valueOf(livePlayerModel7.autoplay), new JsonFieldConstraint[0])).booleanValue();
        LivePlayerModel livePlayerModel8 = this.data;
        livePlayerModel8.src = (String) JsonFieldUtils.opt(jSONObject, true, "src", String.class, livePlayerModel8.src, new JsonFieldConstraint[0]);
        LivePlayerModel livePlayerModel9 = this.data;
        livePlayerModel9.objectFit = (String) JsonFieldUtils.opt(jSONObject, true, "objectFit", String.class, livePlayerModel9.objectFit, new JsonFieldConstraint[0]);
        LivePlayerModel livePlayerModel10 = this.data;
        livePlayerModel10.orientation = (String) JsonFieldUtils.opt(jSONObject, true, "orientation", String.class, livePlayerModel10.orientation, new JsonFieldConstraint[0]);
        LivePlayerModel livePlayerModel11 = this.data;
        livePlayerModel11.muted = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "muted", cls2, Boolean.valueOf(livePlayerModel11.muted), new JsonFieldConstraint[0])).booleanValue();
        this.data.position = new ComponentPositionEntityBuilder(jSONObject.optJSONObject("position")).data();
        LivePlayerModel livePlayerModel12 = this.data;
        livePlayerModel12.zIndex = ((Integer) JsonFieldUtils.opt(jSONObject, true, "zIndex", cls, Integer.valueOf(livePlayerModel12.zIndex), new JsonFieldConstraint[0])).intValue();
        LivePlayerModel livePlayerModel13 = this.data;
        livePlayerModel13.fixed = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "fixed", cls2, Boolean.valueOf(livePlayerModel13.fixed), new JsonFieldConstraint[0])).booleanValue();
        this.data.signature = new ComponentSignatureEntityBuilder(jSONObject.optJSONObject("signature")).data();
        LivePlayerModel livePlayerModel14 = this.data;
        livePlayerModel14.showCastingButton = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "showCastingButton", cls2, Boolean.valueOf(livePlayerModel14.showCastingButton), new JsonFieldConstraint[0])).booleanValue();
        LivePlayerModel livePlayerModel15 = this.data;
        livePlayerModel15.showLoading = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "showLoading", cls2, Boolean.valueOf(livePlayerModel15.showLoading), new JsonFieldConstraint[0])).booleanValue();
        LivePlayerModel livePlayerModel16 = this.data;
        livePlayerModel16.isAdComponent = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "isAdComponent", cls2, Boolean.valueOf(livePlayerModel16.isAdComponent), new JsonFieldConstraint[0])).booleanValue();
        LivePlayerModel livePlayerModel17 = this.data;
        livePlayerModel17.shareMode = (String) JsonFieldUtils.opt(jSONObject, true, "shareMode", String.class, livePlayerModel17.shareMode, new JsonFieldConstraint[0]);
        this.data.hasHidden = JsonFieldUtils.has(jSONObject, true, "hidden");
        this.data.hasAutoplay = JsonFieldUtils.has(jSONObject, true, "autoplay");
        this.data.hasSrc = JsonFieldUtils.has(jSONObject, true, "src");
        this.data.hasObjectFit = JsonFieldUtils.has(jSONObject, true, "objectFit");
        this.data.hasOrientation = JsonFieldUtils.has(jSONObject, true, "orientation");
        this.data.hasMuted = JsonFieldUtils.has(jSONObject, true, "muted");
        this.data.hasPosition = JsonFieldUtils.has(jSONObject, true, "position");
        this.data.hasZIndex = JsonFieldUtils.has(jSONObject, true, "zIndex");
        this.data.hasFixed = JsonFieldUtils.has(jSONObject, true, "fixed");
        this.data.hasSignature = JsonFieldUtils.has(jSONObject, true, "signature");
        this.data.hasShowCastingButton = JsonFieldUtils.has(jSONObject, true, "showCastingButton");
        this.data.hasShowLoading = JsonFieldUtils.has(jSONObject, true, "showLoading");
    }
}
