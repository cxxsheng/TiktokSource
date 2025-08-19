package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20357814eT;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NotifyThreadSubscribeStatusCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotifyThreadSubscribeStatusCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0069, code lost:
    
        if ((!getIMConversationDaoDelegate().hasLocalConversation(r3)) != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0024 A[Catch: all -> 0x007d, TryCatch #0 {all -> 0x007d, blocks: (B:4:0x0007, B:5:0x0015, B:7:0x0024, B:8:0x003d, B:10:0x0045, B:12:0x0052, B:13:0x005f), top: B:21:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003d A[Catch: all -> 0x007d, TryCatch #0 {all -> 0x007d, blocks: (B:4:0x0007, B:5:0x0015, B:7:0x0024, B:8:0x003d, B:10:0x0045, B:12:0x0052, B:13:0x005f), top: B:21:0x0007 }] */
    @Override // X.InterfaceC20357814eT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult LJJIJ(int r6, com.bytedance.im.core.model.CommandMessage r7, com.bytedance.im.core.proto.MessageBody r8) {
        /*
            r5 = this;
            java.lang.String r0 = "msgBody"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            if (r7 != 0) goto L15
            com.google.gson.Gson r2 = com.bytedance.im.core.internal.utils.GsonUtil.getGson()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r1 = r8.content     // Catch: java.lang.Throwable -> L7d
            java.lang.Class<com.bytedance.im.core.model.CommandMessage> r0 = com.bytedance.im.core.model.CommandMessage.class
            java.lang.Object r7 = r2.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L7d
            com.bytedance.im.core.model.CommandMessage r7 = (com.bytedance.im.core.model.CommandMessage) r7     // Catch: java.lang.Throwable -> L7d
        L15:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r3 = r7.LJJIIZ     // Catch: java.lang.Throwable -> L7d
            com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate r0 = r5.getIMConversationDaoReadDelegate()     // Catch: java.lang.Throwable -> L7d
            com.bytedance.im.core.model.Conversation r2 = r0.i3(r3)     // Catch: java.lang.Throwable -> L7d
            if (r2 != 0) goto L3d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r0 = "handleUpdateThreadSubscribeStatus threadId="
            r1.append(r0)     // Catch: java.lang.Throwable -> L7d
            r1.append(r3)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r0 = " is null"
            r1.append(r0)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L7d
            r5.logi(r0)     // Catch: java.lang.Throwable -> L7d
            goto L6b
        L3d:
            int r0 = r2.getThreadSubscribeStatus()     // Catch: java.lang.Throwable -> L7d
            int r1 = r7.LJJIJ     // Catch: java.lang.Throwable -> L7d
            if (r0 == r1) goto L6b
            r2.setThreadSubscribeStatus(r1)     // Catch: java.lang.Throwable -> L7d
            X.14jt r0 = r5.getIMConversationDaoDelegate()     // Catch: java.lang.Throwable -> L7d
            boolean r0 = r0.LJJJJJ(r1, r3)     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L5f
            com.bytedance.im.core.internal.link.handler.IMHandlerCenter r1 = r5.getIMHandlerCenter()     // Catch: java.lang.Throwable -> L7d
            com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.NotifyThreadSubscribeStatusCmdProcessor$handleUpdateThreadSubscribeStatus$1 r0 = new com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.NotifyThreadSubscribeStatusCmdProcessor$handleUpdateThreadSubscribeStatus$1     // Catch: java.lang.Throwable -> L7d
            r0.<init>()     // Catch: java.lang.Throwable -> L7d
            r1.postRunnable(r0)     // Catch: java.lang.Throwable -> L7d
            goto L6b
        L5f:
            X.14jt r0 = r5.getIMConversationDaoDelegate()     // Catch: java.lang.Throwable -> L7d
            boolean r0 = r0.hasLocalConversation(r3)     // Catch: java.lang.Throwable -> L7d
            r0 = r0 ^ 1
            if (r0 == 0) goto L8c
        L6b:
            com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult r4 = new com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult
            r4.<init>()
            com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult r3 = new com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult
            r2 = 1
            r1 = 0
            java.lang.String r0 = ""
            r3.<init>(r2, r1, r0)
            r4.LIZ(r3)
            return r4
        L7d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.i.co.in.lin.ha.not2.pro13.us.cm.processors.NotifyThreadSubscribeStatusCmdProcessor"
            java.lang.String r0 = "handleUpdateThreadSubscribeStatus"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r5.loge(r0, r4)
        L8c:
            com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult r4 = new com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult
            r4.<init>()
            com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult r2 = new com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult
            r1 = 0
            java.lang.String r0 = ""
            r2.<init>(r1, r1, r0)
            java.lang.String r0 = "notify thread subscribe status execute fail"
            r2.LIZJ = r0
            r4.LIZ(r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.NotifyThreadSubscribeStatusCmdProcessor.LJJIJ(int, com.bytedance.im.core.model.CommandMessage, com.bytedance.im.core.proto.MessageBody):com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult");
    }
}
