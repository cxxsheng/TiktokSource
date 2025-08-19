package com.ss.android.ugc.aweme.sticker.live.service;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes44.dex */
public final class AnchorForecastAuth extends BaseResponse {

    @SerializedName("forecast_create_auth")
    public boolean forecastCreateAuth;

    public final boolean getForecastCreateAuth() {
        return this.forecastCreateAuth;
    }

    public final void setForecastCreateAuth(boolean z) {
        this.forecastCreateAuth = z;
    }
}
