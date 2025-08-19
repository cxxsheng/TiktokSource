package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class EndItemSharing {
    public final long from_user_id;
    public final String toast;

    public final long getFrom_user_id() {
        return this.from_user_id;
    }

    public final String getToast() {
        return this.toast;
    }

    public EndItemSharing(long j, String toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.from_user_id = j;
        this.toast = toast;
    }
}
