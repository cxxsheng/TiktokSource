package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage;

import X.C05I4;
import X.C1746200vQt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommentPageContentState extends C05I4 {
    public final String comment;
    public final CommentPageReplyContent content;
    public final Boolean isSender;
    public final String jumpUrl;
    public final Message msg;
    public final C1746200vQt preloadPicData;
    public final IMUrlModel yszCover;

    public final CommentPageContentState copy(String str, IMUrlModel iMUrlModel, String str2, Boolean bool, Message message, CommentPageReplyContent commentPageReplyContent, C1746200vQt c1746200vQt) {
        return new CommentPageContentState(str, iMUrlModel, str2, bool, message, commentPageReplyContent, c1746200vQt);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentPageContentState)) {
            return false;
        }
        CommentPageContentState commentPageContentState = (CommentPageContentState) obj;
        return Intrinsics.areEqual(this.comment, commentPageContentState.comment) && Intrinsics.areEqual(this.yszCover, commentPageContentState.yszCover) && Intrinsics.areEqual(this.jumpUrl, commentPageContentState.jumpUrl) && Intrinsics.areEqual(this.isSender, commentPageContentState.isSender) && Intrinsics.areEqual(this.msg, commentPageContentState.msg) && Intrinsics.areEqual(this.content, commentPageContentState.content) && Intrinsics.areEqual(this.preloadPicData, commentPageContentState.preloadPicData);
    }

    public int hashCode() {
        String str = this.comment;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        IMUrlModel iMUrlModel = this.yszCover;
        int iHashCode2 = (iHashCode + (iMUrlModel == null ? 0 : iMUrlModel.hashCode())) * 31;
        String str2 = this.jumpUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isSender;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Message message = this.msg;
        int iHashCode5 = (iHashCode4 + (message == null ? 0 : message.hashCode())) * 31;
        CommentPageReplyContent commentPageReplyContent = this.content;
        int iHashCode6 = (iHashCode5 + (commentPageReplyContent == null ? 0 : commentPageReplyContent.hashCode())) * 31;
        C1746200vQt c1746200vQt = this.preloadPicData;
        return iHashCode6 + (c1746200vQt != null ? c1746200vQt.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPageContentState(comment=");
        sb.append(this.comment);
        sb.append(", yszCover=");
        sb.append(this.yszCover);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", isSender=");
        sb.append(this.isSender);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", preloadPicData=");
        sb.append(this.preloadPicData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getComment() {
        return this.comment;
    }

    public final CommentPageReplyContent getContent() {
        return this.content;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final C1746200vQt getPreloadPicData() {
        return this.preloadPicData;
    }

    public final IMUrlModel getYszCover() {
        return this.yszCover;
    }

    public final Boolean isSender() {
        return this.isSender;
    }

    public CommentPageContentState() {
        this(null, null, null, Boolean.FALSE, null, null, null);
    }

    public CommentPageContentState(String str, IMUrlModel iMUrlModel, String str2, Boolean bool, Message message, CommentPageReplyContent commentPageReplyContent, C1746200vQt c1746200vQt) {
        this.comment = str;
        this.yszCover = iMUrlModel;
        this.jumpUrl = str2;
        this.isSender = bool;
        this.msg = message;
        this.content = commentPageReplyContent;
        this.preloadPicData = c1746200vQt;
    }
}
