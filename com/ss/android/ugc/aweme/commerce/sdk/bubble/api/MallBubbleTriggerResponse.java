package com.ss.android.ugc.aweme.commerce.sdk.bubble.api;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* loaded from: classes47.dex */
public final class MallBubbleTriggerResponse extends CommerceBaseResponse {

    @SerializedName("bubble_msg")
    public final MallBubbleMessage bubbleMsg;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> extra;

    public final MallBubbleMessage getBubbleMsg() {
        return this.bubbleMsg;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final boolean isSuccess() {
        if (getStatusCode() == 0) {
            return true;
        }
        return false;
    }
}
