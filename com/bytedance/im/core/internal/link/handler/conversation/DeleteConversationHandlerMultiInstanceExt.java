package com.bytedance.im.core.internal.link.handler.conversation;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.conversation.DeleteConversationHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.notdisplay.NotDisplayConversationManager$notDisplayConversation$task$1;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class DeleteConversationHandlerMultiInstanceExt extends MultiInstanceBaseObject {
    public DeleteConversationHandlerMultiInstanceExt(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final void h3(final String str, final NotDisplayConversationManager$notDisplayConversation$task$1.AnonymousClass1 anonymousClass1) {
        if (TextUtils.isEmpty(str)) {
            loge("mark delete, cid invalid");
        } else {
            getConversationListModel().LLJJL(str, false, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.DeleteConversationHandlerMultiInstanceExt.2
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    DeleteConversationHandlerMultiInstanceExt deleteConversationHandlerMultiInstanceExt = DeleteConversationHandlerMultiInstanceExt.this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mark delete, getConversation failed, error:");
                    sb.append(iMError);
                    deleteConversationHandlerMultiInstanceExt.loge(StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    String conversationId;
                    Conversation conversation2 = conversation;
                    DeleteConversationHandlerMultiInstanceExt deleteConversationHandlerMultiInstanceExt = DeleteConversationHandlerMultiInstanceExt.this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getConversation result:");
                    if (conversation2 != null) {
                        conversationId = conversation2.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    sb.append(conversationId);
                    deleteConversationHandlerMultiInstanceExt.logi(StringBuilderCache.release(sb));
                    if (conversation2 != null && conversation2.isStranger()) {
                        DeleteConversationHandlerMultiInstanceExt.this.logi("is stranger, do not mark delete");
                        return;
                    }
                    DeleteConversationHandler deleteConversationHandler = new DeleteConversationHandler(DeleteConversationHandlerMultiInstanceExt.this.imSdkContext, false, anonymousClass1);
                    String str2 = str;
                    deleteConversationHandler.j = true;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cid:");
                    sb2.append(str2);
                    sb2.append(", isStranger:");
                    sb2.append(deleteConversationHandler.d);
                    deleteConversationHandler.logi(StringBuilderCache.release(sb2));
                    Conversation conversation3 = deleteConversationHandler.getConversationListModel().getConversation(str2);
                    if (conversation3 == null) {
                        deleteConversationHandler.k3(RequestItem.g3(deleteConversationHandler.imSdkContext, -1017));
                    } else {
                        deleteConversationHandler.H3(conversation3, 1);
                    }
                }
            });
        }
    }

    public final void g3(final String str, final boolean z, final IRequestListener<String> iRequestListener) {
        if (TextUtils.isEmpty(str)) {
            loge("delete, cid invalid");
        } else {
            getConversationListModel().LLJJL(str, false, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.DeleteConversationHandlerMultiInstanceExt.1
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    DeleteConversationHandlerMultiInstanceExt deleteConversationHandlerMultiInstanceExt = DeleteConversationHandlerMultiInstanceExt.this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("delete, getConversation failed, error:");
                    sb.append(iMError);
                    deleteConversationHandlerMultiInstanceExt.loge(StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    String conversationId;
                    boolean z2;
                    Conversation conversation2 = conversation;
                    DeleteConversationHandlerMultiInstanceExt deleteConversationHandlerMultiInstanceExt = DeleteConversationHandlerMultiInstanceExt.this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getConversation result:");
                    if (conversation2 != null) {
                        conversationId = conversation2.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    sb.append(conversationId);
                    deleteConversationHandlerMultiInstanceExt.logi(StringBuilderCache.release(sb));
                    if (conversation2 != null && conversation2.isStranger()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    final DeleteConversationHandler deleteConversationHandler = new DeleteConversationHandler(DeleteConversationHandlerMultiInstanceExt.this.imSdkContext, z2, iRequestListener);
                    final String str2 = str;
                    final boolean z3 = z;
                    ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14hq
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            DeleteConversationHandler deleteConversationHandler2 = deleteConversationHandler;
                            String str3 = str2;
                            boolean z4 = z3;
                            deleteConversationHandler2.getClass();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("cid:");
                            sb2.append(str3);
                            sb2.append(", isLocal:");
                            sb2.append(z4);
                            sb2.append(", isStranger:");
                            sb2.append(deleteConversationHandler2.d);
                            deleteConversationHandler2.logi(StringBuilderCache.release(sb2));
                            Conversation conversation3 = deleteConversationHandler2.getConversationListModel().getConversation(str3);
                            if (conversation3 == null) {
                                deleteConversationHandler2.k3(RequestItem.g3(deleteConversationHandler2.imSdkContext, -1017));
                                return null;
                            }
                            if (!deleteConversationHandler2.imSdkContext.isPigeon()) {
                                deleteConversationHandler2.k = conversation3.getLastMessageIndex();
                            }
                            deleteConversationHandler2.k = Math.max(deleteConversationHandler2.k, deleteConversationHandler2.getIMMsgDaoDelegate().getMaxIndexV1(str3));
                            if (!deleteConversationHandler2.d) {
                                deleteConversationHandler2.getSPUtils().J4(deleteConversationHandler2.k, str3);
                                deleteConversationHandler2.F3(conversation3);
                                if (z4 || conversation3.isTemp()) {
                                    return null;
                                }
                                return new Pair(conversation3, Long.valueOf(deleteConversationHandler2.k));
                            }
                            if (!z4) {
                                return new Pair(conversation3, Long.valueOf(deleteConversationHandler2.k));
                            }
                            deleteConversationHandler2.F3(conversation3);
                            return null;
                        }
                    };
                    ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14ht
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj) {
                            Object obj2;
                            DeleteConversationHandler deleteConversationHandler2 = deleteConversationHandler;
                            Pair pair = (Pair) obj;
                            deleteConversationHandler2.getClass();
                            if (pair != null && (obj2 = pair.first) != null) {
                                deleteConversationHandler2.G3(((Long) pair.second).longValue(), (Conversation) obj2);
                            }
                        }
                    };
                    DbTaskParams dbTaskParams = new DbTaskParams("DeleteConversationHandler_delete", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
                    dbTaskParams.LJFF = iTaskCallback;
                    deleteConversationHandler.executeDB(dbTaskParams);
                }
            });
        }
    }
}
