package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes38.dex */
public final class FansDiggInfoResponse extends BaseResponse {

    @SerializedName("has_interactived")
    public final boolean a;

    @SerializedName("digg_count")
    public final int b = -1;

    @SerializedName("digg_day")
    public final int c = -1;

    @SerializedName("fans")
    public final List<User> d;

    public final int LJJLIIIJLJLI() {
        return this.c;
    }

    public final List<User> LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final boolean LJJLIIJ() {
        return this.a;
    }

    public final int getDiggCount() {
        return this.b;
    }
}
