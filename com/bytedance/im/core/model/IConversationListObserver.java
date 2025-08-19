package com.bytedance.im.core.model;

import com.bytedance.im.core.model.metrics.TraceLog;
import java.util.List;

/* loaded from: classes37.dex */
public interface IConversationListObserver extends IConversationObserver {

    /* renamed from: com.bytedance.im.core.model.IConversationListObserver$-CC, reason: invalid class name */
    /* loaded from: classes29.dex */
    public final /* synthetic */ class CC {
        public static void $default$onUpdateConversation2(IConversationListObserver iConversationListObserver, UpdateConversationInfo updateConversationInfo) {
        }
    }

    void onQueryConversationPage(List<Conversation> list, boolean z, long j, String str, TraceLog traceLog);

    void onUpdateConversation2(UpdateConversationInfo updateConversationInfo);
}
