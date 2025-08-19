package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.internal.link.handler.conversation.MarkConversationReadHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ClearConversationMessageV2RequestBody;
import com.bytedance.im.core.proto.ClearConversationMessageV2ResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ClearConversationMessageV2Handler extends IMBaseHandler<ClearConversationMessageV2ResponseBody> {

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
    public final boolean z3(RequestItem requestItem) {
        Response response;
        ResponseBody responseBody;
        if (requestItem != null && requestItem.p3() && (response = requestItem.e) != null && (responseBody = response.body) != null && responseBody.clear_conversation_message_v2_body != null) {
            return true;
        }
        return false;
    }

    public final void F3(final String str) {
        if (str != null && str.length() != 0) {
            executeDB(new DbTaskParams("ClearConversationMessageV2Handler_clearConversationMessage", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.ClearConversationMessageV2Handler$clearConversationMessage$task$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    boolean z;
                    long sortOrder;
                    final Conversation conversationLJLILLLLZI = this.a.getConversationListModel().LJLILLLLZI(str, false);
                    if (conversationLJLILLLLZI == null) {
                        ClearConversationMessageV2Handler clearConversationMessageV2Handler = this.a;
                        clearConversationMessageV2Handler.k3(RequestItem.g3(clearConversationMessageV2Handler.imSdkContext, -1017));
                    } else {
                        this.a.logi("ClearConversationMessageV2Handler", "start clear conversation");
                        ClearConversationMessageV2Handler clearConversationMessageV2Handler2 = this.a;
                        String str2 = str;
                        clearConversationMessageV2Handler2.getClass();
                        new MarkConversationReadHandler(clearConversationMessageV2Handler2.imSdkContext).I3(str2, false);
                        long jMax = Math.max(conversationLJLILLLLZI.getLastMessageIndex(), this.a.getIMMsgDaoDelegate().getMaxIndexV1(str));
                        long jMax2 = Math.max(conversationLJLILLLLZI.getMaxIndexV2(), this.a.getIMMsgDaoDelegate().getMaxIndexV2(str));
                        ClearConversationMessageV2Handler clearConversationMessageV2Handler3 = this.a;
                        if (ImSupportThreadSettings.LIZ(clearConversationMessageV2Handler3.imSdkContext) && conversationLJLILLLLZI.isGroupChat()) {
                            Iterator<String> it = clearConversationMessageV2Handler3.getIMConversationDaoDelegate().LJIIJ(conversationLJLILLLLZI.getConversationShortId()).iterator();
                            while (it.hasNext()) {
                                clearConversationMessageV2Handler3.getCommandMessageHandler().j3(it.next(), false);
                            }
                        }
                        boolean z2 = true;
                        if (!clearConversationMessageV2Handler3.getIMMsgDaoDelegate().forceDeleteMsgByMinIndex(conversationLJLILLLLZI.getConversationId(), jMax) && clearConversationMessageV2Handler3.getIMMsgDaoDelegate().hasMsgWhenOrderLessMinIndex(conversationLJLILLLLZI.getConversationId(), jMax)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        ClearConversationMessageV2Handler clearConversationMessageV2Handler4 = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("clear msg result ");
                        sb.append(z);
                        clearConversationMessageV2Handler4.logi("ClearConversationMessageV2Handler", StringBuilderCache.release(sb));
                        ClearConversationMessageV2Handler clearConversationMessageV2Handler5 = this.a;
                        clearConversationMessageV2Handler5.getSPUtils().J4(jMax, conversationLJLILLLLZI.getConversationId());
                        conversationLJLILLLLZI.setMinIndex(jMax);
                        conversationLJLILLLLZI.setMinIndexV2(jMax2);
                        Conversation conversation = clearConversationMessageV2Handler5.getIMConversationDaoDelegate().getConversation(conversationLJLILLLLZI.getConversationId());
                        if (conversation != null) {
                            conversationLJLILLLLZI.setLastMessage(conversation.getLastMessage());
                            conversationLJLILLLLZI.setLastHintMessage(conversation.getLastHintMessage());
                        } else {
                            conversationLJLILLLLZI.setLastMessage(null);
                            conversationLJLILLLLZI.setLastHintMessage(null);
                        }
                        if (!clearConversationMessageV2Handler5.getIMConversationDaoDelegate().updateConversationMinIndex(conversationLJLILLLLZI.getConversationId(), jMax, jMax2) && clearConversationMessageV2Handler5.getIMConversationDaoDelegate().hasLocalConversation(conversationLJLILLLLZI.getConversationId())) {
                            z2 = false;
                        }
                        ClearConversationMessageV2Handler clearConversationMessageV2Handler6 = this.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("update conversation result ");
                        sb2.append(z2);
                        clearConversationMessageV2Handler6.logi("ClearConversationMessageV2Handler", StringBuilderCache.release(sb2));
                        final ClearConversationMessageV2Handler clearConversationMessageV2Handler7 = this.a;
                        clearConversationMessageV2Handler7.getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.ClearConversationMessageV2Handler$notifyConversationUpdate$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ConversationListModel conversationListModel = clearConversationMessageV2Handler7.getConversationListModel();
                                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                builder.withConversation(conversationLJLILLLLZI);
                                builder.LIZ.LIZJ = true;
                                builder.withOldReason(2);
                                builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                                builder.from("clearConversationMessage");
                                conversationListModel.k1(builder.build());
                                clearConversationMessageV2Handler7.getObserverUtils().onClearMessage(conversationLJLILLLLZI.getConversationId(), true);
                            }
                        });
                        ClearConversationMessageV2Handler clearConversationMessageV2Handler8 = this.a;
                        clearConversationMessageV2Handler8.getClass();
                        if (conversationLJLILLLLZI.isStickTop() && conversationLJLILLLLZI.getSortOrder() > 0) {
                            sortOrder = conversationLJLILLLLZI.getSortOrder() - ((long) (Math.pow(10.0d, 13) * 50));
                            if (sortOrder <= 0) {
                                sortOrder = conversationLJLILLLLZI.getSortOrder();
                            }
                        } else {
                            sortOrder = conversationLJLILLLLZI.getSortOrder();
                        }
                        ClearConversationMessageV2RequestBody.Builder builder = new ClearConversationMessageV2RequestBody.Builder();
                        builder.conversation_id(conversationLJLILLLLZI.getConversationId());
                        builder.conversation_short_id(Long.valueOf(conversationLJLILLLLZI.getConversationShortId()));
                        builder.conversation_type(Integer.valueOf(conversationLJLILLLLZI.getConversationType()));
                        builder.last_message_index(Long.valueOf(conversationLJLILLLLZI.getMinIndex()));
                        builder.last_message_index_v2(Long.valueOf(conversationLJLILLLLZI.getMinIndexV2()));
                        builder.last_msg_badge_count(Integer.valueOf(conversationLJLILLLLZI.getBadgeCount()));
                        builder.mute_badge_count_infos(ConversationExtUtilKt.LJIIIIZZ(conversationLJLILLLLZI, clearConversationMessageV2Handler8.imSdkContext));
                        builder.last_message_time(Long.valueOf(sortOrder));
                        ClearConversationMessageV2RequestBody clearConversationMessageV2RequestBodyBuild = builder.build();
                        RequestBody.Builder builder2 = new RequestBody.Builder();
                        builder2.clear_conversation_message_v2_body(clearConversationMessageV2RequestBodyBuild);
                        RequestBody requestBodyBuild = builder2.build();
                        Intrinsics.checkNotNull(requestBodyBuild);
                        clearConversationMessageV2Handler8.C3(requestBodyBuild, new Object[0]);
                        this.a.logi("ClearConversationMessageV2Handler", "send request end");
                    }
                    return Unit.INSTANCE;
                }
            }));
        } else {
            IMError iMError = IMError.LIZIZ().LIZ;
            iMError.LIZ = -1;
            iMError.LIZJ = "conv id is null or empty";
            l3(iMError);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearConversationMessageV2Handler(IMSdkContext imSdkContext, IRequestListener<ClearConversationMessageV2ResponseBody> iRequestListener) {
        super(IMCMD.CLEAR_CONVERSATION_MESSAGE_V2.getValue(), imSdkContext, iRequestListener);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        Intrinsics.checkNotNullParameter(item, "item");
        boolean zZ3 = z3(item);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSuccess ");
        sb.append(zZ3);
        sb.append(" seqId:");
        sb.append(item.a);
        logi("ClearConversationMessageV2Handler", StringBuilderCache.release(sb));
        if (zZ3) {
            n3(item.e.body.clear_conversation_message_v2_body);
        } else {
            l3(IMError.LIZ(item));
        }
    }
}
