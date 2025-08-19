package com.ss.android.ugc.aweme.live.feedpage;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes13.dex */
public final class LiveRoomInfoResponse extends BaseResponse {

    @SerializedName("data")
    public Room roomStruct;

    public final Room getRoomStruct() {
        return this.roomStruct;
    }

    public final void setRoomStruct(Room room) {
        this.roomStruct = room;
    }
}
