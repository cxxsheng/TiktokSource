package com.ss.android.ugc.aweme.im.streak.widget;

import X.C15NF;
import X.C1723450uqC;
import X.C1748600vUl;
import X.C1748690vUu;
import X.C552550Lf0;
import X.C558880LpD;
import X.InterfaceC1728110uxi;
import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager;
import com.ss.android.ugc.aweme.im.streak.widget.SingleStreakPetWidgetGuideLogic;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SingleStreakPetWidgetGuideLogic extends RipsServiceLogic {
    public final SessionInfo c;
    public String d;
    public final C558880LpD e;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJIIJJI(this.c.getConversationId(), this.e);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.c.getConversationId());
        if (conversationLJII == null) {
            return;
        }
        String strLJIJ = ConversationExtKt.LJIJ(conversationLJII);
        this.d = strLJIJ;
        if (strLJIJ == null || this.c.getEnterFrom() != 3) {
            return;
        }
        if (C1748690vUu.LIZIZ(C552550Lf0.LIZ())) {
            C1748600vUl.LJFF(C1748600vUl.LIZ, "SingleStreakPetWidgetGuideLogic hasInstall", null, 6);
            return;
        }
        String conversationId = conversationLJII.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        if (!ImStreakPetWidgetGuideHelper.LIZ(conversationId, true)) {
            C1748600vUl.LJFF(C1748600vUl.LIZ, "SingleStreakPetWidgetGuideLogic canShowStreakPetWidgetGuide false", null, 6);
        } else {
            ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
            StreakDataRepository.LJ(this.c.getConversationId(), new ALambdaS897S0100000_13(this, 548));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0LpD] */
    public SingleStreakPetWidgetGuideLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.e = new C15NF() { // from class: X.0LpD
            @Override // X.C15NF
            public final void LIZ(String conversationId, C15NB data) {
                String strLIZ;
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(data, "data");
                if (Intrinsics.areEqual(conversationId, this.LIZ.c.getConversationId())) {
                    StreakState streakState = data.a;
                    Intrinsics.checkNotNullParameter(streakState, "<this>");
                    if (streakState == StreakState.LIGHT) {
                        C1747820vTV c1747820vTV = data.i;
                        if (c1747820vTV != null) {
                            strLIZ = c1747820vTV.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        if (C1748690vUu.LIZ(strLIZ)) {
                            SingleStreakPetWidgetGuideLogic singleStreakPetWidgetGuideLogic = this.LIZ;
                            String str = singleStreakPetWidgetGuideLogic.d;
                            if (str != null) {
                                ImStreakPetWidgetManager imStreakPetWidgetManager = ImStreakPetWidgetManager.LIZ;
                                Context context = (Context) singleStreakPetWidgetGuideLogic.getInjectionAware().get(Context.class, null);
                                imStreakPetWidgetManager.getClass();
                                ImStreakPetWidgetManager.LIZLLL(context, str, null);
                            }
                            ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
                            StreakDataRepository.LJIIJJI(this.LIZ.c.getConversationId(), this);
                        }
                    }
                }
            }
        };
    }
}
