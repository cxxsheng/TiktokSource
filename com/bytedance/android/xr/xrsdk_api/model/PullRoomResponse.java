package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.android.xferrari.network.BaseInfo;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes31.dex */
public final class PullRoomResponse extends BaseInfo {

    @SerializedName("rooms")
    public final List<PullRoomRespItem> roomList;

    public final List<PullRoomRespItem> getRoomList() {
        return this.roomList;
    }
}
