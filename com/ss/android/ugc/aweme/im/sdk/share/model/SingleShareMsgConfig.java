package com.ss.android.ugc.aweme.im.sdk.share.model;

import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SingleShareMsgConfig implements Serializable {
    public String conversationId = "";
    public int chatRoomId = -1;
    public List<SingleShareMsgItemConfig> list = CollectionsKt__CollectionsKt.emptyList();

    public final int getChatRoomId() {
        return this.chatRoomId;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final List<SingleShareMsgItemConfig> getList() {
        return this.list;
    }

    public final void setChatRoomId(int i) {
        this.chatRoomId = i;
    }

    public final void setConversationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conversationId = str;
    }

    public final void setList(List<SingleShareMsgItemConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.list = list;
    }
}
