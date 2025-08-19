package com.ss.android.ugc.aweme.aggregation.api;

import X.InterfaceC1331780keT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes28.dex */
public final class StoryFeedResponse extends BaseResponse implements InterfaceC1331780keT {
    public String a;

    @SerializedName("story_group")
    public StoryGroupStruct b = new StoryGroupStruct(CollectionsKt__CollectionsKt.emptyList(), 0, 0);

    @SerializedName("log_pb")
    public LogPbBean c;

    public final StoryGroupStruct LJJLIIIJLJLI() {
        return this.b;
    }

    public final LogPbBean getLogPb() {
        return this.c;
    }

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        String str = this.a;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.a = str;
    }
}
