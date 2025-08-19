package com.ss.android.ugc.aweme.im.business.chat.msgcell.utils;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class EnterpriseAutoReplyGuideResponse implements Serializable {

    @SerializedName("links")
    public List<? extends SystemContent.Key> links;

    @SerializedName("text")
    public String text;

    public final List<SystemContent.Key> getLinks() {
        return this.links;
    }

    public final String getText() {
        return this.text;
    }

    public final void setLinks(List<? extends SystemContent.Key> list) {
        this.links = list;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
