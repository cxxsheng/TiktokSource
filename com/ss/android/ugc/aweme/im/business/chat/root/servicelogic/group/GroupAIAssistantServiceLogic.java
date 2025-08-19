package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.InterfaceC1728110uxi;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupAIAssistantServiceLogic extends RipsServiceLogic {
    public final SessionInfo c;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onBootFinished() {
        super.onBootFinished();
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0ugP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jLongValue;
                Long l = (Long) this.a.getInjectionAware().LIZ(Long.class, "initReadCount");
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a.c.getConversationId());
                C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                if (c1838840xqJ.LJII().LIZ(this.a.c.getConversationId()) && !c1838840xqJ.LJII().LJI(this.a.c.getConversationId()) && ConversationExtKt.LLILL(conversationLJII) && ConversationExtKt.LLILZ(conversationLJII)) {
                    IMKevaConfig.Companion.getClass();
                    if (!C1750190vXK.LIZ().isPublicGroupAIGuideNoticeShown(this.a.c.getConversationId()) && jLongValue >= c1838840xqJ.LJII().LJFF()) {
                        C1750190vXK.LIZ().setPublicGroupAIGuideNoticeShown(this.a.c.getConversationId(), true);
                        c1838840xqJ.LJII().LIZIZ(conversationLJII);
                    }
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAIAssistantServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
