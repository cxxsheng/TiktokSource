package com.ss.android.ugc.aweme.update;

import X.C19765312Eu;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes35.dex */
public final class UpdateInfoModel extends BaseResponse {

    @SerializedName("data")
    public C19765312Eu a;

    public final C19765312Eu LJJLIIIJLJLI() {
        return this.a;
    }

    public UpdateInfoModel() {
        this(null);
    }

    public UpdateInfoModel(C19765312Eu c19765312Eu) {
        this.a = c19765312Eu;
    }
}
