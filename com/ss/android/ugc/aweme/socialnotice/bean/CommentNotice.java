package com.ss.android.ugc.aweme.socialnotice.bean;

import X.C14GB;
import X.C2242211Cie;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes44.dex */
public class CommentNotice implements Serializable, C14GB {

    @SerializedName("aweme")
    public Aweme aweme;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public Comment comment;

    @SerializedName("comment_type")
    public int commentType;

    @SerializedName("comment_unvisible")
    public int commentUnvisible;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("cooperation_info")
    public String cooperationInfoParam;

    @SerializedName("forward_id")
    public String forwardId;

    @SerializedName("hint_with_params")
    public InteractiveTitleStruct hint;
    public boolean isMineComment;

    @SerializedName("label_list")
    public List<C2242211Cie> labelList;

    @SerializedName("label_tracking")
    public String labelTracking;

    @SerializedName("level1_comment")
    public Comment level1Comment;

    @SerializedName("label_text")
    public String mLabelText;

    @SerializedName("label_type")
    public int mLabelType;

    @SerializedName("merge_count")
    public int mergeCount;

    @SerializedName("parent_id")
    public String parentId;

    @SerializedName("related_user")
    public User relatedUser;

    @SerializedName("relation_label")
    public RelationDynamicLabel relationLabel;

    @SerializedName("reply_ai_clone_cmt")
    public int replyAiCloneCmt;

    @SerializedName("reply_comment")
    public Comment replyComment;

    @SerializedName("supplement")
    public String supplement;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("from_user")
    public List<User> users;

    @SerializedName("vs_notice_detail")
    public VsNoticeDetail vsNoticeDetail;

    @Override // X.C14GB
    public Aweme getAweme() {
        return this.aweme;
    }

    public Comment getComment() {
        return this.comment;
    }

    public int getCommentType() {
        return this.commentType;
    }

    public int getCommentUnvisible() {
        return this.commentUnvisible;
    }

    public String getContent() {
        return this.content;
    }

    public String getCooperationInfoParam() {
        return this.cooperationInfoParam;
    }

    public String getForwardId() {
        return this.forwardId;
    }

    public InteractiveTitleStruct getHint() {
        return this.hint;
    }

    public List<C2242211Cie> getLabelList() {
        return this.labelList;
    }

    @Override // X.C14GB
    public String getLabelText() {
        return this.mLabelText;
    }

    @Override // X.C14GB
    public String getLabelTracking() {
        return this.labelTracking;
    }

    @Override // X.C14GB
    public int getLabelType() {
        return this.mLabelType;
    }

    public Comment getLevel1Comment() {
        return this.level1Comment;
    }

    public int getMergeCount() {
        return this.mergeCount;
    }

    public String getParentId() {
        return this.parentId;
    }

    public User getRelatedUser() {
        return this.relatedUser;
    }

    public RelationDynamicLabel getRelationLabel() {
        return this.relationLabel;
    }

    public int getReplyAiCloneCmt() {
        return this.replyAiCloneCmt;
    }

    public Comment getReplyComment() {
        return this.replyComment;
    }

    public String getSupplement() {
        return this.supplement;
    }

    public String getTitle() {
        return this.title;
    }

    public List<User> getUsers() {
        return this.users;
    }

    public VsNoticeDetail getVsNoticeDetail() {
        return this.vsNoticeDetail;
    }

    public boolean isMineComment() {
        return this.isMineComment;
    }

    @Override // X.C14GB
    public User getUser() {
        Comment comment = this.comment;
        if (comment == null) {
            return null;
        }
        return comment.getUser();
    }

    public void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public void setComment(Comment comment) {
        this.comment = comment;
    }

    public void setCommentType(int i) {
        this.commentType = i;
    }

    public void setCommentUnvisible(int i) {
        this.commentUnvisible = i;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCooperationInfoParam(String str) {
        this.cooperationInfoParam = str;
    }

    public void setForwardId(String str) {
        this.forwardId = str;
    }

    public void setHint(InteractiveTitleStruct interactiveTitleStruct) {
        this.hint = interactiveTitleStruct;
    }

    public void setLabelList(List<C2242211Cie> list) {
        this.labelList = list;
    }

    public void setLabelText(String str) {
        this.mLabelText = str;
    }

    public void setLabelTracking(String str) {
        this.labelTracking = str;
    }

    public void setLabelType(int i) {
        this.mLabelType = i;
    }

    public void setLevel1Comment(Comment comment) {
        this.level1Comment = comment;
    }

    public void setMineComment(boolean z) {
        this.isMineComment = z;
    }

    public void setParentId(String str) {
        this.parentId = str;
    }

    public void setRelatedUser(User user) {
        this.relatedUser = user;
    }

    public void setRelationLabel(RelationDynamicLabel relationDynamicLabel) {
        this.relationLabel = relationDynamicLabel;
    }

    public void setReplyAiCloneCmt(int i) {
        this.replyAiCloneCmt = i;
    }

    public void setReplyComment(Comment comment) {
        this.replyComment = comment;
    }

    public void setSupplement(String str) {
        this.supplement = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVsNoticeDetail(VsNoticeDetail vsNoticeDetail) {
        this.vsNoticeDetail = vsNoticeDetail;
    }
}
