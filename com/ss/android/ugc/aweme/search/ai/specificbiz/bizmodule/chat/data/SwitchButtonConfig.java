package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SwitchButtonConfig implements Serializable {

    @SerializedName("fold_id")
    public String foldId;

    @SerializedName("name")
    public String name;

    public final String getFoldId() {
        return this.foldId;
    }

    public final String getName() {
        return this.name;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{name=");
        sb.append(this.name);
        sb.append(", foldId=");
        sb.append(this.foldId);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setFoldId(String str) {
        this.foldId = str;
    }

    public final void setName(String str) {
        this.name = str;
    }
}
