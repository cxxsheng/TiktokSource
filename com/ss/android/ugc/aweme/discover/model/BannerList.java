package com.ss.android.ugc.aweme.discover.model;

import X.InterfaceC1331780keT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes2.dex */
public class BannerList extends BaseResponse implements InterfaceC1331780keT {

    @SerializedName("banner")
    public List<Banner> items;

    @SerializedName("log_pb")
    public LogPbBean logPb;
    public String requestId;

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.requestId;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.requestId = str;
    }
}
