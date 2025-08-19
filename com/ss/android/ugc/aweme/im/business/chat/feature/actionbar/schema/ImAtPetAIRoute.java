package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1723450uqC;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.IMPetAIAcbATSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.ISingleChatAtApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ImAtPetAIRoute extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return IMPetAIAcbATSetting.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        String conversationId;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            IMLog2.LIZJ(IMModuleTag.PETAI, "at_pet_ai_chat_bot context is null");
            return Boolean.FALSE;
        }
        String param = getParam("conversation_id");
        if (param == null) {
            param = "";
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(param);
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            RipsScene ripsScene = RipsScene.ChatRoom;
            SessionInfo sessionInfo = (SessionInfo) RipsDslKt.getRipsValue(context, SessionInfo.class, null, ripsScene);
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            if (!Intrinsics.areEqual(conversationId, param)) {
                IMLog2.LJIIJ(IMModuleTag.PETAI, "conversationId not equal", null);
                return Boolean.FALSE;
            }
            ISingleChatAtApi iSingleChatAtApi = (ISingleChatAtApi) RipsDslKt.getRipsService(context, ISingleChatAtApi.class, ripsScene);
            if (iSingleChatAtApi != null) {
                iSingleChatAtApi.addAIMention(AFLambdaS392S0000000_34.get$arr$(22), "actionbar", null, null);
            }
            return Boolean.TRUE;
        }
        IMLog2.LJIIJ(IMModuleTag.PETAI, "conversation is null or not single chat", null);
        return Boolean.FALSE;
    }
}
