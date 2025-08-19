package com.ss.android.ugc.aweme.im.sdk.resource;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes29.dex */
public final class GetActionBarRequest {

    @SerializedName("conversation_id")
    public final long conversationId;

    @SerializedName("conversation_type")
    public final int conversationType;

    @SerializedName("enter_conversation_ext")
    public final Map<String, String> extra;

    @SerializedName("ab_value")
    public final Map<String, String> map;

    @SerializedName("sort_name")
    public final String sortName;

    @SerializedName("source")
    public final int source;

    @SerializedName("to_user_id")
    public final long uid;

    public final long getConversationId() {
        return this.conversationId;
    }

    public final int getConversationType() {
        return this.conversationType;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final Map<String, String> getMap() {
        return this.map;
    }

    public final String getSortName() {
        return this.sortName;
    }

    public final int getSource() {
        return this.source;
    }

    public final long getUid() {
        return this.uid;
    }

    public GetActionBarRequest() {
        this(-1, -1L, null, 0, 0L, null, null);
    }

    public GetActionBarRequest(int i, long j, Map<String, String> map, int i2, long j2, String str, Map<String, String> map2) {
        this.source = i;
        this.uid = j;
        this.map = map;
        this.conversationType = i2;
        this.conversationId = j2;
        this.sortName = str;
        this.extra = map2;
    }
}
