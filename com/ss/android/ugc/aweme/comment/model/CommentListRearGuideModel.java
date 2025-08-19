package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListRearGuideModel {
    public final String authorId;
    public final String awemeId;
    public final String challengeId;
    public final List<String> challengeIds;
    public final String challengeName;
    public final List<String> challengeNames;
    public final CommentRoot<?> commentRoot;
    public final String enterMethod;
    public final String entryTitle;
    public final String eventType;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentListRearGuideModel)) {
            return false;
        }
        CommentListRearGuideModel commentListRearGuideModel = (CommentListRearGuideModel) obj;
        return Intrinsics.areEqual(this.entryTitle, commentListRearGuideModel.entryTitle) && Intrinsics.areEqual(this.eventType, commentListRearGuideModel.eventType) && Intrinsics.areEqual(this.enterMethod, commentListRearGuideModel.enterMethod) && Intrinsics.areEqual(this.commentRoot, commentListRearGuideModel.commentRoot) && Intrinsics.areEqual(this.awemeId, commentListRearGuideModel.awemeId) && Intrinsics.areEqual(this.authorId, commentListRearGuideModel.authorId) && Intrinsics.areEqual(this.challengeId, commentListRearGuideModel.challengeId) && Intrinsics.areEqual(this.challengeName, commentListRearGuideModel.challengeName) && Intrinsics.areEqual(this.challengeIds, commentListRearGuideModel.challengeIds) && Intrinsics.areEqual(this.challengeNames, commentListRearGuideModel.challengeNames);
    }

    public final int hashCode() {
        int iHashCode = this.entryTitle.hashCode() * 31;
        String str = this.eventType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.enterMethod;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CommentRoot<?> commentRoot = this.commentRoot;
        int iHashCode4 = (iHashCode3 + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        String str3 = this.awemeId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.authorId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.challengeId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.challengeName;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<String> list = this.challengeIds;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.challengeNames;
        return iHashCode9 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentListRearGuideModel(entryTitle=");
        sb.append(this.entryTitle);
        sb.append(", eventType=");
        sb.append(this.eventType);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", commentRoot=");
        sb.append(this.commentRoot);
        sb.append(", awemeId=");
        sb.append(this.awemeId);
        sb.append(", authorId=");
        sb.append(this.authorId);
        sb.append(", challengeId=");
        sb.append(this.challengeId);
        sb.append(", challengeName=");
        sb.append(this.challengeName);
        sb.append(", challengeIds=");
        sb.append(this.challengeIds);
        sb.append(", challengeNames=");
        sb.append(this.challengeNames);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
