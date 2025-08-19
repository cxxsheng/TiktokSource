package com.ss.android.ugc.aweme.commercialize.pitaya;

import X.C1D9V;
import X.C1D9W;
import X.C787002vZ;
import X.C787102va;
import X.InterfaceC1659530tB6;
import Y.ACallableS72S0300000_48;
import bolts.Task;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeMarketInfoUtilKt;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.ad.AwemeMarketInfo;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes44.dex */
public final class MarketGapInfoComponent extends AbsFeedComponent {
    public final String j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MarketGapInfoComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarketGapInfoComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "qi_market_log";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void Hq(IFeedViewHolder feedViewHolder, int i) {
        Aweme aweme;
        AwemeMarketInfo awemeMarketInfo;
        String string;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedDataContext iFeedDataContextFeedDataContext;
        int rit;
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        C787102va c787102vaLIZ = C787002vZ.LIZ();
        if (c787102vaLIZ.LIZ() && (aweme = feedViewHolder.getAweme()) != null) {
            String aid = aweme.getAid();
            String str = this.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aid);
            sb.append(' ');
            sb.append(aweme.getDesc());
            Log.d(str, StringBuilderCache.release(sb));
            if (aid != null && aid.length() != 0 && (awemeMarketInfo = aweme.getAwemeMarketInfo()) != null) {
                if (awemeMarketInfo.getHasShow()) {
                    Log.d(this.j, "has show return");
                    return;
                }
                awemeMarketInfo.setHasShow(true);
                AwemeMarketInfo awemeMarketInfo2 = aweme.getAwemeMarketInfo();
                if (awemeMarketInfo2 != null) {
                    AwemeMarketInfoUtilKt.LIZ(awemeMarketInfo2, aweme);
                }
                String str2 = this.j;
                AwemeMarketInfo awemeMarketInfo3 = aweme.getAwemeMarketInfo();
                if (awemeMarketInfo3 == null || (string = awemeMarketInfo3.toString()) == null) {
                    string = "empty market info";
                }
                Log.d(str2, string);
                if (!awemeMarketInfo.getShouldLog()) {
                    Log.d(this.j, "should not log return");
                    return;
                }
                VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
                if (videoItemParams == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) == null) {
                    return;
                }
                int size = iFeedDataContextFeedDataContext.v3().size();
                int currentPosition = iFeedDataContextFeedDataContext.getCurrentPosition();
                List<Aweme> listSubList = iFeedDataContextFeedDataContext.v3().subList(RangesKt___RangesKt.coerceAtLeast(0, currentPosition - c787102vaLIZ.LIZIZ()), currentPosition);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
                Iterator<T> it = listSubList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Aweme) it.next()).getAid());
                }
                Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
                String str3 = this.j;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("size: ");
                sb2.append(size);
                sb2.append(", cur_pos: ");
                sb2.append(currentPosition);
                sb2.append(", checkSet size: ");
                sb2.append(set.size());
                Log.d(str3, StringBuilderCache.release(sb2));
                int i2 = C1D9V.LIZ;
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    rit = awemeRawAdLIZIZ.getRit();
                } else {
                    rit = -1;
                }
                int pullType = aweme.getPullType();
                String requestId = aweme.getRequestId();
                if (requestId == null) {
                    requestId = "";
                }
                Task.callInBackground(new ACallableS72S0300000_48(new C1D9W(currentPosition, rit, pullType, aid, requestId), awemeMarketInfo, set, 0));
            }
        }
    }
}
