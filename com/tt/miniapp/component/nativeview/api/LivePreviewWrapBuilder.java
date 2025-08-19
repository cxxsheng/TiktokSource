package com.tt.miniapp.component.nativeview.api;

import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class LivePreviewWrapBuilder {
    public LivePreviewWrap data;
    public JSONObject jsonObject;

    public LivePreviewWrap data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public LivePreviewWrapBuilder(LivePreviewWrap livePreviewWrap) throws JSONException {
        this.data = livePreviewWrap;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("awemeId", livePreviewWrap.awemeId);
        this.jsonObject.put(MiPushMessage.KEY_TITLE, livePreviewWrap.title);
        this.jsonObject.put("showDefaultFollowBtn", livePreviewWrap.showDefaultFollowBtn);
        this.jsonObject.put("webviewId", livePreviewWrap.webviewId);
        this.jsonObject.put("shareMode", livePreviewWrap.shareMode);
    }

    public LivePreviewWrapBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        LivePreviewWrap livePreviewWrap = new LivePreviewWrap();
        this.data = livePreviewWrap;
        livePreviewWrap.awemeId = (String) JsonFieldUtils.opt(jSONObject, true, "awemeId", String.class, livePreviewWrap.awemeId, new JsonFieldConstraint[0]);
        LivePreviewWrap livePreviewWrap2 = this.data;
        livePreviewWrap2.title = (String) JsonFieldUtils.opt(jSONObject, true, MiPushMessage.KEY_TITLE, String.class, livePreviewWrap2.title, new JsonFieldConstraint[0]);
        LivePreviewWrap livePreviewWrap3 = this.data;
        livePreviewWrap3.showDefaultFollowBtn = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "showDefaultFollowBtn", Boolean.TYPE, Boolean.valueOf(livePreviewWrap3.showDefaultFollowBtn), new JsonFieldConstraint[0])).booleanValue();
        LivePreviewWrap livePreviewWrap4 = this.data;
        livePreviewWrap4.webviewId = (String) JsonFieldUtils.opt(jSONObject, true, "webviewId", String.class, livePreviewWrap4.webviewId, new JsonFieldConstraint[0]);
        LivePreviewWrap livePreviewWrap5 = this.data;
        livePreviewWrap5.shareMode = (String) JsonFieldUtils.opt(jSONObject, true, "shareMode", String.class, livePreviewWrap5.shareMode, new JsonFieldConstraint[0]);
    }
}
