package com.ss.android.ugc.aweme.familiar.feed.api.story.model;

import X.C1340040krn;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes22.dex */
public final class FamiliarStoryGuideInfoSettingsResponse extends BaseResponse {

    @SerializedName("show_days_limit")
    public long a;

    @SerializedName("daily_show_limit")
    public long b;

    @SerializedName("interval_hours")
    public long c;

    @SerializedName("dislike_close_limit_in_seconds")
    public long d;

    @SerializedName("dislike_show_days_limit")
    public long e;

    @SerializedName("shoot_bubble_frequency")
    public long f;

    @SerializedName("shoot_bubble_limit")
    public long g;

    @SerializedName("inspiration_remind")
    public long h;

    @SerializedName("log_pb")
    public LogPbBean i;

    @SerializedName("rec_emojis")
    public List<C1340040krn> j;

    @SerializedName("share_action_recommend_order")
    public String[] k;

    public final String[] LJJLIIIJLJLI() {
        return this.k;
    }

    public final long LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final long LJJLIIJ() {
        return this.e;
    }

    public final long LJJLJ() {
        return this.h;
    }

    public final long LJJLJLI() {
        return this.c;
    }

    public final List<C1340040krn> LJJLL() {
        return this.j;
    }

    public final long LJJZ() {
        return this.f;
    }

    public final long LJJZZI() {
        return this.g;
    }

    public final long LJJZZIII() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.i;
    }
}
