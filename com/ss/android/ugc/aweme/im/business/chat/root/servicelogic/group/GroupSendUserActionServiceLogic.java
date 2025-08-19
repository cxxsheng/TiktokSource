package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C1723450uqC;
import X.C1745320vPT;
import X.InterfaceC1728110uxi;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.SendUserActionResponseBody;
import com.bytedance.im.core.proto.UserActionType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMEnterGroupSendUserActionEnable;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupSendUserActionServiceLogic extends RipsServiceLogic {
    public final GroupSessionInfo c;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        LJIILLIIL(UserActionType.ENTER_CONVERSATION);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onPause() {
        super.onPause();
        LJIILLIIL(UserActionType.EXIT_CONVERSATION);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupSendUserActionServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
        this.c = (GroupSessionInfo) sessionInfo;
    }

    public final void LJIILLIIL(UserActionType userActionType) {
        String conversationId;
        if (!((Boolean) IMEnterGroupSendUserActionEnable.LIZ.getValue()).booleanValue()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("action=");
        sb.append(userActionType);
        IMLog.LIZ(StringBuilderCache.release(sb));
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.c.getConversationId());
        if (conversationLJII != null && !conversationLJII.isTemp() && (conversationId = conversationLJII.getConversationId()) != null && conversationId.length() != 0) {
            Map<String, String> mapEmptyMap = MapsKt__MapsKt.emptyMap();
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            String conversationId2 = conversationLJII.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            messageOperatorImplLIZ.LJIIJ(userActionType, conversationId2, mapEmptyMap, new IRequestListener<SendUserActionResponseBody>() { // from class: X.0uWa
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMLog.e("SendUserAction", "onFailure");
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(SendUserActionResponseBody sendUserActionResponseBody) {
                    IMLog.LIZIZ("SendUserAction", "onSuccess");
                }
            });
        }
    }
}
