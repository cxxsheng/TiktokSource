package com.ss.android.ugc.aweme.im.utils;

import X.C1723450uqC;
import X.C1745320vPT;
import X.C20433614qh;
import X.C396240FYt;
import X.C503630JiI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.ClearConversationMessageV2ResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ClearMsgAction {
    public final String LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.ss.android.ugc.aweme.im.utils.ClearMsgAction$run$1] */
    public final void LIZ() {
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ);
        ConversationExtKt.LJJI(conversationLJII);
        MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
        String str = this.LIZ;
        ?? r1 = new IRequestListener<ClearConversationMessageV2ResponseBody>() { // from class: com.ss.android.ugc.aweme.im.utils.ClearMsgAction$run$1
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                String checkMsg;
                IMModuleTag iMModuleTag = IMModuleTag.CLEAR_MSG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error ");
                if (iMError != null) {
                    checkMsg = iMError.getCheckMsg();
                } else {
                    checkMsg = null;
                }
                sb.append(checkMsg);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                C503630JiI.LIZLLL(AFLambdaS304S0000000_8.get$arr$(245));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(ClearConversationMessageV2ResponseBody clearConversationMessageV2ResponseBody) {
                String str2;
                ClearConversationMessageV2ResponseBody clearConversationMessageV2ResponseBody2 = clearConversationMessageV2ResponseBody;
                IMModuleTag iMModuleTag = IMModuleTag.CLEAR_MSG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.LIZ);
                sb.append(" onClick success ");
                String str3 = null;
                if (clearConversationMessageV2ResponseBody2 != null) {
                    str2 = clearConversationMessageV2ResponseBody2.show_empty_conv;
                } else {
                    str2 = null;
                }
                sb.append(str2);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (clearConversationMessageV2ResponseBody2 != null) {
                    str3 = clearConversationMessageV2ResponseBody2.show_empty_conv;
                }
                if (!Intrinsics.areEqual(str3, ProfileManager.VERSION)) {
                    ConversationExtKt.LJII(conversationLJII);
                }
                EventBusWrapper.post(new C396240FYt(this.a.LIZ));
                C503630JiI.LIZLLL(AFLambdaS304S0000000_8.get$arr$(246));
            }
        };
        messageOperatorImplLIZ.getClass();
        C20433614qh.LJIIZILJ().LJJLIIIJJIZ(str, r1);
    }

    public ClearMsgAction(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
    }
}
