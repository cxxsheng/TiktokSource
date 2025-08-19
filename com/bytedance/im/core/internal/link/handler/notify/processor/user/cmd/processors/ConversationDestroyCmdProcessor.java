package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20357814eT;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationDestroyCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationDestroyCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC20357814eT
    public final FutureResult LJJIJ(int i, CommandMessage commandMessage, MessageBody msgBody) {
        boolean z;
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        IMConversationDaoReadDelegate iMConversationDaoReadDelegate = getIMConversationDaoReadDelegate();
        String str = msgBody.conversation_id;
        Integer conversation_type = msgBody.conversation_type;
        Intrinsics.checkNotNullExpressionValue(conversation_type, "conversation_type");
        conversation_type.intValue();
        final Conversation conversationK3 = iMConversationDaoReadDelegate.k3(str);
        if (conversationK3 != null && conversationK3.getCoreInfo() != null && conversationK3.isMember()) {
            String str2 = msgBody.ext.get("a:dissolve_history_invisible");
            HashMap map = new HashMap(conversationK3.getCoreInfo().getExt());
            map.put("a:dissolve_history_invisible", String.valueOf(str2));
            conversationK3.getCoreInfo().setExt(map);
            if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
                getIMConversationCoreDaoDelegate().LJJJJJL(conversationK3.getConversationId(), conversationK3.getCoreInfo());
            } else {
                getIMConversationDaoDelegate().updateConversation(conversationK3);
            }
        }
        boolean zDissolveConversation = getIMConversationDaoDelegate().dissolveConversation(msgBody.conversation_id);
        if (conversationK3 != null) {
            conversationK3.setDissolved(1);
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.ConversationDestroyCmdProcessor$dissolveConversation$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getConversationListModel().onDissolveConversation(conversationK3);
                }
            });
            ConversationSubInfo subInfo = conversationK3.getSubInfo();
            if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                getDelayTaskWrapperManager().a.r3(conversationK3.getInboxType(), msgBody.conversation_id);
                if (subInfo != null) {
                    getDelayTaskWrapperManager().b.j3(conversationK3.getInboxType(), Long.valueOf(subInfo.getShortId()));
                }
            } else {
                getWaitChecker().s3(conversationK3.getInboxType(), msgBody.conversation_id);
                if (subInfo != null) {
                    getWaitChecker().t3(conversationK3.getInboxType(), Long.valueOf(subInfo.getShortId()));
                }
            }
        }
        if (!zDissolveConversation) {
            if (getIMConversationDaoDelegate().getConversation(msgBody.conversation_id) == null) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dissolve conversation result is ");
            sb.append(z);
            sb.append(" conversationId is ");
            sb.append(msgBody.conversation_id);
            logi(StringBuilderCache.release(sb));
            if (!z) {
                FutureResult futureResult = new FutureResult();
                CmdResult cmdResult = new CmdResult(false, false, "");
                cmdResult.LIZJ = "dissolveConversation fail";
                futureResult.LIZ(cmdResult);
                return futureResult;
            }
        }
        FutureResult futureResult2 = new FutureResult();
        futureResult2.LIZ(new CmdResult(true, false, ""));
        return futureResult2;
    }
}
