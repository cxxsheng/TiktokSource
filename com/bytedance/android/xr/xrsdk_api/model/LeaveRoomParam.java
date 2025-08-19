package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes31.dex */
public final class LeaveRoomParam {

    @SerializedName("end_status")
    public int end_status;

    public final int getEnd_status() {
        return this.end_status;
    }

    public LeaveRoomParam() {
        this(0);
    }

    public final void setEnd_status(int i) {
        this.end_status = i;
    }

    public LeaveRoomParam(int i) {
        this.end_status = i;
    }
}
