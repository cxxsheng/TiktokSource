package com.ss.android.ugc.aweme.poi.coi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RecommendInformation implements Serializable {

    @SerializedName("evaluation_count")
    public final Long evaluationCount;

    @SerializedName("rec_labels")
    public final List<String> recLabels;

    @SerializedName("rec_suggestions")
    public final List<String> recSuggestions;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final RecommendInformation copy(String str, List<String> list, List<String> list2, Long l) {
        return new RecommendInformation(str, list, list2, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendInformation)) {
            return false;
        }
        RecommendInformation recommendInformation = (RecommendInformation) obj;
        return Intrinsics.areEqual(this.title, recommendInformation.title) && Intrinsics.areEqual(this.recSuggestions, recommendInformation.recSuggestions) && Intrinsics.areEqual(this.recLabels, recommendInformation.recLabels) && Intrinsics.areEqual(this.evaluationCount, recommendInformation.evaluationCount);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.recSuggestions;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.recLabels;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Long l = this.evaluationCount;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendInformation(title=");
        sb.append(this.title);
        sb.append(", recSuggestions=");
        sb.append(this.recSuggestions);
        sb.append(", recLabels=");
        sb.append(this.recLabels);
        sb.append(", evaluationCount=");
        sb.append(this.evaluationCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getEvaluationCount() {
        return this.evaluationCount;
    }

    public final List<String> getRecLabels() {
        return this.recLabels;
    }

    public final List<String> getRecSuggestions() {
        return this.recSuggestions;
    }

    public final String getTitle() {
        return this.title;
    }

    public RecommendInformation() {
        this(null, null, null, null);
    }

    public RecommendInformation(String str, List<String> list, List<String> list2, Long l) {
        this.title = str;
        this.recSuggestions = list;
        this.recLabels = list2;
        this.evaluationCount = l;
    }
}
