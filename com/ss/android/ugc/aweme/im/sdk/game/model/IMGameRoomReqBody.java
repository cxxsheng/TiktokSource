package com.ss.android.ugc.aweme.im.sdk.game.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMGameRoomReqBody implements Serializable {

    @SerializedName("rooms")
    public List<IMGameRoomInfo> rooms = new ArrayList();

    public final List<IMGameRoomInfo> getRooms() {
        return this.rooms;
    }

    public final void setRooms(List<IMGameRoomInfo> list) {
        this.rooms = list;
    }

    public final IMGameRoomReqBody addRoomInfo(IMGameRoomInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        List<IMGameRoomInfo> list = this.rooms;
        if (list != null) {
            list.add(info);
        }
        return this;
    }
}
