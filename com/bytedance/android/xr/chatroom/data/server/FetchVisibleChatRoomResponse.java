package com.bytedance.android.xr.chatroom.data.server;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes52.dex */
public final class FetchVisibleChatRoomResponse {

    @SerializedName("rooms")
    public final List<ServerRoom> roomList;

    public final List<ServerRoom> getRoomList() {
        return this.roomList;
    }
}
