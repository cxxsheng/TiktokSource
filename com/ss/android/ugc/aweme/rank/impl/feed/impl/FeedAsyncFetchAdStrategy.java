package com.ss.android.ugc.aweme.rank.impl.feed.impl;

import X.C13FV;
import X.C13FW;
import X.C13FX;
import X.C13FZ;
import X.C13GV;
import X.C13GX;
import X.C20020713Fa;
import X.C20021813Fl;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService;
import com.ss.android.ugc.aweme.commercialize.service.AdComponentMonitorLogService;
import com.ss.android.ugc.aweme.commercialize.service.FeedAdServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdComponentMonitorLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.rank.api.feed.IFeedFetchAdStrategy;
import com.ss.android.ugc.aweme.rank.impl.feed.handler.FeedAsyncFetchAdInsertHandler;
import com.ss.android.ugc.aweme.rank.impl.feed.handler.FeedAsyncFetchAdRequestHandler;
import com.ss.android.ugc.aweme.rank.impl.feed.similar.FeedSimilarFetchAdHandler;
import com.ss.android.ugc.aweme.rank.impl.feed.strategy.AsyncStrategyHandler;
import com.ss.android.ugc.aweme.rank.impl.feed.strategy.SimilarStrategyHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedAsyncFetchAdStrategy implements IFeedFetchAdStrategy {
    public static volatile FeedAsyncFetchAdStrategy LIZLLL;
    public final List<C13GX<C20021813Fl>> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C13GX[]{new FeedAsyncFetchAdRequestHandler(), new C13GX<C20021813Fl>() { // from class: X.13Fk
        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.C13GX
        public final void LIZ(C13GY c13gy, C13GW chain) {
            List<Aweme> listEmptyList;
            int i;
            ExtraInfoModel extraInfoModel;
            Intrinsics.checkNotNullParameter(chain, "chain");
            C20021813Fl c20021813Fl = (C20021813Fl) chain.LIZ;
            FeedItemList feedItemList = c20021813Fl.LJIIIZ;
            if (feedItemList == null || (listEmptyList = feedItemList.getItems()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listEmptyList) {
                Aweme aweme = (Aweme) obj;
                ExtraInfoModel extraInfoModel2 = aweme.getExtraInfoModel();
                if ((extraInfoModel2 != null && extraInfoModel2.isRerankAddAd()) || ((extraInfoModel = aweme.getExtraInfoModel()) != null && extraInfoModel.isRerankAddSimilarAd())) {
                    arrayList.add(obj);
                }
            }
            c20021813Fl.LJIIL.put("insert_count", String.valueOf(arrayList.size()));
            if (!arrayList.isEmpty()) {
                c20021813Fl.LJIILL.addProperty("rsp_has_ad", Boolean.TRUE);
                ((C20021813Fl) chain.LIZ).LJIIJ = arrayList;
                C831950Wda.LIZ(c20021813Fl.LIZ, "request_success", "", c20021813Fl.LJIIL);
                IAdComponentMonitorLogService iAdComponentMonitorLogServiceLJ = AdComponentMonitorLogService.LJ();
                iAdComponentMonitorLogServiceLJ.LIZJ(arrayList);
                iAdComponentMonitorLogServiceLJ.LIZ(arrayList);
                if (c20021813Fl.LJIILIIL) {
                    i = 22;
                } else {
                    i = 19;
                }
                FeedAdServiceImpl.LIZLLL().LIZJ(Integer.valueOf(i), arrayList);
                chain.LIZ(c13gy);
                return;
            }
            c20021813Fl.LJIILL.addProperty("rsp_has_ad", Boolean.FALSE);
            ((C20021813Fl) chain.LIZ).LJIIJ = CollectionsKt__CollectionsKt.emptyList();
            C831950Wda.LIZ(c20021813Fl.LIZ, "request_success_no_diff", "", c20021813Fl.LJIIL);
            if (c13gy == null) {
                return;
            }
            c13gy.LIZ(chain, new Exception("No Ads."));
        }
    }, new FeedAsyncFetchAdInsertHandler()});
    public final FeedSimilarFetchAdHandler LIZIZ = new FeedSimilarFetchAdHandler();
    public List<? extends C13GX<C13FZ>> LIZJ;

    public static FeedAsyncFetchAdStrategy LJFF() {
        if (LIZLLL == null) {
            synchronized (FeedAsyncFetchAdStrategy.class) {
                if (LIZLLL == null) {
                    LIZLLL = new FeedAsyncFetchAdStrategy();
                }
            }
        }
        return LIZLLL;
    }

    public static IFeedFetchAdStrategy LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedFetchAdStrategy.class, false);
        if (serviceFromMap != null) {
            return (IFeedFetchAdStrategy) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.rank.api.feed.IFeedFetchAdStrategy
    public final void LIZ() {
        AwemeAdPitayaRefactorService depend = AwemeAdPitayaRefactorService.LIZ;
        Intrinsics.checkNotNullParameter(depend, "depend");
        this.LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new C13GX[]{new SimilarStrategyHandler(), new AsyncStrategyHandler(depend)});
    }

    @Override // com.ss.android.ugc.aweme.rank.api.feed.IFeedFetchAdStrategy
    public final void LIZJ(C20021813Fl params, C20020713Fa callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C13GV c13gv = new C13GV(params);
        c13gv.LIZ(this.LIZ);
        c13gv.LIZIZ().LIZIZ(callback);
    }

    @Override // com.ss.android.ugc.aweme.rank.api.feed.IFeedFetchAdStrategy
    public final void LIZIZ(C13FV params, C13FW callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C13GV c13gv = new C13GV(params);
        FeedSimilarFetchAdHandler handler = this.LIZIZ;
        Intrinsics.checkNotNullParameter(handler, "handler");
        ((ArrayList) c13gv.LIZIZ).add(handler);
        c13gv.LIZIZ().LIZIZ(callback);
    }

    @Override // com.ss.android.ugc.aweme.rank.api.feed.IFeedFetchAdStrategy
    public final void LIZLLL(C13FZ params, C13FX callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C13GV c13gv = new C13GV(params);
        List<? extends C13GX<C13FZ>> list = this.LIZJ;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asyncV2Handlers");
            list = null;
        }
        c13gv.LIZ(list);
        c13gv.LIZIZ().LIZIZ(callback);
    }
}
