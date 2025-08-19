package com.bytedance.im.core.internal.link.handler.msg;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.msg.PullMarkMessageHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.TopMessageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes37.dex */
public class PullMarkMessageHandlerMultiInstanceExt extends MultiInstanceBaseObject {
    public PullMarkMessageHandlerMultiInstanceExt(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final void g3(long j, final String str) {
        List<TopMessageModel> topMessageModels;
        boolean z;
        final Conversation conversation = getConversationListModel().getConversation(str);
        if (conversation != null) {
            topMessageModels = conversation.getTopMessageModels();
            if (topMessageModels != null && !topMessageModels.isEmpty()) {
                final ArrayList arrayList = new ArrayList();
                for (TopMessageModel topMessageModel : topMessageModels) {
                    if (topMessageModel.getTopMessageId() != j) {
                        arrayList.add(topMessageModel);
                    }
                }
                if (arrayList.size() == topMessageModels.size()) {
                    logi("don't need update");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("oldTopMessageModels: ");
                sb.append(topMessageModels);
                sb.append(", newTopMessageModels: ");
                sb.append(arrayList);
                logi(StringBuilderCache.release(sb));
                ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14ea
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        PullMarkMessageHandlerMultiInstanceExt pullMarkMessageHandlerMultiInstanceExt = this.a;
                        Conversation conversation2 = conversation;
                        List<TopMessageModel> list = arrayList;
                        String str2 = str;
                        pullMarkMessageHandlerMultiInstanceExt.getClass();
                        try {
                            conversation2.setTopMessageModels(list);
                            String json = GsonUtil.getGson().toJson(list);
                            conversation2.addLocalKV("top_msg_models", json);
                            pullMarkMessageHandlerMultiInstanceExt.getIMConversationKvDaoDelegate().insertOrUpdateKV(str2, "top_msg_models", json);
                            return conversation2;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.ms.pul5", "lam69filtopmes1", "java/lang/Throwable", ProfileManager.VERSION);
                            pullMarkMessageHandlerMultiInstanceExt.loge(th.getMessage());
                            return null;
                        }
                    }
                };
                ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14ej
                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                    public final void LLIIJI(Object obj) {
                        this.a.getObserverUtils().onTopMessageUpdate((Conversation) obj);
                    }
                };
                if (enableKVSplit()) {
                    writeKvDB("PullMarkMessageHandlerMultiInstanceExt_checkFilterTopMessage", DbExePriority.LOW, iTaskRunnable, iTaskCallback);
                    return;
                }
                DbTaskParams dbTaskParams = new DbTaskParams("PullMarkMessageHandlerMultiInstanceExt_checkFilterTopMessage", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
                dbTaskParams.LJFF = iTaskCallback;
                executeDB(dbTaskParams);
                return;
            }
        } else {
            topMessageModels = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("topMessageModels invalid: ");
        if (topMessageModels == null) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        logi(StringBuilderCache.release(sb2));
    }
}
