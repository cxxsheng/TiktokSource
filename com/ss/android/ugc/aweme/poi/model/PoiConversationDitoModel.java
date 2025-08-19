package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiConversationDitoModel implements Serializable {

    @SerializedName("share_conversation_list")
    public List<PoiConversationInfo> conversationInfos;

    public final PoiConversationDitoModel copy(List<PoiConversationInfo> list) {
        return new PoiConversationDitoModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiConversationDitoModel) && Intrinsics.areEqual(this.conversationInfos, ((PoiConversationDitoModel) obj).conversationInfos);
    }

    public int hashCode() {
        List<PoiConversationInfo> list = this.conversationInfos;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiConversationDitoModel(conversationInfos=");
        sb.append(this.conversationInfos);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<PoiConversationInfo> getConversationInfos() {
        return this.conversationInfos;
    }

    public PoiConversationDitoModel() {
        this(null);
    }

    public final void setConversationInfos(List<PoiConversationInfo> list) {
        this.conversationInfos = list;
    }

    public PoiConversationDitoModel(List<PoiConversationInfo> list) {
        this.conversationInfos = list;
    }
}
