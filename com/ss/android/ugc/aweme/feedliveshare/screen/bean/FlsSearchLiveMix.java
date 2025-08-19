package com.ss.android.ugc.aweme.feedliveshare.screen.bean;

import X.C414210G5w;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class FlsSearchLiveMix extends BaseResponse {

    @SerializedName("cursor")
    public long a;

    @SerializedName("data")
    public List<C414210G5w> b;

    @SerializedName("has_more")
    public int c;

    public final long getCursor() {
        return this.a;
    }

    public final List<C414210G5w> getItems() {
        return this.b;
    }

    public final boolean LJJLIIIJLJLI() {
        if (this.c == 1) {
            return true;
        }
        return false;
    }
}
