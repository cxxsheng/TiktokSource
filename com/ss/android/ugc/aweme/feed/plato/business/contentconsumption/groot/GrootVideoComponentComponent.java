package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.groot;

import X.C0O4K;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.components.FeedState;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GrootVideoComponentComponent extends AbsFeedComponent {
    public static final /* synthetic */ Collection j;

    static {
        ArrayList arrayList = new ArrayList(2);
        j = arrayList;
        FeedState feedState = FeedState.STRING_STATE_NULL;
        arrayList.add(new C0O4K(101, 1, feedState, false, "disableSingleClickOnce"));
        arrayList.add(new C0O4K(102, 1, feedState, false, "disableDoubleClickOnce"));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent
    public final void LJJLJLI() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final Collection getComponentMessages() {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "GrootVideoComponentComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrootVideoComponentComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean qJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() == 113) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean rq(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() == 113) {
            return true;
        }
        return false;
    }
}
