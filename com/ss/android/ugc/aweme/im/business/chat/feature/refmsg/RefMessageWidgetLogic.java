package com.ss.android.ugc.aweme.im.business.chat.feature.refmsg;

import X.C1716790ufS;
import X.C1716850ufY;
import X.C1723450uqC;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RefMessageWidgetLogic extends NestedRipsLogic<C1716850ufY> {
    public final Lazy sessionInfo$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
    }

    public final SessionInfo getSessionInfo() {
        return (SessionInfo) this.sessionInfo$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefMessageWidgetLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.sessionInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 330));
    }

    public final void recordRefMsgId(long j, Map<String, String> map) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII == null || j == ConversationExtKt.LJJLIIIJJI(conversationLJII)) {
            return;
        }
        Map<String, String> localExt = conversationLJII.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append("");
        localExt.put("a:s_ref_msg_id", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(System.currentTimeMillis());
        sb2.append("");
        localExt.put("a:s_ref_msg_update_timestamp", StringBuilderCache.release(sb2));
        if (map != null) {
            localExt.put("a:text_msg_extras", GsonUtil.LJIIJJI(new C1716790ufS(String.valueOf(j), map)));
        }
        ConversationExtKt.LLLI(conversationLJII, localExt);
    }

    public final void onReferenceMsg(final Message message, final String str, final Map<String, String> map, final boolean z, final IMMember iMMember, final boolean z2) {
        Intrinsics.checkNotNullParameter(message, "message");
        setState(new Function1<C1716850ufY, C1716850ufY>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetLogic.onReferenceMsg.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C1716850ufY invoke(C1716850ufY c1716850ufY) {
                C1716850ufY setState = c1716850ufY;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                Message message2 = message;
                String str2 = str;
                Map<String, String> map2 = map;
                boolean z3 = z;
                IMMember iMMember2 = iMMember;
                Boolean boolValueOf = Boolean.valueOf(z2);
                setState.getClass();
                return new C1716850ufY(true, message2, str2, map2, z3, iMMember2, boolValueOf);
            }
        });
    }
}
