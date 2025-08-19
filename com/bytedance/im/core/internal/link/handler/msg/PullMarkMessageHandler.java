package com.bytedance.im.core.internal.link.handler.msg;

import X.C20365514fi;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.msg.PullMarkMessageHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.MarkMessageListModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.TopMessageModel;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageExtraInfo;
import com.bytedance.im.core.proto.PullMarkMessageRequestBody;
import com.bytedance.im.core.proto.PullMarkMessageResponseBody;
import com.bytedance.im.core.proto.Request;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class PullMarkMessageHandler extends IMBaseHandler<MarkMessageListModel> {
    public PullMarkMessageHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.PULL_MARK_MESSAGE.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e != null && requestItem.e.body != null && requestItem.e.status_code.intValue() == 0 && requestItem.e.body.pull_mark_message_body != null) {
            return true;
        }
        return false;
    }

    public PullMarkMessageHandler(IMSdkContext iMSdkContext, IRequestListener<MarkMessageListModel> iRequestListener) {
        super(IMCMD.PULL_MARK_MESSAGE.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        PullMarkMessageRequestBody pullMarkMessageRequestBody;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        RequestBody requestBody;
        if (requestItem.p3() && z3(requestItem)) {
            PullMarkMessageResponseBody pullMarkMessageResponseBody = requestItem.e.body.pull_mark_message_body;
            MarkMessageListModel markMessageListModel = new MarkMessageListModel();
            Boolean bool = pullMarkMessageResponseBody.has_more;
            if (bool != null) {
                markMessageListModel.LIZ = bool.booleanValue();
            }
            Long l = pullMarkMessageResponseBody.next_cursor;
            if (l != null) {
                markMessageListModel.LIZIZ = l.longValue();
            }
            List arrayList = pullMarkMessageResponseBody.messages;
            if (arrayList == null || arrayList.isEmpty()) {
                logd("MessageBody list, null or empty");
                arrayList = new ArrayList();
            }
            final ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (true) {
                String str2 = "";
                pullMarkMessageRequestBody = null;
                if (!it.hasNext()) {
                    break;
                }
                MessageBody messageBody = (MessageBody) it.next();
                Map<String, String> map = messageBody.ext;
                if (map != null && map.containsKey("s:client_message_id") && !TextUtils.isEmpty(map.get("s:client_message_id"))) {
                    str2 = map.get("s:client_message_id");
                }
                arrayList2.add(getConvertUtils().m3(null, messageBody, str2));
            }
            if (arrayList2.isEmpty()) {
                logi("messages is nullOrEmpty");
            } else {
                DbTaskParams dbTaskParams = new DbTaskParams("PullMarkMessageHandler_saveTopMessageIfLocalNotExist", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14ec
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        PullMarkMessageHandler pullMarkMessageHandler = this.a;
                        List<Message> list = arrayList2;
                        pullMarkMessageHandler.getClass();
                        for (Message message : list) {
                            if (pullMarkMessageHandler.getIMMsgDaoDelegate().LJJZZI(message.getMsgId(), message.getConversationId()) == null) {
                                pullMarkMessageHandler.getIMMsgDaoDelegate().updateMessage(message, true, true);
                            }
                        }
                        return null;
                    }
                });
                dbTaskParams.LJI = getExecutorFactory().LLLLLLLLL();
                executeDB(dbTaskParams);
            }
            markMessageListModel.LIZJ = arrayList2;
            Request request = requestItem.d;
            if (request != null && (requestBody = request.body) != null) {
                pullMarkMessageRequestBody = requestBody.pull_mark_message_body;
            }
            if (getIMClient().getBridge().canSeeTopMsg(pullMarkMessageRequestBody.conversation_id)) {
                List<MessageExtraInfo> arrayList3 = pullMarkMessageResponseBody.msg_extras;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                }
                markMessageListModel.LIZLLL = arrayList3;
                if (C20365514fi.LIZ[pullMarkMessageRequestBody.action_type.ordinal()] == 1) {
                    List<Message> list = markMessageListModel.LIZJ;
                    List<MessageExtraInfo> list2 = markMessageListModel.LIZLLL;
                    ArrayList arrayList4 = (ArrayList) list;
                    if (arrayList4.size() != list2.size()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("topMessages size: ");
                        sb.append(arrayList4.size());
                        sb.append(", messageExtraInfos size: ");
                        sb.append(list2.size());
                        logi(StringBuilderCache.release(sb));
                    } else {
                        final String str3 = pullMarkMessageRequestBody.conversation_id;
                        final Conversation conversation = getConversationListModel().getConversation(str3);
                        if (conversation == null) {
                            logi("conversation is null");
                        } else {
                            HashSet hashSet = new HashSet();
                            try {
                                List list3 = (List) GsonUtil.getGson().fromJson(conversation.getLocalKV("top_msg_models"), new TypeToken<List<TopMessageModel>>(this) { // from class: com.bytedance.im.core.internal.link.handler.msg.PullMarkMessageHandler.1
                                }.getType());
                                for (int i = 0; i < list3.size(); i++) {
                                    if (((TopMessageModel) list3.get(i)).getHasClicked()) {
                                        hashSet.add(Long.valueOf(((TopMessageModel) list3.get(i)).getTopMessageId()));
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.ms.pul3", "prtopme", "java/lang/Throwable", ProfileManager.VERSION);
                                loge(th.toString());
                            }
                            List<TopMessageModel> topMessageModels = conversation.getTopMessageModels();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("localTopMessageModels: ");
                            sb2.append(topMessageModels);
                            logi(StringBuilderCache.release(sb2));
                            if (topMessageModels != null) {
                                for (int i2 = 0; i2 < topMessageModels.size(); i2++) {
                                    if (topMessageModels.get(i2).getHasClicked()) {
                                        hashSet.add(Long.valueOf(topMessageModels.get(i2).getTopMessageId()));
                                    }
                                }
                            }
                            final ArrayList arrayList5 = new ArrayList();
                            int size = arrayList4.size();
                            for (int i3 = 0; i3 < size; i3++) {
                                Message message = (Message) arrayList4.get(i3);
                                if (message != null) {
                                    if (!"true".equals(message.getExt().get("s:is_recalled")) && !"true".equals(message.getExt().get("s:recalled"))) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    boolean zIsDeleted = message.isDeleted();
                                    if (message.getIndex() > conversation.getMinIndex()) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean zLLLLZI = getMessageUtils().LLLLZI(message);
                                    MessageUtils messageUtils = getMessageUtils();
                                    messageUtils.getClass();
                                    Map<String, String> ext = message.getExt();
                                    if (ext != null && ext.containsKey("s:invisible") && (str = ext.get("s:invisible")) != null) {
                                        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(messageUtils.getUid());
                                        sb3.append("");
                                        String strRelease = StringBuilderCache.release(sb3);
                                        for (String str4 : strArrSplit) {
                                            if (str4.trim().equals(strRelease)) {
                                                z3 = true;
                                                break;
                                            }
                                        }
                                        z3 = false;
                                        boolean zEnableTop = getIMClient().getBridge().enableTop(message);
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("messageId: ");
                                        sb4.append(message.getMsgId());
                                        sb4.append(" ,cid: ");
                                        sb4.append(conversation.getConversationId());
                                        sb4.append(", isRecall: ");
                                        sb4.append(z);
                                        sb4.append(", isDeleted: ");
                                        sb4.append(zIsDeleted);
                                        sb4.append(", isMsgVisible: , isIndexValid: ");
                                        sb4.append(z2);
                                        sb4.append(", isMsgSelfVisible: ");
                                        sb4.append(zLLLLZI);
                                        sb4.append(", isMsgSelfInVisible: ");
                                        sb4.append(z3);
                                        logi(StringBuilderCache.release(sb4));
                                        if (z) {
                                        }
                                    } else {
                                        z3 = false;
                                        boolean zEnableTop2 = getIMClient().getBridge().enableTop(message);
                                        StringBuilder sb42 = StringBuilderCache.get();
                                        sb42.append("messageId: ");
                                        sb42.append(message.getMsgId());
                                        sb42.append(" ,cid: ");
                                        sb42.append(conversation.getConversationId());
                                        sb42.append(", isRecall: ");
                                        sb42.append(z);
                                        sb42.append(", isDeleted: ");
                                        sb42.append(zIsDeleted);
                                        sb42.append(", isMsgVisible: , isIndexValid: ");
                                        sb42.append(z2);
                                        sb42.append(", isMsgSelfVisible: ");
                                        sb42.append(zLLLLZI);
                                        sb42.append(", isMsgSelfInVisible: ");
                                        sb42.append(z3);
                                        logi(StringBuilderCache.release(sb42));
                                        if (z && !zIsDeleted && z2 && !zLLLLZI && !z3 && zEnableTop2) {
                                            long msgId = message.getMsgId();
                                            long jLongValue = list2.get(i3).sort_time.longValue();
                                            boolean zContains = hashSet.contains(Long.valueOf(msgId));
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("topMessageId: ");
                                            sb5.append(msgId);
                                            sb5.append(", topTime: ");
                                            sb5.append(jLongValue);
                                            sb5.append(", hasClicked: ");
                                            sb5.append(zContains);
                                            logi(StringBuilderCache.release(sb5));
                                            arrayList5.add(new TopMessageModel(msgId, jLongValue, zContains));
                                        }
                                    }
                                } else {
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("message: ");
                                    sb6.append(true);
                                    sb6.append(", conversation: ");
                                    sb6.append(false);
                                    logi(StringBuilderCache.release(sb6));
                                }
                            }
                            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14eb
                                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                public final Object LJLJLLL() {
                                    PullMarkMessageHandler pullMarkMessageHandler = this.a;
                                    List<TopMessageModel> list4 = arrayList5;
                                    Conversation conversation2 = conversation;
                                    String str5 = str3;
                                    pullMarkMessageHandler.getClass();
                                    try {
                                        String json = GsonUtil.getGson().toJson(list4);
                                        conversation2.setTopMessageModels(list4);
                                        String localKV = conversation2.getLocalKV("top_msg_models");
                                        String str6 = "";
                                        if (localKV == null) {
                                            localKV = "";
                                        }
                                        if (json != null) {
                                            str6 = json;
                                        }
                                        if (!TextUtils.equals(localKV, str6)) {
                                            conversation2.addLocalKV("top_msg_models", json);
                                            pullMarkMessageHandler.getIMConversationKvDaoDelegate().insertOrUpdateKV(str5, "top_msg_models", json);
                                            return json;
                                        }
                                        return json;
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.b.i.co.in.lin.ha.ms.pul3", "lam39topmes1", "java/lang/Throwable", ProfileManager.VERSION);
                                        pullMarkMessageHandler.loge(th2.getMessage());
                                        return null;
                                    }
                                }
                            };
                            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14ei
                                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                                public final void LLIIJI(Object obj) {
                                    PullMarkMessageHandler pullMarkMessageHandler = this.a;
                                    Conversation conversation2 = conversation;
                                    String str5 = (String) obj;
                                    pullMarkMessageHandler.getClass();
                                    if (str5 != null && !str5.isEmpty()) {
                                        pullMarkMessageHandler.getObserverUtils().onTopMessageUpdate(conversation2);
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("result: ");
                                        sb7.append(str5);
                                        pullMarkMessageHandler.logi(StringBuilderCache.release(sb7));
                                        return;
                                    }
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("result invalid: ");
                                    sb8.append(str5);
                                    pullMarkMessageHandler.logi(StringBuilderCache.release(sb8));
                                }
                            };
                            if (enableKVSplit()) {
                                writeKvDB("PullMarkMessageHandler_processTopMessage", DbExePriority.NORMAL, iTaskRunnable, iTaskCallback);
                            } else {
                                DbTaskParams dbTaskParams2 = new DbTaskParams("PullMarkMessageHandler_processTopMessage", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
                                dbTaskParams2.LJFF = iTaskCallback;
                                executeDB(dbTaskParams2);
                            }
                        }
                    }
                }
            }
            n3(markMessageListModel);
            IMMonitor.LJI(requestItem, true).LIZ();
            return;
        }
        logi(requestItem.i3());
        k3(requestItem);
        IMMonitor.LJI(requestItem, false).LIZ();
    }
}
