package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes23.dex */
public final class FloatingBarResponse extends BaseResponse {

    @SerializedName("floating_bars")
    public final List<GeneralFloatingBar> floatingBars;

    public final List<GeneralFloatingBar> getFloatingBars() {
        return this.floatingBars;
    }
}
