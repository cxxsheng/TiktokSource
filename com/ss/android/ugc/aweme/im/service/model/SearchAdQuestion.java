package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes29.dex */
public final class SearchAdQuestion implements Serializable {

    @SerializedName("enter_chat_ext")
    public Map<String, String> enterChatParams;

    @SerializedName("ext")
    public Map<String, String> ext;

    @SerializedName("question")
    public String queryMsg;

    @SerializedName("send_message_ext")
    public Map<String, String> sendMsgParams;

    public final Map<String, String> getEnterChatParams() {
        return this.enterChatParams;
    }

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final String getQueryMsg() {
        return this.queryMsg;
    }

    public final Map<String, String> getSendMsgParams() {
        return this.sendMsgParams;
    }

    public final void setEnterChatParams(Map<String, String> map) {
        this.enterChatParams = map;
    }

    public final void setExt(Map<String, String> map) {
        this.ext = map;
    }

    public final void setQueryMsg(String str) {
        this.queryMsg = str;
    }

    public final void setSendMsgParams(Map<String, String> map) {
        this.sendMsgParams = map;
    }
}
