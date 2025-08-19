package com.ss.android.ugc.aweme.commerce.sdk.tagdetail.api;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class TagDetailWillListResponse extends CommerceBaseResponse {

    @SerializedName("pic_url")
    public String picUrl;

    public final String getPicUrl() {
        return this.picUrl;
    }

    public final void setPicUrl(String str) {
        this.picUrl = str;
    }
}
