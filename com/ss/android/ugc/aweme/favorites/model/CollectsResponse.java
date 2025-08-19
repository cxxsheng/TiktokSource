package com.ss.android.ugc.aweme.favorites.model;

import X.C1340870kt8;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes22.dex */
public final class CollectsResponse extends BaseResponse {

    @SerializedName("collects_flag")
    public boolean a;

    @SerializedName("advice_collects_tag")
    public String b = "";

    @SerializedName("collects_info")
    public C1340870kt8 c;

    public final String LJJLIIIJLJLI() {
        return this.b;
    }

    public final C1340870kt8 LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final boolean LJJLIIJ() {
        return this.a;
    }
}
