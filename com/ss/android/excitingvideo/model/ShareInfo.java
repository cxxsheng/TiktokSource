package com.ss.android.excitingvideo.model;

import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ShareInfo {
    public String mShareDesc;
    public String mShareIcon;
    public String mShareTitle;
    public String mShareUrl;

    public String getShareDesc() {
        return this.mShareDesc;
    }

    public String getShareIcon() {
        return this.mShareIcon;
    }

    public String getShareTitle() {
        return this.mShareTitle;
    }

    public String getShareUrl() {
        return this.mShareUrl;
    }

    public ShareInfo(JSONObject jSONObject) {
        this.mShareTitle = jSONObject.optString("share_title");
        this.mShareDesc = jSONObject.optString("share_desc");
        this.mShareIcon = jSONObject.optString("share_icon");
        this.mShareUrl = jSONObject.optString("share_url");
    }
}
