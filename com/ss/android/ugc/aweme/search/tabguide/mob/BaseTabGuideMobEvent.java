package com.ss.android.ugc.aweme.search.tabguide.mob;

import X.C1IUN;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.aweme.search.tabguide.mob.BaseTabGuideMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class BaseTabGuideMobEvent<T extends BaseTabGuideMobEvent<T>> extends BaseSearchMobEvent<T> {
    @Override // com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent, X.AbstractC20793016Ib
    public final void LJIIJ() {
        super.LJIIJ();
        LJJI("search_session_id", C1IUN.LIZJ.getSearchSessionId());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTabGuideMobEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
