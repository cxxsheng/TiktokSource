package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes6.dex */
public final class RefMsgInfo {

    @SerializedName("ext")
    public final Map<String, String> ext;

    @SerializedName("hint")
    public final String hint;

    @SerializedName("ref_msg_invisible_in_mr_content_share")
    public final int refMsgInvisibleInMrContentShare;

    @SerializedName("referenced_message_id")
    public final long referencedMessageId;

    @SerializedName("referenced_message_type")
    public final long referencedMessageType;

    @SerializedName("status")
    public final int status;

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final String getHint() {
        return this.hint;
    }

    public final int getRefMsgInvisibleInMrContentShare() {
        return this.refMsgInvisibleInMrContentShare;
    }

    public final long getReferencedMessageId() {
        return this.referencedMessageId;
    }

    public final long getReferencedMessageType() {
        return this.referencedMessageType;
    }

    public final int getStatus() {
        return this.status;
    }
}
