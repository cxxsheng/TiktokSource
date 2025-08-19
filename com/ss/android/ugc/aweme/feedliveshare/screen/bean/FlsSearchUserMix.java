package com.ss.android.ugc.aweme.feedliveshare.screen.bean;

import X.C1919120zvn;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes33.dex */
public final class FlsSearchUserMix extends BaseResponse {

    @SerializedName("type")
    public int a;

    @SerializedName("has_more")
    public int b;

    @SerializedName("cursor")
    public long c;

    @SerializedName("user_list")
    public List<C1919120zvn> d;

    public final long getCursor() {
        return this.c;
    }

    public final List<C1919120zvn> getUserList() {
        return this.d;
    }

    public final boolean LJJLIIIJLJLI() {
        if (this.b == 1) {
            return true;
        }
        return false;
    }
}
