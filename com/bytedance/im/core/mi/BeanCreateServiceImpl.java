package com.bytedance.im.core.mi;

import com.bytedance.im.core.client.mi.IBeanCreateService;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.PreAsyncInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BeanCreateServiceImpl extends MultiInstanceBaseObject implements IBeanCreateService {
    @Override // com.bytedance.im.core.client.mi.IBeanCreateService
    public final Conversation createConversation() {
        return new Conversation(getModuleDepend());
    }

    @Override // com.bytedance.im.core.client.mi.IBeanCreateService
    public final Message.Builder createMessageBuilder() {
        return new Message.Builder(getModuleDepend());
    }

    @Override // com.bytedance.im.core.client.mi.IBeanCreateService
    public final PreAsyncInfo.Builder createPreAsyncInfoBuilder() {
        return new PreAsyncInfo.Builder(getModuleDepend());
    }

    @Override // com.bytedance.im.core.client.mi.IBeanCreateService
    public final TraceLog createTraceLog() {
        return new TraceLog(System.currentTimeMillis());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeanCreateServiceImpl(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.client.mi.IBeanCreateService
    public final Message deserializeMessage(String str) {
        if (str == null) {
            return new Message(getModuleDepend());
        }
        Message message = (Message) GsonProtectorUtils.fromJson(GsonUtil.getGson(), str, Message.class);
        message.setModuleDepend(getModuleDepend());
        Intrinsics.checkNotNull(message);
        return message;
    }
}
