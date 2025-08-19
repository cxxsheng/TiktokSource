package com.ss.android.ugc.aweme.material.ui.videocutv2.listfragment.model;

import X.InterfaceC1331780keT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes2.dex */
public class VideoCutDetailAwemeList extends BaseResponse implements InterfaceC1331780keT {

    @SerializedName("aweme_list")
    public List<Aweme> a;

    @SerializedName("cursor")
    public long b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("rid")
    public String d;

    @SerializedName("log_pb")
    public LogPbBean e;

    public final long getCursor() {
        return this.b;
    }

    public final boolean getHasMore() {
        return this.c;
    }

    public final List<Aweme> getItems() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.e;
    }

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.d;
    }

    public final void setCursor(long j) {
        this.b = j;
    }

    public final void setHasMore(boolean z) {
        this.c = z;
    }

    public final void setItems(List<Aweme> list) {
        this.a = list;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.d = str;
    }
}
