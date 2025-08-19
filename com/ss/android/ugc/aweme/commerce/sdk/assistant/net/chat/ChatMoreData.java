package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ChatMoreData {

    @SerializedName("search_info")
    public final SearchInfo searchInfo;

    public final ChatMoreData copy(SearchInfo searchInfo) {
        return new ChatMoreData(searchInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChatMoreData) && Intrinsics.areEqual(this.searchInfo, ((ChatMoreData) obj).searchInfo);
    }

    public int hashCode() {
        SearchInfo searchInfo = this.searchInfo;
        if (searchInfo == null) {
            return 0;
        }
        return searchInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatMoreData(searchInfo=");
        sb.append(this.searchInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SearchInfo getSearchInfo() {
        return this.searchInfo;
    }

    public ChatMoreData() {
        this(null);
    }

    public ChatMoreData(SearchInfo searchInfo) {
        this.searchInfo = searchInfo;
    }
}
