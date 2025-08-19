package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;

/* loaded from: classes29.dex */
public final class CheckMessageContent extends SystemContent {

    @SerializedName("im_been_ban")
    public Boolean imBeenBan;

    public final Boolean getImBeenBan() {
        return this.imBeenBan;
    }

    public final void setImBeenBan(Boolean bool) {
        this.imBeenBan = bool;
    }
}
