package com.ss.android.ugc.aweme.mate.apply;

import X.C378970Emi;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes14.dex */
public final class MateApplyListResponse extends BaseResponse {

    @SerializedName("applications")
    public List<C378970Emi> a;

    @SerializedName("has_more")
    public Boolean b = Boolean.FALSE;

    @SerializedName("max_timestamp")
    public Long c = 0L;

    @SerializedName("min_timestamp")
    public Long d = 0L;

    @SerializedName("last_waterline")
    public Long e = 0L;

    @SerializedName("unread_total_count")
    public Integer f = 0;

    public final List<C378970Emi> LJJLIIIJLJLI() {
        return this.a;
    }

    public final Long LJJLIIIJLLLLLLLZ() {
        return this.e;
    }

    public final Long LJJLIIJ() {
        return this.d;
    }

    public final Integer LJJLJ() {
        return this.f;
    }

    public final Boolean getHasMore() {
        return this.b;
    }
}
