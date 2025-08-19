package com.ss.android.ugc.aweme.miniapp_api.model.profile;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes20.dex */
public final class SubscribeMsgStruct {

    @SerializedName("content_list")
    public List<String> contentList;

    @SerializedName("message_title")
    public String messageTitle;

    public final List<String> getContentList() {
        return this.contentList;
    }

    public final String getMessageTitle() {
        return this.messageTitle;
    }

    public final void setContentList(List<String> list) {
        this.contentList = list;
    }

    public final void setMessageTitle(String str) {
        this.messageTitle = str;
    }
}
