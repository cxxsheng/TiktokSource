package com.ss.android.ugc.aweme.image_template.model;

import X.InterfaceC1331780keT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class ImageTemplateDetailListModel extends BaseResponse implements InterfaceC1331780keT {

    @SerializedName("aweme_list")
    public ArrayList<Aweme> a;

    @SerializedName("cursor")
    public long b;

    @SerializedName("has_more")
    public Boolean c;

    @SerializedName("rid")
    public String d;

    @SerializedName("log_pb")
    public LogPbBean e;

    public final ArrayList<Aweme> getAwemeList() {
        return this.a;
    }

    public final long getCursor() {
        return this.b;
    }

    public final Boolean getHasMore() {
        return this.c;
    }

    public final LogPbBean getLogPb() {
        return this.e;
    }

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.d;
    }

    public final String getRid() {
        return this.d;
    }

    public final void setAwemeList(ArrayList<Aweme> arrayList) {
        this.a = arrayList;
    }

    public final void setCursor(long j) {
        this.b = j;
    }

    public final void setHasMore(Boolean bool) {
        this.c = bool;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.d = str;
    }
}
