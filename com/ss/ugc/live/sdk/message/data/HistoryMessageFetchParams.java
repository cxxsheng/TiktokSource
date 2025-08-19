package com.ss.ugc.live.sdk.message.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes27.dex */
public final class HistoryMessageFetchParams {
    public static final Companion Companion = new Companion();
    public final int fetchMessageCount;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.fetchMessageCount)};
    }

    public final HistoryMessageFetchParams copy(int i) {
        return new HistoryMessageFetchParams(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HistoryMessageFetchParams) {
            return CheckNpe.checkEqual(((HistoryMessageFetchParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HistoryMessageFetchParams:%s", getObjects());
    }

    public final int getFetchMessageCount() {
        return this.fetchMessageCount;
    }

    public static final class Companion {
        public final HistoryMessageFetchParams loadMore() {
            return new HistoryMessageFetchParams(-1);
        }
    }

    public HistoryMessageFetchParams(int i) {
        this.fetchMessageCount = i;
    }
}
