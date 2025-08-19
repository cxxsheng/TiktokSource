package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PatchBaseChatInfo {

    @SerializedName("base_chat_info")
    public final BaseChatInfo chatInfo;

    public final PatchBaseChatInfo copy(BaseChatInfo baseChatInfo) {
        return new PatchBaseChatInfo(baseChatInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PatchBaseChatInfo) && Intrinsics.areEqual(this.chatInfo, ((PatchBaseChatInfo) obj).chatInfo);
    }

    public int hashCode() {
        BaseChatInfo baseChatInfo = this.chatInfo;
        if (baseChatInfo == null) {
            return 0;
        }
        return baseChatInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PatchBaseChatInfo(chatInfo=");
        sb.append(this.chatInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BaseChatInfo getChatInfo() {
        return this.chatInfo;
    }

    public PatchBaseChatInfo() {
        this(null);
    }

    public PatchBaseChatInfo(BaseChatInfo baseChatInfo) {
        this.chatInfo = baseChatInfo;
    }
}
