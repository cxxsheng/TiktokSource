package com.ss.ugc.live.sdk.message.data;

import com.ss.ugc.live.sdk.message.interfaces.OnHistoryMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class HistoryMessageFetchRequest {
    public final HistoryMessageFetchParams historyMessageFetchParams;
    public final OnHistoryMessageListener historyMessageListener;

    public final HistoryMessageFetchParams getHistoryMessageFetchParams() {
        return this.historyMessageFetchParams;
    }

    public final OnHistoryMessageListener getHistoryMessageListener() {
        return this.historyMessageListener;
    }

    public HistoryMessageFetchRequest(HistoryMessageFetchParams historyMessageFetchParams, OnHistoryMessageListener historyMessageListener) {
        Intrinsics.checkNotNullParameter(historyMessageFetchParams, "historyMessageFetchParams");
        Intrinsics.checkNotNullParameter(historyMessageListener, "historyMessageListener");
        this.historyMessageFetchParams = historyMessageFetchParams;
        this.historyMessageListener = historyMessageListener;
    }
}
