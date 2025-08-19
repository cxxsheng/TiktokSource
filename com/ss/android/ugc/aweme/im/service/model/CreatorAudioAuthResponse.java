package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes40.dex */
public final class CreatorAudioAuthResponse extends BaseResponse {

    @SerializedName("token")
    public final String a;

    @SerializedName("ak")
    public final String b;

    @SerializedName("sk")
    public final String c;

    public final String LJJLIIIJLJLI() {
        return this.b;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final String getToken() {
        return this.a;
    }
}
