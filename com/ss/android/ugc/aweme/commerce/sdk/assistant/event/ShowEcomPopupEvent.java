package com.ss.android.ugc.aweme.commerce.sdk.assistant.event;

import X.C2324911Fsk;
import kotlin.jvm.internal.ALambdaS986S0100000_50;

/* loaded from: classes47.dex */
public final class ShowEcomPopupEvent extends BaseEvent {
    public String LIZLLL;
    public String LJ;
    public C2324911Fsk LJFF;

    public ShowEcomPopupEvent() {
        super("show_ecom_popup");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent
    public final void LIZIZ() {
        LIZ(this.LIZLLL, "popup_content");
        LIZ(this.LJ, "session_id");
        C2324911Fsk c2324911Fsk = this.LJFF;
        if (c2324911Fsk != null) {
            c2324911Fsk.LIZ(new ALambdaS986S0100000_50(this, 13));
        }
    }
}
