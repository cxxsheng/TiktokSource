package com.ss.android.ugc.aweme.gold.api;

import X.C1166680gMB;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes20.dex */
public final class SearchExcitationResult extends BaseResponse {

    @SerializedName("err_no")
    public final int a;

    @SerializedName("err_tips")
    public final String b;

    @SerializedName("data")
    public final C1166680gMB c;

    public final C1166680gMB LJJLIIIJLJLI() {
        return this.c;
    }

    public final int getErrNo() {
        return this.a;
    }

    public final String getErrTips() {
        return this.b;
    }
}
