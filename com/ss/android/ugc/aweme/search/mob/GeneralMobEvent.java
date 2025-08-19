package com.ss.android.ugc.aweme.search.mob;

import X.AbstractC20793016Ib;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class GeneralMobEvent extends AbstractC20793016Ib<GeneralMobEvent> {
    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralMobEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final AbstractC20793016Ib<GeneralMobEvent> cloneParams(AbstractC20793016Ib<?> otherEvent) {
        Intrinsics.checkNotNullParameter(otherEvent, "otherEvent");
        Map<String, String> map = this.LJIILIIL;
        Map<String, String> map2 = otherEvent.LJIILIIL;
        Intrinsics.checkNotNullExpressionValue(map2, "getParams(...)");
        ((HashMap) map).putAll(map2);
        return this;
    }
}
