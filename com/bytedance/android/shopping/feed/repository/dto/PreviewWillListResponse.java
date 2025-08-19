package com.bytedance.android.shopping.feed.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class PreviewWillListResponse extends CommerceBaseResponse {

    @SerializedName("pic_url")
    public String picUrl;

    public final String getPicUrl() {
        return this.picUrl;
    }

    public final void setPicUrl(String str) {
        this.picUrl = str;
    }
}
