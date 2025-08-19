package com.ss.android.ugc.aweme.sticker.longvideo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes16.dex */
public final class LVideoAppointmentResponse extends BaseResponse {

    @SerializedName("appointment_id")
    public String appointmentId;

    public final String getAppointmentId() {
        return this.appointmentId;
    }

    public LVideoAppointmentResponse() {
        this.status_code = -1;
    }

    public final void setAppointmentId(String str) {
        this.appointmentId = str;
    }
}
