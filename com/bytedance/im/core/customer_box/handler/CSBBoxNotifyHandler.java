package com.bytedance.im.core.customer_box.handler;

import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.notify.BaseNotifyHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CSBBoxNotifyHandler extends BaseNotifyHandler {
    public String d;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.HIGH, DbType.Customer_Box);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBBoxNotifyHandler(IMSdkContext context) {
        super(IMCMD.NEW_CSB_MSG_NOTIFY.getValue(), context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = "";
    }

    @Override // com.bytedance.im.core.internal.link.handler.notify.BaseNotifyHandler, com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        Intrinsics.checkNotNullParameter(item, "item");
        String strLJLLI = item.LJLLI();
        if (strLJLLI == null) {
            strLJLLI = "";
        }
        this.d = strLJLLI;
        super.x3(item, runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.im.core.internal.link.handler.notify.BaseNotifyHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F3(int r9, com.bytedance.im.core.proto.ResponseBody r10, com.bytedance.im.core.model.TraceStruct r11) {
        /*
            r8 = this;
            r4 = 0
            if (r10 == 0) goto L5f
            com.bytedance.im.core.proto.NewCSBMessageNotify r0 = r10.has_new_csb_message_notify
        L5:
            r3 = 6
            if (r0 == 0) goto L61
            com.bytedance.im.core.proto.NewCSBMessageNotify r0 = r10.has_new_csb_message_notify
            java.lang.Long r5 = r0.to_user_id
            if (r5 == 0) goto L63
            long r6 = r5.longValue()
            r1 = 0
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 <= 0) goto L63
            long r6 = r8.getUid()
            long r1 = r5.longValue()
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 == 0) goto L63
            com.bytedance.im.core.dependency.IClientBridge r0 = r8.getBridge()
            X.14nQ r6 = r0.getCSBBoxBridge()
            if (r6 == 0) goto L4d
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "notify message uid error: to uid "
            r2.append(r0)
            r2.append(r5)
            java.lang.String r0 = ", sdk uid: "
            r2.append(r0)
            long r0 = r8.getUid()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.C20405914mE.LIZIZ(r6, r0, r4, r3)
        L4d:
            com.bytedance.im.core.report.IMPerfMonitor r3 = r8.getIMPerfMonitor()
            java.lang.String r2 = r8.d
            long r0 = r8.getUid()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.d4(r5, r0, r2)
            return
        L5f:
            r0 = r4
            goto L5
        L61:
            if (r10 == 0) goto L98
        L63:
            if (r11 == 0) goto L98
            com.bytedance.im.core.customer_box.notify.BoxNotifyProcessor r1 = new com.bytedance.im.core.customer_box.notify.BoxNotifyProcessor
            com.bytedance.im.core.mi.IMSdkContext r0 = r8.imSdkContext
            r1.<init>(r0)
            boolean r0 = r1.r0(r9, r10)
            if (r0 != 0) goto L92
            com.bytedance.im.core.dependency.IClientBridge r0 = r8.getBridge()
            X.14nQ r2 = r0.getCSBBoxBridge()
            if (r2 == 0) goto L91
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "notify not process logId:"
            r1.append(r0)
            java.lang.String r0 = r8.d
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C20405914mE.LIZIZ(r2, r0, r4, r3)
        L91:
            return
        L92:
            java.lang.String r0 = r8.d
            r1.V2(r9, r10, r11, r0)
            return
        L98:
            com.bytedance.im.core.dependency.IClientBridge r0 = r8.getBridge()
            X.14nQ r2 = r0.getCSBBoxBridge()
            if (r2 == 0) goto Lb7
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "notify empty resp or trace logId:"
            r1.append(r0)
            java.lang.String r0 = r8.d
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C20405914mE.LIZIZ(r2, r0, r4, r3)
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.customer_box.handler.CSBBoxNotifyHandler.F3(int, com.bytedance.im.core.proto.ResponseBody, com.bytedance.im.core.model.TraceStruct):void");
    }
}
