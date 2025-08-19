package com.ss.android.ugc.aweme.feedliveshare.screen.bean;

import X.C414200G5v;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class FlsSearchVideoMix extends BaseResponse {

    @SerializedName("cursor")
    public long a;

    @SerializedName("data")
    public List<C414200G5v> b;

    @SerializedName("has_more")
    public int c;

    public final long getCursor() {
        return this.a;
    }

    public final List<C414200G5v> getItems() {
        return this.b;
    }

    public final boolean LJJLIIIJLJLI() {
        if (this.c == 1) {
            return true;
        }
        return false;
    }
}
