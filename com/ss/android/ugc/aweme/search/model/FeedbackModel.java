package com.ss.android.ugc.aweme.search.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FeedbackModel implements Serializable {

    @SerializedName("answer")
    public final Answer answer;

    @SerializedName("items")
    public final List<FeedbackItem> items;

    @SerializedName("questionnaireType")
    public final String questionnaireType;

    @SerializedName("search_id")
    public final String search_id;

    @SerializedName("search_keyword")
    public final String search_keyword;

    @SerializedName("search_result_id")
    public final String search_result_id;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final Object[] LIZ() {
        return new Object[]{this.answer, this.items, this.questionnaireType, this.search_id, this.search_keyword, this.search_result_id, this.title};
    }

    public final FeedbackModel copy(Answer answer, List<FeedbackItem> items, String questionnaireType, String search_id, String search_keyword, String search_result_id, String title) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(questionnaireType, "questionnaireType");
        Intrinsics.checkNotNullParameter(search_id, "search_id");
        Intrinsics.checkNotNullParameter(search_keyword, "search_keyword");
        Intrinsics.checkNotNullParameter(search_result_id, "search_result_id");
        Intrinsics.checkNotNullParameter(title, "title");
        return new FeedbackModel(answer, items, questionnaireType, search_id, search_keyword, search_result_id, title);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedbackModel) {
            return CheckNpe.checkEqual(((FeedbackModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FeedbackModel:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final Answer getAnswer() {
        return this.answer;
    }

    public final List<FeedbackItem> getItems() {
        return this.items;
    }

    public final String getQuestionnaireType() {
        return this.questionnaireType;
    }

    public final String getSearch_id() {
        return this.search_id;
    }

    public final String getSearch_keyword() {
        return this.search_keyword;
    }

    public final String getSearch_result_id() {
        return this.search_result_id;
    }

    public final String getTitle() {
        return this.title;
    }

    public FeedbackModel(Answer answer, List<FeedbackItem> items, String questionnaireType, String search_id, String search_keyword, String search_result_id, String title) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(questionnaireType, "questionnaireType");
        Intrinsics.checkNotNullParameter(search_id, "search_id");
        Intrinsics.checkNotNullParameter(search_keyword, "search_keyword");
        Intrinsics.checkNotNullParameter(search_result_id, "search_result_id");
        Intrinsics.checkNotNullParameter(title, "title");
        this.answer = answer;
        this.items = items;
        this.questionnaireType = questionnaireType;
        this.search_id = search_id;
        this.search_keyword = search_keyword;
        this.search_result_id = search_result_id;
        this.title = title;
    }
}
