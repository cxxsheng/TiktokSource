package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class EBizInfo {
    public final int ebiz_type;
    public final String external_h5_url;
    public final String hangup_url;
    public final boolean is_external_h5_call;

    public final int getEbiz_type() {
        return this.ebiz_type;
    }

    public final String getExternal_h5_url() {
        return this.external_h5_url;
    }

    public final String getHangup_url() {
        return this.hangup_url;
    }

    public final boolean is_external_h5_call() {
        return this.is_external_h5_call;
    }

    public EBizInfo() {
        this(false, "", 0, "");
    }

    public EBizInfo(boolean z, String external_h5_url, int i, String hangup_url) {
        Intrinsics.checkNotNullParameter(external_h5_url, "external_h5_url");
        Intrinsics.checkNotNullParameter(hangup_url, "hangup_url");
        this.is_external_h5_call = z;
        this.external_h5_url = external_h5_url;
        this.ebiz_type = i;
        this.hangup_url = hangup_url;
    }
}
