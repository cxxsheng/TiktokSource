package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CommentSelfPublishModel implements Serializable {
    public final String awemeId;
    public final String commentMsg;
    public final String secUserId;
    public final int type;
    public final String userId;

    public final CommentSelfPublishModel copy(String str, String str2, String str3, String str4, int i) {
        return new CommentSelfPublishModel(str, str2, str3, str4, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentSelfPublishModel)) {
            return false;
        }
        CommentSelfPublishModel commentSelfPublishModel = (CommentSelfPublishModel) obj;
        return Intrinsics.areEqual(this.userId, commentSelfPublishModel.userId) && Intrinsics.areEqual(this.secUserId, commentSelfPublishModel.secUserId) && Intrinsics.areEqual(this.awemeId, commentSelfPublishModel.awemeId) && Intrinsics.areEqual(this.commentMsg, commentSelfPublishModel.commentMsg) && this.type == commentSelfPublishModel.type;
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secUserId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.awemeId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.commentMsg;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentSelfPublishModel(userId=");
        sb.append(this.userId);
        sb.append(", secUserId=");
        sb.append(this.secUserId);
        sb.append(", awemeId=");
        sb.append(this.awemeId);
        sb.append(", commentMsg=");
        sb.append(this.commentMsg);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getCommentMsg() {
        return this.commentMsg;
    }

    public final String getSecUserId() {
        return this.secUserId;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUserId() {
        return this.userId;
    }

    public CommentSelfPublishModel() {
        this("", "", "", "", 0);
    }

    public CommentSelfPublishModel(String str, String str2, String str3, String str4, int i) {
        this.userId = str;
        this.secUserId = str2;
        this.awemeId = str3;
        this.commentMsg = str4;
        this.type = i;
    }
}
