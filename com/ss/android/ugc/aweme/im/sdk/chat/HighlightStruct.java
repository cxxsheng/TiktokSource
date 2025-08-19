package com.ss.android.ugc.aweme.im.sdk.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class HighlightStruct implements Serializable {

    @SerializedName("action_type")
    public int actionType = ActionType.DEFAULT.getValue();

    @SerializedName("name")
    public String name;

    @SerializedName("value")
    public String value;

    public final int getActionType() {
        return this.actionType;
    }

    public final String getName() {
        return this.name;
    }

    public final String getValue() {
        return this.value;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("actionType=");
        sb.append(this.actionType);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", value=");
        sb.append(this.value);
        return StringBuilderCache.release(sb);
    }

    public final void setActionType(int i) {
        this.actionType = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setValue(String str) {
        this.value = str;
    }
}
