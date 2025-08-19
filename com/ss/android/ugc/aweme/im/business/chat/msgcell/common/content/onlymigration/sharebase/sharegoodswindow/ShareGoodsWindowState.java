package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharegoodswindow;

import X.C1746200vQt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodWindowContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareGoodsWindowState extends ShareBaseCellState {
    public final ShareGoodWindowContent content;
    public final Message msg;
    public final C1746200vQt prePictureData;
    public final SessionInfo sessionInfo;

    public final ShareGoodsWindowState copy(Message message, ShareGoodWindowContent shareGoodWindowContent, SessionInfo sessionInfo, C1746200vQt c1746200vQt) {
        return new ShareGoodsWindowState(message, shareGoodWindowContent, sessionInfo, c1746200vQt);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareGoodsWindowState)) {
            return false;
        }
        ShareGoodsWindowState shareGoodsWindowState = (ShareGoodsWindowState) obj;
        return Intrinsics.areEqual(this.msg, shareGoodsWindowState.msg) && Intrinsics.areEqual(this.content, shareGoodsWindowState.content) && Intrinsics.areEqual(this.sessionInfo, shareGoodsWindowState.sessionInfo) && Intrinsics.areEqual(this.prePictureData, shareGoodsWindowState.prePictureData);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        ShareGoodWindowContent shareGoodWindowContent = this.content;
        int iHashCode2 = (iHashCode + (shareGoodWindowContent == null ? 0 : shareGoodWindowContent.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode3 = (iHashCode2 + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        C1746200vQt c1746200vQt = this.prePictureData;
        return iHashCode3 + (c1746200vQt != null ? c1746200vQt.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareGoodsWindowState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", prePictureData=");
        sb.append(this.prePictureData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareGoodWindowContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState
    public Message getMsg() {
        return this.msg;
    }

    public final C1746200vQt getPrePictureData() {
        return this.prePictureData;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public ShareGoodsWindowState() {
        this(null, null, null, null);
    }

    public ShareGoodsWindowState(Message message, ShareGoodWindowContent shareGoodWindowContent, SessionInfo sessionInfo, C1746200vQt c1746200vQt) {
        super(message);
        this.msg = message;
        this.content = shareGoodWindowContent;
        this.sessionInfo = sessionInfo;
        this.prePictureData = c1746200vQt;
    }
}
