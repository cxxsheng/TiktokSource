package com.ss.android.ugc.aweme.teen.search.model;

import X.C1186004dj;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchApiResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenSearchMix extends TeenSearchApiResult {

    @SerializedName("aweme_list")
    public List<? extends Aweme> a;

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("cursor")
    public long c;

    @SerializedName("backtrace")
    public String d;

    @SerializedName("search_nil_text")
    public C1186004dj e;

    public final String LJJLIIIJLJLI() {
        return this.d;
    }

    public final List<Aweme> getAwemeList() {
        return this.a;
    }

    public final long getCursor() {
        return this.c;
    }

    public final boolean getHasMore() {
        return this.b;
    }

    public TeenSearchMix() {
        this(null, false, 0L, "", null);
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.a = list;
    }

    public final void setCursor(long j) {
        this.c = j;
    }

    public final void setHasMore(boolean z) {
        this.b = z;
    }

    public TeenSearchMix(List<? extends Aweme> list, boolean z, long j, String backtrace, C1186004dj c1186004dj) {
        Intrinsics.checkNotNullParameter(backtrace, "backtrace");
        this.a = list;
        this.b = z;
        this.c = j;
        this.d = backtrace;
        this.e = c1186004dj;
    }
}
