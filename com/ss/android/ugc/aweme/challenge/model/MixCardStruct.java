package com.ss.android.ugc.aweme.challenge.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class MixCardStruct implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("aweme_info")
    public Aweme aweme;

    @SerializedName("room_info")
    public RoomStructV2 roomInfo;

    @SerializedName("search_result_id")
    public String searchResultId = "";

    @SerializedName("type")
    public int type;

    public static final class Companion {
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final RoomStructV2 getRoomInfo() {
        return this.roomInfo;
    }

    public final String getSearchResultId() {
        return this.searchResultId;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean isLive() {
        if (this.roomInfo != null) {
            return true;
        }
        return false;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setRoomInfo(RoomStructV2 roomStructV2) {
        this.roomInfo = roomStructV2;
    }

    public final void setSearchResultId(String str) {
        this.searchResultId = str;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
