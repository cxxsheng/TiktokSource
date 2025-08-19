package com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed;

import X.C034Q;
import X.C140R;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HPFreqVisitedFeedComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "HPFreqVisitedFeedComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HPFreqVisitedFeedComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        C140R c140r = C140R.b;
        Aweme currentAweme = getCurrentAweme();
        c140r.getClass();
        Iterator it = ((ArrayList) C140R.c).iterator();
        while (it.hasNext()) {
            ((C034Q) it.next()).LIZ(currentAweme);
        }
    }
}
