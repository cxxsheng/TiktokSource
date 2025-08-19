package com.ss.android.ugc.aweme.commerce.sdk.feed.followstore;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FollowStoreVideosResponse extends CommerceBaseResponse {

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("cursor")
    public int c;

    @SerializedName("rid")
    public String d;

    @SerializedName("log_pb")
    public LogPbBean e;

    @SerializedName("entrance_item_miss")
    public Boolean g;

    @SerializedName("miss_toast")
    public String h;

    @SerializedName("miss_item_id")
    public String i;

    @SerializedName("aweme_list")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public List<Aweme> a = new ArrayList();

    @SerializedName("recommend_infos")
    public List<String> f = new ArrayList();

    public final int LIZ() {
        return this.c;
    }

    public final Boolean LIZIZ() {
        return this.g;
    }

    public final boolean LIZJ() {
        return this.b;
    }

    public final List<Aweme> LIZLLL() {
        return this.a;
    }

    public final LogPbBean LJ() {
        return this.e;
    }

    public final String LJFF() {
        return this.i;
    }

    public final String LJI() {
        return this.h;
    }

    public final List<String> LJII() {
        return this.f;
    }

    public final String getRequestId() {
        return this.d;
    }

    public final void LJIIIIZZ(int i) {
        this.c = i;
    }

    public final void LJIIIZ(boolean z) {
        this.b = z;
    }

    public final void LJIIJJI(LogPbBean logPbBean) {
        this.e = logPbBean;
    }

    public final void setRequestId(String str) {
        this.d = str;
    }

    public final void LJIIJ(List<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.a = list;
    }
}
