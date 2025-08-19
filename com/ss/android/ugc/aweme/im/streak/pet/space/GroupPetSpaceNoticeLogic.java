package com.ss.android.ugc.aweme.im.streak.pet.space;

import X.C1723450uqC;
import X.C1747580vT7;
import X.C1748600vUl;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupPetSpaceNoticeLogic extends C1747580vT7 {
    public final SessionInfo b;
    public final Conversation c;

    @Override // X.C1747580vT7
    public final void LIZIZ() {
        C1748600vUl.LJFF(C1748600vUl.LIZ, "GroupPetSpaceMsgLogic observeUpdate", this.b.getConversationId(), 4);
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        String conversationId = this.b.getConversationId();
        ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(this, 869);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(conversationId, aLambdaS918S0100000_34, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPetSpaceNoticeLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        SessionInfo sessionInfo = (SessionInfo) this.a.get(SessionInfo.class, null);
        this.b = sessionInfo;
        this.c = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
    }
}
