package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardsend;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FlamePetSynopsisCardSendState extends BaseFlamePetSynopsisCardState {
    public final FlamePetSynopsisContent content;
    public final Message msg;

    public final FlamePetSynopsisCardSendState copy(FlamePetSynopsisContent flamePetSynopsisContent, Message message) {
        return new FlamePetSynopsisCardSendState(flamePetSynopsisContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlamePetSynopsisCardSendState)) {
            return false;
        }
        FlamePetSynopsisCardSendState flamePetSynopsisCardSendState = (FlamePetSynopsisCardSendState) obj;
        return Intrinsics.areEqual(this.content, flamePetSynopsisCardSendState.content) && Intrinsics.areEqual(this.msg, flamePetSynopsisCardSendState.msg);
    }

    public int hashCode() {
        FlamePetSynopsisContent flamePetSynopsisContent = this.content;
        int iHashCode = (flamePetSynopsisContent == null ? 0 : flamePetSynopsisContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlamePetSynopsisCardSendState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardState
    public FlamePetSynopsisContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardState
    public Message getMsg() {
        return this.msg;
    }

    public FlamePetSynopsisCardSendState() {
        this(null, null);
    }

    public FlamePetSynopsisCardSendState(FlamePetSynopsisContent flamePetSynopsisContent, Message message) {
        super(flamePetSynopsisContent, message);
        this.content = flamePetSynopsisContent;
        this.msg = message;
    }
}
