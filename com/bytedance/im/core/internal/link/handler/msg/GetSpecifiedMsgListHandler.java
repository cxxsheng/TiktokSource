package com.bytedance.im.core.internal.link.handler.msg;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.msg.GetSpecifiedMsgListHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.GetConversationSpecifiedMessageListResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class GetSpecifiedMsgListHandler extends IMBaseHandler<List<Message>> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.conversation_specified_message_list_body != null) {
            return true;
        }
        return false;
    }

    public GetSpecifiedMsgListHandler(IMSdkContext iMSdkContext, IPageRequestListener<List<Message>> iPageRequestListener) {
        super(IMCMD.GET_CONVERSATION_SPECIFIED_MESSAGE_LIST.getValue(), iMSdkContext, iPageRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3() && z3(requestItem)) {
            final String str = (String) requestItem.k3(0);
            final GetConversationSpecifiedMessageListResponseBody getConversationSpecifiedMessageListResponseBody = requestItem.e.body.conversation_specified_message_list_body;
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14f9
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() throws Throwable {
                    boolean z;
                    final GetSpecifiedMsgListHandler getSpecifiedMsgListHandler = this.a;
                    RequestItem requestItem2 = requestItem;
                    String str2 = str;
                    GetConversationSpecifiedMessageListResponseBody getConversationSpecifiedMessageListResponseBody2 = getConversationSpecifiedMessageListResponseBody;
                    getSpecifiedMsgListHandler.logi("processResponse");
                    Integer num = requestItem2.e.inbox_type;
                    if (num == null) {
                        num = 0;
                    }
                    final int iIntValue = num.intValue();
                    final List<MessageBody> list = getConversationSpecifiedMessageListResponseBody2.message_list;
                    final boolean zBooleanValue = getConversationSpecifiedMessageListResponseBody2.has_more.booleanValue();
                    final ArrayList arrayList = new ArrayList();
                    ISQLiteDatabase iSQLiteDatabaseG3 = null;
                    try {
                        if (list != null) {
                            try {
                                final Conversation conversation = getSpecifiedMsgListHandler.getConversationListModel().getConversation(str2);
                                final long jF3 = getSpecifiedMsgListHandler.getSPUtils().F3(str2);
                                try {
                                    if (getSpecifiedMsgListHandler.getIMDBManager().o3()) {
                                        zBooleanValue = Boolean.TRUE.equals((Boolean) getSpecifiedMsgListHandler.getIMMessageDBProxy().v3(str2, "GetSpecifiedMsgListHandler.saveMsg", new Function0() { // from class: X.14f4
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return Boolean.valueOf(getSpecifiedMsgListHandler.F3(iIntValue, list, zBooleanValue, arrayList, conversation, jF3));
                                            }
                                        }));
                                    } else {
                                        iSQLiteDatabaseG3 = getSpecifiedMsgListHandler.getTransactionDelegate().g3("GetSpecifiedMsgListHandler.saveMsg");
                                        zBooleanValue = getSpecifiedMsgListHandler.F3(iIntValue, list, zBooleanValue, arrayList, conversation, jF3);
                                    }
                                    z = true;
                                    try {
                                        Collections.sort(arrayList);
                                    } catch (Exception e) {
                                        e = e;
                                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.ms.get76", "prres1", "java/lang/Exception", ProfileManager.VERSION);
                                        getSpecifiedMsgListHandler.loge("GetSpecifiedMsgListHandler saveMsg", e);
                                        getSpecifiedMsgListHandler.getIMPerfMonitor().V3(8, e);
                                        getSpecifiedMsgListHandler.getTransactionDelegate().h3(iSQLiteDatabaseG3, "GetSpecifiedMsgListHandler.saveMsg", z);
                                        return new Pair(Boolean.valueOf(zBooleanValue), arrayList);
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    z = false;
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.ms.get76", "prres1", "java/lang/Exception", ProfileManager.VERSION);
                                    getSpecifiedMsgListHandler.loge("GetSpecifiedMsgListHandler saveMsg", e);
                                    getSpecifiedMsgListHandler.getIMPerfMonitor().V3(8, e);
                                    getSpecifiedMsgListHandler.getTransactionDelegate().h3(iSQLiteDatabaseG3, "GetSpecifiedMsgListHandler.saveMsg", z);
                                    return new Pair(Boolean.valueOf(zBooleanValue), arrayList);
                                } catch (Throwable th) {
                                    th = th;
                                    z = false;
                                    getSpecifiedMsgListHandler.getTransactionDelegate().h3(iSQLiteDatabaseG3, "GetSpecifiedMsgListHandler.saveMsg", z);
                                    throw th;
                                }
                            } catch (Exception e3) {
                                e = e3;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            z = true;
                            Collections.sort(arrayList);
                        }
                        getSpecifiedMsgListHandler.getTransactionDelegate().h3(iSQLiteDatabaseG3, "GetSpecifiedMsgListHandler.saveMsg", z);
                        return new Pair(Boolean.valueOf(zBooleanValue), arrayList);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14e6
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    GetSpecifiedMsgListHandler getSpecifiedMsgListHandler = this.a;
                    GetConversationSpecifiedMessageListResponseBody getConversationSpecifiedMessageListResponseBody2 = getConversationSpecifiedMessageListResponseBody;
                    Pair pair = (Pair) obj;
                    getSpecifiedMsgListHandler.getClass();
                    getSpecifiedMsgListHandler.o3(pair.second, getConversationSpecifiedMessageListResponseBody2.next_offset.longValue(), ((Boolean) pair.first).booleanValue());
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("GetSpecifiedMsgListHandler_handleResponse", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
            return;
        }
        k3(requestItem);
    }

    public final boolean F3(int i, List<MessageBody> list, boolean z, List<Message> list2, Conversation conversation, long j) {
        Message message;
        for (MessageBody messageBody : list) {
            Integer num = messageBody.status;
            if (num == null || num.intValue() != 1) {
                if (!this.imSdkContext.isPigeon() && conversation != null && messageBody.index_in_conversation.longValue() <= Math.max(j, conversation.getMinIndex())) {
                    z = false;
                } else {
                    SaveMsgResult saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(i, messageBody, true, 8);
                    if (saveMsgResultO3 != null && (message = saveMsgResultO3.message) != null) {
                        list2.add(message);
                    }
                }
            }
        }
        return z;
    }
}
