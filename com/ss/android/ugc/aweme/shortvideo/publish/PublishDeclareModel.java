package com.ss.android.ugc.aweme.shortvideo.publish;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes23.dex */
public final class PublishDeclareModel extends BaseResponse {

    @SerializedName("data")
    public PublishDeclareData data;

    @SerializedName("is_user_declaration_close")
    public Boolean declareClose;

    @SerializedName("user_declaration_tips")
    public String declareTip;

    public final PublishDeclareData getData() {
        return this.data;
    }

    public final Boolean getDeclareClose() {
        return this.declareClose;
    }

    public final String getDeclareTip() {
        return this.declareTip;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishDeclareModel(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setData(PublishDeclareData publishDeclareData) {
        this.data = publishDeclareData;
    }

    public final void setDeclareClose(Boolean bool) {
        this.declareClose = bool;
    }

    public final void setDeclareTip(String str) {
        this.declareTip = str;
    }
}
