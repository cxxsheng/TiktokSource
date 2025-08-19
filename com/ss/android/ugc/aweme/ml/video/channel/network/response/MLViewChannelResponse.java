package com.ss.android.ugc.aweme.ml.video.channel.network.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.aweme.RelatedFeedExtraStruct;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes42.dex */
public final class MLViewChannelResponse extends BaseResponse {

    @SerializedName("aweme_list")
    public final List<Aweme> a;

    @SerializedName("has_more")
    public final int b;

    @SerializedName("max_cursor")
    public final long c;

    @SerializedName("min_cursor")
    public final long d;

    @SerializedName("log_pb")
    public final LogPbBean e;

    @SerializedName("related_feed_extra")
    public final RelatedFeedExtraStruct f;

    @SerializedName("provider_header")
    public String g;

    public final String LJJLIIIJLJLI() {
        return this.g;
    }

    public final RelatedFeedExtraStruct LJJLIIIJLLLLLLLZ() {
        return this.f;
    }

    public final List<Aweme> getFeedList() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.e;
    }

    public final long getMaxCursor() {
        return this.c;
    }

    public final long getMinCursor() {
        return this.d;
    }

    public final int getCount() {
        List<Aweme> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public MLViewChannelResponse() {
        this(new ArrayList(), 0, 0L, 0L, null, null, null);
    }

    public final void LJJLIIJ(String str) {
        this.g = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MLViewChannelResponse(List<? extends Aweme> list, int i, long j, long j2, LogPbBean logPbBean, RelatedFeedExtraStruct relatedFeedExtraStruct, String str) {
        this.a = list;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = logPbBean;
        this.f = relatedFeedExtraStruct;
        this.g = str;
    }
}
