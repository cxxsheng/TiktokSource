package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes31.dex */
public final class BizInfo {
    public final XrGameInfo game_info;
    public final ItemSharingParam item_sharing;
    public RoomChatInfo room_chat_info;

    public final XrGameInfo getGame_info() {
        return this.game_info;
    }

    public final ItemSharingParam getItem_sharing() {
        return this.item_sharing;
    }

    public final RoomChatInfo getRoom_chat_info() {
        return this.room_chat_info;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("item_sharing = ");
        sb.append(this.item_sharing);
        sb.append(",game_info = ");
        sb.append(this.game_info);
        sb.append("room_chat_info = ");
        sb.append(this.room_chat_info);
        return StringBuilderCache.release(sb);
    }

    public final void setRoom_chat_info(RoomChatInfo roomChatInfo) {
        this.room_chat_info = roomChatInfo;
    }

    public BizInfo(ItemSharingParam itemSharingParam, XrGameInfo xrGameInfo, RoomChatInfo roomChatInfo) {
        this.item_sharing = itemSharingParam;
        this.game_info = xrGameInfo;
        this.room_chat_info = roomChatInfo;
    }
}
