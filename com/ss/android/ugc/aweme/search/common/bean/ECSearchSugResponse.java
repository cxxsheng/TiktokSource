package com.ss.android.ugc.aweme.search.common.bean;

import X.C1167020gMj;
import X.C1167510gNW;
import X.InterfaceC1167540gNZ;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.model.JsonNullToJsonObjectAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes20.dex */
public class ECSearchSugResponse extends BaseResponse implements InterfaceC1167540gNZ {

    @SerializedName("sug_list")
    public List<SearchSugEntity> a;

    @SerializedName("sug_virtual_list")
    public List<SearchSugEntity> b;

    @SerializedName("rid")
    public String c = "";

    @SerializedName("log_pb")
    public LogPbBean d;

    @SerializedName("words_query_record")
    public RecommendWordMob e;

    @SerializedName("time_cost")
    @JsonAdapter(JsonNullToJsonObjectAdapter.class)
    public JsonObject f;
    public BaseHttpRequestInfo g;
    public transient String h;
    public transient C1167020gMj i;

    public final List<SearchSugEntity> LJJLIIIJLJLI() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.d;
    }

    public final RecommendWordMob getRecommendWordMob() {
        return this.e;
    }

    public final String getRequestId() {
        return this.c;
    }

    @Override // X.InterfaceC1167540gNZ
    public final BaseHttpRequestInfo getRequestInfo() {
        return this.g;
    }

    @Override // X.InterfaceC1167540gNZ
    public final C1167510gNW getRequestLog() {
        BaseHttpRequestInfo baseHttpRequestInfo = this.g;
        if (baseHttpRequestInfo == null) {
            return null;
        }
        return (C1167510gNW) GsonProtectorUtils.fromJson(InterfaceC1167540gNZ.LLZIL, baseHttpRequestInfo.requestLog, C1167510gNW.class);
    }

    @Override // X.InterfaceC1167540gNZ
    public final void setRequestInfo(BaseHttpRequestInfo baseHttpRequestInfo) {
        this.g = baseHttpRequestInfo;
    }
}
