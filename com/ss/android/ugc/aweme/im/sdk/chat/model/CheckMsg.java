package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes31.dex */
public class CheckMsg implements Serializable {

    @SerializedName("decision_conf")
    public String decisionConf;

    @SerializedName("decision_type")
    public String decisionType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public StatusMessage statusMsg;

    public static class MessageContent implements Serializable {

        @SerializedName("template")
        public SystemContent.Key[] template;

        @SerializedName("tips")
        public String tips;

        public SystemContent.Key[] getTemplate() {
            return this.template;
        }

        public String getTips() {
            return this.tips;
        }

        public void setTemplate(SystemContent.Key[] keyArr) {
            this.template = keyArr;
        }

        public void setTips(String str) {
            this.tips = str;
        }

        public static SystemContent toSystemContent(MessageContent messageContent) {
            SystemContent systemContent = new SystemContent();
            systemContent.setType(100);
            systemContent.setTips(messageContent.tips);
            systemContent.setTemplate(messageContent.template);
            return systemContent;
        }
    }

    public static class StatusMessage implements Serializable {

        @SerializedName("msg_content")
        public MessageContent msgContent;

        @SerializedName("msg_type")
        public int msgType;

        public MessageContent getMsgContent() {
            return this.msgContent;
        }

        public int getMsgType() {
            return this.msgType;
        }

        public void setMsgContent(MessageContent messageContent) {
            this.msgContent = messageContent;
        }

        public void setMsgType(int i) {
            this.msgType = i;
        }
    }

    public String getDecisionConf() {
        return this.decisionConf;
    }

    public String getDecisionType() {
        return this.decisionType;
    }

    public String getExtra() {
        return this.extra;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public StatusMessage getStatusMsg() {
        return this.statusMsg;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setStatusCode(int i) {
        this.statusCode = i;
    }

    public void setStatusMsg(StatusMessage statusMessage) {
        this.statusMsg = statusMessage;
    }
}
