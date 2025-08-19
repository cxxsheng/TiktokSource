package com.ss.android.ugc.aweme.im.sdk.group;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes31.dex */
public final class FetchGroupListResult implements Serializable {
    public transient IMError a;
    public boolean hasMore;
    public List<Conversation> result;
    public long nextCursor = -1;
    public int status = -1;

    public final IMError getError() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final long getNextCursor() {
        return this.nextCursor;
    }

    public final List<Conversation> getResult() {
        return this.result;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setError(IMError iMError) {
        this.a = iMError;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setNextCursor(long j) {
        this.nextCursor = j;
    }

    public final void setResult(List<Conversation> list) {
        this.result = list;
    }

    public final void setStatus(int i) {
        this.status = i;
    }
}
