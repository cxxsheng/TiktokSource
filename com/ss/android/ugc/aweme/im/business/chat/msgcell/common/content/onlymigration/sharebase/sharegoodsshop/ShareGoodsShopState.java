package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharegoodsshop;

import X.C1746200vQt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodWindowV3Content;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareGoodsShopState extends ShareBaseCellState {
    public final ShareGoodWindowV3Content content;
    public final Message msg;
    public final C1746200vQt prePictureData;
    public final SessionInfo sessionInfo;

    public final ShareGoodsShopState copy(Message message, ShareGoodWindowV3Content shareGoodWindowV3Content, SessionInfo sessionInfo, C1746200vQt c1746200vQt) {
        return new ShareGoodsShopState(message, shareGoodWindowV3Content, sessionInfo, c1746200vQt);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareGoodsShopState)) {
            return false;
        }
        ShareGoodsShopState shareGoodsShopState = (ShareGoodsShopState) obj;
        return Intrinsics.areEqual(this.msg, shareGoodsShopState.msg) && Intrinsics.areEqual(this.content, shareGoodsShopState.content) && Intrinsics.areEqual(this.sessionInfo, shareGoodsShopState.sessionInfo) && Intrinsics.areEqual(this.prePictureData, shareGoodsShopState.prePictureData);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        ShareGoodWindowV3Content shareGoodWindowV3Content = this.content;
        int iHashCode2 = (iHashCode + (shareGoodWindowV3Content == null ? 0 : shareGoodWindowV3Content.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode3 = (iHashCode2 + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        C1746200vQt c1746200vQt = this.prePictureData;
        return iHashCode3 + (c1746200vQt != null ? c1746200vQt.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareGoodsShopState(msg=");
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

    public final ShareGoodWindowV3Content getContent() {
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

    public ShareGoodsShopState() {
        this(null, null, null, null);
    }

    public ShareGoodsShopState(Message message, ShareGoodWindowV3Content shareGoodWindowV3Content, SessionInfo sessionInfo, C1746200vQt c1746200vQt) {
        super(message);
        this.msg = message;
        this.content = shareGoodWindowV3Content;
        this.sessionInfo = sessionInfo;
        this.prePictureData = c1746200vQt;
    }
}
