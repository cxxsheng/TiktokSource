package com.bytedance.im.core.mi;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationBaseInfo;
import java.util.List;

/* loaded from: classes37.dex */
public interface IIMSdkHandlerService {
    void sendPullConversationInfoListRequest(int i, List<? extends ConversationBaseInfo> list, IRequestListener<List<Conversation>> iRequestListener);
}
