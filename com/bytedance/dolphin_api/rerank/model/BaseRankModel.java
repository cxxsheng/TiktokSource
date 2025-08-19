package com.bytedance.dolphin_api.rerank.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class BaseRankModel<ORIGIN_MODEL> implements Serializable {
    public String candidateSource;
    public JSONObject feedActionData;
    public FeedStatus feedStatus;
    public final String id;
    public final ORIGIN_MODEL originItem;

    public final String getCandidateSource() {
        return this.candidateSource;
    }

    public final JSONObject getFeedActionData() {
        return this.feedActionData;
    }

    public final FeedStatus getFeedStatus() {
        return this.feedStatus;
    }

    public final String getId() {
        return this.id;
    }

    public final ORIGIN_MODEL getOriginItem() {
        return this.originItem;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id:");
        sb.append(this.id);
        sb.append(" status:");
        sb.append(this.feedStatus.getStatus());
        return StringBuilderCache.release(sb);
    }

    public final void setCandidateSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.candidateSource = str;
    }

    public final void setFeedActionData(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.feedActionData = jSONObject;
    }

    public final void setFeedStatus(FeedStatus feedStatus) {
        Intrinsics.checkNotNullParameter(feedStatus, "<set-?>");
        this.feedStatus = feedStatus;
    }

    public BaseRankModel(String id, FeedStatus feedStatus, JSONObject feedActionData, String candidateSource, ORIGIN_MODEL origin_model) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(feedStatus, "feedStatus");
        Intrinsics.checkNotNullParameter(feedActionData, "feedActionData");
        Intrinsics.checkNotNullParameter(candidateSource, "candidateSource");
        this.id = id;
        this.feedStatus = feedStatus;
        this.feedActionData = feedActionData;
        this.candidateSource = candidateSource;
        this.originItem = origin_model;
    }
}
