package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.ugc.aweme.ReplyAuthorInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CommentVideoModel implements Serializable {
    public static final Companion Companion = new Companion();
    public static final long serialVersionUID = 6067284783174034475L;
    public final String awemeId;
    public final Integer awemeType;
    public float centerX;
    public float centerY;
    public final int channelId;
    public String clusterID;
    public String commentContent;
    public final String commentId;
    public final String commentMsg;
    public final int commentRelationTag;
    public final int commentSelf;
    public ArrayList<TextExtraStruct> commentTextExtraList;
    public final UrlModel coverImage;
    public boolean deleted;
    public final Emoji emoji;
    public int endTime;
    public final String enterMethod;
    public String fakeId;
    public final int followStatus;
    public final int followerStatus;
    public final boolean publishInCommentPanel;
    public List<ReplyAuthorInfo> questionReplyAuthorList;
    public final String replyAwemeId;
    public final int replyAwemeVersion;
    public int replyCommentType;
    public final String replyId;
    public int replyToCommentSource;
    public final String replyToReplyId;
    public final int retainCommentSticker;
    public float rotate;
    public float scale;
    public final String secUserId;
    public int startTime;
    public final String title;
    public int totalReplyCount;
    public float translationX;
    public float translationY;
    public final int type;
    public final UrlModel userAvatar;
    public final String userId;
    public final String userName;
    public float x;
    public float y;

    public static final class Companion {
    }

    public final CommentVideoModel copy(String str, String str2, UrlModel urlModel, String str3, String str4, String str5, String str6, String str7, int i, String str8, Emoji emoji, int i2, int i3, int i4, int i5, int i6, int i7, String str9, UrlModel urlModel2, Integer num, boolean z, String str10, String str11, int i8, String str12, ArrayList<TextExtraStruct> arrayList, List<ReplyAuthorInfo> list, int i9, int i10, String str13) {
        return new CommentVideoModel(str, str2, urlModel, str3, str4, str5, str6, str7, i, str8, emoji, i2, i3, i4, i5, i6, i7, str9, urlModel2, num, z, str10, str11, i8, str12, arrayList, list, i9, i10, str13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentVideoModel)) {
            return false;
        }
        CommentVideoModel commentVideoModel = (CommentVideoModel) obj;
        return Intrinsics.areEqual(this.userId, commentVideoModel.userId) && Intrinsics.areEqual(this.userName, commentVideoModel.userName) && Intrinsics.areEqual(this.userAvatar, commentVideoModel.userAvatar) && Intrinsics.areEqual(this.commentMsg, commentVideoModel.commentMsg) && Intrinsics.areEqual(this.commentId, commentVideoModel.commentId) && Intrinsics.areEqual(this.awemeId, commentVideoModel.awemeId) && Intrinsics.areEqual(this.replyId, commentVideoModel.replyId) && Intrinsics.areEqual(this.replyToReplyId, commentVideoModel.replyToReplyId) && this.channelId == commentVideoModel.channelId && Intrinsics.areEqual(this.enterMethod, commentVideoModel.enterMethod) && Intrinsics.areEqual(this.emoji, commentVideoModel.emoji) && this.commentRelationTag == commentVideoModel.commentRelationTag && this.commentSelf == commentVideoModel.commentSelf && this.retainCommentSticker == commentVideoModel.retainCommentSticker && this.followStatus == commentVideoModel.followStatus && this.followerStatus == commentVideoModel.followerStatus && this.type == commentVideoModel.type && Intrinsics.areEqual(this.title, commentVideoModel.title) && Intrinsics.areEqual(this.coverImage, commentVideoModel.coverImage) && Intrinsics.areEqual(this.awemeType, commentVideoModel.awemeType) && this.publishInCommentPanel == commentVideoModel.publishInCommentPanel && Intrinsics.areEqual(this.replyAwemeId, commentVideoModel.replyAwemeId) && Intrinsics.areEqual(this.secUserId, commentVideoModel.secUserId) && this.replyAwemeVersion == commentVideoModel.replyAwemeVersion && Intrinsics.areEqual(this.commentContent, commentVideoModel.commentContent) && Intrinsics.areEqual(this.commentTextExtraList, commentVideoModel.commentTextExtraList) && Intrinsics.areEqual(this.questionReplyAuthorList, commentVideoModel.questionReplyAuthorList) && this.totalReplyCount == commentVideoModel.totalReplyCount && this.replyToCommentSource == commentVideoModel.replyToCommentSource && Intrinsics.areEqual(this.clusterID, commentVideoModel.clusterID);
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.userAvatar;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str3 = this.commentMsg;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.commentId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.awemeId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.replyId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.replyToReplyId;
        int iHashCode8 = (((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.channelId) * 31;
        String str8 = this.enterMethod;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Emoji emoji = this.emoji;
        int iHashCode10 = (((((((((((((iHashCode9 + (emoji == null ? 0 : emoji.hashCode())) * 31) + this.commentRelationTag) * 31) + this.commentSelf) * 31) + this.retainCommentSticker) * 31) + this.followStatus) * 31) + this.followerStatus) * 31) + this.type) * 31;
        String str9 = this.title;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        UrlModel urlModel2 = this.coverImage;
        int iHashCode12 = (iHashCode11 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        Integer num = this.awemeType;
        int iHashCode13 = (((iHashCode12 + (num == null ? 0 : num.hashCode())) * 31) + (this.publishInCommentPanel ? 1231 : 1237)) * 31;
        String str10 = this.replyAwemeId;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.secUserId;
        int iHashCode15 = (((iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31) + this.replyAwemeVersion) * 31;
        String str12 = this.commentContent;
        int iHashCode16 = (iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31;
        ArrayList<TextExtraStruct> arrayList = this.commentTextExtraList;
        int iHashCode17 = (iHashCode16 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        List<ReplyAuthorInfo> list = this.questionReplyAuthorList;
        int iHashCode18 = (((((iHashCode17 + (list == null ? 0 : list.hashCode())) * 31) + this.totalReplyCount) * 31) + this.replyToCommentSource) * 31;
        String str13 = this.clusterID;
        return iHashCode18 + (str13 != null ? str13.hashCode() : 0);
    }

    public String toString() {
        return "CommentVideoModel(userId=" + this.userId + ", userName=" + this.userName + ", userAvatar=" + this.userAvatar + ", commentMsg=" + this.commentMsg + ", commentId=" + this.commentId + ", awemeId=" + this.awemeId + ", replyId=" + this.replyId + ", replyToReplyId=" + this.replyToReplyId + ", channelId=" + this.channelId + ", enterMethod=" + this.enterMethod + ", emoji=" + this.emoji + ", commentRelationTag=" + this.commentRelationTag + ", commentSelf=" + this.commentSelf + ", retainCommentSticker=" + this.retainCommentSticker + ", followStatus=" + this.followStatus + ", followerStatus=" + this.followerStatus + ", type=" + this.type + ", title=" + this.title + ", coverImage=" + this.coverImage + ", awemeType=" + this.awemeType + ", publishInCommentPanel=" + this.publishInCommentPanel + ", replyAwemeId=" + this.replyAwemeId + ", secUserId=" + this.secUserId + ", replyAwemeVersion=" + this.replyAwemeVersion + ", commentContent=" + this.commentContent + ", commentTextExtraList=" + this.commentTextExtraList + ", questionReplyAuthorList=" + this.questionReplyAuthorList + ", totalReplyCount=" + this.totalReplyCount + ", replyToCommentSource=" + this.replyToCommentSource + ", clusterID=" + this.clusterID + ')';
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final Integer getAwemeType() {
        return this.awemeType;
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    public final int getChannelId() {
        return this.channelId;
    }

    public final String getClusterID() {
        return this.clusterID;
    }

    public final String getCommentContent() {
        return this.commentContent;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getCommentMsg() {
        return this.commentMsg;
    }

    public final int getCommentRelationTag() {
        return this.commentRelationTag;
    }

    public final int getCommentSelf() {
        return this.commentSelf;
    }

    public final ArrayList<TextExtraStruct> getCommentTextExtraList() {
        return this.commentTextExtraList;
    }

    public final UrlModel getCoverImage() {
        return this.coverImage;
    }

    public final boolean getDeleted() {
        return this.deleted;
    }

    public final Emoji getEmoji() {
        return this.emoji;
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

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final int getFollowerStatus() {
        return this.followerStatus;
    }

    public final boolean getPublishInCommentPanel() {
        return this.publishInCommentPanel;
    }

    public final List<ReplyAuthorInfo> getQuestionReplyAuthorList() {
        return this.questionReplyAuthorList;
    }

    public final String getReplyAwemeId() {
        return this.replyAwemeId;
    }

    public final int getReplyAwemeVersion() {
        return this.replyAwemeVersion;
    }

    public final int getReplyCommentType() {
        return this.replyCommentType;
    }

    public final String getReplyId() {
        return this.replyId;
    }

    public final int getReplyToCommentSource() {
        return this.replyToCommentSource;
    }

    public final String getReplyToReplyId() {
        return this.replyToReplyId;
    }

    public final int getRetainCommentSticker() {
        return this.retainCommentSticker;
    }

    public final float getRotate() {
        return this.rotate;
    }

    public final float getScale() {
        return this.scale;
    }

    public final String getSecUserId() {
        return this.secUserId;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTotalReplyCount() {
        return this.totalReplyCount;
    }

    public final float getTranslationX() {
        return this.translationX;
    }

    public final float getTranslationY() {
        return this.translationY;
    }

    public final int getType() {
        return this.type;
    }

    public final UrlModel getUserAvatar() {
        return this.userAvatar;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final int getStickerTypeForMob() {
        int i = this.type;
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public final boolean hasTimeData() {
        if (this.endTime != 0) {
            return true;
        }
        return false;
    }

    public final boolean isCommentVideoNewType() {
        int i = this.type;
        if (i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final boolean isQuestionType() {
        int i = this.type;
        if (i != 6 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final boolean isVideoReply() {
        int i = this.type;
        if (i == 1 || i == 4) {
            return true;
        }
        return false;
    }

    public final String getRelationToReply() {
        int i = this.followStatus;
        if (i == 0 && this.followerStatus == 1) {
            return "3";
        }
        return String.valueOf(i);
    }

    public final boolean hasPositionData() {
        if (this.x != -1.0f && this.y != -1.0f) {
            return true;
        }
        return false;
    }

    public final boolean isCommentType() {
        int i = this.type;
        if (i != 0 && i != 2 && i != 3 && i != 6 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public CommentVideoModel() {
        this("", "", null, "", "", "", "", "", 0, "", null, 0, 0, 1, 0, 0, 0, null, null, 0, false, "", "", 0, null, null, null, -1, 0, null);
    }

    public final void setCenterX(float f) {
        this.centerX = f;
    }

    public final void setCenterY(float f) {
        this.centerY = f;
    }

    public final void setClusterID(String str) {
        this.clusterID = str;
    }

    public final void setCommentContent(String str) {
        this.commentContent = str;
    }

    public final void setCommentTextExtraList(ArrayList<TextExtraStruct> arrayList) {
        this.commentTextExtraList = arrayList;
    }

    public final void setDeleted(boolean z) {
        this.deleted = z;
    }

    public final void setEndTime(int i) {
        this.endTime = i;
    }

    public final void setQuestionReplyAuthorList(List<ReplyAuthorInfo> list) {
        this.questionReplyAuthorList = list;
    }

    public final void setReplyCommentType(int i) {
        this.replyCommentType = i;
    }

    public final void setReplyToCommentSource(int i) {
        this.replyToCommentSource = i;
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

    public final void setTotalReplyCount(int i) {
        this.totalReplyCount = i;
    }

    public final void setTranslationX(float f) {
        this.translationX = f;
    }

    public final void setTranslationY(float f) {
        this.translationY = f;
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

    public final boolean isVisibleWhen(long j) {
        if (hasTimeData()) {
            int i = this.startTime;
            if (j > this.endTime || i > j) {
                return false;
            }
        }
        return true;
    }

    public CommentVideoModel(String str, String str2, UrlModel urlModel, String str3, String str4, String str5, String str6, String str7, int i, String str8, Emoji emoji, int i2, int i3, int i4, int i5, int i6, int i7, String str9, UrlModel urlModel2, Integer num, boolean z, String str10, String str11, int i8, String str12, ArrayList<TextExtraStruct> arrayList, List<ReplyAuthorInfo> list, int i9, int i10, String str13) {
        this.userId = str;
        this.userName = str2;
        this.userAvatar = urlModel;
        this.commentMsg = str3;
        this.commentId = str4;
        this.awemeId = str5;
        this.replyId = str6;
        this.replyToReplyId = str7;
        this.channelId = i;
        this.enterMethod = str8;
        this.emoji = emoji;
        this.commentRelationTag = i2;
        this.commentSelf = i3;
        this.retainCommentSticker = i4;
        this.followStatus = i5;
        this.followerStatus = i6;
        this.type = i7;
        this.title = str9;
        this.coverImage = urlModel2;
        this.awemeType = num;
        this.publishInCommentPanel = z;
        this.replyAwemeId = str10;
        this.secUserId = str11;
        this.replyAwemeVersion = i8;
        this.commentContent = str12;
        this.commentTextExtraList = arrayList;
        this.questionReplyAuthorList = list;
        this.totalReplyCount = i9;
        this.replyToCommentSource = i10;
        this.clusterID = str13;
        this.scale = 1.0f;
        this.x = -1.0f;
        this.y = -1.0f;
        this.centerY = 0.18f;
        this.fakeId = "";
    }
}
