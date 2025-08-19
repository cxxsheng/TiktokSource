package com.ss.android.ugc.aweme.search.mob;

import X.InterfaceC1198930hCC;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchPageActionEvent extends BaseSearchMobEvent<ECSearchPageActionEvent> implements InterfaceC1198930hCC {
    public final String LJJIFFI;
    public int LJJII;
    public long LJJIII;
    public int LJJIIJ;
    public int LJJIIJZLJL;
    public int LJJIIZ;
    public int LJJIIZI;
    public int LJJIJ;

    public ECSearchPageActionEvent() {
        this(0);
    }

    public final void LJLJL() {
        this.LJJIIJ++;
    }

    public final void LJLJLJ() {
        LJJI("state", String.valueOf(this.LJJIIJZLJL));
        LJJI("card_index_visible_max", String.valueOf(this.LJJIIZ));
        LJJI("re_search_count", String.valueOf(this.LJJIJ));
        LJJI("card_count_visible", String.valueOf(this.LJJIIZI));
        if (this.LJJIII > 0) {
            LJJJLIIL(System.currentTimeMillis() - this.LJJIII);
        } else {
            LJJJLIIL(0L);
        }
        post();
        if (this.LJJIIJ - 1 <= 0) {
            ECSearchPageActionEvent eCSearchPageActionEvent = new ECSearchPageActionEvent("ec_search_page_no_action");
            eCSearchPageActionEvent.LIZ = eCSearchPageActionEvent.LJJIFFI;
            eCSearchPageActionEvent.appendExtraParams(this.LJIILIIL);
            eCSearchPageActionEvent.post();
        }
        this.LJJIII = 0L;
        this.LJJIIJ = 0;
        this.LJJIIJZLJL = -1;
        this.LJJIIZ = 0;
        this.LJJIIZI = 0;
        this.LJJIJ = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchPageActionEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LJJIFFI = eventName;
        this.LJJII = -1;
        this.LJJIIJZLJL = -1;
    }

    public /* synthetic */ ECSearchPageActionEvent(int i) {
        this("ec_search_page_stay");
    }
}
