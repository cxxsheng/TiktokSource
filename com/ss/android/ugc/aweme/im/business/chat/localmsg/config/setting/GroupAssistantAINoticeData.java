package com.ss.android.ugc.aweme.im.business.chat.localmsg.config.setting;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class GroupAssistantAINoticeData implements Serializable {

    @SerializedName("highlight")
    public String highLight;

    @SerializedName("count")
    public int count = 5;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content = "";

    @SerializedName("schema")
    public String schema = "aweme://im/group_ai_assistant_setting?cid=CONVERSATION_ID&enter_from=ENTER_FORM&enter_method=ENTER_METHOD&guideable=1";

    public final String getContent() {
        return this.content;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getHighLight() {
        return this.highLight;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setHighLight(String str) {
        this.highLight = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}
