package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C0FQE;
import X.C1723450uqC;
import X.C1838840xqJ;
import X.C1839130xqm;
import X.C397250Fb6;
import X.InterfaceC1838920xqR;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupQRShowRoute extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getParam("conversation_id"));
        if (conversationLJII == null || !C397250Fb6.LJ(conversationLJII, C0FQE.LIZ()) || conversationLJII.getMember().getRole() != GroupRole.OWNER.getValue()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context != null && (context instanceof FragmentActivity)) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(bundle.getString("conversation_id"));
            if (conversationLJII == null) {
                return Boolean.TRUE;
            }
            InterfaceC1838920xqR interfaceC1838920xqRLJI = C1838840xqJ.LIZIZ.LJI();
            String conversationId = conversationLJII.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            interfaceC1838920xqRLJI.LIZJ(context, new C1839130xqm(conversationId, getParam("enter_from"), getParam("enter_method")));
            String param = getParam("enter_from");
            if (param == null) {
                param = "";
            }
            ChatProfileLogger.LIZIZ(conversationLJII, param);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
