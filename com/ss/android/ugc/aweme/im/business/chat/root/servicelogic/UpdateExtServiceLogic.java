package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1754270vdu;
import X.InterfaceC1728110uxi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class UpdateExtServiceLogic extends RipsServiceLogic {
    public final SessionInfo c;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        C1754270vdu.LJI().LJIJ(this.c.getConversationId(), false);
        C1754270vdu.LJI().LIZLLL(this.c.getConversationId());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateExtServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
