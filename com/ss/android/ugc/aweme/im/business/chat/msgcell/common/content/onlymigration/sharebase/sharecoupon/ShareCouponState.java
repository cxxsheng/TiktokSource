package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharecoupon;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCouponContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareCouponState extends ShareBaseCellState {
    public final ShareCouponContent content;
    public final Message msg;
    public final SessionInfo sessionInfo;

    public final ShareCouponState copy(Message message, ShareCouponContent shareCouponContent, SessionInfo sessionInfo) {
        return new ShareCouponState(message, shareCouponContent, sessionInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareCouponState)) {
            return false;
        }
        ShareCouponState shareCouponState = (ShareCouponState) obj;
        return Intrinsics.areEqual(this.msg, shareCouponState.msg) && Intrinsics.areEqual(this.content, shareCouponState.content) && Intrinsics.areEqual(this.sessionInfo, shareCouponState.sessionInfo);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        ShareCouponContent shareCouponContent = this.content;
        int iHashCode2 = (iHashCode + (shareCouponContent == null ? 0 : shareCouponContent.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        return iHashCode2 + (sessionInfo != null ? sessionInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCouponState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareCouponContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState
    public Message getMsg() {
        return this.msg;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public ShareCouponState() {
        this(null, null, null);
    }

    public ShareCouponState(Message message, ShareCouponContent shareCouponContent, SessionInfo sessionInfo) {
        super(message);
        this.msg = message;
        this.content = shareCouponContent;
        this.sessionInfo = sessionInfo;
    }
}
