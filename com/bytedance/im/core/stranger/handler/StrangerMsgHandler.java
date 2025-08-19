package com.bytedance.im.core.stranger.handler;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.splitdb.transaction.TransactionDelegate;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class StrangerMsgHandler extends IMBaseHandler<List<Message>> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.RECEIVE_MESSAGE_DB;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.MSG);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.get_stranger_messages_body != null) {
            return true;
        }
        return false;
    }

    public StrangerMsgHandler(IMSdkContext iMSdkContext, IRequestListener<List<Message>> iRequestListener) {
        super(IMCMD.GET_STRANGER_MESSAGES_IN_CONVERSATION.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) throws Throwable {
        ISQLiteDatabase iSQLiteDatabaseG3;
        TransactionDelegate transactionDelegate;
        boolean z;
        if (requestItem.p3() && z3(requestItem)) {
            final List<MessageBody> list = requestItem.e.body.get_stranger_messages_body.messages;
            Integer num = requestItem.e.inbox_type;
            if (num == null) {
                num = 0;
            }
            final int iIntValue = num.intValue();
            if (list != null && !list.isEmpty()) {
                final ArrayList arrayList = new ArrayList();
                if (!list.isEmpty()) {
                    try {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("start, messages:");
                        sb.append(list.size());
                        logi(StringBuilderCache.release(sb));
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        if (getIMDBManager().o3()) {
                            getIMMessageDBProxy().v3(list.get(0).conversation_id, "save_stranger_msg_split", new Function0() { // from class: X.14fE
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    this.a.F3(iIntValue, list, arrayList);
                                    return null;
                                }
                            });
                            iSQLiteDatabaseG3 = null;
                        } else {
                            iSQLiteDatabaseG3 = getTransactionDelegate().g3("StrangerMsgHandler.saveMsg(String,List,boolean)");
                            try {
                                try {
                                    F3(iIntValue, list, arrayList);
                                } catch (Exception e) {
                                    e = e;
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.str3.ha.str22", "prres1", "java/lang/Exception", ProfileManager.VERSION);
                                    loge("LoadHistoryHandler saveMsg", e);
                                    transactionDelegate = getTransactionDelegate();
                                    z = false;
                                    transactionDelegate.h3(iSQLiteDatabaseG3, "StrangerMsgHandler.saveMsg(String,List,boolean)", z);
                                    getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14fD
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.a.n3(arrayList);
                                        }
                                    });
                                    IMMonitor.LJI(requestItem, true).LIZ();
                                    return;
                                }
                            } catch (Throwable th) {
                                th = th;
                                getTransactionDelegate().h3(iSQLiteDatabaseG3, "StrangerMsgHandler.saveMsg(String,List,boolean)", false);
                                throw th;
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("end, list:");
                        sb2.append(arrayList.size());
                        logi(StringBuilderCache.release(sb2));
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("duration", SystemClock.uptimeMillis() - jUptimeMillis);
                            jSONObject.put("msg_count", list.size());
                            jSONObject.put("msg_source", 1);
                            IMMonitor.LIZJ(this.imSdkContext, "im_save_msg_list_duration", jSONObject);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.i.co.str3.ha.str22", "prres1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        transactionDelegate = getTransactionDelegate();
                        z = true;
                    } catch (Exception e3) {
                        e = e3;
                        iSQLiteDatabaseG3 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        iSQLiteDatabaseG3 = null;
                        getTransactionDelegate().h3(iSQLiteDatabaseG3, "StrangerMsgHandler.saveMsg(String,List,boolean)", false);
                        throw th;
                    }
                    transactionDelegate.h3(iSQLiteDatabaseG3, "StrangerMsgHandler.saveMsg(String,List,boolean)", z);
                }
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14fD
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.n3(arrayList);
                    }
                });
            } else {
                logi("null or empty");
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14fC
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.n3(null);
                    }
                });
            }
            IMMonitor.LJI(requestItem, true).LIZ();
            return;
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.stranger.handler.StrangerMsgHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StrangerMsgHandler strangerMsgHandler = StrangerMsgHandler.this;
                RequestItem requestItem2 = requestItem;
                strangerMsgHandler.k3(requestItem2);
                IMMonitor.LJI(requestItem2, false).LIZ();
            }
        });
    }

    public final void F3(int i, List<MessageBody> list, List<Message> list2) {
        Message message;
        for (MessageBody messageBody : list) {
            Integer num = messageBody.status;
            if (num == null || num.intValue() != 1) {
                SaveMsgResult saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(i, messageBody, true, 1);
                if (saveMsgResultO3 != null && (message = saveMsgResultO3.message) != null) {
                    list2.add(message);
                }
            }
        }
    }
}
