package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed;

import X.C1008830cFa;
import X.C1009230cGE;
import X.C594740NEf;
import X.C594750NEg;
import X.C933940aIn;
import X.InterfaceC1009080cFz;
import X.InterfaceC1009290cGK;
import X.InterfaceC1009300cGL;
import X.InterfaceC594710NEc;
import X.InterfaceC933910aIk;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.data.fetch.ECMallMultiTabCoinFeedFetcher;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.data.idl.MallCoinFeedReq;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedErrorOrEmptyViewProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$getSkyViewProvider$1;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ECMallMultiTabCoinFeedExtensionsFactory implements FullFeedExtensionsFactory {
    public final ECMallMultiTabCoinFeedFetcher a = new ECMallMultiTabCoinFeedFetcher();
    public boolean b = true;

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LJIJJLI(C1009230cGE c1009230cGE) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009300cGL LJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "homepage_mall_coin_feed";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedErrorOrEmptyViewProvider LJIIJ() {
        return new FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedDataPresenterProvider LJIIL() {
        return new FeedDataPresenterProvider() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.ECMallMultiTabCoinFeedExtensionsFactory$getDataFetcher$1
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJ(FeedItemList feedItemList, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJFF(FeedItemList feedItemList) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJIILJJIL(FeedItemList feedItemList) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJJIII(C1008830cFa request) {
                Intrinsics.checkNotNullParameter(request, "request");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final Observable<FeedItemList> LJIIIZ(C1008830cFa request) {
                C594740NEf c594740NEf;
                ViewModel viewModel;
                C594740NEf c594740NEf2;
                C594750NEg c594750NEg;
                Intrinsics.checkNotNullParameter(request, "request");
                ECMallMultiTabCoinFeedExtensionsFactory eCMallMultiTabCoinFeedExtensionsFactory = this.a;
                ViewModel viewModel2 = null;
                if (eCMallMultiTabCoinFeedExtensionsFactory.b) {
                    eCMallMultiTabCoinFeedExtensionsFactory.b = false;
                    EzMallMultiTab.INSTANCE.getClass();
                    InterfaceC594710NEc interfaceC594710NEcLIZLLL = EzMallMultiTab.LIZLLL();
                    if (interfaceC594710NEcLIZLLL != null) {
                        viewModel = interfaceC594710NEcLIZLLL.getViewModel();
                    } else {
                        viewModel = null;
                    }
                    if ((viewModel instanceof C594740NEf) && (c594740NEf2 = (C594740NEf) viewModel) != null && (c594750NEg = c594740NEf2.e) != null) {
                        c594750NEg.LIZJ = System.currentTimeMillis();
                    }
                }
                MallCoinFeedReq mallCoinFeedReq = new MallCoinFeedReq();
                EzMallMultiTab.INSTANCE.getClass();
                InterfaceC594710NEc interfaceC594710NEcLIZLLL2 = EzMallMultiTab.LIZLLL();
                if (interfaceC594710NEcLIZLLL2 != null) {
                    viewModel2 = interfaceC594710NEcLIZLLL2.getViewModel();
                }
                if ((viewModel2 instanceof C594740NEf) && (c594740NEf = (C594740NEf) viewModel2) != null) {
                    mallCoinFeedReq.setImpressionDatas(c594740NEf.c);
                    mallCoinFeedReq.setPostBack(c594740NEf.b);
                }
                if (request.LIZ == 1) {
                    mallCoinFeedReq.setPostBack("");
                }
                return this.a.a.LIZ(mallCoinFeedReq);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final SkyViewProvider LJIJ() {
        return new FullFeedExtensionsFactory$getSkyViewProvider$1();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedMobDataContributor LJIJI() {
        return new FeedMobDataContributor() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.ECMallMultiTabCoinFeedExtensionsFactory$getMobDataContributor$1
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
            public final String getEventType() {
                return "homepage_mall_coin_feed";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
            public final int getPageType() {
                return 98;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009290cGK LJIJJ() {
        return new InterfaceC1009290cGK() { // from class: X.10Ph
            @Override // X.InterfaceC1009290cGK
            public final void LIZ() {
            }

            @Override // X.InterfaceC1009290cGK
            public final boolean isUnderMainTab(Activity activity) {
                C1BQH c1bqhLIZ;
                this.LIZ.getClass();
                if ((activity instanceof FragmentActivity) && (c1bqhLIZ = C0M1D.LIZ((FragmentActivity) activity)) != null) {
                    return Intrinsics.areEqual("MALL", c1bqhLIZ.sc());
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009080cFz LJJIFFI() {
        return new C933940aIn();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LIZLLL(InterfaceC933910aIk iTabRequest) {
        Intrinsics.checkNotNullParameter(iTabRequest, "iTabRequest");
    }
}
