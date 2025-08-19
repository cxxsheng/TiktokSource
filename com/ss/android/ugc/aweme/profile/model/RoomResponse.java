package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes12.dex */
public final class RoomResponse extends BaseResponse {

    @SerializedName("data")
    public final Room data;

    public RoomResponse() {
        this(null);
    }

    public RoomResponse(Room room) {
        this.data = room;
    }
}
