package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.empty;

import X.C1713620uaL;
import X.C1713660uaP;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.callback.PresenterCallbackStep;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;

/* loaded from: classes29.dex */
public final class QueryEmptyStep extends PresenterCallbackStep {
    @Override // X.AbstractC1714550ubq
    public final boolean LJIIIZ() {
        if (LJII().LIZ.isEmpty() && !LJIILL().isThreadChat()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.callback.PresenterCallbackStep, X.AbstractC1714550ubq
    public final C1713620uaL<C1713660uaP> LJIIJ() {
        ImPerfMonitor.LJIIL(LJIILL().getConversationId());
        long jCurrentTimeMillis = System.currentTimeMillis();
        ImPerfMonitor.LJI("no data", LJIILL().getConversationId(), LJIIL().LJIJI(AdapterController.TypeEnum.IN_MEMORY), jCurrentTimeMillis, -1, LJIILL(), jCurrentTimeMillis, Boolean.FALSE, LJI().f10455t);
        if (!LJII().LIZ()) {
            LJI().f10452X = false;
        }
        LJI().LJIIJJI(LJIILJJIL().LJIILIIL());
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS865S0100000_34(this, 202));
        return new C1713620uaL<>(null, false, 3);
    }
}
