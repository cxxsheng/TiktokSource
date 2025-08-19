package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class Comment extends ModelChecker implements Serializable, Cloneable {
    public static final Parcelable.Creator<Comment> CREATOR = new C445510HSg(Comment.class);
    public static final Companion Companion = new Companion();
    public static final long serialVersionUID = -8417684736500467488L;
    public transient int a;

    @SerializedName("ad_component")
    public AdComponent adComponent;

    @SerializedName("ai_clone_comment")
    public int aiCloneComment;

    @SerializedName("alias_aweme")
    public Aweme aliasAweme;

    @SerializedName("comment_attitude")
    public CommentAttitudeStruct attitudeStruct;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("aweme_of_comment")
    public final Aweme awemeOfFavoriteComment;
    public transient String b;

    @SerializedName("block_avatar")
    public boolean blockAvatar;

    @SerializedName("block_reply")
    public boolean blockReply;
    public transient int c;

    @SerializedName("can_share")
    public boolean canShare;

    @SerializedName("can_translate")
    public boolean canTranslate;

    @SerializedName("cid")
    public String cid;

    @SerializedName("comment_audio")
    public CommentAudioStruct commentAudio;

    @SerializedName("comment_extra")
    public CommentExtra commentExtra;

    @SerializedName("comment_input_guide")
    public String commentInputGuide;

    @SerializedName("comment_quality_tag")
    public CommentQualityTag commentQualityTag;

    @SerializedName("comment_token")
    public String commentToken;
    public int commentType;

    @SerializedName("comment_user")
    public User commentUser;
    public boolean containsFakeVideo;

    @SerializedName("content_type")
    public Integer contentType;

    @SerializedName("create_aweme_config")
    public CreateAwemeConfig createAwemeConfig;

    @SerializedName("create_time")
    public long createTime;
    public transient int d;

    @SerializedName("digg_count")
    public int diggCount;
    public transient String e;

    @SerializedName("sticker")
    public Emoji emoji;

    @SerializedName("enter_from")
    public String enterFrom;
    public transient CommentViewHolderParam f;

    @SerializedName("favorite_comment_increment")
    public final Integer favoriteCommentCount;

    @SerializedName("favorite_comment_timestamp")
    public final long favoriteCommentTimestamp;
    public String firstCmtSendMethod;
    public String firstLevelCommentText;

    @SerializedName("forward_id")
    public String forwardId;
    public transient CommentTranslateParam g;

    @SerializedName("group_id")
    public Long groupId;

    @SerializedName("group_id_str")
    public String groupIdStr;
    public transient String h;

    @SerializedName("has_create_item")
    public Boolean hasCreateItem;

    @SerializedName("has_three_level_reply")
    public final boolean hasThreeLevelReply;

    @SerializedName("header_label_info")
    public CommentLabel headerLabelInfo;
    public String imageChallengeEnterMethod;

    @SerializedName("image_list")
    public List<CommentImageStruct> imageList;

    @SerializedName("ip_label")
    public String ipLabel;

    @SerializedName("is_author_digged")
    public boolean isAuthorDigged;
    public boolean isConversationHint;

    @SerializedName("is_folded")
    public final Boolean isFoldComment;
    public boolean isHintShowing;

    @SerializedName("is_hot")
    public boolean isHot;

    @SerializedName("is_merge_comment")
    public boolean isMergeComment;
    public boolean isNeedHint;

    @SerializedName("is_need_load_reply")
    public boolean isNeedLoadReply;

    @SerializedName("is_note_comment")
    public Integer isNoteComment;
    public boolean isUserDigged;

    @SerializedName("is_user_tend_to_reply")
    public boolean isUserTendToReply;

    @SerializedName("is_first_visitor_cmt")
    public boolean isVisitorFirstCmt;

    @SerializedName("item_notice_disable")
    public Boolean itemNoticeDisable;

    @SerializedName("label_info")
    public String labelInfo;

    @SerializedName("label_list")
    public List<CommentLabel> labelList;

    @SerializedName("label_text")
    public String labelText;

    @SerializedName("label_text_colour")
    public String labelTextColor;

    @SerializedName("label_type")
    public int labelType;

    @SerializedName("label_url")
    public String labelUrl;
    public String mTimeDesc;
    public String mUserNamePrefix;

    @SerializedName("merge_label")
    public String mergeLabel;

    @SerializedName("text_music_info")
    public List<CommentTextMusic> musicInfoList;

    @SerializedName("notice_cover_aweme")
    public Aweme noticeCoverAweme;
    public long originReplyCmtCount;
    public String parentSortTags;

    @SerializedName("relation_label")
    public RelationDynamicLabel relationLabel;

    @SerializedName("reply_ai_clone_cmt")
    public int replyAiCloneComment;

    @SerializedName("reply_comment_total")
    public long replyCommentTotal;
    public int replyCommentType;

    @SerializedName("reply_comment")
    public List<Comment> replyComments;

    @SerializedName("reply_id")
    public String replyId;

    @SerializedName("comment_reply_list_config")
    public CommentReplyListConfig replyListConfig;

    @SerializedName("reply_list_cursor")
    public Integer replyListCursor;
    public String replyToReplyCommentText;

    @SerializedName("reply_to_reply_id")
    public String replyToReplyId;

    @SerializedName("reply_to_user_follow_status")
    public int replyToUserFollowStatus;

    @SerializedName("reply_to_userid")
    public String replyToUserId;

    @SerializedName("reply_to_username")
    public String replyToUserName;
    public User replyUser;

    @SerializedName("report_link")
    public String reportLink;

    @SerializedName("root_comment_id")
    public String rootCommentId;

    @SerializedName("service_id")
    public int serviceId;

    @SerializedName("sort_tags")
    public String sortTags;

    @SerializedName("status")
    public int status;

    @SerializedName("stick_position")
    public int stickPosition;

    @SerializedName("text")
    public String text;

    @SerializedName("text_extra")
    public List<TextExtraStruct> textExtra;

    @SerializedName("reply_collapse_count")
    public Integer topCount;

    @SerializedName("user")
    public User user;

    @SerializedName("user_buried")
    public boolean userBuried;

    @SerializedName("user_digg_timestamp")
    public final long userDiggTimestamp;

    @SerializedName("user_digged")
    public int userDigged;

    @SerializedName("label_color")
    public String userLabelColor;

    @SerializedName("video_list")
    public List<CommentVideoStruct> videoList;

    public static final class Companion {
    }

    /* loaded from: classes44.dex */
    public interface LabelType {
        public static final Companion Companion = Companion.$$INSTANCE;

        public static final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        }
    }

    @Deprecated(message = "")
    public static /* synthetic */ void getAwemeId$annotations() {
    }

    @Override // com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.cid);
        parcel.writeString(this.text);
        parcel.writeString(this.awemeId);
        parcel.writeLong(this.createTime);
        parcel.writeInt(this.diggCount);
        parcel.writeInt(this.status);
        parcel.writeParcelable(this.user, i);
        parcel.writeParcelable(this.commentUser, i);
        parcel.writeString(this.replyId);
        parcel.writeString(this.firstLevelCommentText);
        parcel.writeInt(this.userDigged);
        parcel.writeByte(this.userBuried ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.replyComments);
        parcel.writeParcelable(this.replyListConfig, i);
        parcel.writeByte(this.isNeedLoadReply ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.textExtra);
        parcel.writeString(this.labelText);
        parcel.writeInt(this.labelType);
        parcel.writeString(this.userLabelColor);
        parcel.writeString(this.labelTextColor);
        parcel.writeString(this.labelUrl);
        parcel.writeParcelable(this.attitudeStruct, i);
        parcel.writeByte(this.isUserTendToReply ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.relationLabel, i);
        parcel.writeString(this.forwardId);
        parcel.writeInt(this.aiCloneComment);
        parcel.writeInt(this.replyAiCloneComment);
        parcel.writeLong(this.replyCommentTotal);
        parcel.writeString(this.replyToReplyId);
        parcel.writeString(this.replyToReplyCommentText);
        parcel.writeString(this.replyToUserName);
        parcel.writeString(this.replyToUserId);
        parcel.writeInt(this.replyToUserFollowStatus);
        parcel.writeString(this.labelInfo);
        parcel.writeByte(this.isAuthorDigged ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.emoji, i);
        parcel.writeInt(this.stickPosition);
        parcel.writeParcelable(this.aliasAweme, i);
        parcel.writeParcelable(this.noticeCoverAweme, i);
        parcel.writeTypedList(this.labelList);
        if (this.topCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.topCount.intValue());
        }
        parcel.writeByte(this.isHot ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.musicInfoList);
        parcel.writeTypedList(this.imageList);
        parcel.writeParcelable(this.commentAudio, i);
        if (this.isNoteComment == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.isNoteComment.intValue());
        }
        if (this.itemNoticeDisable == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.itemNoticeDisable.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.sortTags);
        parcel.writeString(this.ipLabel);
        parcel.writeByte(this.hasThreeLevelReply ? (byte) 1 : (byte) 0);
        parcel.writeString(this.rootCommentId);
        if (this.groupId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.groupId.longValue());
        }
        parcel.writeString(this.groupIdStr);
        parcel.writeParcelable(this.commentQualityTag, i);
        parcel.writeByte(this.canShare ? (byte) 1 : (byte) 0);
        if (this.favoriteCommentCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.favoriteCommentCount.intValue());
        }
        parcel.writeLong(this.favoriteCommentTimestamp);
        parcel.writeLong(this.userDiggTimestamp);
        parcel.writeParcelable(this.awemeOfFavoriteComment, i);
        parcel.writeByte(this.isVisitorFirstCmt ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.videoList);
        if (this.hasCreateItem == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.hasCreateItem.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.commentExtra, i);
        if (this.isFoldComment == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isFoldComment.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.commentInputGuide);
        parcel.writeInt(this.serviceId);
        if (this.contentType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.contentType.intValue());
        }
        parcel.writeString(this.commentToken);
        parcel.writeParcelable(this.adComponent, i);
        parcel.writeString(this.enterFrom);
        parcel.writeByte(this.canTranslate ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isMergeComment ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.blockAvatar ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mergeLabel);
        parcel.writeByte(this.blockReply ? (byte) 1 : (byte) 0);
        parcel.writeString(this.reportLink);
        if (this.replyListCursor == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.replyListCursor.intValue());
        }
        parcel.writeParcelable(this.headerLabelInfo, i);
        parcel.writeParcelable(this.createAwemeConfig, i);
        parcel.writeString(this.parentSortTags);
        parcel.writeByte(this.containsFakeVideo ? (byte) 1 : (byte) 0);
        parcel.writeString(this.firstCmtSendMethod);
        parcel.writeString(this.imageChallengeEnterMethod);
        parcel.writeInt(this.commentType);
        parcel.writeByte(this.isNeedHint ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isHintShowing ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isConversationHint ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.replyCommentType);
        parcel.writeLong(this.originReplyCmtCount);
        parcel.writeByte(this.isUserDigged ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mTimeDesc);
        parcel.writeString(this.mUserNamePrefix);
        parcel.writeParcelable(this.replyUser, i);
    }

    public final AdComponent getAdComponent() {
        return this.adComponent;
    }

    public final int getAiCloneComment() {
        return this.aiCloneComment;
    }

    public final Aweme getAliasAweme() {
        return this.aliasAweme;
    }

    public final CommentAttitudeStruct getAttitudeStruct() {
        return this.attitudeStruct;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final Aweme getAwemeOfFavoriteComment() {
        return this.awemeOfFavoriteComment;
    }

    public final boolean getBlockAvatar() {
        return this.blockAvatar;
    }

    public final boolean getBlockReply() {
        return this.blockReply;
    }

    public final boolean getCanShare() {
        return this.canShare;
    }

    public final boolean getCanTranslate() {
        return this.canTranslate;
    }

    public final String getCid() {
        return this.cid;
    }

    public final CommentAudioStruct getCommentAudio() {
        return this.commentAudio;
    }

    public final CommentExtra getCommentExtra() {
        return this.commentExtra;
    }

    public final String getCommentInputGuide() {
        return this.commentInputGuide;
    }

    public final CommentQualityTag getCommentQualityTag() {
        return this.commentQualityTag;
    }

    public final String getCommentToken() {
        return this.commentToken;
    }

    public final CommentTranslateParam getCommentTranslateParam() {
        return this.g;
    }

    public final int getCommentType() {
        return this.commentType;
    }

    public final CommentViewHolderParam getCommentViewHolderParam() {
        return this.f;
    }

    public final boolean getContainsFakeVideo() {
        return this.containsFakeVideo;
    }

    public final Integer getContentType() {
        return this.contentType;
    }

    public final CreateAwemeConfig getCreateAwemeConfig() {
        return this.createAwemeConfig;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final int getDiggCount() {
        return this.diggCount;
    }

    public final Emoji getEmoji() {
        return this.emoji;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getFakeId() {
        return this.b;
    }

    public final Integer getFavoriteCommentCount() {
        return this.favoriteCommentCount;
    }

    public final long getFavoriteCommentTimestamp() {
        return this.favoriteCommentTimestamp;
    }

    public final String getFirstCmtSendMethod() {
        return this.firstCmtSendMethod;
    }

    public final String getFirstLevelCommentText() {
        return this.firstLevelCommentText;
    }

    public final String getForwardId() {
        return this.forwardId;
    }

    public final Long getGroupId() {
        return this.groupId;
    }

    public final Boolean getHasCreateItem() {
        return this.hasCreateItem;
    }

    public final boolean getHasThreeLevelReply() {
        return this.hasThreeLevelReply;
    }

    public final CommentLabel getHeaderLabelInfo() {
        return this.headerLabelInfo;
    }

    public final String getImageChallengeEnterMethod() {
        return this.imageChallengeEnterMethod;
    }

    public final int getImageCmtPublishProgress() {
        return this.d;
    }

    public final List<CommentImageStruct> getImageList() {
        return this.imageList;
    }

    public final String getIpLabel() {
        return this.ipLabel;
    }

    public final Boolean getItemNoticeDisable() {
        return this.itemNoticeDisable;
    }

    public final String getLabelInfo() {
        return this.labelInfo;
    }

    public final List<CommentLabel> getLabelList() {
        return this.labelList;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final String getLabelTextColor() {
        return this.labelTextColor;
    }

    public final int getLabelType() {
        return this.labelType;
    }

    public final String getLabelUrl() {
        return this.labelUrl;
    }

    public final String getMTimeDesc() {
        return this.mTimeDesc;
    }

    public final String getMUserNamePrefix() {
        return this.mUserNamePrefix;
    }

    public final String getMergeLabel() {
        return this.mergeLabel;
    }

    public final List<CommentTextMusic> getMusicInfoList() {
        return this.musicInfoList;
    }

    public final Aweme getNoticeCoverAweme() {
        return this.noticeCoverAweme;
    }

    public final int getOffset() {
        return this.a;
    }

    public final long getOriginReplyCmtCount() {
        return this.originReplyCmtCount;
    }

    public final String getParentSortTags() {
        return this.parentSortTags;
    }

    public final RelationDynamicLabel getRelationLabel() {
        return this.relationLabel;
    }

    public final int getReplyAiCloneComment() {
        return this.replyAiCloneComment;
    }

    public final long getReplyCommentTotal() {
        return this.replyCommentTotal;
    }

    public final int getReplyCommentType() {
        return this.replyCommentType;
    }

    public final List<Comment> getReplyComments() {
        return this.replyComments;
    }

    public final String getReplyId() {
        return this.replyId;
    }

    public final CommentReplyListConfig getReplyListConfig() {
        return this.replyListConfig;
    }

    public final Integer getReplyListCursor() {
        return this.replyListCursor;
    }

    public final String getReplyToReplyCommentText() {
        return this.replyToReplyCommentText;
    }

    public final String getReplyToReplyId() {
        return this.replyToReplyId;
    }

    public final int getReplyToUserFollowStatus() {
        return this.replyToUserFollowStatus;
    }

    public final String getReplyToUserId() {
        return this.replyToUserId;
    }

    public final String getReplyToUserName() {
        return this.replyToUserName;
    }

    public final User getReplyUser() {
        return this.replyUser;
    }

    public final String getReportLink() {
        return this.reportLink;
    }

    public final String getRootCommentId() {
        return this.rootCommentId;
    }

    public final int getServiceId() {
        return this.serviceId;
    }

    public final String getSortLogId() {
        return this.h;
    }

    public final String getSortTags() {
        return this.sortTags;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getStickPosition() {
        return this.stickPosition;
    }

    public final String getText() {
        return this.text;
    }

    public final List<TextExtraStruct> getTextExtra() {
        return this.textExtra;
    }

    public final String getTimeFormat() {
        return this.e;
    }

    public final Integer getTopCount() {
        return this.topCount;
    }

    public final boolean getUserBuried() {
        return this.userBuried;
    }

    public final long getUserDiggTimestamp() {
        return this.userDiggTimestamp;
    }

    public final int getUserDigged() {
        return this.userDigged;
    }

    public final String getUserLabelColor() {
        return this.userLabelColor;
    }

    public final List<CommentVideoStruct> getVideoList() {
        return this.videoList;
    }

    public final int getVideoPublishProgress() {
        return this.c;
    }

    public final boolean isAuthorDigged() {
        return this.isAuthorDigged;
    }

    public final boolean isConversationHint() {
        return this.isConversationHint;
    }

    public final Boolean isFoldComment() {
        return this.isFoldComment;
    }

    public final boolean isHintShowing() {
        return this.isHintShowing;
    }

    public final boolean isHot() {
        return this.isHot;
    }

    public final boolean isMergeComment() {
        return this.isMergeComment;
    }

    public final boolean isNeedHint() {
        return this.isNeedHint;
    }

    public final boolean isNeedLoadReply() {
        return this.isNeedLoadReply;
    }

    public final Integer isNoteComment() {
        return this.isNoteComment;
    }

    public final boolean isUserTendToReply() {
        return this.isUserTendToReply;
    }

    public final boolean isVisitorFirstCmt() {
        return this.isVisitorFirstCmt;
    }

    public final User getUser() {
        User user = this.commentUser;
        if (user == null) {
            return this.user;
        }
        return user;
    }

    public final boolean isUserDigged() {
        if (this.userDigged == 1) {
            return true;
        }
        return false;
    }

    public final String getCmtShowAttitudeType() {
        String cmtShowAttitudeType;
        CommentAttitudeStruct commentAttitudeStruct = this.attitudeStruct;
        if (commentAttitudeStruct == null || (cmtShowAttitudeType = commentAttitudeStruct.getCmtShowAttitudeType()) == null) {
            return "0";
        }
        return cmtShowAttitudeType;
    }

    public int hashCode() {
        String str = this.cid;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String getGroupIdStr() {
        Long l;
        if (TextUtils.isEmpty(this.groupIdStr) && (l = this.groupId) != null) {
            return String.valueOf(l);
        }
        return this.groupIdStr;
    }

    public Comment() {
        this.status = -1;
        this.hasCreateItem = Boolean.FALSE;
        this.firstCmtSendMethod = "";
        this.b = "";
        this.c = 100;
        this.d = -1000;
        this.e = "";
        this.f = new CommentViewHolderParam(null);
        this.mUserNamePrefix = "";
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Comment m814clone() {
        RelationDynamicLabel relationDynamicLabel;
        Comment comment = new Comment();
        comment.cid = this.cid;
        comment.b = getFakeId();
        comment.text = this.text;
        comment.awemeId = this.awemeId;
        comment.setGroupId(this.groupId);
        comment.createTime = this.createTime;
        comment.diggCount = this.diggCount;
        comment.status = this.status;
        comment.user = getUser();
        comment.commentUser = this.commentUser;
        comment.replyId = this.replyId;
        comment.userDigged = this.userDigged;
        comment.userBuried = this.userBuried;
        List<Comment> list = this.replyComments;
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<Comment> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().m814clone());
            }
            comment.replyComments = arrayList;
        }
        List<TextExtraStruct> list2 = this.textExtra;
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList(list2.size());
            Iterator<TextExtraStruct> it2 = list2.iterator();
            while (it2.hasNext()) {
                TextExtraStruct textExtraStructM943clone = it2.next().m943clone();
                Intrinsics.checkNotNullExpressionValue(textExtraStructM943clone, "clone(...)");
                arrayList2.add(textExtraStructM943clone);
            }
            comment.textExtra = arrayList2;
        }
        comment.labelText = this.labelText;
        comment.labelUrl = this.labelUrl;
        comment.labelType = this.labelType;
        final RelationDynamicLabel relationDynamicLabel2 = this.relationLabel;
        if (relationDynamicLabel2 != null) {
            relationDynamicLabel = new RelationDynamicLabel(relationDynamicLabel2) { // from class: com.ss.android.ugc.aweme.comment.model.Comment$clone$3$1
                {
                    setNickname(relationDynamicLabel2.getNickname());
                    setLabelInfo(relationDynamicLabel2.getLabelInfo());
                    setUserId(relationDynamicLabel2.getUserId());
                    setCount(relationDynamicLabel2.getCount());
                }
            };
        } else {
            relationDynamicLabel = null;
        }
        comment.relationLabel = relationDynamicLabel;
        comment.forwardId = this.forwardId;
        comment.replyCommentTotal = this.replyCommentTotal;
        comment.replyToReplyId = this.replyToReplyId;
        comment.replyToUserName = this.replyToUserName;
        comment.replyToUserId = this.replyToUserId;
        comment.commentType = this.commentType;
        comment.emoji = this.emoji;
        comment.imageList = this.imageList;
        comment.commentAudio = this.commentAudio;
        comment.stickPosition = this.stickPosition;
        comment.aliasAweme = this.aliasAweme;
        comment.noticeCoverAweme = this.noticeCoverAweme;
        comment.labelList = this.labelList;
        comment.topCount = this.topCount;
        comment.isHot = this.isHot;
        comment.musicInfoList = this.musicInfoList;
        comment.ipLabel = this.ipLabel;
        comment.h = this.h;
        comment.canShare = this.canShare;
        CommentQualityTag commentQualityTag = this.commentQualityTag;
        if (commentQualityTag != null) {
            comment.commentQualityTag = commentQualityTag.deepClone();
        }
        CommentAttitudeStruct commentAttitudeStruct = this.attitudeStruct;
        if (commentAttitudeStruct != null) {
            comment.attitudeStruct = commentAttitudeStruct.clone();
        }
        comment.videoList = this.videoList;
        comment.isUserTendToReply = this.isUserTendToReply;
        comment.commentExtra = this.commentExtra;
        comment.commentToken = this.commentToken;
        comment.enterFrom = this.enterFrom;
        comment.isMergeComment = this.isMergeComment;
        comment.serviceId = this.serviceId;
        comment.blockAvatar = this.blockAvatar;
        comment.mergeLabel = this.mergeLabel;
        comment.blockReply = this.blockReply;
        comment.reportLink = this.reportLink;
        comment.setGroupId(this.groupId);
        return comment;
    }

    public final void setAdComponent(AdComponent adComponent) {
        this.adComponent = adComponent;
    }

    public final void setAiCloneComment(int i) {
        this.aiCloneComment = i;
    }

    public final void setAliasAweme(Aweme aweme) {
        this.aliasAweme = aweme;
    }

    public final void setAttitudeStruct(CommentAttitudeStruct commentAttitudeStruct) {
        this.attitudeStruct = commentAttitudeStruct;
    }

    public final void setAuthorDigged(boolean z) {
        this.isAuthorDigged = z;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setBlockAvatar(boolean z) {
        this.blockAvatar = z;
    }

    public final void setBlockReply(boolean z) {
        this.blockReply = z;
    }

    public final void setCanShare(boolean z) {
        this.canShare = z;
    }

    public final void setCanTranslate(boolean z) {
        this.canTranslate = z;
    }

    public final void setCid(String str) {
        this.cid = str;
    }

    public final void setCommentAudio(CommentAudioStruct commentAudioStruct) {
        this.commentAudio = commentAudioStruct;
    }

    public final void setCommentExtra(CommentExtra commentExtra) {
        this.commentExtra = commentExtra;
    }

    public final void setCommentInputGuide(String str) {
        this.commentInputGuide = str;
    }

    public final void setCommentToken(String str) {
        this.commentToken = str;
    }

    public final void setCommentTranslateParam(CommentTranslateParam commentTranslateParam) {
        this.g = commentTranslateParam;
    }

    public final void setCommentType(int i) {
        this.commentType = i;
    }

    public final void setContainsFakeVideo(boolean z) {
        this.containsFakeVideo = z;
    }

    public final void setContentType(Integer num) {
        this.contentType = num;
    }

    public final void setConversationHint(boolean z) {
        this.isConversationHint = z;
    }

    public final void setCreateAwemeConfig(CreateAwemeConfig createAwemeConfig) {
        this.createAwemeConfig = createAwemeConfig;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setDiggCount(int i) {
        this.diggCount = i;
    }

    public final void setEmoji(Emoji emoji) {
        this.emoji = emoji;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setFirstLevelCommentText(String str) {
        this.firstLevelCommentText = str;
    }

    public final void setForwardId(String str) {
        this.forwardId = str;
    }

    public final void setGroupId(Long l) {
        this.groupId = l;
    }

    public final void setGroupIdStr(String str) {
        this.groupIdStr = str;
    }

    public final void setHasCreateItem(Boolean bool) {
        this.hasCreateItem = bool;
    }

    public final void setHeaderLabelInfo(CommentLabel commentLabel) {
        this.headerLabelInfo = commentLabel;
    }

    public final void setHintShowing(boolean z) {
        this.isHintShowing = z;
    }

    public final void setHot(boolean z) {
        this.isHot = z;
    }

    public final void setImageChallengeEnterMethod(String str) {
        this.imageChallengeEnterMethod = str;
    }

    public final void setImageCmtPublishProgress(int i) {
        this.d = i;
    }

    public final void setImageList(List<CommentImageStruct> list) {
        this.imageList = list;
    }

    public final void setItemNoticeDisable(Boolean bool) {
        this.itemNoticeDisable = bool;
    }

    public final void setLabelInfo(String str) {
        this.labelInfo = str;
    }

    public final void setLabelList(List<CommentLabel> list) {
        this.labelList = list;
    }

    public final void setLabelText(String str) {
        this.labelText = str;
    }

    public final void setLabelTextColor(String str) {
        this.labelTextColor = str;
    }

    public final void setLabelType(int i) {
        this.labelType = i;
    }

    public final void setLabelUrl(String str) {
        this.labelUrl = str;
    }

    public final void setMTimeDesc(String str) {
        this.mTimeDesc = str;
    }

    public final void setMergeComment(boolean z) {
        this.isMergeComment = z;
    }

    public final void setMergeLabel(String str) {
        this.mergeLabel = str;
    }

    public final void setMusicInfoList(List<CommentTextMusic> list) {
        this.musicInfoList = list;
    }

    public final void setNeedHint(boolean z) {
        this.isNeedHint = z;
    }

    public final void setNeedLoadReply(boolean z) {
        this.isNeedLoadReply = z;
    }

    public final void setNoteComment(Integer num) {
        this.isNoteComment = num;
    }

    public final void setNoticeCoverAweme(Aweme aweme) {
        this.noticeCoverAweme = aweme;
    }

    public final void setOffset(int i) {
        this.a = i;
    }

    public final void setOriginReplyCmtCount(long j) {
        this.originReplyCmtCount = j;
    }

    public final void setParentSortTags(String str) {
        this.parentSortTags = str;
    }

    public final void setRelationLabel(RelationDynamicLabel relationDynamicLabel) {
        this.relationLabel = relationDynamicLabel;
    }

    public final void setReplyAiCloneComment(int i) {
        this.replyAiCloneComment = i;
    }

    public final void setReplyCommentTotal(long j) {
        this.replyCommentTotal = j;
    }

    public final void setReplyCommentType(int i) {
        this.replyCommentType = i;
    }

    public final void setReplyComments(List<Comment> list) {
        this.replyComments = list;
    }

    public final void setReplyId(String str) {
        this.replyId = str;
    }

    public final void setReplyListConfig(CommentReplyListConfig commentReplyListConfig) {
        this.replyListConfig = commentReplyListConfig;
    }

    public final void setReplyListCursor(Integer num) {
        this.replyListCursor = num;
    }

    public final void setReplyToReplyCommentText(String str) {
        this.replyToReplyCommentText = str;
    }

    public final void setReplyToReplyId(String str) {
        this.replyToReplyId = str;
    }

    public final void setReplyToUserFollowStatus(int i) {
        this.replyToUserFollowStatus = i;
    }

    public final void setReplyToUserId(String str) {
        this.replyToUserId = str;
    }

    public final void setReplyToUserName(String str) {
        this.replyToUserName = str;
    }

    public final void setReplyUser(User user) {
        this.replyUser = user;
    }

    public final void setReportLink(String str) {
        this.reportLink = str;
    }

    public final void setRootCommentId(String str) {
        this.rootCommentId = str;
    }

    public final void setServiceId(int i) {
        this.serviceId = i;
    }

    public final void setSortLogId(String str) {
        this.h = str;
    }

    public final void setSortTags(String str) {
        this.sortTags = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setStickPosition(int i) {
        this.stickPosition = i;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextExtra(List<TextExtraStruct> list) {
        this.textExtra = list;
    }

    public final void setTopCount(Integer num) {
        this.topCount = num;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    public final void setUserBuried(boolean z) {
        this.userBuried = z;
    }

    public final void setUserDigged(int i) {
        this.userDigged = i;
    }

    public final void setUserLabelColor(String str) {
        this.userLabelColor = str;
    }

    public final void setUserTendToReply(boolean z) {
        this.isUserTendToReply = z;
    }

    public final void setVideoList(List<CommentVideoStruct> list) {
        this.videoList = list;
    }

    public final void setVideoPublishProgress(int i) {
        this.c = i;
    }

    public final void setVisitorFirstCmt(boolean z) {
        this.isVisitorFirstCmt = z;
    }

    public final void setCommentViewHolderParam(CommentViewHolderParam commentViewHolderParam) {
        Intrinsics.checkNotNullParameter(commentViewHolderParam, "<set-?>");
        this.f = commentViewHolderParam;
    }

    public final void setFakeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final void setFirstCmtSendMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstCmtSendMethod = str;
    }

    public final void setMUserNamePrefix(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mUserNamePrefix = str;
    }

    public final void setTimeFormat(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(getClass(), obj.getClass())) {
            return TextUtils.equals(this.cid, ((Comment) obj).cid);
        }
        return false;
    }

    public Comment(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        super(parcel);
        this.status = -1;
        this.hasCreateItem = Boolean.FALSE;
        this.firstCmtSendMethod = "";
        this.b = "";
        this.c = 100;
        this.d = -1000;
        this.e = "";
        this.f = new CommentViewHolderParam(null);
        this.mUserNamePrefix = "";
        this.cid = parcel.readString();
        this.text = parcel.readString();
        this.awemeId = parcel.readString();
        this.createTime = parcel.readLong();
        this.diggCount = parcel.readInt();
        this.status = parcel.readInt();
        this.user = (User) parcel.readParcelable(User.class.getClassLoader());
        this.commentUser = (User) parcel.readParcelable(User.class.getClassLoader());
        this.replyId = parcel.readString();
        this.firstLevelCommentText = parcel.readString();
        this.userDigged = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.userBuried = z;
        this.replyComments = parcel.createTypedArrayList(CREATOR);
        this.replyListConfig = (CommentReplyListConfig) parcel.readParcelable(CommentReplyListConfig.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isNeedLoadReply = z2;
        this.textExtra = parcel.createTypedArrayList(TextExtraStruct.CREATOR);
        this.labelText = parcel.readString();
        this.labelType = parcel.readInt();
        this.userLabelColor = parcel.readString();
        this.labelTextColor = parcel.readString();
        this.labelUrl = parcel.readString();
        this.attitudeStruct = (CommentAttitudeStruct) parcel.readParcelable(CommentAttitudeStruct.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isUserTendToReply = z3;
        this.relationLabel = (RelationDynamicLabel) parcel.readParcelable(RelationDynamicLabel.class.getClassLoader());
        this.forwardId = parcel.readString();
        this.aiCloneComment = parcel.readInt();
        this.replyAiCloneComment = parcel.readInt();
        this.replyCommentTotal = parcel.readLong();
        this.replyToReplyId = parcel.readString();
        this.replyToReplyCommentText = parcel.readString();
        this.replyToUserName = parcel.readString();
        this.replyToUserId = parcel.readString();
        this.replyToUserFollowStatus = parcel.readInt();
        this.labelInfo = parcel.readString();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isAuthorDigged = z4;
        this.emoji = (Emoji) parcel.readParcelable(Emoji.class.getClassLoader());
        this.stickPosition = parcel.readInt();
        this.aliasAweme = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
        this.noticeCoverAweme = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
        this.labelList = parcel.createTypedArrayList(CommentLabel.CREATOR);
        if (parcel.readByte() == 0) {
            this.topCount = null;
        } else {
            this.topCount = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.isHot = z5;
        this.musicInfoList = parcel.createTypedArrayList(CommentTextMusic.CREATOR);
        this.imageList = parcel.createTypedArrayList(CommentImageStruct.CREATOR);
        this.commentAudio = (CommentAudioStruct) parcel.readParcelable(CommentAudioStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.isNoteComment = null;
        } else {
            this.isNoteComment = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.itemNoticeDisable = null;
        } else {
            if (parcel.readByte() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.itemNoticeDisable = Boolean.valueOf(z6);
        }
        this.sortTags = parcel.readString();
        this.ipLabel = parcel.readString();
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.hasThreeLevelReply = z7;
        this.rootCommentId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.groupId = null;
        } else {
            this.groupId = Long.valueOf(parcel.readLong());
        }
        this.groupIdStr = parcel.readString();
        this.commentQualityTag = (CommentQualityTag) parcel.readParcelable(CommentQualityTag.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.canShare = z8;
        if (parcel.readByte() == 0) {
            this.favoriteCommentCount = null;
        } else {
            this.favoriteCommentCount = Integer.valueOf(parcel.readInt());
        }
        this.favoriteCommentTimestamp = parcel.readLong();
        this.userDiggTimestamp = parcel.readLong();
        this.awemeOfFavoriteComment = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.isVisitorFirstCmt = z9;
        this.videoList = parcel.createTypedArrayList(CommentVideoStruct.CREATOR);
        if (parcel.readByte() == 0) {
            this.hasCreateItem = null;
        } else {
            if (parcel.readByte() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.hasCreateItem = Boolean.valueOf(z10);
        }
        this.commentExtra = (CommentExtra) parcel.readParcelable(CommentExtra.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.isFoldComment = null;
        } else {
            if (parcel.readByte() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.isFoldComment = Boolean.valueOf(z11);
        }
        this.commentInputGuide = parcel.readString();
        this.serviceId = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.contentType = null;
        } else {
            this.contentType = Integer.valueOf(parcel.readInt());
        }
        this.commentToken = parcel.readString();
        this.adComponent = (AdComponent) parcel.readParcelable(AdComponent.class.getClassLoader());
        this.enterFrom = parcel.readString();
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.canTranslate = z12;
        if (parcel.readByte() != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.isMergeComment = z13;
        if (parcel.readByte() != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.blockAvatar = z14;
        this.mergeLabel = parcel.readString();
        if (parcel.readByte() != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.blockReply = z15;
        this.reportLink = parcel.readString();
        if (parcel.readByte() == 0) {
            this.replyListCursor = null;
        } else {
            this.replyListCursor = Integer.valueOf(parcel.readInt());
        }
        this.headerLabelInfo = (CommentLabel) parcel.readParcelable(CommentLabel.class.getClassLoader());
        this.createAwemeConfig = (CreateAwemeConfig) parcel.readParcelable(CreateAwemeConfig.class.getClassLoader());
        this.parentSortTags = parcel.readString();
        if (parcel.readByte() != 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.containsFakeVideo = z16;
        this.firstCmtSendMethod = parcel.readString();
        this.imageChallengeEnterMethod = parcel.readString();
        this.commentType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z17 = true;
        } else {
            z17 = false;
        }
        this.isNeedHint = z17;
        if (parcel.readByte() != 0) {
            z18 = true;
        } else {
            z18 = false;
        }
        this.isHintShowing = z18;
        if (parcel.readByte() != 0) {
            z19 = true;
        } else {
            z19 = false;
        }
        this.isConversationHint = z19;
        this.replyCommentType = parcel.readInt();
        this.originReplyCmtCount = parcel.readLong();
        this.isUserDigged = parcel.readByte() != 0;
        this.mTimeDesc = parcel.readString();
        this.mUserNamePrefix = parcel.readString();
        this.replyUser = (User) parcel.readParcelable(User.class.getClassLoader());
    }
}
