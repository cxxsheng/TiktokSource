package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C0FQE;
import X.C1723450uqC;
import X.C1838840xqJ;
import X.C1839000xqZ;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C397250Fb6;
import X.InterfaceC1838920xqR;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class WechatInviteRoute extends BaseActionbarRoute {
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
        if (context == null) {
            return Boolean.TRUE;
        }
        String string = bundle.getString("conversation_id");
        if (string == null) {
            return Boolean.TRUE;
        }
        InterfaceC1838920xqR interfaceC1838920xqRLJI = C1838840xqJ.LIZIZ.LJI();
        C1839000xqZ c1839000xqZ = new C1839000xqZ(1, string);
        c1839000xqZ.LJIIL = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", String.valueOf(getParam("enter_from"))), TuplesKt.to("enter_method", String.valueOf(getParam("enter_method"))));
        interfaceC1838920xqRLJI.LJI(context, c1839000xqZ.LIZ(), null, null);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", getParam("conversation_id"));
        c1849320y7D.LJJIFFI("enter_from", getParam("enter_from"));
        c1849320y7D.LJJIFFI("enter_method", getParam("enter_method"));
        C1866710yZG.LJFF("group_wx_invite_click", c1849320y7D.builder());
        return Boolean.TRUE;
    }
}
