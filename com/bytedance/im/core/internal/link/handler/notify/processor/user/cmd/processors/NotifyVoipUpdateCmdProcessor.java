package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20357814eT;
import X.InterfaceC20383114iY;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.metrics.MissFeedShareCmdMessage;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NotifyVoipUpdateCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotifyVoipUpdateCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC20357814eT
    public final FutureResult LJJIJ(int i, CommandMessage commandMessage, final MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        executeWrite("NotifyVoipUpdateCmdProcessor_handleMissFeedShareCallCmd", DbType.MSG, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.NotifyVoipUpdateCmdProcessor$process$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                boolean zUpdateMessage;
                String str;
                MissFeedShareCmdMessage missFeedShareCmdMessage;
                boolean z;
                Message messageLJLI;
                NotifyVoipUpdateCmdProcessor notifyVoipUpdateCmdProcessor = this.a;
                MessageBody messageBody = msgBody;
                notifyVoipUpdateCmdProcessor.getClass();
                boolean z2 = false;
                try {
                    Map<String, String> map = messageBody.ext;
                    str = "";
                    if (map != null && map.containsKey("s:client_message_id") && !TextUtils.isEmpty(map.get("s:client_message_id"))) {
                        str = map.get("s:client_message_id");
                    }
                    missFeedShareCmdMessage = (MissFeedShareCmdMessage) GsonUtil.getGson().fromJson(messageBody.content, MissFeedShareCmdMessage.class);
                    z = true;
                    if (missFeedShareCmdMessage.LIZ() == 1) {
                        messageLJLI = notifyVoipUpdateCmdProcessor.getIMMsgDaoDelegate().LJLI(missFeedShareCmdMessage.LIZIZ(), messageBody.conversation_id);
                    } else {
                        messageLJLI = null;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.not2.pro13.us.cm.processors.NotifyVoipUpdateCmdProcessor", "handleMissFeedShareCallCmd", "java/lang/Throwable", ProfileManager.VERSION);
                    notifyVoipUpdateCmdProcessor.loge("handleUpdateProperty", th);
                }
                if (messageLJLI != null) {
                    Map<String, List<LocalPropertyItem>> propertyItemListMap = messageLJLI.getPropertyItemListMap();
                    Message messageY3 = notifyVoipUpdateCmdProcessor.getConvertUtils().y3(messageLJLI, messageBody, str);
                    messageY3.addExt("a:hint_type", "23");
                    messageY3.addLocalExt("miss_feed_share_roomid", String.valueOf(missFeedShareCmdMessage.LIZJ()));
                    InterfaceC20383114iY iMMsgDaoDelegate = notifyVoipUpdateCmdProcessor.getIMMsgDaoDelegate();
                    if (propertyItemListMap == messageY3.getPropertyItemListMap()) {
                        z = false;
                    }
                    zUpdateMessage = iMMsgDaoDelegate.updateMessage(messageY3, z, false);
                    if (zUpdateMessage) {
                        UpdateMessageExtCmdProcessor updateMessageExtCmdProcessorH3 = notifyVoipUpdateCmdProcessor.getCmdMsgProcessorProvider().h3();
                        Intrinsics.checkNotNull(messageY3);
                        updateMessageExtCmdProcessorH3.g3(messageY3);
                    }
                    IMConversationDaoReadDelegate iMConversationDaoReadDelegate = notifyVoipUpdateCmdProcessor.getIMConversationDaoReadDelegate();
                    String conversationId = messageY3.getConversationId();
                    messageY3.getConversationType();
                    Conversation conversationK3 = iMConversationDaoReadDelegate.k3(conversationId);
                    if (conversationK3 != null) {
                        Map<String, String> localExt = conversationK3.getLocalExt();
                        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                        Map<String, String> mapK3 = notifyVoipUpdateCmdProcessor.getNewMsgNotifyHandlerMultiInstanceExt().k3(conversationK3, messageY3);
                        Intrinsics.checkNotNullExpressionValue(mapK3, "msgFilter(...)");
                        localExt.putAll(mapK3);
                        conversationK3.setLocalExt(new HashMap(localExt));
                        if (notifyVoipUpdateCmdProcessor.getIMConversationDaoDelegate().updateConversationLocalExt(conversationK3)) {
                            notifyVoipUpdateCmdProcessor.getConversationListModel().z3(conversationK3, "handleMissCallCmd");
                        }
                        z2 = zUpdateMessage;
                    }
                    return Boolean.valueOf(zUpdateMessage);
                }
                z2 = true;
                zUpdateMessage = z2;
                return Boolean.valueOf(zUpdateMessage);
            }
        });
        FutureResult futureResult = new FutureResult();
        futureResult.LIZ(new CmdResult(true, false, ""));
        return futureResult;
    }
}
