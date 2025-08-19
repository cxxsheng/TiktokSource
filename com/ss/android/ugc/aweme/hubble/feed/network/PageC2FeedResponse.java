package com.ss.android.ugc.aweme.hubble.feed.network;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes18.dex */
public final class PageC2FeedResponse extends BaseResponse {

    @SerializedName("aweme_list")
    public final List<Aweme> a;

    @SerializedName("has_more")
    public final Integer b;

    @SerializedName("log_pb")
    public final LogPbBean c;

    @SerializedName("page_id")
    public final String d;

    @SerializedName("offset")
    public final Integer e;

    public final String LJJLIIIJLJLI() {
        return this.d;
    }

    public final List<Aweme> getFeedList() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.c;
    }

    public final Integer getOffset() {
        return this.e;
    }

    public final boolean isHasMore() {
        Integer num = this.b;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public PageC2FeedResponse() {
        this(new ArrayList(), 0, null, null, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PageC2FeedResponse(List<? extends Aweme> list, Integer num, LogPbBean logPbBean, String str, Integer num2) {
        this.a = list;
        this.b = num;
        this.c = logPbBean;
        this.d = str;
        this.e = num2;
    }
}
