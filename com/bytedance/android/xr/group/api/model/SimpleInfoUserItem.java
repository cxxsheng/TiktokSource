package com.bytedance.android.xr.group.api.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SimpleInfoUserItem {
    public long im_uid;
    public String sec_uid;

    public final long getIm_uid() {
        return this.im_uid;
    }

    public String getSecUid() {
        return this.sec_uid;
    }

    public final String getSec_uid() {
        return this.sec_uid;
    }

    public Long getUserId() {
        return Long.valueOf(this.im_uid);
    }

    public final void setIm_uid(long j) {
        this.im_uid = j;
    }

    public final void setSec_uid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sec_uid = str;
    }

    public SimpleInfoUserItem(long j, String sec_uid) {
        Intrinsics.checkNotNullParameter(sec_uid, "sec_uid");
        this.im_uid = j;
        this.sec_uid = sec_uid;
    }
}
