package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1723450uqC;
import X.C1726000uuJ;
import X.C1754270vdu;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CreateNewGroupRoute extends BaseActionbarRoute {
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

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getParam("conversation_id"));
        String param = getParam("enter_from");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C1754270vdu.LJFF().LJIJ(fragmentActivity, conversationLJII, param);
        }
        return Boolean.TRUE;
    }
}
