package com.tt.miniapp.component.nativeview.livepreview.delegate;

import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class LivePlayerModelWrapBuilder {
    public LivePlayerModelWrap data;
    public JSONObject jsonObject;

    public LivePlayerModelWrap data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public LivePlayerModelWrapBuilder(LivePlayerModelWrap livePlayerModelWrap) throws JSONException {
        this.data = livePlayerModelWrap;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("data", livePlayerModelWrap.data);
        this.jsonObject.put("position", new PositionBuilder(livePlayerModelWrap.position).jsonObject());
        this.jsonObject.put("hidden", livePlayerModelWrap.hidden);
        this.jsonObject.put("autoplay", livePlayerModelWrap.autoplay);
        this.jsonObject.put("src", livePlayerModelWrap.src);
        this.jsonObject.put("objectFit", livePlayerModelWrap.objectFit);
        this.jsonObject.put("orientation", livePlayerModelWrap.orientation);
        this.jsonObject.put("showCastingButton", livePlayerModelWrap.showCastingButton);
        this.jsonObject.put("muted", livePlayerModelWrap.muted);
        this.jsonObject.put("showLoading", livePlayerModelWrap.showLoading);
        this.jsonObject.put("webViewId", livePlayerModelWrap.webViewId);
        this.jsonObject.put("routeId", livePlayerModelWrap.routeId);
        this.jsonObject.put("pageUrl", livePlayerModelWrap.pageUrl);
        this.jsonObject.put("shareMode", livePlayerModelWrap.shareMode);
    }

    public LivePlayerModelWrapBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        LivePlayerModelWrap livePlayerModelWrap = new LivePlayerModelWrap();
        this.data = livePlayerModelWrap;
        livePlayerModelWrap.data = (String) JsonFieldUtils.opt(jSONObject, true, "data", String.class, livePlayerModelWrap.data, new JsonFieldConstraint[0]);
        this.data.position = new PositionBuilder(jSONObject.optJSONObject("position")).data();
        LivePlayerModelWrap livePlayerModelWrap2 = this.data;
        Class cls = Boolean.TYPE;
        livePlayerModelWrap2.hidden = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "hidden", cls, Boolean.valueOf(livePlayerModelWrap2.hidden), new JsonFieldConstraint[0])).booleanValue();
        LivePlayerModelWrap livePlayerModelWrap3 = this.data;
        livePlayerModelWrap3.autoplay = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "autoplay", cls, Boolean.valueOf(livePlayerModelWrap3.autoplay), new JsonFieldConstraint[0])).booleanValue();
        LivePlayerModelWrap livePlayerModelWrap4 = this.data;
        livePlayerModelWrap4.src = (String) JsonFieldUtils.opt(jSONObject, true, "src", String.class, livePlayerModelWrap4.src, new JsonFieldConstraint[0]);
        LivePlayerModelWrap livePlayerModelWrap5 = this.data;
        livePlayerModelWrap5.objectFit = (String) JsonFieldUtils.opt(jSONObject, true, "objectFit", String.class, livePlayerModelWrap5.objectFit, new JsonFieldConstraint[0]);
        LivePlayerModelWrap livePlayerModelWrap6 = this.data;
        livePlayerModelWrap6.orientation = (String) JsonFieldUtils.opt(jSONObject, true, "orientation", String.class, livePlayerModelWrap6.orientation, new JsonFieldConstraint[0]);
        LivePlayerModelWrap livePlayerModelWrap7 = this.data;
        livePlayerModelWrap7.showCastingButton = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "showCastingButton", cls, Boolean.valueOf(livePlayerModelWrap7.showCastingButton), new JsonFieldConstraint[0])).booleanValue();
        LivePlayerModelWrap livePlayerModelWrap8 = this.data;
        livePlayerModelWrap8.muted = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "muted", cls, Boolean.valueOf(livePlayerModelWrap8.muted), new JsonFieldConstraint[0])).booleanValue();
        LivePlayerModelWrap livePlayerModelWrap9 = this.data;
        livePlayerModelWrap9.showLoading = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "showLoading", cls, Boolean.valueOf(livePlayerModelWrap9.showLoading), new JsonFieldConstraint[0])).booleanValue();
        LivePlayerModelWrap livePlayerModelWrap10 = this.data;
        livePlayerModelWrap10.webViewId = ((Integer) JsonFieldUtils.opt(jSONObject, true, "webViewId", Integer.TYPE, Integer.valueOf(livePlayerModelWrap10.webViewId), new JsonFieldConstraint[0])).intValue();
        LivePlayerModelWrap livePlayerModelWrap11 = this.data;
        livePlayerModelWrap11.routeId = (String) JsonFieldUtils.opt(jSONObject, true, "routeId", String.class, livePlayerModelWrap11.routeId, new JsonFieldConstraint[0]);
        LivePlayerModelWrap livePlayerModelWrap12 = this.data;
        livePlayerModelWrap12.pageUrl = (String) JsonFieldUtils.opt(jSONObject, true, "pageUrl", String.class, livePlayerModelWrap12.pageUrl, new JsonFieldConstraint[0]);
        LivePlayerModelWrap livePlayerModelWrap13 = this.data;
        livePlayerModelWrap13.shareMode = (String) JsonFieldUtils.opt(jSONObject, true, "shareMode", String.class, livePlayerModelWrap13.shareMode, new JsonFieldConstraint[0]);
    }
}
