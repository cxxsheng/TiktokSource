package com.ss.android.ugc.aweme.gold.newgold;

import X.C1104540ejx;
import X.C1166530gLw;
import X.C1178580gfN;
import X.C1894850zIe;
import X.InterfaceC1163040gGJ;
import Y.AConsumerS113S0100000_26;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.gold.api.SearchExcitationResult;
import com.ss.android.ugc.aweme.gold.api.SearchTaskApi;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchManualExcitation;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GoldCoinTaskTimer implements InterfaceC1163040gGJ {
    public final SearchNewGoldTaskViewModel LIZ;

    @Override // X.InterfaceC1163040gGJ
    public final void onCancel() {
    }

    @Override // X.InterfaceC1163040gGJ
    public final void onStart() {
    }

    @Override // X.InterfaceC1163040gGJ
    public final void onFinish() {
        CoinHistoryData coinHistoryData;
        SearchCommonMobParam searchCommonMobParamLIZ;
        String str;
        String str2;
        List<Pair<String, String>> list;
        String str3 = this.LIZ.k;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        C1894850zIe c1894850zIe = SearchRefactorGoldHelper.LIZ;
        SearchRefactorGoldHelper.LIZIZ.add(str3);
        Integer num = null;
        try {
            coinHistoryData = (CoinHistoryData) AutoParcelManager.getInstance().unparcel(((Keva) SearchRefactorGoldHelper.LJ.getValue()).getBytes("coin_history", null), CoinHistoryData.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gol3.new19.sea49", "wrgolhiske", "java/lang/Throwable", ProfileManager.VERSION);
            coinHistoryData = null;
        }
        ArrayList arrayList = new ArrayList();
        if (coinHistoryData != null && (list = coinHistoryData.a) != null) {
            arrayList.addAll(list);
        }
        arrayList.add(new Pair(str3, SearchRefactorGoldHelper.LIZLLL.format(new Date())));
        if (arrayList.size() > 10) {
            CollectionsKt__MutableCollectionsKt.removeFirst(arrayList);
        }
        ((Keva) SearchRefactorGoldHelper.LJ.getValue()).storeBytes("coin_history", AutoParcelManager.getInstance().parcel(new CoinHistoryData(arrayList)));
        EventBusWrapper.post(new C1166530gLw(str3));
        SearchNewGoldTaskViewModel searchNewGoldTaskViewModel = this.LIZ;
        SearchTaskApi.ISearchTaskApi iSearchTaskApi = SearchTaskApi.LIZ;
        String str5 = searchNewGoldTaskViewModel.h;
        if (str5 != null) {
            str4 = str5;
        }
        Integer num2 = searchNewGoldTaskViewModel.c;
        String str6 = searchNewGoldTaskViewModel.n;
        String str7 = searchNewGoldTaskViewModel.o;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ != null) {
            searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ();
        } else {
            searchCommonMobParamLIZ = null;
        }
        SearchTaskApi.ISearchTaskApi iSearchTaskApi2 = SearchTaskApi.LIZ;
        if (searchCommonMobParamLIZ != null) {
            str = searchCommonMobParamLIZ.LIZIZ;
            str2 = searchCommonMobParamLIZ.LIZ;
        } else {
            str = null;
            str2 = null;
        }
        if (SearchManualExcitation.enable()) {
            num = 1;
        }
        Observable<SearchExcitationResult> observableObserveOn = iSearchTaskApi2.doneSearchTaskCoin(str4, num2, 1, str, str2, num, C1104540ejx.LIZIZ(), str6, str7).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        searchNewGoldTaskViewModel.q = observableObserveOn.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 205), 25), new AConsumerS113S0100000_26(AFLambdaS358S0000000_6.get$arr$(278), 25));
    }

    public GoldCoinTaskTimer(SearchNewGoldTaskViewModel searchNewGoldTaskVm) {
        Intrinsics.checkNotNullParameter(searchNewGoldTaskVm, "searchNewGoldTaskVm");
        this.LIZ = searchNewGoldTaskVm;
    }
}
