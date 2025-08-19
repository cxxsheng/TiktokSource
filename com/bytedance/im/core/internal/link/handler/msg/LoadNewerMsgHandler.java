package com.bytedance.im.core.internal.link.handler.msg;

import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.conversation.ConversationRequestHelper;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes37.dex */
public class LoadNewerMsgHandler extends IMBaseHandler {
    public int d;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.RECEIVE_MESSAGE_DB;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.MSG);
    }

    public LoadNewerMsgHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_MESSAGES_BY_CONVERSATION.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void y3(RequestItem requestItem) {
        requestItem.x = ConversationRequestHelper.LIZ("load_newer");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.messages_in_conversation_body != null) {
            return true;
        }
        return false;
    }

    public final void F3(List<MessageBody> list, List<Message> list2) {
        Iterator<MessageBody> it = list.iterator();
        while (it.hasNext()) {
            SaveMsgResult saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(this.d, it.next(), true, 1);
            if (saveMsgResultO3 != null && saveMsgResultO3.message != null && (this.imSdkContext == null || isDouyin() || (isPigeon() && saveMsgResultO3.message.getSvrStatus() != 1))) {
                list2.add(saveMsgResultO3.message);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:6|(2:59|7)|(2:9|(1:11)(16:12|55|13|57|15|(1:17)(1:19)|18|22|23|(1:25)|26|60|27|41|42|43))|14|57|15|(0)(0)|18|22|23|(0)|26|60|27|41|42|43) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:6|59|7|(2:9|(1:11)(16:12|55|13|57|15|(1:17)(1:19)|18|22|23|(1:25)|26|60|27|41|42|43))|14|57|15|(0)(0)|18|22|23|(0)|26|60|27|41|42|43) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0091, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0092, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.i.co.in.lin.ha.ms.loa9", "prres1", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00be, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bf, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c1, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c2, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007a A[Catch: Exception -> 0x0091, all -> 0x00c4, TryCatch #2 {all -> 0x00c4, blocks: (B:13:0x0061, B:15:0x0066, B:17:0x007a, B:18:0x007e, B:22:0x0095, B:25:0x009f, B:26:0x00af, B:21:0x0092), top: B:55:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009f A[Catch: all -> 0x00c4, Exception -> 0x00c6, TRY_ENTER, TryCatch #2 {all -> 0x00c4, blocks: (B:13:0x0061, B:15:0x0066, B:17:0x007a, B:18:0x007e, B:22:0x0095, B:25:0x009f, B:26:0x00af, B:21:0x0092), top: B:55:0x0061 }] */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(com.bytedance.im.core.internal.queue.RequestItem r19, java.lang.Runnable r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.msg.LoadNewerMsgHandler.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }
}
