package com.ss.android.ugc.aweme.sticker.live.service;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes24.dex */
public final class AppointmentList extends BaseResponse {

    @SerializedName("forecast_item")
    public List<ForecastItem> appointmentList = new ArrayList();

    public final List<ForecastItem> getAppointmentList() {
        return this.appointmentList;
    }

    public final void setAppointmentList(List<ForecastItem> list) {
        this.appointmentList = list;
    }
}
