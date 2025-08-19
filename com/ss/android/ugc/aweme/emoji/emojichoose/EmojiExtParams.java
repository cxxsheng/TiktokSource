package com.ss.android.ugc.aweme.emoji.emojichoose;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EmojiExtParams implements Serializable {
    public Long convShortId;
    public String groupType;
    public Boolean isFollowEachOther;
    public Boolean isGroupChat;
    public boolean isVirtualAi;
    public Long toUserId;
    public String enterFrom = "";
    public String enterMethod = "";
    public String awemeId = "";
    public String commentId = "";
    public String groupId = "";
    public String searchParams = "";
    public String fromPage = "";
    public String convId = "";
    public String forceLandingTypeKey = "";

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getConvId() {
        return this.convId;
    }

    public final Long getConvShortId() {
        return this.convShortId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getForceLandingTypeKey() {
        return this.forceLandingTypeKey;
    }

    public final String getFromPage() {
        return this.fromPage;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final Long getToUserId() {
        return this.toUserId;
    }

    public final Boolean isFollowEachOther() {
        return this.isFollowEachOther;
    }

    public final Boolean isGroupChat() {
        return this.isGroupChat;
    }

    public final boolean isVirtualAi() {
        return this.isVirtualAi;
    }

    public final String getChatType() {
        if (this.isVirtualAi) {
            return "ai_role";
        }
        Boolean bool = this.isGroupChat;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return "group";
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return "private";
        }
        return "";
    }

    public final void setConvShortId(Long l) {
        this.convShortId = l;
    }

    public final void setFollowEachOther(Boolean bool) {
        this.isFollowEachOther = bool;
    }

    public final void setGroupChat(Boolean bool) {
        this.isGroupChat = bool;
    }

    public final void setGroupType(String str) {
        this.groupType = str;
    }

    public final void setToUserId(Long l) {
        this.toUserId = l;
    }

    public final void setVirtualAi(boolean z) {
        this.isVirtualAi = z;
    }

    public final void setAwemeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.awemeId = str;
    }

    public final void setCommentId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.commentId = str;
    }

    public final void setConvId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.convId = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setForceLandingTypeKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.forceLandingTypeKey = str;
    }

    public final void setFromPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fromPage = str;
    }

    public final void setGroupId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupId = str;
    }

    public final void setSearchParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchParams = str;
    }
}
