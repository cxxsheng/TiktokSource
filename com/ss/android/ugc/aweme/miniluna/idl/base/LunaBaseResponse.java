package com.ss.android.ugc.aweme.miniluna.idl.base;

import X.C2187981AdN;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes42.dex */
public class LunaBaseResponse extends BaseResponse {
    public static final C2187981AdN Companion = new C2187981AdN();

    @SerializedName("status_info")
    public StatusInfo statusInfo;

    public final StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public final void setStatusInfo(StatusInfo statusInfo) {
        this.statusInfo = statusInfo;
    }
}
