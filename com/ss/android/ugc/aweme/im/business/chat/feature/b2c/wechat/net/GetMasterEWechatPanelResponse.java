package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.net;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatCALink;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatPanelData;
import java.util.List;

/* loaded from: classes45.dex */
public final class GetMasterEWechatPanelResponse extends BaseResponse {

    @SerializedName("guide_panel")
    public WechatPanelData a;

    @SerializedName("wechat_ca_link_list")
    public List<WechatCALink> b;

    public final WechatPanelData LJJLIIIJLJLI() {
        return this.a;
    }

    public final List<WechatCALink> getList() {
        return this.b;
    }
}
