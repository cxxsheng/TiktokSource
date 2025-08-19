package com.bytedance.im.core.client.mi;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.PreAsyncInfo;
import com.bytedance.im.core.model.metrics.TraceLog;

/* loaded from: classes37.dex */
public interface IBeanCreateService {
    Conversation createConversation();

    Message.Builder createMessageBuilder();

    PreAsyncInfo.Builder createPreAsyncInfoBuilder();

    TraceLog createTraceLog();

    Message deserializeMessage(String str);
}
