package com.bytedance.im.core.internal.link.handler.notify.utils;

import android.os.SystemClock;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.internal.link.handler.notify.UpdateConversationParams;
import com.bytedance.im.core.internal.link.handler.notify.utils.RealAsyncUpdateConvParams;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationUnreadCountInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.ConvUnreadUnion;
import com.bytedance.im.core.proto.MuteBadgeCountInfo;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.im.core.proto.ThreadBadgeCountInfo;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class AsyncUpdateConversationUtils extends BaseUpdateConversationUtils {
    public void o3(RealAsyncUpdateConvParams realAsyncUpdateConvParams) {
    }

    public AsyncUpdateConversationUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final void n3(UpdateConversationParams updateConversationParams) {
        int iIntValue;
        boolean zL3;
        boolean zM3;
        NewMessageNotify newMessageNotify = updateConversationParams.LIZ;
        int i = updateConversationParams.LIZJ;
        ProcessNotifyResult processNotifyResult = updateConversationParams.LIZIZ;
        SaveMsgResult saveMsgResult = updateConversationParams.LIZLLL;
        Conversation conversation = updateConversationParams.LJ;
        Message message = updateConversationParams.LJFF;
        Integer num = updateConversationParams.LJI;
        ThreadBadgeCountInfo threadBadgeCountInfo = updateConversationParams.LJII;
        int i2 = updateConversationParams.LJIIIZ;
        Map<String, Long> map = updateConversationParams.LJIIJ;
        List<MuteBadgeCountInfo> list = updateConversationParams.LJIIJJI;
        ConvUnreadUnion convUnreadUnion = updateConversationParams.LJIILIIL;
        logd("NewMsgNotifyHandler.updateConversationAsync");
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jJ3 = getMessageUtils().j3(message);
        if (jJ3 > conversation.getUpdatedTime()) {
            conversation.setUpdatedTime(jJ3);
        }
        if (jJ3 > conversation.getDeleteTime()) {
            conversation.setDeleted(0);
            conversation.setDeleteTime(0L);
        }
        getMessageUtils().getClass();
        conversation.setLastMessageIndex(MessageUtils.n3(message));
        k3(conversation);
        getMessageUtils().getClass();
        conversation.setMaxIndexV2(MessageUtils.o3(message));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        conversation.setBadgeCount(iIntValue);
        if (convUnreadUnion != null) {
            ConversationUnreadCountInfo.Factory factory = ConversationUnreadCountInfo.LIZIZ;
            String conversationId = conversation.getConversationId();
            factory.getClass();
            conversation.setConvUnreadCountInfo(ConversationUnreadCountInfo.Factory.LIZ(conversationId, convUnreadUnion));
        }
        if (threadBadgeCountInfo != null) {
            ConversationExtUtilKt.LJJI(conversation, threadBadgeCountInfo);
        }
        if (list != null) {
            ConversationExtUtilKt.LJIL(conversation, this.imSdkContext, list);
        }
        if (map != null) {
            map.put("sync_update_conv_1", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
        }
        if (getConversationListModel().isConversationForeground(conversation.getConversationId())) {
            zM3 = m3(conversation, updateConversationParams);
            zL3 = false;
        } else {
            zL3 = l3(conversation, updateConversationParams);
            zM3 = false;
        }
        g3(conversation, true, map);
        if (ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
            conversation.setSortOrder(getAspectWrapper().l(conversation, "AsyncUpdateConversationUtils.asyncUpdateConversation"));
        }
        processNotifyResult.LJIIIIZZ = conversation;
        RealAsyncUpdateConvParams.Builder builder = new RealAsyncUpdateConvParams.Builder();
        builder.LIZ = newMessageNotify;
        builder.LIZIZ = i;
        builder.LIZJ = processNotifyResult;
        builder.LIZLLL = saveMsgResult;
        builder.LJ = i2;
        builder.LJFF = zM3;
        builder.LJI = zL3;
        builder.LJII = map;
        RealAsyncUpdateConvParams realAsyncUpdateConvParams = new RealAsyncUpdateConvParams();
        realAsyncUpdateConvParams.LIZ = builder.LIZ;
        realAsyncUpdateConvParams.LIZIZ = builder.LIZIZ;
        realAsyncUpdateConvParams.LIZJ = builder.LIZJ;
        realAsyncUpdateConvParams.LIZLLL = builder.LIZLLL;
        realAsyncUpdateConvParams.LJ = builder.LJ;
        realAsyncUpdateConvParams.LJFF = builder.LJFF;
        realAsyncUpdateConvParams.LJI = builder.LJI;
        realAsyncUpdateConvParams.LJII = builder.LJII;
        o3(realAsyncUpdateConvParams);
    }
}
