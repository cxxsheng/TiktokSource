package com.bytedance.im.core.internal.link.handler.notify.utils;

import X.C20373614h1;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.internal.link.handler.notify.UpdateConversationParams;
import com.bytedance.im.core.internal.link.handler.notify.utils.ProcessNotifyWithAsyncDbUtils;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task.db.DbTask;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgTraceConstants;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.im.core.search.split.FtsMsgUpdateHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes37.dex */
public class ProcessNotifyWithAsyncDbUtils extends MultiInstanceBaseObject {
    public ProcessNotifyWithAsyncDbUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public void g3(UpdateConversationParams updateConversationParams) {
        getNewMsgNotifyHandlerMultiInstanceExt().h3(updateConversationParams);
    }

    public final void k3(SaveMsgResult saveMsgResult) {
        boolean zUpdateMessage;
        if (saveMsgResult.LIZ) {
            zUpdateMessage = getIMMsgDaoDelegate().insertMessage(saveMsgResult.message);
        } else {
            zUpdateMessage = getIMMsgDaoDelegate().updateMessage(saveMsgResult.message, saveMsgResult.LIZLLL, saveMsgResult.LJ);
        }
        if (zUpdateMessage) {
            ((FtsMsgUpdateHelper) getInstance(FtsMsgUpdateHelper.class)).h3(saveMsgResult.message);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcessNotifyWithAsyncDbUtilssyncWriteMessage failed ");
        sb.append(saveMsgResult.message.getUuid());
        loge(StringBuilderCache.release(sb));
    }

    public final void j3(int i, ProcessNotifyResult processNotifyResult, NewMessageNotify newMessageNotify) {
        UpdateConversationParams updateConversationParamsI3;
        DbTask.g3();
        try {
            try {
                updateConversationParamsI3 = i3(i, processNotifyResult, newMessageNotify);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.ut.pro117", "prnowasdb", "java/lang/Exception", ProfileManager.VERSION);
                loge("ProcessNotifyWithAsyncDbUtils", e);
                getIMPerfMonitor().V3(0, e);
            }
            if (updateConversationParamsI3 == null) {
                return;
            }
            h3(processNotifyResult, newMessageNotify, i, updateConversationParamsI3);
        } finally {
            DbTask.h3();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.internal.link.handler.notify.UpdateConversationParams i3(final int r21, com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult r22, com.bytedance.im.core.proto.NewMessageNotify r23) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.utils.ProcessNotifyWithAsyncDbUtils.i3(int, com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult, com.bytedance.im.core.proto.NewMessageNotify):com.bytedance.im.core.internal.link.handler.notify.UpdateConversationParams");
    }

    public final void h3(ProcessNotifyResult processNotifyResult, NewMessageNotify newMessageNotify, int i, UpdateConversationParams updateConversationParams) {
        long jH3;
        Message messageG3;
        final SaveMsgResult saveMsgResult = updateConversationParams.LIZLLL;
        boolean z = updateConversationParams.LJIIIIZZ;
        TraceStruct traceStruct = processNotifyResult.LJIIJJI;
        processNotifyResult.LJII = saveMsgResult.message;
        processNotifyResult.LJ = saveMsgResult.LIZ;
        processNotifyResult.LJFF = saveMsgResult.LIZJ;
        if (traceStruct != null) {
            traceStruct.LIZ(ReceiveMsgTraceConstants.LJIIZILJ, SystemClock.elapsedRealtimeNanos());
        }
        HashMap map = new HashMap();
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        String conversationId = saveMsgResult.message.getConversationId();
        saveMsgResult.message.getConversationType();
        List<Message> listSingletonList = Collections.singletonList(saveMsgResult.message);
        Conversation conversationH3 = getIMConversationDaoReadDelegate().h3(conversationId, "NewMsg", true);
        getCheckDuplicateShortIdUtils().g3(conversationH3, listSingletonList);
        ArrayList arrayList = null;
        if (ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
            GetConversationInfoHandlerMultiInstanceExt getConversationInfoHandlerMultiInstanceExt = getGetConversationInfoHandlerMultiInstanceExt();
            getConversationInfoHandlerMultiInstanceExt.getClass();
            messageG3 = GetConversationInfoHandlerMultiInstanceExt.g3(listSingletonList, new C20373614h1(getConversationInfoHandlerMultiInstanceExt));
            jH3 = getGetConversationInfoHandlerMultiInstanceExt().h3(listSingletonList);
        } else {
            jH3 = 0;
            messageG3 = null;
        }
        getIMConversationDaoReadDelegate().n3(conversationH3, saveMsgResult.message, messageG3, jH3);
        if (saveMsgResult.LIZ && newMessageNotify.mute_badge_count_info != null) {
            arrayList = new ArrayList();
            arrayList.add(newMessageNotify.mute_badge_count_info);
        }
        long jUptimeMillis3 = SystemClock.uptimeMillis() - jUptimeMillis2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getConversationTimeConsume:");
        sb.append(jUptimeMillis3);
        logi(StringBuilderCache.release(sb));
        if (!getConversationListModel().isConversationForeground(conversationId)) {
            processNotifyResult.LJIILJJIL = getNewMsgNotifyHandlerMultiInstanceExt().k3(conversationH3, processNotifyResult.LJII);
        }
        map.put("getConversation", Long.valueOf(jUptimeMillis3));
        if (conversationH3 != null && !conversationH3.isWaitingInfo() && !conversationH3.isTemp()) {
            long jUptimeMillis4 = SystemClock.uptimeMillis();
            processNotifyResult.LJIIJ = conversationH3.isDeleted();
            UpdateConversationParams.Builder builder = new UpdateConversationParams.Builder();
            builder.LJIIJ = newMessageNotify;
            builder.LJIILIIL = i;
            builder.LJIIJJI = processNotifyResult;
            builder.LJIIL = saveMsgResult;
            builder.LIZ = conversationH3;
            builder.LIZIZ = saveMsgResult.message;
            builder.LIZJ = newMessageNotify.badge_count;
            builder.LJ = z;
            builder.LJFF = 0;
            builder.LJI = map;
            builder.LJII = arrayList;
            builder.LJIIIIZZ = processNotifyResult.LJIILJJIL;
            builder.LIZLLL = newMessageNotify.thread_badge_count_info;
            builder.LJIIIZ = newMessageNotify.conv_unread_union;
            g3(builder.LIZ());
            processNotifyResult.LJIIIIZZ = conversationH3;
            map.put("syncUpdateConversation", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis4));
        } else {
            processNotifyResult.LJIIIZ = true;
            DbType dbType = DbType.MSG;
            if (controlDbWrite(dbType) && saveMsgResult.message != null) {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                executeWrite("syncWriteMessage", dbType, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14lk
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        ProcessNotifyWithAsyncDbUtils processNotifyWithAsyncDbUtils = this.a;
                        SaveMsgResult saveMsgResult2 = saveMsgResult;
                        CountDownLatch countDownLatch2 = countDownLatch;
                        processNotifyWithAsyncDbUtils.k3(saveMsgResult2);
                        countDownLatch2.countDown();
                        return null;
                    }
                });
                try {
                    if (!countDownLatch.await(10L, TimeUnit.SECONDS)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("syncWriteMessage wait timeout ");
                        sb2.append(saveMsgResult.message.toSimpleString());
                        loge(StringBuilderCache.release(sb2));
                    }
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.ut.pro117", "processConvWithAsyncDb", "java/lang/InterruptedException", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("syncWriteMessage error ");
                    sb3.append(saveMsgResult.message.toSimpleString());
                    loge(StringBuilderCache.release(sb3), e);
                }
            } else {
                k3(saveMsgResult);
            }
        }
        map.put("update_conv_total", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
        processNotifyResult.LJIILIIL = map;
        if (traceStruct != null) {
            traceStruct.LIZ(ReceiveMsgTraceConstants.LJIJ, SystemClock.elapsedRealtimeNanos());
        }
    }
}
