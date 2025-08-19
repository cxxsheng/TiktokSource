package com.ss.android.ugc.aweme.im.sdk.workbench.detail;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class ConversationCardBody implements Serializable {

    @SerializedName("attention_content")
    public final String attentionContent;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("conv_id")
    public final String conversationId;

    @SerializedName("unread_demotion")
    public final int demotion;

    @SerializedName("hint_content")
    public final String highLightContent;

    @SerializedName("conv_icon")
    public final String icon;

    @SerializedName("no_cut_icon")
    public final int isCircle;

    @SerializedName("mute")
    public final int mute;

    @SerializedName("jump_schema")
    public final String schema;

    @SerializedName("source_name")
    public final String source;

    @SerializedName("source_type")
    public final int sourceType;

    @SerializedName("update_time")
    public final long timeStamp;

    @SerializedName("conv_title")
    public final String title;

    @SerializedName("unread_count")
    public final int unreadCount;

    public final String getAttentionContent() {
        return this.attentionContent;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final int getDemotion() {
        return this.demotion;
    }

    public final String getHighLightContent() {
        return this.highLightContent;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final int getMute() {
        return this.mute;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSource() {
        return this.source;
    }

    public final int getSourceType() {
        return this.sourceType;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getUnreadCount() {
        return this.unreadCount;
    }

    public final int isCircle() {
        return this.isCircle;
    }
}
