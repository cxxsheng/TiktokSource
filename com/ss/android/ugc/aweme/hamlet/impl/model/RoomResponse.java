package com.ss.android.ugc.aweme.hamlet.impl.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.hamlet.impl.net.HamletBaseResponse;

/* loaded from: classes35.dex */
public class RoomResponse extends HamletBaseResponse {

    @SerializedName("ext")
    public final String ext;

    @SerializedName("room")
    public final Room room;

    public final String getExt() {
        return this.ext;
    }

    public final Room getRoom() {
        return this.room;
    }
}
