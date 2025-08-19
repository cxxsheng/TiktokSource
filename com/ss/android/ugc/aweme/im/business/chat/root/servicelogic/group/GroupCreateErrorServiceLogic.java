package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C1754270vdu;
import X.InterfaceC1728110uxi;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupCreateErrorServiceLogic extends RipsServiceLogic {
    public final GroupSessionInfo c;
    public final FragmentActivity d;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        C1754270vdu.LIZLLL().LJJIIZI(this.c.getGroupCheckMessage(), this.d, this.c.getConversationId());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCreateErrorServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
        this.c = (GroupSessionInfo) sessionInfo;
        this.d = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
    }
}
