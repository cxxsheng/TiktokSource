package com.ss.android.ugc.aweme.movie.model;

import X.InterfaceC1331780keT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class MvDetailListModel extends BaseResponse implements InterfaceC1331780keT {

    @SerializedName("aweme_list")
    public ArrayList<Aweme> a;

    @SerializedName("cursor")
    public long b;

    @SerializedName("music_aweme_list")
    public ArrayList<Aweme> c;

    @SerializedName("music_backup_cursor")
    public long d;

    @SerializedName("has_more")
    public Boolean e;

    @SerializedName("rid")
    public String f;

    @SerializedName("log_pb")
    public LogPbBean g;

    public final ArrayList<Aweme> LJJLIIIJLJLI() {
        return this.c;
    }

    public final long LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final ArrayList<Aweme> getAwemeList() {
        return this.a;
    }

    public final long getCursor() {
        return this.b;
    }

    public final Boolean getHasMore() {
        return this.e;
    }

    public final LogPbBean getLogPb() {
        return this.g;
    }

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.f;
    }

    public final String getRid() {
        return this.f;
    }

    public final void LJJLIIJ(long j) {
        this.d = j;
    }

    public final void setAwemeList(ArrayList<Aweme> arrayList) {
        this.a = arrayList;
    }

    public final void setCursor(long j) {
        this.b = j;
    }

    public final void setHasMore(Boolean bool) {
        this.e = bool;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.f = str;
    }
}
