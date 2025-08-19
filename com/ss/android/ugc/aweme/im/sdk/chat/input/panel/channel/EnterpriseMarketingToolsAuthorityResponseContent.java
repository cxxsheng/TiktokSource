package com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes38.dex */
public final class EnterpriseMarketingToolsAuthorityResponseContent extends BaseResponse {

    @SerializedName("action")
    public final Integer a;

    @SerializedName("action_value")
    public final String b;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String c;

    @SerializedName("menu_key")
    public final String d;

    @SerializedName("name")
    public final String e;

    @SerializedName("status")
    public final Integer f;

    @SerializedName("style")
    public final Integer g;

    public final String LJJLIIIJLJLI() {
        return this.b;
    }

    public final Integer getStatus() {
        return this.f;
    }
}
