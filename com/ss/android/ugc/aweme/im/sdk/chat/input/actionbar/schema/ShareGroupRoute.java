package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C0FQE;
import X.C1723450uqC;
import X.C1866710yZG;
import X.C397250Fb6;
import X.InterfaceC2249731Cum;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bd.im.model.share.MobParams;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ShareGroupRoute extends BaseActionbarRoute {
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
        if (!(context instanceof FragmentActivity)) {
            return Boolean.FALSE;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(bundle.getString("conversation_id"));
        if (conversationLJII == null) {
            return Boolean.TRUE;
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (!GroupConfigsManager.LJJL(conversationLJII)) {
            return Boolean.FALSE;
        }
        FragmentActivity activity = (FragmentActivity) context;
        MobParams mobParams = new MobParams("action_bar", null, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2249731Cum interfaceC2249731Cum = (InterfaceC2249731Cum) ((LinkedHashMap) GroupConfigsManager.LIZIZ).get(ConversationExtKt.LJJJLZIJ(conversationLJII));
        if (interfaceC2249731Cum != null) {
            interfaceC2249731Cum.LJJLIL(activity, conversationLJII, mobParams, "chat");
        }
        String param = getParam("conversation_id");
        String param2 = getParam("enter_from");
        String param3 = getParam("enter_method");
        String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(param)) {
            param = "";
        }
        map.put("conversation_id", param);
        map.put("enter_from", param2);
        map.put("enter_method", param3);
        map.put("group_type", strLJJJLZIJ);
        C1866710yZG.LJFF("im_group_invite_click", map);
        return Boolean.TRUE;
    }
}
