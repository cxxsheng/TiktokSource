package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model;

/* loaded from: classes29.dex */
public class CheckMessage {
    public String extra;
    public int raw_check_code;
    public int status_code;
    public StatusMsg status_msg;

    public static class StatusMsg {
        public CheckMessageContent msg_content;
    }

    public static CheckMessageContent getContent(CheckMessage checkMessage) {
        StatusMsg statusMsg;
        CheckMessageContent checkMessageContent;
        if (checkMessage != null && (statusMsg = checkMessage.status_msg) != null && (checkMessageContent = statusMsg.msg_content) != null) {
            return checkMessageContent;
        }
        return null;
    }
}
