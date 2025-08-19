package com.ss.android.ugc.aweme.feed.share.command;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes31.dex */
public class Command implements Serializable {

    @SerializedName("biz_data")
    public String bizData;

    @SerializedName(MiPushCommandMessage.KEY_COMMAND)
    public String command;

    @SerializedName("command_v2")
    public String commmandV2;

    @SerializedName("event_extra")
    public String eventExtra;

    @SerializedName("expire_time")
    public long expireTime;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public CommandExtra extra;

    @SerializedName("use_fake")
    public boolean isUseFake;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    @SerializedName("token_template")
    public String tokenTemplate;

    public static class CommandExtra implements Serializable {

        @SerializedName("fatal_item_ids")
        public String[] fatalItemIds;
    }

    public String getBizData() {
        return this.bizData;
    }

    public String getCommand() {
        return this.command;
    }

    public CommandExtra getCommandExtra() {
        return this.extra;
    }

    public String getCommmandV2() {
        return this.commmandV2;
    }

    public String getEventExtra() {
        return this.eventExtra;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public boolean getIsUseFake() {
        return this.isUseFake;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMsg() {
        return this.statusMsg;
    }

    public String getTokenTemplate() {
        return this.tokenTemplate;
    }
}
