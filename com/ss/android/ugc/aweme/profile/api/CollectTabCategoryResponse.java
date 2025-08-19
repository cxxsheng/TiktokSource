package com.ss.android.ugc.aweme.profile.api;

import X.C10O4;
import X.C19269810Kf;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes33.dex */
public final class CollectTabCategoryResponse extends BaseResponse {

    @SerializedName("collects_total_status")
    public int c;

    @SerializedName("tabs")
    public List<C19269810Kf> a = new ArrayList();

    @SerializedName("tabs_v2")
    public List<C10O4> b = new ArrayList();

    @SerializedName("collection_landing_tab")
    public int d = -1;

    public final int LJJLIIIJLJLI() {
        return this.d;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final List<C19269810Kf> LJJLIIJ() {
        return this.a;
    }

    public final List<C10O4> LJJLJ() {
        return this.b;
    }
}
