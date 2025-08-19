package com.bytedance.im.core.repair.handler;

import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;

/* loaded from: classes37.dex */
public class CheckConversationMsgHandler extends IMBaseHandler {
    public long d;
    public long e;
    public final boolean f;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.READ, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (useHandlerExecutor(67108864)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_messages_checkinfo_in_conversation_body != null) {
            return true;
        }
        return false;
    }

    public CheckConversationMsgHandler(IMSdkContext iMSdkContext, boolean z) {
        super(IMCMD.GET_MESSAGES_CHECKINFO_IN_CONVERSATION.getValue(), iMSdkContext);
        this.f = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f7  */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(com.bytedance.im.core.internal.queue.RequestItem r26, java.lang.Runnable r27) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.repair.handler.CheckConversationMsgHandler.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }
}
