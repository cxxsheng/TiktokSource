package com.ss.android.ugc.aweme.commercialize.model;

import X.C1670450tSi;
import X.C1670460tSj;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes28.dex */
public final class DouPlusNewToastResponse extends BaseResponse {

    @SerializedName("toast")
    public C1670450tSi a;

    @SerializedName("icon")
    public C1670460tSj b;

    @SerializedName("business_line")
    public Integer c;

    public final C1670460tSj LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final C1670450tSi LJJLIIJ() {
        return this.a;
    }

    public final int LJJLIIIJLJLI() {
        Integer num = this.c;
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }
}
