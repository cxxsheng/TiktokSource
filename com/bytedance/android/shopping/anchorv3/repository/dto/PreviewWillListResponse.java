package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes38.dex */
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
