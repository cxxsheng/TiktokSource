package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class NoticePushExtra implements Serializable {

    @SerializedName("author_id")
    public final Long anchorId;

    @SerializedName("anchor_type")
    public final Integer anchorType;

    @SerializedName("button_text")
    public final String buttonText;

    @SerializedName("calling_type")
    public final String callingType;

    @SerializedName("level")
    public final Integer commentLevel;

    @SerializedName("comment_permission_status")
    public final Integer commentPermission;

    @SerializedName("function_type")
    public final String functionType;

    @SerializedName("game_id")
    public final String gameId;

    @SerializedName("game_room_id")
    public final String gameRoomId;

    @SerializedName("can_comment")
    public final Boolean isCanComment;

    @SerializedName("is_invite")
    public final Boolean isFeedLiveShareInvite;

    @SerializedName("is_title_highlight_end")
    public Boolean isTitleHighlightEnd = Boolean.FALSE;

    @SerializedName("live_type")
    public final String liveType;

    @SerializedName("parent_id")
    public final String parentCommentId;

    @SerializedName("push_type")
    public final String pushType;

    @SerializedName("request_id")
    public final String requestId;

    @SerializedName("room_id")
    public final Long roomId;

    @SerializedName("anchor_id")
    public final Long roomOwnerId;

    @SerializedName("room_type")
    public final long roomType;

    public final NoticePushExtra copy(Long l, Long l2, Long l3, Integer num, String str, String str2, Integer num2, String str3, Integer num3, Boolean bool, Boolean bool2, long j, String str4, String str5, String str6, String str7, String str8, String str9) {
        return new NoticePushExtra(l, l2, l3, num, str, str2, num2, str3, num3, bool, bool2, j, str4, str5, str6, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoticePushExtra)) {
            return false;
        }
        NoticePushExtra noticePushExtra = (NoticePushExtra) obj;
        return Intrinsics.areEqual(this.roomId, noticePushExtra.roomId) && Intrinsics.areEqual(this.anchorId, noticePushExtra.anchorId) && Intrinsics.areEqual(this.roomOwnerId, noticePushExtra.roomOwnerId) && Intrinsics.areEqual(this.anchorType, noticePushExtra.anchorType) && Intrinsics.areEqual(this.requestId, noticePushExtra.requestId) && Intrinsics.areEqual(this.pushType, noticePushExtra.pushType) && Intrinsics.areEqual(this.commentLevel, noticePushExtra.commentLevel) && Intrinsics.areEqual(this.parentCommentId, noticePushExtra.parentCommentId) && Intrinsics.areEqual(this.commentPermission, noticePushExtra.commentPermission) && Intrinsics.areEqual(this.isCanComment, noticePushExtra.isCanComment) && Intrinsics.areEqual(this.isFeedLiveShareInvite, noticePushExtra.isFeedLiveShareInvite) && this.roomType == noticePushExtra.roomType && Intrinsics.areEqual(this.callingType, noticePushExtra.callingType) && Intrinsics.areEqual(this.buttonText, noticePushExtra.buttonText) && Intrinsics.areEqual(this.liveType, noticePushExtra.liveType) && Intrinsics.areEqual(this.functionType, noticePushExtra.functionType) && Intrinsics.areEqual(this.gameId, noticePushExtra.gameId) && Intrinsics.areEqual(this.gameRoomId, noticePushExtra.gameRoomId);
    }

    public int hashCode() {
        Long l = this.roomId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.anchorId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.roomOwnerId;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.anchorType;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.requestId;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pushType;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.commentLevel;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.parentCommentId;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.commentPermission;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.isCanComment;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isFeedLiveShareInvite;
        int iHashCode11 = bool2 == null ? 0 : bool2.hashCode();
        long j = this.roomType;
        int i = (((iHashCode10 + iHashCode11) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str4 = this.callingType;
        int iHashCode12 = (i + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.buttonText;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.liveType;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.functionType;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.gameId;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.gameRoomId;
        return iHashCode16 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "NoticePushExtra(roomId=" + this.roomId + ", anchorId=" + this.anchorId + ", roomOwnerId=" + this.roomOwnerId + ", anchorType=" + this.anchorType + ", requestId=" + this.requestId + ", pushType=" + this.pushType + ", commentLevel=" + this.commentLevel + ", parentCommentId=" + this.parentCommentId + ", commentPermission=" + this.commentPermission + ", isCanComment=" + this.isCanComment + ", isFeedLiveShareInvite=" + this.isFeedLiveShareInvite + ", roomType=" + this.roomType + ", callingType=" + this.callingType + ", buttonText=" + this.buttonText + ", liveType=" + this.liveType + ", functionType=" + this.functionType + ", gameId=" + this.gameId + ", gameRoomId=" + this.gameRoomId + ')';
    }

    public final Long getAnchorId() {
        return this.anchorId;
    }

    public final Integer getAnchorType() {
        return this.anchorType;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getCallingType() {
        return this.callingType;
    }

    public final Integer getCommentLevel() {
        return this.commentLevel;
    }

    public final Integer getCommentPermission() {
        return this.commentPermission;
    }

    public final String getFunctionType() {
        return this.functionType;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getGameRoomId() {
        return this.gameRoomId;
    }

    public final String getLiveType() {
        return this.liveType;
    }

    public final String getParentCommentId() {
        return this.parentCommentId;
    }

    public final String getPushType() {
        return this.pushType;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public final Long getRoomOwnerId() {
        return this.roomOwnerId;
    }

    public final long getRoomType() {
        return this.roomType;
    }

    public final Boolean isCanComment() {
        return this.isCanComment;
    }

    public final Boolean isFeedLiveShareInvite() {
        return this.isFeedLiveShareInvite;
    }

    public final Boolean isTitleHighlightEnd() {
        return this.isTitleHighlightEnd;
    }

    public final void setTitleHighlightEnd(Boolean bool) {
        this.isTitleHighlightEnd = bool;
    }

    public NoticePushExtra(Long l, Long l2, Long l3, Integer num, String str, String str2, Integer num2, String str3, Integer num3, Boolean bool, Boolean bool2, long j, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.roomId = l;
        this.anchorId = l2;
        this.roomOwnerId = l3;
        this.anchorType = num;
        this.requestId = str;
        this.pushType = str2;
        this.commentLevel = num2;
        this.parentCommentId = str3;
        this.commentPermission = num3;
        this.isCanComment = bool;
        this.isFeedLiveShareInvite = bool2;
        this.roomType = j;
        this.callingType = str4;
        this.buttonText = str5;
        this.liveType = str6;
        this.functionType = str7;
        this.gameId = str8;
        this.gameRoomId = str9;
    }
}
