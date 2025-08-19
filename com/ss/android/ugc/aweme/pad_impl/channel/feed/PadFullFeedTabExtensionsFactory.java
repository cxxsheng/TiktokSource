package com.ss.android.ugc.aweme.pad_impl.channel.feed;

import X.C1008830cFa;
import X.C1009230cGE;
import X.C1021100cZN;
import X.C19250310Cs;
import X.C19251410Dd;
import X.C19251910Di;
import X.C1972707hK;
import X.C882420Ycn;
import X.C933940aIn;
import X.InterfaceC1009080cFz;
import X.InterfaceC1009290cGK;
import X.InterfaceC1009300cGL;
import X.InterfaceC933910aIk;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedErrorOrEmptyViewProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$getSkyViewProvider$1;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.PadFeedPageSkyLightFactory;
import com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.data.PadSkyLightProviderType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.sky_view_providers.SkyViewHybridProvider;
import com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.sky_view_providers.SkyViewNativeProvider;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PadFullFeedTabExtensionsFactory implements FullFeedExtensionsFactory {
    public final String a;
    public final String b;
    public final String c;
    public final C19251910Di d;

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009290cGK LJIJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LJIJJLI(C1009230cGE c1009230cGE) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009300cGL LJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedErrorOrEmptyViewProvider LJIIJ() {
        return new FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedDataPresenterProvider LJIIL() {
        return new FeedDataPresenterProvider() { // from class: com.ss.android.ugc.aweme.pad_impl.channel.feed.PadFullFeedTabExtensionsFactory$getDataFetcher$1
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJ(FeedItemList feedItemList, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJIILJJIL(FeedItemList feedItemList) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final Observable<FeedItemList> LJIIIZ(C1008830cFa request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJFF(FeedItemList feedItemList) {
                String imprId;
                if (feedItemList != null) {
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    LogPbBean logPb = feedItemList.getLogPb();
                    if (logPb != null) {
                        imprId = logPb.getImprId();
                    } else {
                        imprId = null;
                    }
                    c882420Ycn.LJII(feedItemList.getLogPb(), imprId);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJJIII(C1008830cFa request) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(request, "request");
                String str = this.a.b;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                request.LIZJ = str;
                request.LIZLLL.put("count", "6");
                if (Intrinsics.areEqual(this.a.a, "homepage_pad_kids_v2") || Intrinsics.areEqual(this.a.c, "homepage_pad_kids")) {
                    C19250310Cs.LIZ.LIZJ(true);
                    int i = C19250310Cs.LJIIIZ;
                    if (i != -1 && (numValueOf = Integer.valueOf(i)) != null) {
                        request.LIZLLL.put("ua", String.valueOf(numValueOf.intValue()));
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedMobDataContributor LJIJI() {
        return new FeedMobDataContributor() { // from class: com.ss.android.ugc.aweme.pad_impl.channel.feed.PadFullFeedTabExtensionsFactory$getMobDataContributor$1
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
            public final int getPageType() {
                return 50;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
            public final String getEventType() {
                String str = this.a.c;
                if (str == null) {
                    return "empty_enter_from";
                }
                return str;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009080cFz LJJIFFI() {
        return new C933940aIn();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final SkyViewProvider LJIJ() {
        int iIntValue;
        C19251910Di c19251910Di = this.d;
        if (c19251910Di != null) {
            String str = this.a;
            String str2 = this.c;
            if (str2 == null) {
                str2 = "empty_enter_from";
            }
            C19251410Dd c19251410DdLIZ = PadFeedPageSkyLightFactory.LIZ(str, c19251910Di, str2);
            if (c19251410DdLIZ != null) {
                String tabID = this.a;
                Integer numLIZJ = this.d.LIZJ();
                if (numLIZJ != null) {
                    iIntValue = numLIZJ.intValue();
                } else {
                    iIntValue = -1;
                }
                Intrinsics.checkNotNullParameter(tabID, "tabID");
                if (iIntValue == PadSkyLightProviderType.NATIVE_SKYLIGHT.getValue()) {
                    return new SkyViewNativeProvider(c19251410DdLIZ);
                }
                if (iIntValue == PadSkyLightProviderType.LYNX_SKYLIGHT.getValue()) {
                    return new SkyViewHybridProvider(c19251410DdLIZ);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("full feed page,unknown skylight provider type:");
                sb.append(iIntValue);
                C1021100cZN.LIZ(-2, tabID, StringBuilderCache.release(sb));
                return new FullFeedExtensionsFactory$getSkyViewProvider$1();
            }
            return new FullFeedExtensionsFactory$getSkyViewProvider$1();
        }
        return new FullFeedExtensionsFactory$getSkyViewProvider$1();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LIZLLL(InterfaceC933910aIk iTabRequest) {
        Intrinsics.checkNotNullParameter(iTabRequest, "iTabRequest");
    }

    public PadFullFeedTabExtensionsFactory(String tabId, String requestPath, String str, C19251910Di c19251910Di) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(requestPath, "requestPath");
        this.a = tabId;
        this.b = requestPath;
        this.c = str;
        this.d = c19251910Di;
    }
}
