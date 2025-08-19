package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedbackStruct implements ICommentItem, Serializable {
    public Aweme aweme;
    public String id;
    public boolean isNewAweme;
    public boolean isSubmitted;
    public SurveyInfo surveyInfo;
    public int viewType;

    public final CommentFeedbackStruct copy(Aweme aweme, SurveyInfo surveyInfo, boolean z) {
        return new CommentFeedbackStruct(aweme, surveyInfo, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentFeedbackStruct)) {
            return false;
        }
        CommentFeedbackStruct commentFeedbackStruct = (CommentFeedbackStruct) obj;
        return Intrinsics.areEqual(this.aweme, commentFeedbackStruct.aweme) && Intrinsics.areEqual(this.surveyInfo, commentFeedbackStruct.surveyInfo) && this.isNewAweme == commentFeedbackStruct.isNewAweme;
    }

    public int hashCode() {
        Aweme aweme = this.aweme;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        SurveyInfo surveyInfo = this.surveyInfo;
        return ((iHashCode + (surveyInfo != null ? surveyInfo.hashCode() : 0)) * 31) + (this.isNewAweme ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentFeedbackStruct(aweme=");
        sb.append(this.aweme);
        sb.append(", surveyInfo=");
        sb.append(this.surveyInfo);
        sb.append(", isNewAweme=");
        sb.append(this.isNewAweme);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public String getId() {
        return this.id;
    }

    public final SurveyInfo getSurveyInfo() {
        return this.surveyInfo;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public int getViewType() {
        return this.viewType;
    }

    public final boolean isNewAweme() {
        return this.isNewAweme;
    }

    public final boolean isSubmitted() {
        return this.isSubmitted;
    }

    public CommentFeedbackStruct() {
        this(null, null, true);
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setNewAweme(boolean z) {
        this.isNewAweme = z;
    }

    public final void setSubmitted(boolean z) {
        this.isSubmitted = z;
    }

    public final void setSurveyInfo(SurveyInfo surveyInfo) {
        this.surveyInfo = surveyInfo;
    }

    public void setViewType(int i) {
        this.viewType = i;
    }

    public void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public CommentFeedbackStruct(Aweme aweme, SurveyInfo surveyInfo, boolean z) {
        this.aweme = aweme;
        this.surveyInfo = surveyInfo;
        this.isNewAweme = z;
        this.id = "";
        this.viewType = 501;
    }
}
