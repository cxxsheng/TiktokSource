package com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewData;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class EnterChatBGPreviewParams implements Serializable {
    public final WallpaperPreviewData chatBG;
    public final String conversationId;
    public final Map<String, String> mobext;

    public final EnterChatBGPreviewParams copy(String conversationId, WallpaperPreviewData chatBG, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(chatBG, "chatBG");
        return new EnterChatBGPreviewParams(conversationId, chatBG, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterChatBGPreviewParams)) {
            return false;
        }
        EnterChatBGPreviewParams enterChatBGPreviewParams = (EnterChatBGPreviewParams) obj;
        return Intrinsics.areEqual(this.conversationId, enterChatBGPreviewParams.conversationId) && Intrinsics.areEqual(this.chatBG, enterChatBGPreviewParams.chatBG) && Intrinsics.areEqual(this.mobext, enterChatBGPreviewParams.mobext);
    }

    public int hashCode() {
        int iHashCode = ((this.conversationId.hashCode() * 31) + this.chatBG.hashCode()) * 31;
        Map<String, String> map = this.mobext;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterChatBGPreviewParams(conversationId=");
        sb.append(this.conversationId);
        sb.append(", chatBG=");
        sb.append(this.chatBG);
        sb.append(", mobext=");
        sb.append(this.mobext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final WallpaperPreviewData getChatBG() {
        return this.chatBG;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final Map<String, String> getMobext() {
        return this.mobext;
    }

    public EnterChatBGPreviewParams(String conversationId, WallpaperPreviewData chatBG, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(chatBG, "chatBG");
        this.conversationId = conversationId;
        this.chatBG = chatBG;
        this.mobext = map;
    }
}
