package com.ss.android.ugc.aweme.search.visualsearch.imageguide;

import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class VisualSearchImageGuideEvent<T extends BaseSearchMobEvent<T>> extends BaseSearchMobEvent<T> {
    public static final /* synthetic */ int LJJIIJZLJL = 0;
    public boolean LJJIFFI;
    public final boolean LJJII;
    public String LJJIII;
    public final String LJJIIJ;

    public boolean LJLJL() {
        return this.LJJII;
    }

    @Override // com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent, X.AbstractC20793016Ib
    public void LJIIJ() {
        String str;
        String str2;
        super.LJIIJ();
        LJJJLL("middle_page");
        LJJI("page_name", this.LJJIII);
        if (Intrinsics.areEqual(this.LJJIII, "reality_page") && (str2 = this.LJJIIJ) != null) {
            LJJI("tab_name", str2);
        }
        if (LJLJL()) {
            if (this.LJJIFFI) {
                str = "online_strategy";
            } else {
                str = "test_strategy";
            }
            LJJI("guide_type", str);
        }
    }

    public final void LJLJLJ(boolean z) {
        this.LJJIFFI = z;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideEvent");
    }

    public final void LJLJLLL(String str) {
        LJJI("pic_guide_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideEvent");
    }

    public final void LJLLI(String str) {
        LJJI("words_content", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSearchImageGuideEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LJJIFFI = true;
        this.LJJII = true;
        this.LJJIII = "middle_page";
        this.LJJIIJ = "";
    }

    public final void LJLL(Long l) {
        String string;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        LJJI("time_diff", string);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideEvent");
    }
}
