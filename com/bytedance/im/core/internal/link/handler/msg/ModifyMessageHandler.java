package com.bytedance.im.core.internal.link.handler.msg;

import android.text.TextUtils;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.msg.ModifyMessageHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DbUpdateMessageParam;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.ModifyMessageExtResponseBody;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Triple;

/* loaded from: classes37.dex */
public class ModifyMessageHandler extends IMBaseHandler<Message> {
    public String d;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.MSG);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.p3() && requestItem.e.body != null && requestItem.e.body.modify_message_ext_body != null) {
            return true;
        }
        return false;
    }

    public ModifyMessageHandler(IMSdkContext iMSdkContext, IRequestListener<Message> iRequestListener) {
        super(IMCMD.MODIFY_MESSAGE_EXT.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) {
        Conversation conversation;
        boolean zUpdateMessage;
        if (z3(requestItem)) {
            String str = (String) requestItem.k3(0);
            String str2 = (String) requestItem.k3(1);
            final Message messageLLLII = getIMMsgDaoDelegate().LLLII(this.d, str);
            ModifyMessageExtResponseBody modifyMessageExtResponseBody = requestItem.e.body.modify_message_ext_body;
            Map<String, String> map = modifyMessageExtResponseBody.ext;
            Long l = modifyMessageExtResponseBody.version;
            ArrayList arrayList = new ArrayList();
            Conversation conversation2 = null;
            if (messageLLLII != null) {
                conversation = getConversationListModel().getConversation(messageLLLII.getConversationId());
                if ((conversation != null || (conversation = (Conversation) executeReadBlock("ModifyMsgHandler.getConversation", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14gs
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        return this.a.getIMConversationDaoDelegate().getConversation(messageLLLII.getConversationId());
                    }
                })) != null) && map != null && l != null && map.containsKey("s:edit_info") && messageLLLII.getVersion() < l.longValue()) {
                    messageLLLII.setExt(new HashMap(map));
                    messageLLLII.setVersion(l.longValue());
                    messageLLLII.setContent(str2);
                    messageLLLII.setNeedBuildFtsIndex(1);
                    if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
                        DbUpdateMessageParam.Builder builderLIZIZ = DbUpdateMessageParam.LIZIZ();
                        builderLIZIZ.LJI = true;
                        builderLIZIZ.LJFF = true;
                        builderLIZIZ.LIZIZ = true;
                        builderLIZIZ.LJII = true;
                        zUpdateMessage = getIMMsgDaoDelegate().LJJIZ(messageLLLII, builderLIZIZ.LIZ());
                    } else {
                        zUpdateMessage = getIMMsgDaoDelegate().updateMessage(messageLLLII, false, false);
                    }
                    if (zUpdateMessage) {
                        if (getSearchUtils().i3()) {
                            getFTSSearchMsgBizDaoDelegate().insertOrUpdate(messageLLLII);
                        }
                        if (conversation.getLastMessage() != null && TextUtils.equals(conversation.getLastMessage().getUuid(), messageLLLII.getUuid())) {
                            conversation2 = conversation;
                        }
                        arrayList.add(messageLLLII);
                        if (messageLLLII.getMsgType() == 83 || messageLLLII.getMsgType() == 7) {
                            arrayList.addAll(getModifyMessageHandlerMultiInstanceExt().g3(this.d, str2, String.valueOf(messageLLLII.getMsgId())));
                        }
                        conversation = conversation2;
                    }
                }
            } else {
                conversation = null;
            }
            final Triple triple = new Triple(messageLLLII, arrayList, conversation);
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14gL
                @Override // java.lang.Runnable
                public final void run() {
                    ModifyMessageHandler modifyMessageHandler = this.a;
                    Triple triple2 = triple;
                    RequestItem requestItem2 = requestItem;
                    modifyMessageHandler.getClass();
                    if (triple2 != null) {
                        if (triple2.getFirst() != null) {
                            modifyMessageHandler.n3(triple2.getFirst());
                            modifyMessageHandler.getObserverUtils().onUpdateMessage((List) triple2.getSecond(), -1);
                        } else {
                            modifyMessageHandler.l3(IMError.LIZ(requestItem2));
                        }
                        if (triple2.getThird() != null) {
                            ObserverUtils observerUtils = modifyMessageHandler.getObserverUtils();
                            Conversation conversation3 = (Conversation) triple2.getThird();
                            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                            builder.withConversation((Conversation) triple2.getThird());
                            builder.withOldReason(2);
                            builder.withNewReason(IMEnum.ConversationChangeReason.EDIT_CONTENT);
                            builder.from("ModifyMessageHandler");
                            observerUtils.onUpdateConversation(conversation3, builder.build());
                            return;
                        }
                        return;
                    }
                    modifyMessageHandler.l3(IMError.LIZ(requestItem2));
                }
            });
            return;
        }
        l3(IMError.LIZ(requestItem));
    }
}
