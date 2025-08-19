package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardargee;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseflamepetsynopsiscard.BaseFlamePetSynopsisCardState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FlamePetSynopsisCardArgeeState extends BaseFlamePetSynopsisCardState {
    public final FlamePetSynopsisContent content;
    public final Message msg;

    public final FlamePetSynopsisCardArgeeState copy(FlamePetSynopsisContent flamePetSynopsisContent, Message message) {
        return new FlamePetSynopsisCardArgeeState(flamePetSynopsisContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlamePetSynopsisCardArgeeState)) {
            return false;
        }
        FlamePetSynopsisCardArgeeState flamePetSynopsisCardArgeeState = (FlamePetSynopsisCardArgeeState) obj;
        return Intrinsics.areEqual(this.content, flamePetSynopsisCardArgeeState.content) && Intrinsics.areEqual(this.msg, flamePetSynopsisCardArgeeState.msg);
    }

    public int hashCode() {
        FlamePetSynopsisContent flamePetSynopsisContent = this.content;
        int iHashCode = (flamePetSynopsisContent == null ? 0 : flamePetSynopsisContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlamePetSynopsisCardArgeeState(content=");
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

    public FlamePetSynopsisCardArgeeState() {
        this(null, null);
    }

    public FlamePetSynopsisCardArgeeState(FlamePetSynopsisContent flamePetSynopsisContent, Message message) {
        super(flamePetSynopsisContent, message);
        this.content = flamePetSynopsisContent;
        this.msg = message;
    }
}
