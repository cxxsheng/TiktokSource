package com.bytedance.im.core.internal.link.handler.msg;

import com.bytedance.common.profilesdk.ProfileManager;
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
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS315S0300000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetRestoredMessageListByIdHandler extends IMBaseHandler<List<? extends Message>> {
    public static final String f;
    public String d;
    public int e;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    static {
        new Companion();
        f = ImsdkModuleTag.Recover_Msg.getTag();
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

    public final List<Message> G3(List<MessageInfo> list) {
        if (list.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        boolean zO3 = getIMDBManager().o3();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(f);
        sb.append("_processResponse");
        String strRelease = StringBuilderCache.release(sb);
        boolean z = false;
        ISQLiteDatabase iSQLiteDatabaseG3 = null;
        try {
            iSQLiteDatabaseG3 = getTransactionDelegate().g3(strRelease);
            if (zO3) {
                getIMMessageDBProxy().v3(this.d, strRelease, new ALambdaS315S0300000_41(this, (GetRestoredMessageListByIdHandler) list, (List<MessageInfo>) arrayList, (List<Message>) 5));
            } else {
                F3(list, arrayList);
                z = true;
            }
        } finally {
            try {
                return arrayList;
            } finally {
            }
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRestoredMessageListByIdHandler(IMSdkContext imSdkContext, IRequestListener<List<Message>> iRequestListener) {
        super(IMCMD.GET_MESSAGES_INFO_BY_SERVER_ID_LIST.getValue(), imSdkContext, iRequestListener);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.d = "";
        this.e = 1;
    }

    public final void F3(List<MessageInfo> list, List<Message> list2) {
        SaveMsgResult saveMsgResultO3;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            MessageBody messageBody = ((MessageInfo) it.next()).body;
            if (messageBody != null && (saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(this.e, messageBody, false, 14)) != null && saveMsgResultO3.message != null) {
                Message message = saveMsgResultO3.message;
                Intrinsics.checkNotNullExpressionValue(message, "message");
                list2.add(message);
            }
        }
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        boolean z;
        List<MessageInfo> list;
        List<Message> listG3;
        ResponseBody responseBody;
        GetMessagesByIdListResponseBody getMessagesByIdListResponseBody;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.p3() && z3(item)) {
            z = true;
        } else {
            z = false;
        }
        Response response = item.e;
        Integer numValueOf = null;
        if (response != null && (responseBody = response.body) != null && (getMessagesByIdListResponseBody = responseBody.get_messages_by_id_list_body) != null) {
            list = getMessagesByIdListResponseBody.msg_info_list;
        } else {
            list = null;
        }
        if (z && list != null) {
            try {
                listG3 = G3(list);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.ms.GetRestoredMessageListByIdHandler", "hres1", "java/lang/Throwable", ProfileManager.VERSION);
                loge("handleResponse, t");
            }
        } else {
            listG3 = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f);
        sb.append("_恢复会话内指定消息_result=");
        if (listG3 != null) {
            numValueOf = Integer.valueOf(listG3.size());
        }
        sb.append(numValueOf);
        sb.append("_cid=");
        sb.append(this.d);
        sb.append("_logId=");
        sb.append(item.LJLLI());
        logi(sb.toString());
        if (listG3 == null) {
            k3(item);
        } else {
            n3(listG3);
        }
    }
}
