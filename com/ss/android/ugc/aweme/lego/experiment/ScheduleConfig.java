package com.ss.android.ugc.aweme.lego.experiment;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes17.dex */
public final class ScheduleConfig {

    @SerializedName(alternate = {"sl"}, value = "schedule_info_list")
    public List<ScheduleInfo> scheduleInfoList;

    public final List<ScheduleInfo> getScheduleInfoList() {
        return this.scheduleInfoList;
    }

    public final void setScheduleInfoList(List<ScheduleInfo> list) {
        this.scheduleInfoList = list;
    }
}
