package com.ss.android.ugc.aweme.interaction.api.barrage.widget.model;

import X.C1384130m0u;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes24.dex */
public final class FamiliarBarrageResponse extends BaseResponse {

    @SerializedName("data")
    public List<C1384130m0u> a;

    @SerializedName("log_pb")
    public LogPbBean b;

    @SerializedName("cf_user_count")
    public int c;

    @SerializedName("has_comment")
    public boolean d;

    @SerializedName("landing_tab")
    public int e;

    public final List<C1384130m0u> LJJLIIIJLJLI() {
        return this.a;
    }
}
