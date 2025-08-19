package com.ss.android.ugc.aweme.memories.cloudalbum.foundation.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EcTokenBean extends BaseResponse {

    @SerializedName("everphoto_uid")
    public long epUid;

    @SerializedName("token")
    public String token = "";

    public final long getEpUid() {
        return this.epUid;
    }

    public final String getToken() {
        return this.token;
    }

    public final void setEpUid(long j) {
        this.epUid = j;
    }

    public final void setToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.token = str;
    }
}
