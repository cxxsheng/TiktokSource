package com.ss.android.ugc.aweme.openplatform.entity.auth;

import X.C2334661GKf;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;

/* loaded from: classes36.dex */
public final class AuthInfoV4Response extends BaseResponse {

    @SerializedName("open_data")
    public final JsonElement a;
    public final transient Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 207));

    public final JsonElement LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final C2334661GKf LJJLIIIJLJLI() {
        return (C2334661GKf) this.b.getValue();
    }
}
