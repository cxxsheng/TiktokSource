package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes37.dex */
public class LiveTicketExpandSetting {

    @SerializedName("enter_room_daily_show_limit")
    public int enterRoomDailyShowLimit = 3;

    @SerializedName("enter_room_total_show_limit")
    public int enterRoomTotalShowLimit = 7;

    @SerializedName("exit_room_daily_show_limit")
    public int exitRoomDailyShowLimit = 3;

    @SerializedName("exit_room_total_show_limit")
    public int exitRoomTotalShowLimit = 7;

    @SerializedName("frequency_control_enable")
    public boolean freqControlEnable;
}
