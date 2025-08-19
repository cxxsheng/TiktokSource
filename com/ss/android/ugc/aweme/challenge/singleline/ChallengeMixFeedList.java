package com.ss.android.ugc.aweme.challenge.singleline;

import X.InterfaceC1331780keT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes2.dex */
public class ChallengeMixFeedList extends BaseResponse implements InterfaceC1331780keT {
    public String a;

    @SerializedName("cursor")
    public long b;

    @SerializedName("has_more")
    public int c;

    @SerializedName("data")
    public List<ChallengeMixFeed> d;

    @SerializedName("log_pb")
    public LogPbBean e;

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.a;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.a = str;
        for (ChallengeMixFeed challengeMixFeed : this.d) {
            if (challengeMixFeed != null) {
                challengeMixFeed.setRequestId(str);
            }
        }
    }
}
