package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.poirank;

import X.C1746200vQt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiRankContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PoiRankState extends ShareBaseCellState {
    public final SharePoiRankContent content;
    public final Message msg;
    public final C1746200vQt prePictureData;
    public final SessionInfo sessionInfo;

    public final PoiRankState copy(Message message, SharePoiRankContent sharePoiRankContent, SessionInfo sessionInfo, C1746200vQt c1746200vQt) {
        return new PoiRankState(message, sharePoiRankContent, sessionInfo, c1746200vQt);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiRankState)) {
            return false;
        }
        PoiRankState poiRankState = (PoiRankState) obj;
        return Intrinsics.areEqual(this.msg, poiRankState.msg) && Intrinsics.areEqual(this.content, poiRankState.content) && Intrinsics.areEqual(this.sessionInfo, poiRankState.sessionInfo) && Intrinsics.areEqual(this.prePictureData, poiRankState.prePictureData);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        SharePoiRankContent sharePoiRankContent = this.content;
        int iHashCode2 = (iHashCode + (sharePoiRankContent == null ? 0 : sharePoiRankContent.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode3 = (iHashCode2 + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        C1746200vQt c1746200vQt = this.prePictureData;
        return iHashCode3 + (c1746200vQt != null ? c1746200vQt.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRankState(msg=");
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

    public final SharePoiRankContent getContent() {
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

    public PoiRankState() {
        this(null, null, null, null);
    }

    public PoiRankState(Message message, SharePoiRankContent sharePoiRankContent, SessionInfo sessionInfo, C1746200vQt c1746200vQt) {
        super(message);
        this.msg = message;
        this.content = sharePoiRankContent;
        this.sessionInfo = sessionInfo;
        this.prePictureData = c1746200vQt;
    }
}
