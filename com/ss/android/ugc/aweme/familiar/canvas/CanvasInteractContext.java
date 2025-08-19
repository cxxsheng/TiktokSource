package com.ss.android.ugc.aweme.familiar.canvas;

import O.O;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CanvasInteractContext implements Serializable {
    public final String awemeId;
    public final String commentContent;
    public final String commentId;
    public final String commentUserId;
    public final String commentUserNickname;
    public final String commentUserNicknameForConsume;
    public final String commentUserSecId;
    public final String imageIndex;
    public final String secAuthorId;
    public final String userId;
    public final String username;

    public final CanvasInteractContext copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        return new CanvasInteractContext(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CanvasInteractContext)) {
            return false;
        }
        CanvasInteractContext canvasInteractContext = (CanvasInteractContext) obj;
        return Intrinsics.areEqual(this.awemeId, canvasInteractContext.awemeId) && Intrinsics.areEqual(this.userId, canvasInteractContext.userId) && Intrinsics.areEqual(this.username, canvasInteractContext.username) && Intrinsics.areEqual(this.secAuthorId, canvasInteractContext.secAuthorId) && Intrinsics.areEqual(this.commentUserId, canvasInteractContext.commentUserId) && Intrinsics.areEqual(this.commentUserSecId, canvasInteractContext.commentUserSecId) && Intrinsics.areEqual(this.commentUserNickname, canvasInteractContext.commentUserNickname) && Intrinsics.areEqual(this.commentUserNicknameForConsume, canvasInteractContext.commentUserNicknameForConsume) && Intrinsics.areEqual(this.commentContent, canvasInteractContext.commentContent) && Intrinsics.areEqual(this.commentId, canvasInteractContext.commentId) && Intrinsics.areEqual(this.imageIndex, canvasInteractContext.imageIndex);
    }

    public int hashCode() {
        String str = this.awemeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.username;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secAuthorId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.commentUserId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.commentUserSecId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.commentUserNickname;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.commentUserNicknameForConsume;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.commentContent;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.commentId;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.imageIndex;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return O.C("CanvasInteractContext(awemeId=", this.awemeId, ", userId=", this.userId, ", username=", this.username, ", secAuthorId=", this.secAuthorId, ", commentUserId=", this.commentUserId, ", commentUserSecId=", this.commentUserSecId, ", commentUserNickname=", this.commentUserNickname, ", commentUserNicknameForConsume=", this.commentUserNicknameForConsume, ", commentContent=", this.commentContent, ", commentId=", this.commentId, ", imageIndex=", this.imageIndex, ')');
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getCommentContent() {
        return this.commentContent;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getCommentUserId() {
        return this.commentUserId;
    }

    public final String getCommentUserNickname() {
        return this.commentUserNickname;
    }

    public final String getCommentUserNicknameForConsume() {
        return this.commentUserNicknameForConsume;
    }

    public final String getCommentUserSecId() {
        return this.commentUserSecId;
    }

    public final String getImageIndex() {
        return this.imageIndex;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUsername() {
        return this.username;
    }

    public CanvasInteractContext(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.awemeId = str;
        this.userId = str2;
        this.username = str3;
        this.secAuthorId = str4;
        this.commentUserId = str5;
        this.commentUserSecId = str6;
        this.commentUserNickname = str7;
        this.commentUserNicknameForConsume = str8;
        this.commentContent = str9;
        this.commentId = str10;
        this.imageIndex = str11;
    }
}
