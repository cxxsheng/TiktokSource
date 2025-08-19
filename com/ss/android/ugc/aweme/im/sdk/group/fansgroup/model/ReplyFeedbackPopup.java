package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes29.dex */
public final class ReplyFeedbackPopup extends BaseResponse {

    @SerializedName("schema")
    public String a;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String b;

    public final String getContent() {
        return this.b;
    }

    public final String getSchema() {
        return this.a;
    }
}
