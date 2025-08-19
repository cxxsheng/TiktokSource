package com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component;

import X.AbstractC982700bZR;
import X.C982690bZQ;
import X.C983290baO;
import X.C985910bec;
import X.InterfaceC985880beZ;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.NearbyGroupBuyCardActionHandler;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponFeedRecommendAfterClickComponent extends AbstractC982700bZR {
    public C983290baO j;

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void onResume() {
        C983290baO c983290baO = this.j;
        if (c983290baO != null) {
            c983290baO.LIZIZ();
        }
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        InterfaceC985880beZ interfaceC985880beZ;
        NearbyGroupBuyCardActionHandler nearbyGroupBuyCardActionHandler;
        C983290baO c983290baO = new C983290baO(this.f.getPageType());
        C2Feed c2Feed = this.a.LJIILJJIL;
        RecyclerView recyclerView = null;
        if (c2Feed != null) {
            recyclerView = c2Feed.getRecyclerView();
        }
        c983290baO.LIZIZ = recyclerView;
        c983290baO.LIZJ = new ALambdaS907S0100000_23(this, 243);
        c983290baO.LIZLLL = new ALambdaS854S0100000_23(this, 219);
        C985910bec c985910bec = this.a.LJIJ;
        if (c985910bec != null && (interfaceC985880beZ = c985910bec.LIZIZ) != null && (interfaceC985880beZ instanceof NearbyGroupBuyCardActionHandler) && (nearbyGroupBuyCardActionHandler = (NearbyGroupBuyCardActionHandler) interfaceC985880beZ) != null) {
            nearbyGroupBuyCardActionHandler.LIZIZ = c983290baO;
        }
        this.j = c983290baO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponFeedRecommendAfterClickComponent(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
