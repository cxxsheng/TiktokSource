package com.ss.android.ugc.aweme.im.sdk.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes.dex */
public final class FakeFlameInfoResponse extends BaseResponse {

    @SerializedName("can_fake_write")
    public final Boolean a;

    @SerializedName("fake_flame_level")
    public final String b;

    @SerializedName("pet_fake_mod")
    public final Integer c;

    @SerializedName("is_pet_exist")
    public final Boolean d;

    public FakeFlameInfoResponse(Boolean bool, String str, Integer num, Boolean bool2) {
        this.a = bool;
        this.b = str;
        this.c = num;
        this.d = bool2;
    }
}
