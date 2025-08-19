package com.ss.android.ugc.aweme.similarvideo.model;

import X.InterfaceC1331780keT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class SimilarFeedResult extends BaseResponse implements InterfaceC1331780keT {

    @SerializedName("offset")
    public int a;

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("aweme_list")
    public ArrayList<Aweme> c;

    @SerializedName("log_pb")
    public LogPbBean d;
    public String e;

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.e;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.e = str;
    }
}
