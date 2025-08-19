package com.ss.android.ugc.aweme.commerce.sdk.feed.guessyoulike;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GuessYouLikeVideosResponse extends CommerceBaseResponse {

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("cursor")
    public int c;

    @SerializedName("rid")
    public String d;

    @SerializedName("log_pb")
    public LogPbBean e;

    @SerializedName("aweme_list")
    public List<Aweme> a = new ArrayList();

    @SerializedName("recommend_infos")
    public List<String> f = new ArrayList();

    public final int LIZ() {
        return this.c;
    }

    public final boolean LIZIZ() {
        return this.b;
    }

    public final List<Aweme> LIZJ() {
        return this.a;
    }

    public final LogPbBean LIZLLL() {
        return this.e;
    }

    public final List<String> LJ() {
        return this.f;
    }

    public final String getRequestId() {
        return this.d;
    }

    public final void LJFF(int i) {
        this.c = i;
    }

    public final void LJI(boolean z) {
        this.b = z;
    }

    public final void LJIIIIZZ(LogPbBean logPbBean) {
        this.e = logPbBean;
    }

    public final void setRequestId(String str) {
        this.d = str;
    }

    public final void LJII(List<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.a = list;
    }
}
