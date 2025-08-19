package com.ss.android.ugc.aweme.setting.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes53.dex */
public final class AuthAppListResponse extends BaseResponse {

    @SerializedName("list")
    public List<AuthInfoModel> appList = new ArrayList();

    public final List<AuthInfoModel> LJJLIIIJLJLI() {
        return this.appList;
    }
}
