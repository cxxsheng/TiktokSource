package com.ss.android.ugc.aweme.discover.hotspot.data;

import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public final class HotSpotAwemes extends BaseResponse {

    @SerializedName("aweme_list")
    public List<? extends Aweme> a;

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("cursor")
    public int c;

    @SerializedName("qc")
    public String d;

    @SerializedName("log_pb")
    public LogPbBean e;

    @SerializedName("word_info")
    public HotSearchItem f;

    @SerializedName("total")
    public int g;

    @SerializedName("comment_list")
    public List<? extends Comment> h;

    @SerializedName(BuiltinFetcher.BUILTIN_DIR)
    public boolean i;

    @SerializedName("hidden_video_info")
    public String j;

    public final String LJJLIIIJLJLI() {
        return this.j;
    }

    public final HotSearchItem LJJLIIIJLLLLLLLZ() {
        return this.f;
    }

    public final List<Aweme> getAwemeList() {
        return this.a;
    }

    public final List<Comment> getCommentList() {
        return this.h;
    }

    public final int getCursor() {
        return this.c;
    }

    public final boolean getHasMore() {
        return this.b;
    }

    public final LogPbBean getLogPb() {
        return this.e;
    }

    public final int getTotal() {
        return this.g;
    }

    public HotSpotAwemes() {
        this(new ArrayList(), false, 0, "", null, null, -1, null, false, "");
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.a = list;
    }

    public HotSpotAwemes(List<? extends Aweme> list, boolean z, int i, String str, LogPbBean logPbBean, HotSearchItem hotSearchItem, int i2, List<? extends Comment> list2, boolean z2, String str2) {
        this.a = list;
        this.b = z;
        this.c = i;
        this.d = str;
        this.e = logPbBean;
        this.f = hotSearchItem;
        this.g = i2;
        this.h = list2;
        this.i = z2;
        this.j = str2;
    }
}
