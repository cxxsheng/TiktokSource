package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class CheckFloatingBarResponse extends BaseResponse {

    @SerializedName("bar_show_map")
    public final Map<String, Boolean> barShowMap;

    @SerializedName("user_bar_data")
    public final Map<String, List<BarDataExtModel>> userBarDataMap;

    public final Map<String, Boolean> getBarShowMap() {
        return this.barShowMap;
    }

    public final Map<String, List<BarDataExtModel>> getUserBarDataMap() {
        return this.userBarDataMap;
    }
}
