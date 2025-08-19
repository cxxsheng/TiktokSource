package com.bytedance.im.core.internal.link.handler.msg;

import android.os.SystemClock;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.msg.ModifyMsgPropertyHander;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.im.core.proto.ModifyMessagePropertyRequestBody;
import com.bytedance.im.core.proto.ModifyMessagePropertyResponseBody;
import com.bytedance.im.core.proto.ModifyMessagePropertyStatus;
import com.bytedance.im.core.proto.ModifyPropertyBody;
import com.bytedance.im.core.proto.ModifyPropertyContent;
import com.bytedance.im.core.proto.OPERATION_TYPE;
import com.bytedance.im.core.proto.RequestBody;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes37.dex */
public final class ModifyMsgPropertyHander extends IMBaseHandler<ModifyMsgPropertyMsg> {
    public final boolean d;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.MSG);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem == null || !requestItem.p3() || requestItem.e == null || requestItem.e.body == null || requestItem.e.body.modify_message_property_body == null) {
            return false;
        }
        ModifyMessagePropertyStatus modifyMessagePropertyStatus = requestItem.e.body.modify_message_property_body.status;
        if (modifyMessagePropertyStatus != ModifyMessagePropertyStatus.MODIFY_PROPERTY_SUCCESS && modifyMessagePropertyStatus != ModifyMessagePropertyStatus.MODIFY_PROPERTY_REPEAT_REQUEST) {
            return false;
        }
        return true;
    }

    public final void G3(final ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        if (modifyMsgPropertyMsg != null) {
            if (modifyMsgPropertyMsg.invalid()) {
                if (modifyMsgPropertyMsg.getMute()) {
                    return;
                }
            } else {
                modifyMsgPropertyMsg.setMsgType(MessageType.MESSAGE_TYPE_UPDATE_MESSAGE_PROPERTY.getValue());
                modifyMsgPropertyMsg.getConversationId();
                final List<LocalPropertyItem> listF3 = F3(modifyMsgPropertyMsg);
                if (listF3 == null) {
                    return;
                }
                executeDB(new DbTaskParams("ModifyMsgPropertyHander_sendInner", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14pt
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        final ModifyMsgPropertyHander modifyMsgPropertyHander = this.a;
                        List<LocalPropertyItem> list = listF3;
                        ModifyMsgPropertyMsg modifyMsgPropertyMsg2 = modifyMsgPropertyMsg;
                        modifyMsgPropertyHander.getClass();
                        for (LocalPropertyItem localPropertyItem : list) {
                            modifyMsgPropertyHander.getIMMsgPropertyDaoDelegate().v0(localPropertyItem, modifyMsgPropertyMsg2.getConversationId());
                            if (!modifyMsgPropertyHander.d && localPropertyItem.status == 4) {
                                modifyMsgPropertyMsg2.removePropertyContent(localPropertyItem);
                            }
                        }
                        if (!modifyMsgPropertyMsg2.getMute()) {
                            final Message messageLLLII = modifyMsgPropertyHander.getIMMsgDaoDelegate().LLLII(modifyMsgPropertyMsg2.getConversationId(), modifyMsgPropertyMsg2.getClientMessageId());
                            if (modifyMsgPropertyHander.d) {
                                if (!modifyMsgPropertyHander.getCommonUtil().hasProperty(messageLLLII.getTableFlag(), 2L)) {
                                    modifyMsgPropertyHander.getIMMsgPropertyDaoDelegate().injectMessageProperties(messageLLLII);
                                }
                            } else if (messageLLLII != null) {
                            }
                            modifyMsgPropertyHander.getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14of
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i;
                                    ModifyMsgPropertyHander modifyMsgPropertyHander2 = modifyMsgPropertyHander;
                                    Message message = messageLLLII;
                                    modifyMsgPropertyHander2.getClass();
                                    List<Message> listSingletonList = Collections.singletonList(message);
                                    if (modifyMsgPropertyHander2.d) {
                                        i = 13;
                                    } else {
                                        i = -1;
                                    }
                                    modifyMsgPropertyHander2.getObserverUtils().onUpdateMessage(listSingletonList, i);
                                }
                            });
                        }
                        if (modifyMsgPropertyMsg2.getPropertyContentList() != null && !modifyMsgPropertyMsg2.getPropertyContentList().isEmpty()) {
                            ModifyPropertyBody.Builder builder = new ModifyPropertyBody.Builder();
                            builder.conversation_id(modifyMsgPropertyMsg2.getConversationId());
                            builder.conversation_type(Integer.valueOf(modifyMsgPropertyMsg2.getConversationType()));
                            builder.conversation_short_id(Long.valueOf(modifyMsgPropertyMsg2.getConversationShortId()));
                            builder.server_message_id(Long.valueOf(modifyMsgPropertyMsg2.getServerMessageId()));
                            builder.client_message_id(modifyMsgPropertyMsg2.getClientMessageId());
                            builder.modify_property_content(modifyMsgPropertyMsg2.getPropertyContentList());
                            ModifyPropertyBody modifyPropertyBodyBuild = builder.build();
                            ModifyMessagePropertyRequestBody.Builder builder2 = new ModifyMessagePropertyRequestBody.Builder();
                            builder2.property_list(modifyPropertyBodyBuild);
                            builder2.ticket(modifyMsgPropertyMsg2.getTicket());
                            ModifyMessagePropertyRequestBody modifyMessagePropertyRequestBodyBuild = builder2.build();
                            RequestBody.Builder builder3 = new RequestBody.Builder();
                            builder3.modify_message_property_body(modifyMessagePropertyRequestBodyBuild);
                            modifyMsgPropertyHander.B3(modifyMsgPropertyMsg2.getInboxType(), builder3.build(), modifyMsgPropertyMsg2);
                        }
                        return Boolean.TRUE;
                    }
                }));
                return;
            }
        }
        k3(RequestItem.g3(this.imSdkContext, -1015));
        getObserverUtils().onSendModifyPropertyMsg(-1015, modifyMsgPropertyMsg);
    }

    public final List<LocalPropertyItem> F3(ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        List<ModifyPropertyContent> propertyContentList;
        if (modifyMsgPropertyMsg == null || (propertyContentList = modifyMsgPropertyMsg.getPropertyContentList()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ModifyPropertyContent modifyPropertyContent : propertyContentList) {
            if (modifyPropertyContent.operation != null) {
                LocalPropertyItem localPropertyItem = new LocalPropertyItem();
                localPropertyItem.msgUuid = modifyMsgPropertyMsg.getClientMessageId();
                localPropertyItem.conversationId = modifyMsgPropertyMsg.getConversationId();
                localPropertyItem.uid = Long.valueOf(getUid());
                localPropertyItem.sec_uid = getSecUid();
                localPropertyItem.idempotent_id = modifyPropertyContent.idempotent_id;
                localPropertyItem.key = modifyPropertyContent.key;
                localPropertyItem.value = modifyPropertyContent.value;
                localPropertyItem.status = 1;
                localPropertyItem.create_time = Long.valueOf(System.currentTimeMillis());
                if (modifyPropertyContent.operation.getValue() == OPERATION_TYPE.ADD_PROPERTY_ITEM.getValue()) {
                    localPropertyItem.deleted = 0;
                } else if (modifyPropertyContent.operation.getValue() == OPERATION_TYPE.REMOVE_PROPERTY_ITEM.getValue()) {
                    localPropertyItem.deleted = 1;
                }
                arrayList.add(localPropertyItem);
            }
        }
        return arrayList;
    }

    public ModifyMsgPropertyHander(IMSdkContext iMSdkContext, IRequestListener<ModifyMsgPropertyMsg> iRequestListener) {
        super(IMCMD.SET_MESSAGE_PROPERTY.getValue(), iMSdkContext, iRequestListener);
        this.d = false;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.14ps] */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) {
        final ModifyMsgPropertyMsg modifyMsgPropertyMsg;
        long jLongValue;
        if (requestItem == null || (modifyMsgPropertyMsg = (ModifyMsgPropertyMsg) requestItem.k3(0)) == null) {
            return;
        }
        final boolean zZ3 = z3(requestItem);
        final ?? r5 = new ITaskCallback() { // from class: X.14ps
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                ModifyMsgPropertyHander modifyMsgPropertyHander = this.a;
                ModifyMsgPropertyMsg modifyMsgPropertyMsg2 = modifyMsgPropertyMsg;
                RequestItem requestItem2 = requestItem;
                boolean z = zZ3;
                modifyMsgPropertyHander.getClass();
                ModifyMessagePropertyStatus modifyMsgPropertyStatus = modifyMsgPropertyMsg2.getModifyMsgPropertyStatus();
                if (modifyMsgPropertyStatus != ModifyMessagePropertyStatus.MODIFY_PROPERTY_SUCCESS && modifyMsgPropertyStatus != ModifyMessagePropertyStatus.MODIFY_PROPERTY_REPEAT_REQUEST) {
                    if (!modifyMsgPropertyMsg2.getMute()) {
                        modifyMsgPropertyHander.k3(RequestItem.g3(modifyMsgPropertyHander.imSdkContext, -1010));
                        modifyMsgPropertyHander.getObserverUtils().onSendModifyPropertyMsg(-1010, modifyMsgPropertyMsg2);
                    }
                } else if (!modifyMsgPropertyMsg2.getMute()) {
                    modifyMsgPropertyHander.n3(modifyMsgPropertyMsg2);
                    modifyMsgPropertyHander.getObserverUtils().onSendModifyPropertyMsg(IMEnum.StatusCode.OK, modifyMsgPropertyMsg2);
                }
                IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, z);
                iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", modifyMsgPropertyMsg2.getConversationId());
                iMEventMonitorBuilderLJI.LIZJ.put(PushMessageHelper.MESSAGE_TYPE, Integer.valueOf(modifyMsgPropertyMsg2.getMsgType()));
                iMEventMonitorBuilderLJI.LIZJ.put("message_uuid", modifyMsgPropertyMsg2.getClientMessageId());
                iMEventMonitorBuilderLJI.LIZ();
            }
        };
        ModifyMessagePropertyStatus modifyMessagePropertyStatus = ModifyMessagePropertyStatus.MODIFY_PROPERTY_INTERNAL_ERROR;
        if (requestItem.e != null && requestItem.e.body != null && requestItem.e.body.modify_message_property_body != null) {
            ModifyMessagePropertyResponseBody modifyMessagePropertyResponseBody = requestItem.e.body.modify_message_property_body;
            modifyMessagePropertyStatus = modifyMessagePropertyResponseBody.status;
            Long l = modifyMessagePropertyResponseBody.version;
            if (l == null) {
                jLongValue = 0;
            } else {
                jLongValue = l.longValue();
            }
        } else {
            jLongValue = 0;
        }
        modifyMsgPropertyMsg.setModifyMsgPropertyStatus(modifyMessagePropertyStatus);
        IMEventMonitorBuilder iMEventMonitorBuilderLIZIZ = IMEventMonitorBuilder.LIZIZ(this.imSdkContext);
        iMEventMonitorBuilderLIZIZ.LIZ = "core";
        iMEventMonitorBuilderLIZIZ.LIZIZ = "message_set_property_insert";
        iMEventMonitorBuilderLIZIZ.LIZJ.put("duration", Long.valueOf(SystemClock.uptimeMillis() - requestItem.i));
        iMEventMonitorBuilderLIZIZ.LIZJ.put("conversation_id", modifyMsgPropertyMsg.getConversationId());
        iMEventMonitorBuilderLIZIZ.LIZJ.put(PushMessageHelper.MESSAGE_TYPE, Integer.valueOf(modifyMsgPropertyMsg.getMsgType()));
        iMEventMonitorBuilderLIZIZ.LIZJ.put("message_uuid", modifyMsgPropertyMsg.getClientMessageId());
        iMEventMonitorBuilderLIZIZ.LIZ();
        ModifyMsgPropertyMsg modifyMsgPropertyMsgCopy = modifyMsgPropertyMsg.copy();
        modifyMsgPropertyMsgCopy.setPropertyContentList(null);
        List<LocalPropertyItem> listF3 = F3(modifyMsgPropertyMsg);
        if (listF3 != null) {
            Iterator it = ((ArrayList) listF3).iterator();
            while (it.hasNext()) {
                LocalPropertyItem localPropertyItemLLJZ = getIMMsgPropertyDaoDelegate().LLJZ(modifyMsgPropertyMsgCopy.getConversationId(), (LocalPropertyItem) it.next(), zZ3);
                if (localPropertyItemLLJZ != null) {
                    modifyMsgPropertyMsgCopy.addPropertyContent(localPropertyItemLLJZ);
                }
            }
            if (jLongValue > 0) {
                getIMMsgDaoDelegate().X1(jLongValue, modifyMsgPropertyMsg.getConversationId(), modifyMsgPropertyMsg.getClientMessageId());
            }
        }
        if (modifyMsgPropertyMsgCopy.getPropertyContentList() != null) {
            modifyMsgPropertyMsgCopy.setMute(false);
            G3(modifyMsgPropertyMsgCopy);
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14pu
            @Override // java.lang.Runnable
            public final void run() {
                r5.LLIIJI(modifyMsgPropertyMsg);
            }
        });
    }

    public ModifyMsgPropertyHander(IMSdkContext iMSdkContext, boolean z, IRequestListener<ModifyMsgPropertyMsg> iRequestListener) {
        super(IMCMD.SET_MESSAGE_PROPERTY.getValue(), iMSdkContext, iRequestListener);
        this.d = false;
        this.d = z;
    }
}
