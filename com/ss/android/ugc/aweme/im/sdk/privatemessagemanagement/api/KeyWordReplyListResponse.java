package com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.KeyWordReplyInfo;
import java.util.List;

/* loaded from: classes31.dex */
public final class KeyWordReplyListResponse extends BaseResponse {

    @SerializedName("keyword_reply_list")
    public List<? extends KeyWordReplyInfo> a;

    @SerializedName("guide_url")
    public final String b;

    @SerializedName("guide_url_dark")
    public final String c;

    public final String LJJLIIIJLJLI() {
        return this.b;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final List<KeyWordReplyInfo> LJJLIIJ() {
        return this.a;
    }

    public final void LJJLJ(List<? extends KeyWordReplyInfo> list) {
        this.a = list;
    }
}
