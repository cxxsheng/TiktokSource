package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes23.dex */
public final class LiveAppWidgetGuideLocalData {

    @SerializedName("is_first_enter_match_room")
    public boolean mIsFirstEnterMatchRoom = true;

    @SerializedName("last_show_time")
    public long mLastShowTime;

    public final boolean getMIsFirstEnterMatchRoom() {
        return this.mIsFirstEnterMatchRoom;
    }

    public final long getMLastShowTime() {
        return this.mLastShowTime;
    }

    public final void setMIsFirstEnterMatchRoom(boolean z) {
        this.mIsFirstEnterMatchRoom = z;
    }

    public final void setMLastShowTime(long j) {
        this.mLastShowTime = j;
    }
}
