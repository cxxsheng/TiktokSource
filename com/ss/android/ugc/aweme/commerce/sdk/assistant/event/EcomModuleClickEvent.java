package com.ss.android.ugc.aweme.commerce.sdk.assistant.event;

import X.C2324911Fsk;
import kotlin.jvm.internal.ALambdaS986S0100000_50;

/* loaded from: classes47.dex */
public final class EcomModuleClickEvent extends BaseEvent {
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public Integer LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public C2324911Fsk LJIIL;
    public String LJIILIIL;

    public EcomModuleClickEvent() {
        super("ecom_module_click");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent
    public final void LIZIZ() {
        LIZ(this.LJIIJJI, "location");
        LIZ(this.LJIIJ, "words_source");
        LIZ(this.LIZLLL, "session_id");
        LIZ(this.LJ, "module_type");
        LIZ(this.LJFF, "module_name");
        LIZ(this.LJI, "button_type");
        LIZ(this.LJII, "sug_id");
        LIZ(this.LJIIIIZZ, "sug_text");
        LIZ(this.LJIIIZ, "sug_position");
        LIZ(null, "duration");
        LIZ(this.LJIILIIL, "query_text");
        C2324911Fsk c2324911Fsk = this.LJIIL;
        if (c2324911Fsk != null) {
            c2324911Fsk.LIZ(new ALambdaS986S0100000_50(this, 10));
        }
    }
}
