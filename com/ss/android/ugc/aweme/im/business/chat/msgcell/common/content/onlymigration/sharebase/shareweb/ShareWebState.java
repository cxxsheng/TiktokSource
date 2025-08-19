package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareweb;

import X.C1746200vQt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareWebState extends ShareBaseCellState {
    public final ShareWebContent content;
    public final C1746200vQt imagePrePictureData;
    public final Message msg;
    public final SessionInfo sessionInfo;
    public final C1746200vQt urlPrePictureData;

    public final ShareWebState copy(Message message, ShareWebContent shareWebContent, SessionInfo sessionInfo, C1746200vQt c1746200vQt, C1746200vQt c1746200vQt2) {
        return new ShareWebState(message, shareWebContent, sessionInfo, c1746200vQt, c1746200vQt2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareWebState)) {
            return false;
        }
        ShareWebState shareWebState = (ShareWebState) obj;
        return Intrinsics.areEqual(this.msg, shareWebState.msg) && Intrinsics.areEqual(this.content, shareWebState.content) && Intrinsics.areEqual(this.sessionInfo, shareWebState.sessionInfo) && Intrinsics.areEqual(this.urlPrePictureData, shareWebState.urlPrePictureData) && Intrinsics.areEqual(this.imagePrePictureData, shareWebState.imagePrePictureData);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        ShareWebContent shareWebContent = this.content;
        int iHashCode2 = (iHashCode + (shareWebContent == null ? 0 : shareWebContent.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode3 = (iHashCode2 + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        C1746200vQt c1746200vQt = this.urlPrePictureData;
        int iHashCode4 = (iHashCode3 + (c1746200vQt == null ? 0 : c1746200vQt.hashCode())) * 31;
        C1746200vQt c1746200vQt2 = this.imagePrePictureData;
        return iHashCode4 + (c1746200vQt2 != null ? c1746200vQt2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareWebState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", urlPrePictureData=");
        sb.append(this.urlPrePictureData);
        sb.append(", imagePrePictureData=");
        sb.append(this.imagePrePictureData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareWebContent getContent() {
        return this.content;
    }

    public final C1746200vQt getImagePrePictureData() {
        return this.imagePrePictureData;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState
    public Message getMsg() {
        return this.msg;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final C1746200vQt getUrlPrePictureData() {
        return this.urlPrePictureData;
    }

    public ShareWebState() {
        this(null, null, null, null, null);
    }

    public ShareWebState(Message message, ShareWebContent shareWebContent, SessionInfo sessionInfo, C1746200vQt c1746200vQt, C1746200vQt c1746200vQt2) {
        super(message);
        this.msg = message;
        this.content = shareWebContent;
        this.sessionInfo = sessionInfo;
        this.urlPrePictureData = c1746200vQt;
        this.imagePrePictureData = c1746200vQt2;
    }
}
