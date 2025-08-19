package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharegoodnewstyle;

import X.C05I4;
import X.C1746200vQt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareGoodNewStyleState extends C05I4 {
    public final ShareWebContent content;
    public final Message message;
    public final C1746200vQt preLoadPicData;
    public final SessionInfo sessionInfo;

    public final ShareGoodNewStyleState copy(ShareWebContent shareWebContent, Message message, SessionInfo sessionInfo, C1746200vQt c1746200vQt) {
        return new ShareGoodNewStyleState(shareWebContent, message, sessionInfo, c1746200vQt);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareGoodNewStyleState)) {
            return false;
        }
        ShareGoodNewStyleState shareGoodNewStyleState = (ShareGoodNewStyleState) obj;
        return Intrinsics.areEqual(this.content, shareGoodNewStyleState.content) && Intrinsics.areEqual(this.message, shareGoodNewStyleState.message) && Intrinsics.areEqual(this.sessionInfo, shareGoodNewStyleState.sessionInfo) && Intrinsics.areEqual(this.preLoadPicData, shareGoodNewStyleState.preLoadPicData);
    }

    public int hashCode() {
        ShareWebContent shareWebContent = this.content;
        int iHashCode = (shareWebContent == null ? 0 : shareWebContent.hashCode()) * 31;
        Message message = this.message;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode3 = (iHashCode2 + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        C1746200vQt c1746200vQt = this.preLoadPicData;
        return iHashCode3 + (c1746200vQt != null ? c1746200vQt.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareGoodNewStyleState(content=");
        sb.append(this.content);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", preLoadPicData=");
        sb.append(this.preLoadPicData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareWebContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final C1746200vQt getPreLoadPicData() {
        return this.preLoadPicData;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public ShareGoodNewStyleState() {
        this(null, null, null, null);
    }

    public ShareGoodNewStyleState(ShareWebContent shareWebContent, Message message, SessionInfo sessionInfo, C1746200vQt c1746200vQt) {
        this.content = shareWebContent;
        this.message = message;
        this.sessionInfo = sessionInfo;
        this.preLoadPicData = c1746200vQt;
    }
}
