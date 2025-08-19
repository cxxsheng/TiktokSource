package com.ss.android.ugc.aweme.commerce.sdk.assistant.event;

import X.C2324911Fsk;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS986S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class EcomTrackEvent extends BaseEvent {
    public final Map<String, Object> LIZLLL;
    public final C2324911Fsk LJ;

    @Override // com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent
    public final void LIZIZ() {
        C2324911Fsk c2324911Fsk = this.LJ;
        if (c2324911Fsk != null) {
            c2324911Fsk.LIZ(new ALambdaS986S0100000_50(this, 12));
        }
        for (Map.Entry<String, Object> entry : this.LIZLLL.entrySet()) {
            LIZ(entry.getValue(), entry.getKey());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcomTrackEvent(String eventName, Map<String, ? extends Object> params, C2324911Fsk c2324911Fsk) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        this.LJ = c2324911Fsk;
    }
}
