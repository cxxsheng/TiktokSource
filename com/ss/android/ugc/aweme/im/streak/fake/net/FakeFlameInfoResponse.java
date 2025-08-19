package com.ss.android.ugc.aweme.im.streak.fake.net;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes.dex */
public final class FakeFlameInfoResponse extends BaseResponse {

    @SerializedName("can_fake_write")
    public final Boolean a;

    public final Boolean LJJLIIIJLJLI() {
        return this.a;
    }

    public FakeFlameInfoResponse(Boolean bool) {
        this.a = bool;
    }
}
