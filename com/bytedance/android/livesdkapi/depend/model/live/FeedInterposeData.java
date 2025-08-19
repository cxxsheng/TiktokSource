package com.bytedance.android.livesdkapi.depend.model.live;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes23.dex */
public final class FeedInterposeData {

    @SerializedName("rid")
    public String rid;

    @SerializedName("room")
    public Room room;

    public final String getRid() {
        return this.rid;
    }

    public final Room getRoom() {
        return this.room;
    }

    public final void setRid(String str) {
        this.rid = str;
    }

    public final void setRoom(Room room) {
        this.room = room;
    }
}
