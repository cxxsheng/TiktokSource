package com.bytedance.im.core.mi;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.conversation.PullConversationInfoListHandler;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationBaseInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMSdkHandlerServiceImpl implements IIMSdkHandlerService {
    public final IMSdkContext LIZ;

    public IMSdkHandlerServiceImpl(IMSdkContext imSdkContext) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.LIZ = imSdkContext;
    }

    @Override // com.bytedance.im.core.mi.IIMSdkHandlerService
    public final void sendPullConversationInfoListRequest(int i, List<? extends ConversationBaseInfo> list, IRequestListener<List<Conversation>> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        new PullConversationInfoListHandler(this.LIZ, listener).F3(i, list);
    }
}
