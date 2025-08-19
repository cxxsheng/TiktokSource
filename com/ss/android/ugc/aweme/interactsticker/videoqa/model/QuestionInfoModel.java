package com.ss.android.ugc.aweme.interactsticker.videoqa.model;

import X.C2308941FJh;
import com.ss.ugc.aweme.QaCommentStruct;
import com.ss.ugc.aweme.QaUserInfo;
import com.ss.ugc.aweme.ReplyAuthorInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class QuestionInfoModel implements Serializable {
    public static final C2308941FJh Companion = new Object() { // from class: X.1FJh
    };
    public static final long serialVersionUID = 6067284783174034475L;
    public QaUserInfo askedAuthorInfo;
    public float centerX;
    public float centerY;
    public boolean deleted;
    public int endTime;
    public String enterMethod;
    public String fakeId;
    public boolean isReply;
    public String previousPage;
    public QaUserInfo questionAuthorInfo;
    public QaCommentStruct questionComment;
    public String questionId;
    public List<ReplyAuthorInfo> questionReplyAuthorList;
    public int questionReviewStatus;
    public int questionSource;
    public String questionText;
    public int questionType;
    public float rotate;
    public float scale;
    public int startTime;
    public long totalReplyCount;
    public float x;
    public float y;

    public final QuestionInfoModel copy(String questionId, String questionText, int i, int i2, boolean z, QaUserInfo qaUserInfo, QaUserInfo qaUserInfo2, List<ReplyAuthorInfo> list, long j, int i3, QaCommentStruct qaCommentStruct, String str, String str2) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(questionText, "questionText");
        return new QuestionInfoModel(questionId, questionText, i, i2, z, qaUserInfo, qaUserInfo2, list, j, i3, qaCommentStruct, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuestionInfoModel)) {
            return false;
        }
        QuestionInfoModel questionInfoModel = (QuestionInfoModel) obj;
        return Intrinsics.areEqual(this.questionId, questionInfoModel.questionId) && Intrinsics.areEqual(this.questionText, questionInfoModel.questionText) && this.questionType == questionInfoModel.questionType && this.questionSource == questionInfoModel.questionSource && this.isReply == questionInfoModel.isReply && Intrinsics.areEqual(this.questionAuthorInfo, questionInfoModel.questionAuthorInfo) && Intrinsics.areEqual(this.askedAuthorInfo, questionInfoModel.askedAuthorInfo) && Intrinsics.areEqual(this.questionReplyAuthorList, questionInfoModel.questionReplyAuthorList) && this.totalReplyCount == questionInfoModel.totalReplyCount && this.questionReviewStatus == questionInfoModel.questionReviewStatus && Intrinsics.areEqual(this.questionComment, questionInfoModel.questionComment) && Intrinsics.areEqual(this.enterMethod, questionInfoModel.enterMethod) && Intrinsics.areEqual(this.previousPage, questionInfoModel.previousPage);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.questionId.hashCode() * 31) + this.questionText.hashCode()) * 31) + this.questionType) * 31) + this.questionSource) * 31) + (this.isReply ? 1231 : 1237)) * 31;
        QaUserInfo qaUserInfo = this.questionAuthorInfo;
        int iHashCode2 = (iHashCode + (qaUserInfo == null ? 0 : qaUserInfo.hashCode())) * 31;
        QaUserInfo qaUserInfo2 = this.askedAuthorInfo;
        int iHashCode3 = (iHashCode2 + (qaUserInfo2 == null ? 0 : qaUserInfo2.hashCode())) * 31;
        List<ReplyAuthorInfo> list = this.questionReplyAuthorList;
        int iHashCode4 = list == null ? 0 : list.hashCode();
        long j = this.totalReplyCount;
        int i = (((((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.questionReviewStatus) * 31;
        QaCommentStruct qaCommentStruct = this.questionComment;
        int iHashCode5 = (i + (qaCommentStruct == null ? 0 : qaCommentStruct.hashCode())) * 31;
        String str = this.enterMethod;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.previousPage;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "QuestionInfoModel(questionId=" + this.questionId + ", questionText=" + this.questionText + ", questionType=" + this.questionType + ", questionSource=" + this.questionSource + ", isReply=" + this.isReply + ", questionAuthorInfo=" + this.questionAuthorInfo + ", askedAuthorInfo=" + this.askedAuthorInfo + ", questionReplyAuthorList=" + this.questionReplyAuthorList + ", totalReplyCount=" + this.totalReplyCount + ", questionReviewStatus=" + this.questionReviewStatus + ", questionComment=" + this.questionComment + ", enterMethod=" + this.enterMethod + ", previousPage=" + this.previousPage + ')';
    }

    public final QaUserInfo getAskedAuthorInfo() {
        return this.askedAuthorInfo;
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    public final boolean getDeleted() {
        return this.deleted;
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getFakeId() {
        return this.fakeId;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final QaUserInfo getQuestionAuthorInfo() {
        return this.questionAuthorInfo;
    }

    public final QaCommentStruct getQuestionComment() {
        return this.questionComment;
    }

    public final String getQuestionId() {
        return this.questionId;
    }

    public final List<ReplyAuthorInfo> getQuestionReplyAuthorList() {
        return this.questionReplyAuthorList;
    }

    public final int getQuestionReviewStatus() {
        return this.questionReviewStatus;
    }

    public final int getQuestionSource() {
        return this.questionSource;
    }

    public final String getQuestionText() {
        return this.questionText;
    }

    public final int getQuestionType() {
        return this.questionType;
    }

    public final float getRotate() {
        return this.rotate;
    }

    public final float getScale() {
        return this.scale;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final long getTotalReplyCount() {
        return this.totalReplyCount;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final boolean isReply() {
        return this.isReply;
    }

    public final boolean hasTimeData() {
        if (this.endTime != 0) {
            return true;
        }
        return false;
    }

    public final boolean isSelfSee() {
        int i = this.questionReviewStatus;
        if (i != 0 && i != 3) {
            return false;
        }
        return true;
    }

    public final boolean hasPositionData() {
        if (this.x != -1.0f && this.y != -1.0f) {
            return true;
        }
        return false;
    }

    public final void setAskedAuthorInfo(QaUserInfo qaUserInfo) {
        this.askedAuthorInfo = qaUserInfo;
    }

    public final void setCenterX(float f) {
        this.centerX = f;
    }

    public final void setCenterY(float f) {
        this.centerY = f;
    }

    public final void setDeleted(boolean z) {
        this.deleted = z;
    }

    public final void setEndTime(int i) {
        this.endTime = i;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setQuestionAuthorInfo(QaUserInfo qaUserInfo) {
        this.questionAuthorInfo = qaUserInfo;
    }

    public final void setQuestionComment(QaCommentStruct qaCommentStruct) {
        this.questionComment = qaCommentStruct;
    }

    public final void setQuestionReplyAuthorList(List<ReplyAuthorInfo> list) {
        this.questionReplyAuthorList = list;
    }

    public final void setQuestionReviewStatus(int i) {
        this.questionReviewStatus = i;
    }

    public final void setQuestionSource(int i) {
        this.questionSource = i;
    }

    public final void setQuestionType(int i) {
        this.questionType = i;
    }

    public final void setReply(boolean z) {
        this.isReply = z;
    }

    public final void setRotate(float f) {
        this.rotate = f;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setTotalReplyCount(long j) {
        this.totalReplyCount = j;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public final void setFakeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fakeId = str;
    }

    public final void setQuestionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionId = str;
    }

    public final void setQuestionText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionText = str;
    }

    public final boolean isVisibleWhen(long j) {
        if (hasTimeData()) {
            int i = this.startTime;
            if (j > this.endTime || i > j) {
                return false;
            }
        }
        return true;
    }

    public final boolean canSee(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (this.questionReviewStatus != 1) {
            QaUserInfo qaUserInfo = this.questionAuthorInfo;
            String str = null;
            if (qaUserInfo != null && qaUserInfo.uid != null) {
                if (isSelfSee()) {
                    QaUserInfo qaUserInfo2 = this.questionAuthorInfo;
                    if (qaUserInfo2 != null) {
                        str = qaUserInfo2.uid;
                    }
                    if (!Intrinsics.areEqual(String.valueOf(str), uid)) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public QuestionInfoModel(String questionId, String questionText, int i, int i2, boolean z, QaUserInfo qaUserInfo, QaUserInfo qaUserInfo2, List<ReplyAuthorInfo> list, long j, int i3, QaCommentStruct qaCommentStruct, String str, String str2) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(questionText, "questionText");
        this.questionId = questionId;
        this.questionText = questionText;
        this.questionType = i;
        this.questionSource = i2;
        this.isReply = z;
        this.questionAuthorInfo = qaUserInfo;
        this.askedAuthorInfo = qaUserInfo2;
        this.questionReplyAuthorList = list;
        this.totalReplyCount = j;
        this.questionReviewStatus = i3;
        this.questionComment = qaCommentStruct;
        this.enterMethod = str;
        this.previousPage = str2;
        this.scale = 1.0f;
        this.x = -1.0f;
        this.y = -1.0f;
        this.fakeId = "";
    }
}
