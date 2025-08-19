package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AppointmentResponse extends CommerceBaseResponse {

    @SerializedName("appoint_toast")
    public String appointToast = "";

    @SerializedName("log_pb")
    public final PromotionLogPbData logPb;

    public final String getAppointToast() {
        return this.appointToast;
    }

    public final PromotionLogPbData getLogPb() {
        return this.logPb;
    }

    public final void setAppointToast(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appointToast = str;
    }
}
