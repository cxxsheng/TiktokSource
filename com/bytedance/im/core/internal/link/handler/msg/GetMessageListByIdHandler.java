package com.bytedance.im.core.internal.link.handler.msg;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.GetMessagesByIdListResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageInfo;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS315S0300000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetMessageListByIdHandler extends IMBaseHandler<List<? extends Message>> {
    public String d;
    public long e;
    public int f;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.MSG);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Response response;
        ResponseBody responseBody;
        GetMessagesByIdListResponseBody getMessagesByIdListResponseBody;
        if (requestItem != null && (response = requestItem.e) != null && (responseBody = response.body) != null && (getMessagesByIdListResponseBody = responseBody.get_messages_by_id_list_body) != null && getMessagesByIdListResponseBody.msg_info_list != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetMessageListByIdHandler(IMSdkContext imSdkContext, IRequestListener<List<Message>> iRequestListener) {
        super(IMCMD.GET_MESSAGES_INFO_BY_SERVER_ID_LIST.getValue(), imSdkContext, iRequestListener);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.d = "";
        this.e = -1L;
    }

    public final void F3(List<MessageInfo> list, List<Message> list2) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            MessageBody messageBody = ((MessageInfo) it.next()).body;
            if (messageBody != null) {
                long jMax = Math.max(this.e, getSPUtils().F3(this.d));
                if (this.imSdkContext.isPigeon() || messageBody.index_in_conversation.longValue() > jMax) {
                    SaveMsgResult saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(this.f, messageBody, false, -1);
                    if (saveMsgResultO3 != null && saveMsgResultO3.message != null) {
                        Message message = saveMsgResultO3.message;
                        Intrinsics.checkNotNullExpressionValue(message, "message");
                        list2.add(message);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        boolean z;
        List<MessageInfo> list;
        List<Message> arrayList;
        ResponseBody responseBody;
        GetMessagesByIdListResponseBody getMessagesByIdListResponseBody;
        Intrinsics.checkNotNullParameter(item, "item");
        boolean z2 = true;
        if (item.p3() && z3(item)) {
            z = true;
        } else {
            z = false;
        }
        Response response = item.e;
        ISQLiteDatabase iSQLiteDatabaseG3 = null;
        if (response != null && (responseBody = response.body) != null && (getMessagesByIdListResponseBody = responseBody.get_messages_by_id_list_body) != null) {
            list = getMessagesByIdListResponseBody.msg_info_list;
        } else {
            list = null;
        }
        if (z && list != null) {
            if (list.isEmpty()) {
                arrayList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                arrayList = new ArrayList<>();
                boolean zO3 = getIMDBManager().o3();
                try {
                    iSQLiteDatabaseG3 = getTransactionDelegate().g3("GetMessageListByIdHandler_processResponse");
                } finally {
                    try {
                        z2 = false;
                        getTransactionDelegate().h3(iSQLiteDatabaseG3, "GetMessageListByIdHandler_processResponse", z2);
                    } catch (Throwable th) {
                    }
                }
                if (zO3) {
                    getIMMessageDBProxy().v3(this.d, "GetMessageListByIdHandler_processResponse", new ALambdaS315S0300000_41(this, (GetMessageListByIdHandler) list, (List<MessageInfo>) arrayList, (List<Message>) 4));
                    z2 = false;
                    getTransactionDelegate().h3(iSQLiteDatabaseG3, "GetMessageListByIdHandler_processResponse", z2);
                } else {
                    F3(list, arrayList);
                    getTransactionDelegate().h3(iSQLiteDatabaseG3, "GetMessageListByIdHandler_processResponse", z2);
                }
            }
            n3(arrayList);
            return;
        }
        k3(item);
    }
}
