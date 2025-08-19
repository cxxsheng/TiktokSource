package com.ss.android.ugc.aweme.sticker.live.service;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes47.dex */
public final class AppointmentCreateCheck extends BaseResponse {

    @SerializedName("exit")
    public boolean exit;

    public final boolean getExit() {
        return this.exit;
    }

    public final void setExit(boolean z) {
        this.exit = z;
    }
}
