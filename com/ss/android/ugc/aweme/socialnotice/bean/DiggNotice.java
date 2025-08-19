package com.ss.android.ugc.aweme.socialnotice.bean;

import X.C2242211Cie;
import X.InterfaceC2242571CjE;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes44.dex */
public class DiggNotice implements Serializable, InterfaceC2242571CjE {

    @SerializedName("ai_clone_cmt")
    public int aiCloneCmt;

    @SerializedName("aweme")
    public Aweme aweme;

    @SerializedName("aweme_list")
    public List<Aweme> awemeList;

    @SerializedName("cid")
    public String cid;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public Comment comment;

    @SerializedName("comment_unvisible")
    public int commentUnvisible;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("content_icon")
    public ContentWithIconStruct contentWithIconStruct;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("cover_origin")
    public UrlModel coverOrigin;

    @SerializedName("danmaku_info")
    public DanmakuInfo danmakuInfo;

    @SerializedName("digg_type")
    public int diggType;

    @SerializedName("forward_id")
    public String forwardId;

    @SerializedName("has_digg_list")
    public Boolean hasDiggList;

    @SerializedName("im_source")
    public ImSource imSource;

    @SerializedName("interest_group_id")
    public Long interestGroupId;

    @SerializedName("label_list")
    public List<C2242211Cie> labelList;

    @SerializedName("label_type")
    public int labelType;

    @SerializedName("label_text")
    public String mLabelText;

    @SerializedName("merge_count")
    public int mergeCount;

    @SerializedName("label_tracking")
    public String mlabelTracking;

    @SerializedName("action_bars")
    public List<NoticeActionBarStruct> noticeActionBarStructs;

    @SerializedName("relation_label")
    public RelationDynamicLabel relationLabel;

    @SerializedName("supplement")
    public String supplement;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("from_user")
    public List<User> users;

    @SerializedName("vs_notice_detail")
    public VsNoticeDetail vsNoticeDetail;

    public DiggNotice() {
    }

    public int getAiCloneCmt() {
        return this.aiCloneCmt;
    }

    @Override // X.C14GB
    public Aweme getAweme() {
        return this.aweme;
    }

    public List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public String getCid() {
        return this.cid;
    }

    public Comment getComment() {
        return this.comment;
    }

    public int getCommentUnvisible() {
        return this.commentUnvisible;
    }

    public String getContent() {
        return this.content;
    }

    public UrlModel getCover() {
        return this.cover;
    }

    public UrlModel getCoverOrigin() {
        return this.coverOrigin;
    }

    public DanmakuInfo getDanmakuInfo() {
        return this.danmakuInfo;
    }

    public int getDiggType() {
        return this.diggType;
    }

    public String getForwardId() {
        return this.forwardId;
    }

    public Boolean getHasDiggList() {
        return this.hasDiggList;
    }

    public ImSource getImSource() {
        return this.imSource;
    }

    public Long getInterestGroupId() {
        return this.interestGroupId;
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
        return this.mlabelTracking;
    }

    @Override // X.C14GB
    public int getLabelType() {
        return this.labelType;
    }

    @Override // X.InterfaceC2242571CjE
    public int getMergeCount() {
        return this.mergeCount;
    }

    public List<NoticeActionBarStruct> getNoticeActionBarStructs() {
        return this.noticeActionBarStructs;
    }

    @Override // X.InterfaceC2242571CjE
    public RelationDynamicLabel getRelationLabel() {
        return this.relationLabel;
    }

    public String getSupplement() {
        return this.supplement;
    }

    public String getTitle() {
        return this.title;
    }

    @Override // X.InterfaceC2242571CjE
    public List<User> getUsers() {
        return this.users;
    }

    public VsNoticeDetail getVsNoticeDetail() {
        return this.vsNoticeDetail;
    }

    @Override // X.C14GB
    public User getUser() {
        List<User> list = this.users;
        if (list != null && !list.isEmpty()) {
            return this.users.get(0);
        }
        return null;
    }

    public void setAiCloneCmt(int i) {
        this.aiCloneCmt = i;
    }

    public void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public void setAwemeList(List<Aweme> list) {
        this.awemeList = list;
    }

    public void setCid(String str) {
        this.cid = str;
    }

    public void setComment(Comment comment) {
        this.comment = comment;
    }

    public void setCommentUnvisible(int i) {
        this.commentUnvisible = i;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public void setCoverOrigin(UrlModel urlModel) {
        this.coverOrigin = urlModel;
    }

    public void setDanmakuInfo(DanmakuInfo danmakuInfo) {
        this.danmakuInfo = danmakuInfo;
    }

    public void setDiggType(int i) {
        this.diggType = i;
    }

    public void setForwardId(String str) {
        this.forwardId = str;
    }

    public void setImSource(ImSource imSource) {
        this.imSource = imSource;
    }

    public void setInterestGroupId(Long l) {
        this.interestGroupId = l;
    }

    public void setLabelList(List<C2242211Cie> list) {
        this.labelList = list;
    }

    public void setLabelText(String str) {
        this.mLabelText = str;
    }

    public void setLabelTracking(String str) {
        this.mlabelTracking = str;
    }

    public void setLabelType(int i) {
        this.labelType = i;
    }

    public void setMergeCount(int i) {
        this.mergeCount = i;
    }

    public void setNoticeActionBarStructs(List<NoticeActionBarStruct> list) {
        this.noticeActionBarStructs = list;
    }

    public void setRelationLabel(RelationDynamicLabel relationDynamicLabel) {
        this.relationLabel = relationDynamicLabel;
    }

    public void setSupplement(String str) {
        this.supplement = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUsers(List<User> list) {
        this.users = list;
    }

    public void setVsNoticeDetail(VsNoticeDetail vsNoticeDetail) {
        this.vsNoticeDetail = vsNoticeDetail;
    }

    public DiggNotice(DiggNotice diggNotice) {
        this.aweme = diggNotice.aweme;
        this.awemeList = diggNotice.awemeList;
        this.users = diggNotice.users;
        this.content = diggNotice.content;
        this.mergeCount = diggNotice.mergeCount;
        this.diggType = diggNotice.diggType;
        this.labelType = diggNotice.labelType;
        this.cid = diggNotice.cid;
        this.relationLabel = diggNotice.relationLabel;
        this.forwardId = diggNotice.forwardId;
        this.mLabelText = diggNotice.mLabelText;
        this.commentUnvisible = diggNotice.commentUnvisible;
        this.contentWithIconStruct = diggNotice.contentWithIconStruct;
        this.labelList = diggNotice.labelList;
        this.interestGroupId = diggNotice.interestGroupId;
        this.vsNoticeDetail = diggNotice.vsNoticeDetail;
        this.danmakuInfo = diggNotice.danmakuInfo;
        this.imSource = diggNotice.imSource;
        this.supplement = diggNotice.supplement;
        this.aiCloneCmt = diggNotice.aiCloneCmt;
    }
}
