package com.bytedance.im.core.internal.link.handler.notify.utils;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.link.handler.notify.NewMsgNotifyHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.internal.link.handler.notify.UpdateConversationParams;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ReceiveMsgTraceConstants;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes37.dex */
public class ProcessNotifyUtils extends MultiInstanceBaseObject {
    public ProcessNotifyUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final void i3(int i, ProcessNotifyResult processNotifyResult, NewMessageNotify newMessageNotify) {
        try {
            UpdateConversationParams updateConversationParamsH3 = h3(i, processNotifyResult, newMessageNotify);
            if (updateConversationParamsH3 == null) {
                return;
            }
            g3(processNotifyResult, newMessageNotify, updateConversationParamsH3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.ut.pro76", "prno", "java/lang/Exception", ProfileManager.VERSION);
            loge("ProcessNotifyUtils", e);
            getIMPerfMonitor().V3(0, e);
        }
    }

    public final UpdateConversationParams h3(int i, ProcessNotifyResult processNotifyResult, NewMessageNotify newMessageNotify) {
        int iIntValue;
        logi("start save");
        TraceStruct traceStruct = processNotifyResult.LJIIJJI;
        if (traceStruct != null) {
            traceStruct.LIZ(ReceiveMsgTraceConstants.LJIILL, SystemClock.elapsedRealtimeNanos());
        }
        NewMsgNotifyHandlerMultiInstanceExt newMsgNotifyHandlerMultiInstanceExt = getNewMsgNotifyHandlerMultiInstanceExt();
        MessageBody messageBody = newMessageNotify.message;
        Integer num = newMessageNotify.badge_count;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        boolean zJ3 = newMsgNotifyHandlerMultiInstanceExt.j3(messageBody, iIntValue, newMessageNotify.mute_badge_count_info, newMessageNotify.thread_badge_count_info);
        SaveMsgResult saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(i, newMessageNotify.message, false, 0);
        if (traceStruct != null) {
            traceStruct.LIZ(ReceiveMsgTraceConstants.LJIILLIIL, SystemClock.elapsedRealtimeNanos());
        }
        if (saveMsgResultO3 == null || saveMsgResultO3.LIZIZ) {
            processNotifyResult.LIZLLL = true;
        }
        if (saveMsgResultO3 == null || saveMsgResultO3.message == null || !saveMsgResultO3.LIZIZ) {
            return null;
        }
        MessageBody messageBody2 = newMessageNotify.message;
        if (messageBody2 != null && messageBody2.status.intValue() == 0 && getTaskCheckerManager().o.LIZ(saveMsgResultO3.message)) {
            processNotifyResult.LJI = true;
            logi("receive self sent message, processed by SendMsgHandler");
            return null;
        }
        UpdateConversationParams.Builder builder = new UpdateConversationParams.Builder();
        builder.LJ = zJ3;
        builder.LJIIL = saveMsgResultO3;
        return builder.LIZ();
    }

    public final void g3(ProcessNotifyResult processNotifyResult, NewMessageNotify newMessageNotify, UpdateConversationParams updateConversationParams) {
        ArrayList arrayList;
        SaveMsgResult saveMsgResult = updateConversationParams.LIZLLL;
        boolean z = updateConversationParams.LJIIIIZZ;
        processNotifyResult.LJII = saveMsgResult.message;
        processNotifyResult.LJ = saveMsgResult.LIZ;
        processNotifyResult.LJFF = saveMsgResult.LIZJ;
        TraceStruct traceStruct = processNotifyResult.LJIIJJI;
        if (traceStruct != null) {
            traceStruct.LIZ(ReceiveMsgTraceConstants.LJIIZILJ, SystemClock.elapsedRealtimeNanos());
        }
        HashMap map = new HashMap();
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        String conversationId = saveMsgResult.message.getConversationId();
        saveMsgResult.message.getConversationType();
        Conversation conversationH3 = getIMConversationDaoReadDelegate().h3(conversationId, "NewMsg", true);
        getIMConversationDaoReadDelegate().n3(conversationH3, saveMsgResult.message, null, -1L);
        if (saveMsgResult.LIZ && newMessageNotify.mute_badge_count_info != null) {
            arrayList = new ArrayList();
            arrayList.add(newMessageNotify.mute_badge_count_info);
        } else {
            arrayList = null;
        }
        long jUptimeMillis3 = SystemClock.uptimeMillis() - jUptimeMillis2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getConversationTimeConsume:");
        sb.append(jUptimeMillis3);
        logi("NewMsgConversationCache", StringBuilderCache.release(sb));
        if (!getConversationListModel().isConversationForeground(conversationId)) {
            processNotifyResult.LJIILJJIL = getNewMsgNotifyHandlerMultiInstanceExt().k3(conversationH3, processNotifyResult.LJII);
        }
        map.put("getConversation", Long.valueOf(jUptimeMillis3));
        if (conversationH3 != null && !conversationH3.isWaitingInfo() && !conversationH3.isTemp()) {
            long jUptimeMillis4 = SystemClock.uptimeMillis();
            processNotifyResult.LJIIJ = conversationH3.isDeleted();
            UpdateConversationParams.Builder builder = new UpdateConversationParams.Builder();
            builder.LIZ = conversationH3;
            builder.LIZIZ = saveMsgResult.message;
            builder.LIZJ = newMessageNotify.badge_count;
            builder.LJIIIZ = newMessageNotify.conv_unread_union;
            builder.LJFF = 0;
            builder.LJIIIIZZ = processNotifyResult.LJIILJJIL;
            builder.LJ = z;
            builder.LJI = map;
            builder.LIZLLL = newMessageNotify.thread_badge_count_info;
            builder.LJII = arrayList;
            getNewMsgNotifyHandlerMultiInstanceExt().q3(builder.LIZ());
            processNotifyResult.LJIIIIZZ = conversationH3;
            map.put("syncUpdateConversation", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis4));
        }
        map.put("update_conv_total", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
        processNotifyResult.LJIILIIL = map;
        if (traceStruct != null) {
            traceStruct.LIZ(ReceiveMsgTraceConstants.LJIJ, SystemClock.elapsedRealtimeNanos());
        }
    }
}
