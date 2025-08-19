package com.ss.android.ugc.aweme.im.incentive_chat.impl.router;

import X.C0FQE;
import X.C1723450uqC;
import X.C1726000uuJ;
import X.C1726060uuP;
import X.C1754620veT;
import X.C1855070yGU;
import X.InterfaceC1747650vTE;
import X.InterfaceC1854960yGJ;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IncentiveChatInviteRoute extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return super.doIsSupport(schema, sessionInfo);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute, X.InterfaceC1726190uuc
    public boolean isSupport(String schema, C1726000uuJ c1726000uuJ) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return super.isSupport(schema, c1726000uuJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        String relationId;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getParam("conversation_id"));
        if (conversationLJII == null) {
            return Boolean.FALSE;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "action_bar";
        linkedHashMap.put("enter_from", "action_bar");
        linkedHashMap.put("device_platform", "android");
        boolean zAreEqual = Intrinsics.areEqual(getParam("type"), "task_panel");
        if (conversationLJII.isSingleChat()) {
            linkedHashMap.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
            linkedHashMap.put("inviter_uid", String.valueOf(C0FQE.LIZIZ().getUid()));
            linkedHashMap.put("invitee_uid", String.valueOf(C1754620veT.LJ(conversationLJII.getConversationId())));
            String conversationId = conversationLJII.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            linkedHashMap.put("conversation_id", conversationId);
            linkedHashMap.put("conversation_short_id", String.valueOf(conversationLJII.getConversationShortId()));
            if (zAreEqual) {
                C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
                InterfaceC1854960yGJ interfaceC1854960yGJLJI = c1855070yGU.LJI();
                String conversationId2 = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                ChatRelation chatRelation = (ChatRelation) interfaceC1854960yGJLJI.LJJIIJ(conversationId2, false).getValue();
                if (chatRelation == null || (relationId = chatRelation.getRelationId()) == null) {
                    relationId = "";
                }
                linkedHashMap.put("relation_id", relationId);
                String param = getParam("enter_from");
                if (param != null) {
                    str = param;
                }
                linkedHashMap.put("enter_from", str);
                c1855070yGU.router().LIZIZ(0, linkedHashMap);
            } else {
                C1855070yGU.LIZIZ.router().LIZIZ(1, linkedHashMap);
            }
        } else {
            linkedHashMap.put("click_time", String.valueOf(System.currentTimeMillis()));
            InterfaceC1747650vTE interfaceC1747650vTERouter = C1855070yGU.LIZIZ.router();
            String conversationId3 = conversationLJII.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId3, "getConversationId(...)");
            C1726060uuP.LIZIZ(interfaceC1747650vTERouter.LIZ(conversationId3, conversationLJII.getConversationShortId(), null, null, linkedHashMap), "jump_to_incentive_chat");
        }
        return Boolean.TRUE;
    }
}
