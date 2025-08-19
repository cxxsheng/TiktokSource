package com.ss.android.ugc.aweme.socialnotice.bean;

import X.C14GB;
import X.C2242211Cie;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentAudioStruct;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentVideoStruct;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes44.dex */
public class AtMe implements C14GB {

    @SerializedName("aweme")
    public Aweme aweme;

    @SerializedName("reply_comment")
    public Comment comment;

    @SerializedName("comment_audio")
    public CommentAudioStruct commentAudioStruct;

    @SerializedName("comment_status")
    public int commentStatus = -1;

    @SerializedName("comment_unvisible")
    public int commentUnvisible;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("desc")
    public String desc;

    @SerializedName("effect_id")
    public List<Long> effectId;

    @SerializedName("sticker")
    public Emoji emoji;

    @SerializedName("image_url")
    public UrlModel imageUrl;

    @SerializedName("interest_group_id")
    public Long interestGroupId;

    @SerializedName("item_status")
    public int itemStatus;

    @SerializedName("label_list")
    public List<C2242211Cie> labelList;

    @SerializedName("label_tracking")
    public String labelTracking;

    @SerializedName("level1_comment")
    public Comment level1Comment;

    @SerializedName("image_list")
    public List<CommentImageStruct> mImageList;

    @SerializedName("label_text")
    public String mLabelText;

    @SerializedName("label_type")
    public int mLabelType;

    @SerializedName("mask_image_url")
    public UrlModel maskUrl;

    @SerializedName("relation_label")
    public RelationDynamicLabel relationLabel;

    @SerializedName("schema_url")
    public String schemaUrl;

    @SerializedName("show_comment_invisible")
    public boolean showCommentInvisible;

    @SerializedName("sub_type")
    public int subType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("user_info")
    public User user;

    @SerializedName("video_list")
    public List<CommentVideoStruct> videoList;

    @SerializedName("vs_notice_detail")
    public VsNoticeDetail vsNoticeDetail;

    @Override // X.C14GB
    public Aweme getAweme() {
        return this.aweme;
    }

    public Comment getComment() {
        return this.comment;
    }

    public CommentAudioStruct getCommentAudioStruct() {
        return this.commentAudioStruct;
    }

    public int getCommentStatus() {
        return this.commentStatus;
    }

    public int getCommentUnvisible() {
        return this.commentUnvisible;
    }

    public String getContent() {
        return this.content;
    }

    public String getDesc() {
        return this.desc;
    }

    public List<Long> getEffectIds() {
        return this.effectId;
    }

    public Emoji getEmoji() {
        return this.emoji;
    }

    public List<CommentImageStruct> getImageList() {
        return this.mImageList;
    }

    public UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public Long getInterestGroupId() {
        return this.interestGroupId;
    }

    public int getItemStatus() {
        return this.itemStatus;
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

    public UrlModel getMaskUrl() {
        return this.maskUrl;
    }

    public RelationDynamicLabel getRelationLabel() {
        return this.relationLabel;
    }

    public String getSchemaUrl() {
        return this.schemaUrl;
    }

    public boolean getShowCommentInvisible() {
        return this.showCommentInvisible;
    }

    public int getSubType() {
        return this.subType;
    }

    public String getTitle() {
        return this.title;
    }

    @Override // X.C14GB
    public User getUser() {
        return this.user;
    }

    public List<CommentVideoStruct> getVideoList() {
        return this.videoList;
    }

    public VsNoticeDetail getVsNoticeDetail() {
        return this.vsNoticeDetail;
    }

    public void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public void setComment(Comment comment) {
        this.comment = comment;
    }

    public void setCommentStatus(int i) {
        this.commentStatus = i;
    }

    public void setCommentUnvisible(int i) {
        this.commentUnvisible = i;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setEffectId(List<Long> list) {
        this.effectId = list;
    }

    public void setEmoji(Emoji emoji) {
        this.emoji = emoji;
    }

    public void setImageList(List<CommentImageStruct> list) {
        this.mImageList = list;
    }

    public void setImageUrl(UrlModel urlModel) {
        this.imageUrl = urlModel;
    }

    public void setInterestGroupId(Long l) {
        this.interestGroupId = l;
    }

    public void setItemStatus(int i) {
        this.itemStatus = i;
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

    public void setMaskUrl(UrlModel urlModel) {
        this.maskUrl = urlModel;
    }

    public void setRelationLabel(RelationDynamicLabel relationDynamicLabel) {
        this.relationLabel = relationDynamicLabel;
    }

    public void setSchemaUrl(String str) {
        this.schemaUrl = str;
    }

    public void setSubType(int i) {
        this.subType = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setVsNoticeDetail(VsNoticeDetail vsNoticeDetail) {
        this.vsNoticeDetail = vsNoticeDetail;
    }
}
