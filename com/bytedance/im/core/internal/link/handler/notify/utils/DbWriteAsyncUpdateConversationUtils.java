package com.bytedance.im.core.internal.link.handler.notify.utils;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.internal.link.handler.notify.utils.DbWriteAsyncUpdateConversationUtils;
import com.bytedance.im.core.internal.link.handler.notify.utils.RealAsyncUpdateConvParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.RecentLinkRangeManager;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.model.TempVersionRangeManager;
import com.bytedance.im.core.model.ThreadVersionRangeManager;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes37.dex */
public class DbWriteAsyncUpdateConversationUtils extends AsyncUpdateConversationUtils {
    public DbWriteAsyncUpdateConversationUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.notify.utils.AsyncUpdateConversationUtils
    public final void o3(final RealAsyncUpdateConvParams realAsyncUpdateConvParams) {
        final Conversation conversation;
        logd("NewMsgNotifyHandler.realAsyncUpdateConversationAndSaveMsg");
        ProcessNotifyResult processNotifyResult = realAsyncUpdateConvParams.LIZJ;
        SaveMsgResult saveMsgResult = realAsyncUpdateConvParams.LIZLLL;
        if (processNotifyResult != null && (conversation = processNotifyResult.LJIIIIZZ) != null && saveMsgResult != null && saveMsgResult.message != null) {
            conversation.getConversationId();
            getWriteMsgCacheManager().g3(saveMsgResult.message);
            i3("NewMsgNotifyHandlerMultiInstanceExt_realAsyncUpdateConversationAndSaveMsg", new ITaskRunnable() { // from class: X.14lH
                /* JADX WARN: Removed duplicated region for block: B:22:0x0099  */
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LJLJLLL() {
                    /*
                        Method dump skipped, instructions count: 334
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20400014lH.LJLJLLL():java.lang.Object");
                }
            }, new ITaskCallback() { // from class: X.14lT
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    DbWriteAsyncUpdateConversationUtils dbWriteAsyncUpdateConversationUtils = this.a;
                    Conversation conversation2 = conversation;
                    RealAsyncUpdateConvParams realAsyncUpdateConvParams2 = realAsyncUpdateConvParams;
                    dbWriteAsyncUpdateConversationUtils.getClass();
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("NewMsgNotifyHandler.realAsyncUpdateConversation--realAsyncUpdateConversationAndSaveMsg: ");
                    sb.append(zBooleanValue);
                    dbWriteAsyncUpdateConversationUtils.logd(StringBuilderCache.release(sb));
                    ProcessNotifyResult processNotifyResult2 = realAsyncUpdateConvParams2.LIZJ;
                    if (!processNotifyResult2.LIZIZ && !processNotifyResult2.LIZJ) {
                        int i = realAsyncUpdateConvParams2.LIZIZ;
                        int i2 = realAsyncUpdateConvParams2.LJ;
                        NewMessageNotify newMessageNotify = realAsyncUpdateConvParams2.LIZ;
                        Map<String, Long> map = realAsyncUpdateConvParams2.LJII;
                        if (!zBooleanValue) {
                            if (newMessageNotify.conversation_type.intValue() == IMEnum.ConversationType.THREAD_CHAT) {
                                ThreadVersionRangeManager threadVersionRangeManager = dbWriteAsyncUpdateConversationUtils.getThreadVersionRangeManager();
                                int iI3 = threadVersionRangeManager.i3(newMessageNotify.pre_thread_version);
                                if (iI3 != -1) {
                                    threadVersionRangeManager.p3(iI3, newMessageNotify.thread_version.longValue(), newMessageNotify.pre_thread_version.longValue());
                                    threadVersionRangeManager.j3();
                                    threadVersionRangeManager.q3(i);
                                }
                            } else if (dbWriteAsyncUpdateConversationUtils.getRecentLinkRangeManager().k3()) {
                                int iI32 = dbWriteAsyncUpdateConversationUtils.getRecentLinkRangeManager().i3(newMessageNotify.previous_conversation_version);
                                if (iI32 != -1) {
                                    dbWriteAsyncUpdateConversationUtils.getRecentLinkRangeManager().n3(iI32, newMessageNotify.conversation_version.longValue(), newMessageNotify.previous_conversation_version.longValue());
                                    dbWriteAsyncUpdateConversationUtils.getRecentLinkRangeManager().j3();
                                    dbWriteAsyncUpdateConversationUtils.getRecentLinkRangeManager().o3(i);
                                }
                            } else {
                                dbWriteAsyncUpdateConversationUtils.getSPUtils().M4(i, newMessageNotify.previous_conversation_version.longValue());
                            }
                        } else {
                            if (newMessageNotify.conversation_type.intValue() == IMEnum.ConversationType.THREAD_CHAT) {
                                ThreadVersionRangeManager threadVersionRangeManager2 = dbWriteAsyncUpdateConversationUtils.getThreadVersionRangeManager();
                                int iI33 = threadVersionRangeManager2.i3(newMessageNotify.pre_thread_version);
                                TempVersionRangeManager.ProcessingVersion processingVersionI3 = ((TempVersionRangeManager.TempVersionRange) dbWriteAsyncUpdateConversationUtils.getTempVersionRangeManager().d.getValue()).i3(newMessageNotify.thread_version);
                                if (iI33 != -1) {
                                    threadVersionRangeManager2.k3(iI33, newMessageNotify.thread_version.longValue());
                                } else if (processingVersionI3 != null) {
                                    threadVersionRangeManager2.g3(Long.valueOf(processingVersionI3.LIZ), Long.valueOf(processingVersionI3.LIZIZ), Long.valueOf(processingVersionI3.LIZJ));
                                }
                                threadVersionRangeManager2.j3();
                                threadVersionRangeManager2.q3(i);
                            } else {
                                RecentLinkRangeManager recentLinkRangeManager = dbWriteAsyncUpdateConversationUtils.getRecentLinkRangeManager();
                                if (dbWriteAsyncUpdateConversationUtils.getRecentLinkRangeManager().k3()) {
                                    int iI34 = dbWriteAsyncUpdateConversationUtils.getRecentLinkRangeManager().i3(newMessageNotify.previous_conversation_version);
                                    TempVersionRangeManager.ProcessingVersion processingVersionI32 = ((TempVersionRangeManager.TempVersionRange) dbWriteAsyncUpdateConversationUtils.getTempVersionRangeManager().a.getValue()).i3(newMessageNotify.conversation_version);
                                    if (iI34 != -1) {
                                        recentLinkRangeManager.l3(iI34, newMessageNotify.conversation_version.longValue());
                                    } else if (processingVersionI32 != null) {
                                        recentLinkRangeManager.g3(Long.valueOf(processingVersionI32.LIZ), Long.valueOf(processingVersionI32.LIZIZ), Long.valueOf(processingVersionI32.LIZJ));
                                    }
                                    recentLinkRangeManager.j3();
                                    recentLinkRangeManager.o3(i);
                                }
                            }
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(processNotifyResult2.LJII);
                            dbWriteAsyncUpdateConversationUtils.getLeakMsgRepairManager().LJIIZILJ(processNotifyResult2.LJIIIIZZ.getConversationId(), arrayList);
                        }
                        dbWriteAsyncUpdateConversationUtils.j3(conversation2, i2, map);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean p3(final java.lang.String r6, com.bytedance.im.core.model.SaveMsgResult r7) {
        /*
            r5 = this;
            com.bytedance.im.core.model.Message r4 = r7.message
            boolean r0 = r7.LIZ
            r1 = 0
            if (r0 == 0) goto L23
            X.14iY r0 = r5.getIMMsgDaoDelegate()
            boolean r3 = r0.insertMessage(r4)
            if (r3 != 0) goto L42
            com.bytedance.im.core.client.IMClient r0 = r5.getIMClient()
            com.bytedance.im.core.dependency.IClientBridge r1 = r0.getBridge()
            int r0 = r4.getMsgType()
            boolean r1 = r1.updateMsgWhenWriteFail(r0)
        L21:
            if (r1 == 0) goto L2f
        L23:
            boolean r2 = r7.LIZLLL
            boolean r1 = r7.LJ
            X.14iY r0 = r5.getIMMsgDaoDelegate()
            boolean r3 = r0.updateMessage(r4, r2, r1)
        L2f:
            com.bytedance.im.core.proto.ReferenceInfo r0 = r4.getReferenceInfo()
            if (r0 == 0) goto L41
            com.bytedance.im.core.db.thread.DbExePriority r2 = com.bytedance.im.core.db.thread.DbExePriority.NORMAL
            X.14jr r1 = new X.14jr
            r1.<init>(r6, r4, r0)
            java.lang.String r0 = "writeMsg"
            r5.writeKvDB(r0, r2, r1)
        L41:
            return r3
        L42:
            java.lang.Class<com.bytedance.im.core.search.split.FtsMsgUpdateHelper> r0 = com.bytedance.im.core.search.split.FtsMsgUpdateHelper.class
            java.lang.Object r0 = r5.getInstance(r0)
            com.bytedance.im.core.search.split.FtsMsgUpdateHelper r0 = (com.bytedance.im.core.search.split.FtsMsgUpdateHelper) r0
            r0.h3(r4)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.utils.DbWriteAsyncUpdateConversationUtils.p3(java.lang.String, com.bytedance.im.core.model.SaveMsgResult):boolean");
    }
}
