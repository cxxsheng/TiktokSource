package com.ss.android.ugc.aweme.im.sdk.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes45.dex */
public final class BatchUpsertSettingExtResponse extends BaseResponse {

    @SerializedName("err_setting_conv_ids")
    public List<Long> a;

    public final List<Long> LJJLIIIJLJLI() {
        return this.a;
    }
}
