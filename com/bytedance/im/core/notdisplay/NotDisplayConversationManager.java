package com.bytedance.im.core.notdisplay;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.dependency.ISP;
import com.bytedance.im.core.internal.link.handler.conversation.DeleteConversationHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NotDisplayConversationManager extends MultiInstanceBaseObject {
    public final ConcurrentHashMap<String, Conversation> a;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotDisplayConversationManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = new ConcurrentHashMap<>();
    }

    public final boolean Jh(Conversation conversation) {
        String conversationId;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        if (conversationId == null) {
            return false;
        }
        if (!conversation.isDisplayed()) {
            this.a.put(conversationId, conversation);
            return true;
        }
        this.a.remove(conversationId);
        return false;
    }

    public final void g3(final Conversation conversation) {
        final String conversationId;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.notdisplay.NotDisplayConversationManager$notDisplayConversation$task$1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v4, types: [com.bytedance.im.core.notdisplay.NotDisplayConversationManager$notDisplayConversation$task$1$1] */
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    conversation.setDisplayed(2);
                    this.getIMConversationDaoDelegate().setConversationDisplayed(conversationId, 2);
                    long lastMessageOrderIndex = conversation.getLastMessageOrderIndex();
                    SPUtils sPUtils = this.getSPUtils();
                    String str = conversationId;
                    ISP isp = sPUtils.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mark_not_display_order_index_");
                    sb.append(str);
                    isp.putLong(StringBuilderCache.release(sb), Long.valueOf(lastMessageOrderIndex));
                    this.getSPUtils().w4(conversationId, false);
                    DeleteConversationHandlerMultiInstanceExt deleteConversationHandlerMultiInstanceExt = this.getDeleteConversationHandlerMultiInstanceExt();
                    String str2 = conversationId;
                    final NotDisplayConversationManager notDisplayConversationManager = this;
                    deleteConversationHandlerMultiInstanceExt.h3(str2, new IRequestListener<String>() { // from class: com.bytedance.im.core.notdisplay.NotDisplayConversationManager$notDisplayConversation$task$1.1
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(String str3) {
                            notDisplayConversationManager.logi("mark delete success");
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            NotDisplayConversationManager notDisplayConversationManager2 = notDisplayConversationManager;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("mark delete failed: ");
                            sb2.append(iMError);
                            notDisplayConversationManager2.loge(StringBuilderCache.release(sb2));
                        }
                    });
                    return Unit.INSTANCE;
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: com.bytedance.im.core.notdisplay.NotDisplayConversationManager$notDisplayConversation$callback$1
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    ConversationListModel conversationListModel = this.a.getConversationListModel();
                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                    builder.withConversation(conversation);
                    builder.LIZ.LIZJ = true;
                    builder.withOldReason(5);
                    builder.withNewReason(IMEnum.ConversationChangeReason.SETTING_INFO_CHANGE);
                    builder.from("notDisplayConversation");
                    conversationListModel.k1(builder.build());
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("NotDisplayConversationManager_notDisplayConversation", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
        }
    }
}
