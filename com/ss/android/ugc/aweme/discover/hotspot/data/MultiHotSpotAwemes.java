package com.ss.android.ugc.aweme.discover.hotspot.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class MultiHotSpotAwemes extends BaseResponse {

    @SerializedName("sentence_aweme_list")
    public List<Object> a;

    @SerializedName("ad_aweme_infos")
    public List<? extends Aweme> b;

    @SerializedName("log_pb")
    public LogPbBean c;

    @SerializedName("total")
    public int d;

    public MultiHotSpotAwemes() {
        this(new ArrayList(), new ArrayList(), null, -1);
    }

    public MultiHotSpotAwemes(List<Object> list, List<? extends Aweme> list2, LogPbBean logPbBean, int i) {
        this.a = list;
        this.b = list2;
        this.c = logPbBean;
        this.d = i;
    }
}
