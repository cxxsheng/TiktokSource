package com.ss.android.ugc.aweme.poi.ugc.vh;

import X.C1914860zov;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NpsLogParams implements Serializable {
    public static final C1914860zov Companion = new Object() { // from class: X.0zov
    };
    public static final long serialVersionUID = 1;

    @SerializedName("comment_cnt")
    public Integer commentCnt;

    @SerializedName("comment_mode")
    public String commentMode;

    @SerializedName("module_after_comment")
    public String moduleAfterComment;

    @SerializedName("page_name")
    public String pageName;

    @SerializedName("poi_evaluate_score")
    public String poiEvaluateScore;

    @SerializedName("valid_comment_cnt")
    public Integer validCommentCnt;

    public final NpsLogParams copy(String str, String str2, Integer num, Integer num2, String str3, String str4) {
        return new NpsLogParams(str, str2, num, num2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NpsLogParams)) {
            return false;
        }
        NpsLogParams npsLogParams = (NpsLogParams) obj;
        return Intrinsics.areEqual(this.commentMode, npsLogParams.commentMode) && Intrinsics.areEqual(this.pageName, npsLogParams.pageName) && Intrinsics.areEqual(this.commentCnt, npsLogParams.commentCnt) && Intrinsics.areEqual(this.validCommentCnt, npsLogParams.validCommentCnt) && Intrinsics.areEqual(this.poiEvaluateScore, npsLogParams.poiEvaluateScore) && Intrinsics.areEqual(this.moduleAfterComment, npsLogParams.moduleAfterComment);
    }

    public int hashCode() {
        String str = this.commentMode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.commentCnt;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.validCommentCnt;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.poiEvaluateScore;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.moduleAfterComment;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NpsLogParams(commentMode=");
        sb.append(this.commentMode);
        sb.append(", pageName=");
        sb.append(this.pageName);
        sb.append(", commentCnt=");
        sb.append(this.commentCnt);
        sb.append(", validCommentCnt=");
        sb.append(this.validCommentCnt);
        sb.append(", poiEvaluateScore=");
        sb.append(this.poiEvaluateScore);
        sb.append(", moduleAfterComment=");
        sb.append(this.moduleAfterComment);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCommentCnt() {
        return this.commentCnt;
    }

    public final String getCommentMode() {
        return this.commentMode;
    }

    public final String getModuleAfterComment() {
        return this.moduleAfterComment;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getPoiEvaluateScore() {
        return this.poiEvaluateScore;
    }

    public final Integer getValidCommentCnt() {
        return this.validCommentCnt;
    }

    public NpsLogParams() {
        this("", "", 0, 0, "", null);
    }

    public final void setCommentCnt(Integer num) {
        this.commentCnt = num;
    }

    public final void setCommentMode(String str) {
        this.commentMode = str;
    }

    public final void setModuleAfterComment(String str) {
        this.moduleAfterComment = str;
    }

    public final void setPageName(String str) {
        this.pageName = str;
    }

    public final void setPoiEvaluateScore(String str) {
        this.poiEvaluateScore = str;
    }

    public final void setValidCommentCnt(Integer num) {
        this.validCommentCnt = num;
    }

    public NpsLogParams(String str, String str2, Integer num, Integer num2, String str3, String str4) {
        this.commentMode = str;
        this.pageName = str2;
        this.commentCnt = num;
        this.validCommentCnt = num2;
        this.poiEvaluateScore = str3;
        this.moduleAfterComment = str4;
    }
}
