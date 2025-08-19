package com.ss.android.ugc.aweme.commerce.sdk.videodetail;

import X.C1027390cjW;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECSearchSpecialConfigEventComponent extends AbsFeedComponent {
    public final FeedParam j;
    public String k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ECSearchSpecialConfigEventComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchSpecialConfigEventComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = feedContext.getFeedParamP();
        this.k = "";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String aid;
        String aid2;
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        String aid3 = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        if (C1027390cjW.LIZ(aid)) {
            String str = this.k;
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                aid3 = currentAweme2.getAid();
            }
            if (!Intrinsics.areEqual(str, aid3)) {
                Aweme currentAweme3 = getCurrentAweme();
                if (currentAweme3 == null || (aid2 = currentAweme3.getAid()) == null) {
                    aid2 = "";
                }
                this.k = aid2;
                FeedParam feedParam = this.j;
                feedParam.drawOrderSearch = Long.valueOf(feedParam.drawOrderSearch.longValue() + 1);
            }
        }
    }
}
