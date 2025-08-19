package com.ss.android.ugc.aweme.im.business.chat.msgcell.utils;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class EnterpriseChatConfigMessage implements Serializable {

    @SerializedName("message")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public EnterpriseAutoReplyGuideResponse message;

    @SerializedName("result")
    public Boolean result;

    public final EnterpriseAutoReplyGuideResponse getMessage() {
        return this.message;
    }

    public final Boolean getResult() {
        return this.result;
    }

    public final void setMessage(EnterpriseAutoReplyGuideResponse enterpriseAutoReplyGuideResponse) {
        this.message = enterpriseAutoReplyGuideResponse;
    }

    public final void setResult(Boolean bool) {
        this.result = bool;
    }
}
