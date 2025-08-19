package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatPanelData;

/* loaded from: classes45.dex */
public final class GetGuestEWechatPanelResponse extends BaseResponse {

    @SerializedName("e_wechat_panel")
    public WechatPanelData a;

    @SerializedName("e_wechat_schema")
    public String b;

    public final WechatPanelData LJJLIIIJLJLI() {
        return this.a;
    }

    public final String getSchema() {
        return this.b;
    }
}
