package com.ss.ugc.live.sdk.message.interfaces;

import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.List;

/* loaded from: classes44.dex */
public interface OnHistoryMessageListener {
    void onFetchHistoryMessageFailed(Throwable th);

    void onFetchHistoryMessageSuccess(List<? extends IMessage> list, boolean z);
}
