package com.ss.android.ugc.aweme.commerce.sdk.assistant.event;

import X.C2324911Fsk;
import kotlin.jvm.internal.ALambdaS986S0100000_50;

/* loaded from: classes47.dex */
public final class EcomModuleViewEvent extends BaseEvent {
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public Integer LJIIIZ;
    public Integer LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public C2324911Fsk LJIILIIL;

    public EcomModuleViewEvent() {
        super("ecom_module_view");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.assistant.event.BaseEvent
    public final void LIZIZ() {
        LIZ(this.LJIIJJI, "words_source");
        LIZ(this.LIZLLL, "session_id");
        LIZ(this.LJ, "module_type");
        LIZ(this.LJFF, "module_name");
        LIZ(this.LJI, "button_type");
        LIZ(this.LJII, "sug_id");
        LIZ(this.LJIIIIZZ, "sug_text");
        LIZ(this.LJIIJ, "sug_num");
        LIZ(this.LJIIIZ, "sug_position");
        LIZ(this.LJIIL, "location");
        C2324911Fsk c2324911Fsk = this.LJIILIIL;
        if (c2324911Fsk != null) {
            c2324911Fsk.LIZ(new ALambdaS986S0100000_50(this, 11));
        }
    }
}
