package com.bytedance.im.core.internal.manager;

import X.C20373514h0;
import X.C20373614h1;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandlerMultiInstanceExt;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationLastMsgInfoUpdateManager extends MultiInstanceBaseObject {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationLastMsgInfoUpdateManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final boolean h3(Conversation conversation, List<Message> list) {
        long orderIndex;
        long orderIndex2;
        boolean z;
        long orderIndex3;
        boolean z2;
        boolean z3;
        if (conversation == null || list == null || list.isEmpty()) {
            return false;
        }
        Message lastMessage = conversation.getLastMessage();
        getGetConversationInfoHandlerMultiInstanceExt().getClass();
        Message messageG3 = GetConversationInfoHandlerMultiInstanceExt.g3(list, new C20373514h0());
        long orderIndex4 = 0;
        if (messageG3 != null) {
            orderIndex = messageG3.getOrderIndex();
        } else {
            orderIndex = 0;
        }
        if (lastMessage != null) {
            orderIndex2 = lastMessage.getOrderIndex();
        } else {
            orderIndex2 = 0;
        }
        if (orderIndex > orderIndex2) {
            z = true;
            conversation.setLastMessage(messageG3);
        } else {
            z = false;
        }
        Message lastHintMessage = conversation.getLastHintMessage();
        GetConversationInfoHandlerMultiInstanceExt getConversationInfoHandlerMultiInstanceExt = getGetConversationInfoHandlerMultiInstanceExt();
        getConversationInfoHandlerMultiInstanceExt.getClass();
        Message messageG32 = GetConversationInfoHandlerMultiInstanceExt.g3(list, new C20373614h1(getConversationInfoHandlerMultiInstanceExt));
        if (messageG32 != null) {
            orderIndex3 = messageG32.getOrderIndex();
        } else {
            orderIndex3 = 0;
        }
        if (lastHintMessage != null) {
            orderIndex4 = lastHintMessage.getOrderIndex();
        }
        if (orderIndex3 > orderIndex4) {
            z2 = true;
            conversation.setLastHintMessage(messageG32);
        } else {
            z2 = false;
        }
        long orderTimestamp = conversation.getOrderTimestamp();
        long jH3 = getGetConversationInfoHandlerMultiInstanceExt().h3(list);
        if (jH3 > orderTimestamp) {
            z3 = true;
            conversation.setOrderTimestamp(jH3);
            conversation.setUnreadDemoteTime(jH3);
            conversation.setSortOrder(getAspectWrapper().l(conversation, "ConversationLastMsgInfoUpdateManager.updateLastMsgInfoToConversation"));
        } else {
            z3 = false;
        }
        if (!z && !z2 && !z3) {
            return false;
        }
        return true;
    }

    public final void g3(String str, final String from, List list) {
        Intrinsics.checkNotNullParameter(from, "from");
        boolean zLJJIJIL = false;
        if (str != null && str.length() != 0 && list != null && !list.isEmpty()) {
            final Conversation conversationI3 = getIMConversationDaoReadDelegate().i3(str);
            if (conversationI3 == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateLastMsgInfo: conversation is null, conversationId=");
                sb.append(str);
                sb.append(", from=");
                sb.append(from);
                logi("ConversationLastMsgUpdateManager", StringBuilderCache.release(sb));
                return;
            }
            getCheckDuplicateShortIdUtils().g3(conversationI3, list);
            if (h3(conversationI3, list)) {
                DbUpdateConversationParam.Builder builder = new DbUpdateConversationParam.Builder();
                builder.LIZJ = true;
                builder.LIZLLL = true;
                builder.LJ = true;
                builder.LJFF = true;
                builder.LJII = true;
                builder.LIZIZ = true;
                builder.LJIIIIZZ = true;
                zLJJIJIL = getIMConversationDaoDelegate().LJJIJIL(conversationI3, builder.LIZ());
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateLastMsgInfo: conversationId=");
            sb2.append(str);
            sb2.append(", updateResult=");
            sb2.append(zLJJIJIL);
            sb2.append(", from=");
            sb2.append(from);
            logi("ConversationLastMsgUpdateManager", StringBuilderCache.release(sb2));
            if (!zLJJIJIL || conversationI3 == null) {
                return;
            }
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.manager.ConversationLastMsgInfoUpdateManager$afterUpdateConversationLastMsgInfo$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Conversation conversation = this.a.getConversationListModel().getConversation(conversationI3.getConversationId());
                    if (conversation == null) {
                        return;
                    }
                    conversation.setLastMessage(conversationI3.getLastMessage());
                    conversation.setLastHintMessage(conversationI3.getLastHintMessage());
                    conversation.setOrderTimestamp(conversationI3.getOrderTimestamp());
                    ConversationListModel conversationListModel = this.a.getConversationListModel();
                    UpdateConversationInfo.Builder builder2 = new UpdateConversationInfo.Builder();
                    builder2.withConversation(conversation);
                    builder2.withOldReason(2);
                    builder2.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                    builder2.from(from);
                    conversationListModel.k1(builder2.build());
                }
            });
        }
    }
}
