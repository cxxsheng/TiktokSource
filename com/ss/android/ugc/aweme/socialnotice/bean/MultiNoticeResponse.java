package com.ss.android.ugc.aweme.socialnotice.bean;

import X.AnonymousClass1561;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes37.dex */
public final class MultiNoticeResponse extends BaseResponse {

    @SerializedName("notice_lists")
    public List<AnonymousClass1561> a;

    @SerializedName("log_pb")
    public LogPbBean b;

    @SerializedName("guide_dismiss")
    public Boolean c = Boolean.FALSE;

    public final List<AnonymousClass1561> LJJLIIIJLJLI() {
        return this.a;
    }

    public final Boolean LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final LogPbBean getLogPbBean() {
        return this.b;
    }
}
