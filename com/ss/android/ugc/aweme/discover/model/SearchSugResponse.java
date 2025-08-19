package com.ss.android.ugc.aweme.discover.model;

import X.C1165480gKF;
import X.C1166410gLk;
import X.C1167510gNW;
import X.InterfaceC1167540gNZ;
import android.text.TextUtils;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes20.dex */
public class SearchSugResponse extends BaseResponse implements InterfaceC1167540gNZ {
    public transient String a;
    public transient C1166410gLk b;
    public transient String c;

    @SerializedName("cache_conf")
    public CacheConfig cacheConfig;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("words_query_record")
    public RecommendWordMob recommendWordMob;

    @SerializedName("rid")
    public String requestId = "";
    public BaseHttpRequestInfo requestInfo;

    @SerializedName("time_cost")
    @JsonAdapter(JsonNullToJsonObjectAdapter.class)
    public JsonObject serverTimeCost;

    @SerializedName("sug_list")
    public List<SearchSugEntity> sugList;

    @SerializedName("sug_virtual_list")
    public List<SearchSugEntity> sugVirtualList;

    @SerializedName("words_lists")
    public List<C1165480gKF> wordsLists;

    public final List<SearchSugEntity> LJJLIIIJLJLI() {
        return this.sugList;
    }

    public final List<SearchSugEntity> LJJLIIIJLLLLLLLZ() {
        return this.sugVirtualList;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final RecommendWordMob getRecommendWordMob() {
        return this.recommendWordMob;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    @Override // X.InterfaceC1167540gNZ
    public final BaseHttpRequestInfo getRequestInfo() {
        return this.requestInfo;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        return GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
    }

    @Override // X.InterfaceC1167540gNZ
    public final C1167510gNW getRequestLog() {
        BaseHttpRequestInfo baseHttpRequestInfo = this.requestInfo;
        if (baseHttpRequestInfo == null) {
            return null;
        }
        return (C1167510gNW) GsonProtectorUtils.fromJson(InterfaceC1167540gNZ.LLZIL, baseHttpRequestInfo.requestLog, C1167510gNW.class);
    }

    public final C1165480gKF LJJLIIJ() {
        List<C1165480gKF> list = this.wordsLists;
        if (list != null) {
            for (C1165480gKF c1165480gKF : list) {
                if (TextUtils.equals(c1165480gKF.LIZJ(), "guess")) {
                    return c1165480gKF;
                }
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC1167540gNZ
    public final void setRequestInfo(BaseHttpRequestInfo baseHttpRequestInfo) {
        this.requestInfo = baseHttpRequestInfo;
    }
}
