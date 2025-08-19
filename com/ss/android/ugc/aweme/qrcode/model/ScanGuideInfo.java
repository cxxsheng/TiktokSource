package com.ss.android.ugc.aweme.qrcode.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* loaded from: classes20.dex */
public final class ScanGuideInfo extends BaseResponse {

    @SerializedName("icon")
    public UrlModel a;

    @SerializedName("desc")
    public String b;

    @SerializedName("target_ids")
    public List<String> c;

    public final UrlModel LJJLIIIJLJLI() {
        return this.a;
    }

    public final List<String> LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final String getDesc() {
        return this.b;
    }
}
