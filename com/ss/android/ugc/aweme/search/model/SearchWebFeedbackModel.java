package com.ss.android.ugc.aweme.search.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SearchWebFeedbackModel implements Serializable {

    /* renamed from: 0, reason: not valid java name */
    @SerializedName("0")
    public final FeedbackModel f520;

    public final SearchWebFeedbackModel copy(FeedbackModel feedbackModel) {
        Intrinsics.checkNotNullParameter(feedbackModel, "0");
        return new SearchWebFeedbackModel(feedbackModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SearchWebFeedbackModel) && Intrinsics.areEqual(this.f520, ((SearchWebFeedbackModel) obj).f520);
    }

    public int hashCode() {
        return this.f520.hashCode();
    }

    public final FeedbackModel get0() {
        return this.f520;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public SearchWebFeedbackModel(FeedbackModel feedbackModel) {
        Intrinsics.checkNotNullParameter(feedbackModel, "0");
        this.f520 = feedbackModel;
    }
}
