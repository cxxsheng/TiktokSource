package com.ss.android.ugc.aweme.following.model;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.VideoReplyStruct;
import com.ss.ugc.aweme.QaCommentStruct;
import com.ss.ugc.aweme.ReplyAuthorInfo;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class QuestionInfo implements Serializable {
    public String extraData;
    public Map<String, String> logExtra;
    public String questionAuthorId;
    public String questionAuthorNickname;
    public QaCommentStruct questionComment;
    public List<ReplyAuthorInfo> questionReplyList;
    public int questionReviewStatus;
    public String questionText;
    public int questionType;
    public VideoReplyStruct videoReplyStruct;
    public String questionId = "";
    public Integer questionSource = 0;
    public Long totolReplyCount = 0L;

    public final String getExtraData() {
        return this.extraData;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final String getQuestionAuthorId() {
        return this.questionAuthorId;
    }

    public final String getQuestionAuthorNickname() {
        return this.questionAuthorNickname;
    }

    public final QaCommentStruct getQuestionComment() {
        return this.questionComment;
    }

    public final String getQuestionId() {
        return this.questionId;
    }

    public final List<ReplyAuthorInfo> getQuestionReplyList() {
        return this.questionReplyList;
    }

    public final int getQuestionReviewStatus() {
        return this.questionReviewStatus;
    }

    public final Integer getQuestionSource() {
        return this.questionSource;
    }

    public final String getQuestionText() {
        return this.questionText;
    }

    public final int getQuestionType() {
        return this.questionType;
    }

    public final Long getTotolReplyCount() {
        return this.totolReplyCount;
    }

    public final VideoReplyStruct getVideoReplyStruct() {
        return this.videoReplyStruct;
    }

    public final boolean isSelfSee() {
        int i = this.questionReviewStatus;
        if (i != 0 && i != 3) {
            return false;
        }
        return true;
    }

    public final boolean canSee() {
        if (this.questionReviewStatus == 1 || this.questionAuthorId == null || (isSelfSee() && Intrinsics.areEqual(this.questionAuthorId, AccountProxyService.userService().getCurUserId()))) {
            return true;
        }
        return false;
    }

    public final void setExtraData(String str) {
        this.extraData = str;
    }

    public final void setLogExtra(Map<String, String> map) {
        this.logExtra = map;
    }

    public final void setQuestionAuthorId(String str) {
        this.questionAuthorId = str;
    }

    public final void setQuestionAuthorNickname(String str) {
        this.questionAuthorNickname = str;
    }

    public final void setQuestionComment(QaCommentStruct qaCommentStruct) {
        this.questionComment = qaCommentStruct;
    }

    public final void setQuestionReplyList(List<ReplyAuthorInfo> list) {
        this.questionReplyList = list;
    }

    public final void setQuestionReviewStatus(int i) {
        this.questionReviewStatus = i;
    }

    public final void setQuestionSource(Integer num) {
        this.questionSource = num;
    }

    public final void setQuestionText(String str) {
        this.questionText = str;
    }

    public final void setQuestionType(int i) {
        this.questionType = i;
    }

    public final void setTotolReplyCount(Long l) {
        this.totolReplyCount = l;
    }

    public final void setVideoReplyStruct(VideoReplyStruct videoReplyStruct) {
        this.videoReplyStruct = videoReplyStruct;
    }

    public final void setQuestionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionId = str;
    }
}
