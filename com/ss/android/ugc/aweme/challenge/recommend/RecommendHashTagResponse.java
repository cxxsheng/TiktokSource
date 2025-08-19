package com.ss.android.ugc.aweme.challenge.recommend;

import X.C0U4N;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes11.dex */
public class RecommendHashTagResponse extends BaseResponse {

    @SerializedName("intervene_list")
    public List<C0U4N> a;

    @SerializedName("need_history")
    public boolean b;

    @SerializedName("fill_history_end")
    public boolean c;

    @SerializedName("need_privacy_history")
    public boolean d;

    @SerializedName("show_privacy_count")
    public int e;

    @SerializedName("interest_group_challenge_id")
    public List<String> f;

    @SerializedName("log_pb")
    public LogPbBean g;

    public final List<String> LJJLIIIJLJLI() {
        return this.f;
    }
}
