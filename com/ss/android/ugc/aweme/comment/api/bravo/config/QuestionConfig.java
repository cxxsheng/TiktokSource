package com.ss.android.ugc.aweme.comment.api.bravo.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class QuestionConfig implements Serializable {
    public boolean questionEnableEdit;
    public String questionHint;
    public int questionMaxCount;
    public String questionMaxCountToast;
    public int questionMinCount;
    public String replyContent;
    public List<? extends UrlModel> replyImages;

    public final QuestionConfig copy(String str, int i, int i2, String str2, boolean z, String str3, List<? extends UrlModel> list) {
        return new QuestionConfig(str, i, i2, str2, z, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuestionConfig)) {
            return false;
        }
        QuestionConfig questionConfig = (QuestionConfig) obj;
        return Intrinsics.areEqual(this.questionHint, questionConfig.questionHint) && this.questionMinCount == questionConfig.questionMinCount && this.questionMaxCount == questionConfig.questionMaxCount && Intrinsics.areEqual(this.questionMaxCountToast, questionConfig.questionMaxCountToast) && this.questionEnableEdit == questionConfig.questionEnableEdit && Intrinsics.areEqual(this.replyContent, questionConfig.replyContent) && Intrinsics.areEqual(this.replyImages, questionConfig.replyImages);
    }

    public int hashCode() {
        String str = this.questionHint;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.questionMinCount) * 31) + this.questionMaxCount) * 31;
        String str2 = this.questionMaxCountToast;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.questionEnableEdit ? 1231 : 1237)) * 31;
        String str3 = this.replyContent;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<? extends UrlModel> list = this.replyImages;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuestionConfig(questionHint=");
        sb.append(this.questionHint);
        sb.append(", questionMinCount=");
        sb.append(this.questionMinCount);
        sb.append(", questionMaxCount=");
        sb.append(this.questionMaxCount);
        sb.append(", questionMaxCountToast=");
        sb.append(this.questionMaxCountToast);
        sb.append(", questionEnableEdit=");
        sb.append(this.questionEnableEdit);
        sb.append(", replyContent=");
        sb.append(this.replyContent);
        sb.append(", replyImages=");
        sb.append(this.replyImages);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getQuestionEnableEdit() {
        return this.questionEnableEdit;
    }

    public final String getQuestionHint() {
        return this.questionHint;
    }

    public final int getQuestionMaxCount() {
        return this.questionMaxCount;
    }

    public final String getQuestionMaxCountToast() {
        return this.questionMaxCountToast;
    }

    public final int getQuestionMinCount() {
        return this.questionMinCount;
    }

    public final String getReplyContent() {
        return this.replyContent;
    }

    public final List<UrlModel> getReplyImages() {
        return this.replyImages;
    }

    public final void setQuestionEnableEdit(boolean z) {
        this.questionEnableEdit = z;
    }

    public final void setQuestionHint(String str) {
        this.questionHint = str;
    }

    public final void setQuestionMaxCount(int i) {
        this.questionMaxCount = i;
    }

    public final void setQuestionMaxCountToast(String str) {
        this.questionMaxCountToast = str;
    }

    public final void setQuestionMinCount(int i) {
        this.questionMinCount = i;
    }

    public final void setReplyContent(String str) {
        this.replyContent = str;
    }

    public final void setReplyImages(List<? extends UrlModel> list) {
        this.replyImages = list;
    }

    public QuestionConfig(String str, int i, int i2, String str2, boolean z, String str3, List<? extends UrlModel> list) {
        this.questionHint = str;
        this.questionMinCount = i;
        this.questionMaxCount = i2;
        this.questionMaxCountToast = str2;
        this.questionEnableEdit = z;
        this.replyContent = str3;
        this.replyImages = list;
    }
}
