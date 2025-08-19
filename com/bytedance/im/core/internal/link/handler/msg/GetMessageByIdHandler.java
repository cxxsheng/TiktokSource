package com.bytedance.im.core.internal.link.handler.msg;

import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.msg.GetMessageByIdHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.GetMessageByIdRequestBody;
import com.bytedance.im.core.proto.GetMessageByIdResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import java.util.Map;

/* loaded from: classes37.dex */
public class GetMessageByIdHandler extends IMBaseHandler<Message> {
    public final LruCache<Long, Message> d;
    public final boolean e;
    public String f;
    public long g;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        if (!this.e) {
            return null;
        }
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.MSG);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_message_by_id_body != null && requestItem.e.body.get_message_by_id_body.msg_info != null && requestItem.e.body.get_message_by_id_body.msg_info.body != null) {
            return true;
        }
        return false;
    }

    public final void F3(long j, Conversation conversation) {
        GetMessageByIdRequestBody.Builder builder = new GetMessageByIdRequestBody.Builder();
        builder.conversation_id(conversation.getConversationId());
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.server_message_id(Long.valueOf(j));
        GetMessageByIdRequestBody getMessageByIdRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_message_by_id_body(getMessageByIdRequestBodyBuild);
        RequestBody requestBodyBuild = builder2.build();
        this.f = conversation.getConversationId();
        this.g = conversation.getMinIndex();
        B3(conversation.getInboxType(), requestBodyBuild, new Object[0]);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        boolean z;
        String str;
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        if (z3(requestItem)) {
            GetMessageByIdResponseBody getMessageByIdResponseBody = requestItem.e.body.get_message_by_id_body;
            long jMax = Math.max(this.g, getSPUtils().F3(this.f));
            if (!this.imSdkContext.isPigeon() && getMessageByIdResponseBody.msg_info.body.index_in_conversation.longValue() <= jMax) {
                IMError iMError = IMError.LIZIZ().LIZ;
                iMError.LIZ = -1010;
                iMError.LIZJ = "reach min index";
                l3(iMError);
                return;
            }
            Map<String, String> map = getMessageByIdResponseBody.msg_info.body.ext;
            if (map != null && map.containsKey("s:client_message_id") && !TextUtils.isEmpty(map.get("s:client_message_id"))) {
                str = map.get("s:client_message_id");
            } else {
                str = "";
            }
            final Message messageM3 = getConvertUtils().m3(null, getMessageByIdResponseBody.msg_info.body, str);
            messageM3.setMessageStatus(getMessageByIdResponseBody.msg_info.status);
            this.d.put(Long.valueOf(messageM3.getMsgId()), messageM3);
            if (!this.e) {
                executeDB(new DbTaskParams("GetMessageByIdHandler_handleResponse", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14f5
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        GetMessageByIdHandler getMessageByIdHandler = this.a;
                        getMessageByIdHandler.getIMMsgDaoDelegate().insertMessage(messageM3);
                        return Boolean.TRUE;
                    }
                }));
                n3(messageM3);
            } else {
                Integer num = requestItem.e.inbox_type;
                if (num == null) {
                    num = 0;
                }
                SaveMsgResult saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(num.intValue(), getMessageByIdResponseBody.msg_info.body, false, -1);
                if (saveMsgResultO3 != null && saveMsgResultO3.LIZIZ) {
                    n3(saveMsgResultO3.message);
                } else {
                    IMError iMError2 = IMError.LIZIZ().LIZ;
                    iMError2.LIZJ = "saveMessage fail";
                    l3(iMError2);
                }
            }
        } else {
            k3(requestItem);
        }
        IMMonitor.LJI(requestItem, z).LIZ();
    }

    public GetMessageByIdHandler(IMSdkContext iMSdkContext, IRequestListener<Message> iRequestListener, boolean z) {
        super(IMCMD.GET_MESSAGE_INFO_BY_SERVER_ID.getValue(), iMSdkContext, iRequestListener);
        this.d = new LruCache<>(getIMClient().getOptions().referMsgOptimizerCacheSize);
        this.e = z;
    }
}
