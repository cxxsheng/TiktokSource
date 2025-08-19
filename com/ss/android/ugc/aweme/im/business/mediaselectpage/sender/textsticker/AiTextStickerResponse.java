package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.textsticker;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes13.dex */
public final class AiTextStickerResponse extends BaseResponse {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String a;

    public final String getContent() {
        return this.a;
    }
}
