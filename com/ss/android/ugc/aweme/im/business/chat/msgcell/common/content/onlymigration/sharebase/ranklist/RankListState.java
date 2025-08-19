package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ranklist;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareRankingListContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RankListState extends ShareBaseCellState {
    public final ShareRankingListContent content;
    public final Message msg;

    public final RankListState copy(Message message, ShareRankingListContent shareRankingListContent) {
        return new RankListState(message, shareRankingListContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RankListState)) {
            return false;
        }
        RankListState rankListState = (RankListState) obj;
        return Intrinsics.areEqual(this.msg, rankListState.msg) && Intrinsics.areEqual(this.content, rankListState.content);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        ShareRankingListContent shareRankingListContent = this.content;
        return iHashCode + (shareRankingListContent != null ? shareRankingListContent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankListState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareRankingListContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState
    public Message getMsg() {
        return this.msg;
    }

    public RankListState() {
        this(null, null);
    }

    public RankListState(Message message, ShareRankingListContent shareRankingListContent) {
        super(message);
        this.msg = message;
        this.content = shareRankingListContent;
    }
}
