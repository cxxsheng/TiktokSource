package com.ss.android.ugc.aweme.ad.c2.photos.detail;

import X.AbstractC1075070dyQ;
import X.C1068860doP;
import X.C1072310dty;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.FlowDataResponse;
import com.ss.android.ugc.aweme.commercialize.service.IFeedAdService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdFlowPhotosRepoHandler extends AbstractC1075070dyQ {
    public final AtomicInteger LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC1075020dyL
    public final void LIZ(FlowDataResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ((IFeedAdService) this.LIZLLL.getValue()).LIZJ(-1, response.getFeedList());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFlowPhotosRepoHandler(C1068860doP pageData) {
        long jLongValue;
        Long creativeId;
        super(pageData);
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        this.LIZIZ = new AtomicInteger(0);
        AwemeRawAd awemeRawAd = CommonAdDataBaseUtils.getAwemeRawAd(this.LIZ);
        if (awemeRawAd != null && (creativeId = awemeRawAd.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        this.LIZJ = String.valueOf(jLongValue);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(39));
    }

    @Override // X.InterfaceC1075020dyL
    public final void LIZIZ(FlowDataResponse response, C1072310dty item) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(item, "item");
        if ((item instanceof C1072310dty) && (aweme = item.LIZ) != null && aweme.isAd()) {
            aweme.appendMobParam("ad_rank", String.valueOf(this.LIZIZ.incrementAndGet()));
            aweme.appendMobParam("from_cid", this.LIZJ);
        }
    }
}
