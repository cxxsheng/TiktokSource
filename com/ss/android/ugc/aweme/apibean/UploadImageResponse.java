package com.ss.android.ugc.aweme.apibean;

import X.C02ID;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import java.util.Map;

/* loaded from: classes45.dex */
public final class UploadImageResponse extends BaseResponse {

    @SerializedName("data")
    public final List<C02ID> a;

    @SerializedName("extra_res")
    public final Map<String, String> b;

    public final Map<String, String> LJJLIIIJLJLI() {
        return this.b;
    }

    public final List<C02ID> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }
}
