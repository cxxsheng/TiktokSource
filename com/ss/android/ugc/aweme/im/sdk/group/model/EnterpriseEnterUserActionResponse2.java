package com.ss.android.ugc.aweme.im.sdk.group.model;

import X.C1730390v1O;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class EnterpriseEnterUserActionResponse2 extends BaseResponse {

    @SerializedName("action_type")
    public final Integer a;

    @SerializedName("actions")
    public final List<C1730390v1O> b;

    public final Integer LJJLIIIJLJLI() {
        return this.a;
    }

    public final List<C1730390v1O> getActions() {
        return this.b;
    }
}
