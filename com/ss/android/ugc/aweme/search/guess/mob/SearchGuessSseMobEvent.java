package com.ss.android.ugc.aweme.search.guess.mob;

import X.AbstractC20793016Ib;
import java.util.HashMap;

/* loaded from: classes20.dex */
public final class SearchGuessSseMobEvent extends AbstractC20793016Ib<SearchGuessSseMobEvent> {
    public final HashMap<String, String> LJIJJ;

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
    }

    public SearchGuessSseMobEvent() {
        super("search_guess_sse");
        this.LJIJJ = new HashMap<>();
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIJ() {
        super.LJIJ();
        ((HashMap) this.LJIILIIL).putAll(this.LJIJJ);
    }

    public final void LJIJJLI(String str, String str2) {
        if (str2 != null && str2.length() != 0) {
            this.LJIJJ.put(str, str2);
        }
    }
}
