package com.ss.android.ugc.aweme.comment.api.bravo.config;

import X.C1056510dUU;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class EvaluationContentConfig implements Serializable {
    public static final C1056510dUU Companion = new Object() { // from class: X.0dUU
    };
    public int enableComponent;
    public QuestionConfig questionConfig;
    public RatingBarConfig ratingBarConfig;

    public final EvaluationContentConfig copy(int i, RatingBarConfig ratingBarConfig, QuestionConfig questionConfig) {
        return new EvaluationContentConfig(i, ratingBarConfig, questionConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EvaluationContentConfig)) {
            return false;
        }
        EvaluationContentConfig evaluationContentConfig = (EvaluationContentConfig) obj;
        return this.enableComponent == evaluationContentConfig.enableComponent && Intrinsics.areEqual(this.ratingBarConfig, evaluationContentConfig.ratingBarConfig) && Intrinsics.areEqual(this.questionConfig, evaluationContentConfig.questionConfig);
    }

    public int hashCode() {
        int i = this.enableComponent * 31;
        RatingBarConfig ratingBarConfig = this.ratingBarConfig;
        int iHashCode = (i + (ratingBarConfig == null ? 0 : ratingBarConfig.hashCode())) * 31;
        QuestionConfig questionConfig = this.questionConfig;
        return iHashCode + (questionConfig != null ? questionConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EvaluationContentConfig(enableComponent=");
        sb.append(this.enableComponent);
        sb.append(", ratingBarConfig=");
        sb.append(this.ratingBarConfig);
        sb.append(", questionConfig=");
        sb.append(this.questionConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getEnableComponent() {
        return this.enableComponent;
    }

    public final QuestionConfig getQuestionConfig() {
        return this.questionConfig;
    }

    public final RatingBarConfig getRatingBarConfig() {
        return this.ratingBarConfig;
    }

    public EvaluationContentConfig() {
        this(1, null, null);
    }

    public final void setEnableComponent(int i) {
        this.enableComponent = i;
    }

    public final void setQuestionConfig(QuestionConfig questionConfig) {
        this.questionConfig = questionConfig;
    }

    public final void setRatingBarConfig(RatingBarConfig ratingBarConfig) {
        this.ratingBarConfig = ratingBarConfig;
    }

    public EvaluationContentConfig(int i, RatingBarConfig ratingBarConfig, QuestionConfig questionConfig) {
        this.enableComponent = i;
        this.ratingBarConfig = ratingBarConfig;
        this.questionConfig = questionConfig;
    }
}
