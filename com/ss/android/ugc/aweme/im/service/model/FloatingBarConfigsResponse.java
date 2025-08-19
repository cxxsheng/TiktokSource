package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes29.dex */
public final class FloatingBarConfigsResponse extends BaseResponse {

    @SerializedName("floating_bar_configs")
    public final List<GeneralFloatingBarConfig> floatingBarConfigs;

    public final List<GeneralFloatingBarConfig> getFloatingBarConfigs() {
        return this.floatingBarConfigs;
    }
}
