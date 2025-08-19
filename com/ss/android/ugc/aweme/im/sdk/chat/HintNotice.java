package com.ss.android.ugc.aweme.im.sdk.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes45.dex */
public final class HintNotice implements Serializable {

    @SerializedName("highlight_struct_map")
    public HashMap<String, HighlightStruct> highlightStructMap;

    @SerializedName("template")
    public String template;

    public final HashMap<String, HighlightStruct> getHighlightStructMap() {
        return this.highlightStructMap;
    }

    public final String getTemplate() {
        return this.template;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("template=");
        sb.append(this.template);
        sb.append(", highlightStructList=");
        sb.append(this.highlightStructMap);
        return StringBuilderCache.release(sb);
    }

    public final void setHighlightStructMap(HashMap<String, HighlightStruct> map) {
        this.highlightStructMap = map;
    }

    public final void setTemplate(String str) {
        this.template = str;
    }
}
