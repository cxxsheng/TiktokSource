package com.ss.android.ugc.aweme.detail.components;

import X.C21629419e5;
import X.InterfaceC1659530tB6;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DetailSyncOutComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "DetailSyncOutComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailSyncOutComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        String aid;
        if (i == 0) {
            Aweme currentItem = this.a.feedDataContext().getCurrentItem();
            if (currentItem == null || (aid = currentItem.getAid()) == null) {
                aid = "";
            }
            if (!TextUtils.isEmpty(aid)) {
                C21629419e5 c21629419e5 = new C21629419e5(75, aid);
                c21629419e5.LJI = this.a.getFeedParamP().getVideoType();
                c21629419e5.LJJIIZI = aid;
                EventBusWrapper.post(c21629419e5);
            }
        }
    }
}
