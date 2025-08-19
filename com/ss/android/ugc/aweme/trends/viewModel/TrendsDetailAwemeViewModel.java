package com.ss.android.ugc.aweme.trends.viewModel;

import X.C1332420kfV;
import X.C1334710kjC;
import X.C1334740kjF;
import X.C1334770kjI;
import X.InterfaceC1335140kjt;
import Y.AConsumerS115S0100000_28;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobAwemeShowInfo;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem;
import com.ss.android.ugc.aweme.trends.network.TrendsAwemeList;
import com.ss.android.ugc.aweme.trends.network.TrendsAwemeReqParam;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailAwemeApiRx;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailNetworkState;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.trends.utils.TrendsPageReqUtils;
import com.ss.android.ugc.aweme.utils.StepMobType;
import com.ss.ugc.aweme.TrendsInfo;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S0101000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TrendsDetailAwemeViewModel extends C1334770kjI {
    public TrendsDetailActivityPageData b;
    public final Set<String> c = new LinkedHashSet();
    public final Set<String> d = new LinkedHashSet();
    public final MutableLiveData<TrendsAwemeList> e = new MutableLiveData<>(null);
    public final MutableLiveData<TrendsDetailNetworkState> f = new MutableLiveData<>(TrendsDetailNetworkState.Initial);
    public final MutableLiveData<Aweme> g = new MutableLiveData<>();
    public long h = -1;
    public int i;

    public final void bl1(Function1<? super C1334710kjC, Unit> function1) {
        Integer activityId;
        if (this.h <= 0) {
            return;
        }
        C1334710kjC c1334710kjC = new C1334710kjC();
        c1334710kjC.LJFF = SystemClock.elapsedRealtime() - this.h;
        function1.invoke(c1334710kjC);
        TrendsDetailActivityPageData trendsDetailActivityPageData = this.b;
        if (trendsDetailActivityPageData != null) {
            activityId = trendsDetailActivityPageData.getActivityId();
        } else {
            activityId = null;
        }
        InterfaceC1335140kjt interfaceC1335140kjtLIZIZ = C1332420kfV.LIZIZ(activityId);
        if (interfaceC1335140kjtLIZIZ != null) {
            interfaceC1335140kjtLIZIZ.LIZ(StepMobType.FEED, c1334710kjC);
        }
        this.h = -1L;
    }

    public static String Zk1(FlashMobItem flashMobItem) {
        String showId = null;
        if (flashMobItem.getAweme() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(1);
            sb.append('_');
            Aweme aweme = flashMobItem.getAweme();
            if (aweme != null) {
                showId = aweme.getAid();
            }
            sb.append(showId);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(2);
        sb2.append('_');
        FlashMobAwemeShowInfo showInfo = flashMobItem.getShowInfo();
        if (showInfo != null) {
            showId = showInfo.getShowId();
        }
        sb2.append(showId);
        return StringBuilderCache.release(sb2);
    }

    public final void cl1(boolean z) {
        int i;
        Observable<TrendsAwemeList> observableQueryTrendsAwemeList;
        Observable<TrendsAwemeList> observableSubscribeOn;
        Observable<TrendsAwemeList> observableObserveOn;
        Disposable disposableSubscribe;
        TrendsDetailActivityPageData trendsDetailActivityPageData = this.b;
        if (trendsDetailActivityPageData == null) {
            bl1(new ALambdaS912S0100000_28(new Exception("page params is null"), 627));
            this.f.setValue(TrendsDetailNetworkState.Error);
            return;
        }
        if (z) {
            i = 4;
        } else {
            this.h = SystemClock.elapsedRealtime();
            i = 1;
        }
        Lazy lazy = TrendsPageReqUtils.LIZ;
        TrendsAwemeList value = this.e.getValue();
        Long lValueOf = null;
        if (value != null) {
            lValueOf = Long.valueOf(value.getCursor());
        }
        TrendsAwemeReqParam reqParam = TrendsPageReqUtils.LIZJ(trendsDetailActivityPageData, lValueOf);
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        TrendsDetailAwemeApiRx trendsDetailAwemeApiRx = (TrendsDetailAwemeApiRx) TrendsPageReqUtils.LIZIZ.getValue();
        if (trendsDetailAwemeApiRx != null && (observableQueryTrendsAwemeList = trendsDetailAwemeApiRx.queryTrendsAwemeList(CommonUtilsKt.LJIIIZ(reqParam.LIZLLL))) != null && (observableSubscribeOn = observableQueryTrendsAwemeList.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS129S0101000_28(this, i, 13), 136), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 629), 136))) != null) {
            Yk1(disposableSubscribe);
        }
        this.f.setValue(TrendsDetailNetworkState.Loading);
    }

    public final void al1(int i, TrendsAwemeList trendsAwemeList, TrendsAwemeList trendsAwemeList2, int i2) {
        Long lValueOf;
        TrendsInfo trendsInfo;
        TrendsInfo trendsInfo2;
        if (trendsAwemeList.getItems() == null || trendsAwemeList2.getItems() == null) {
            return;
        }
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        int i3 = 1;
        if (i != 1) {
            i3 = 0;
        }
        Integer numValueOf = Integer.valueOf(trendsAwemeList.getHasMore());
        List<FlashMobItem> items = trendsAwemeList2.getItems();
        Intrinsics.checkNotNull(items);
        Integer numValueOf2 = Integer.valueOf(items.size() - i2);
        List<FlashMobItem> items2 = trendsAwemeList2.getItems();
        Intrinsics.checkNotNull(items2);
        Integer numValueOf3 = Integer.valueOf(items2.size());
        TrendsDetailActivityPageData trendsDetailActivityPageData = this.b;
        Long lValueOf2 = null;
        if (trendsDetailActivityPageData != null && (trendsInfo2 = trendsDetailActivityPageData.getTrendsInfo()) != null) {
            lValueOf = Long.valueOf(trendsInfo2.musicId);
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        TrendsDetailActivityPageData trendsDetailActivityPageData2 = this.b;
        if (trendsDetailActivityPageData2 != null && (trendsInfo = trendsDetailActivityPageData2.getTrendsInfo()) != null) {
            lValueOf2 = Long.valueOf(trendsInfo.id);
        }
        String strValueOf2 = String.valueOf(lValueOf2);
        int i4 = this.i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("music_id", strValueOf);
        eventMapBuilderNewBuilder.appendParam("trends_id", strValueOf2);
        eventMapBuilderNewBuilder.appendParam("is_initial", i3);
        eventMapBuilderNewBuilder.appendParam("has_load_more", numValueOf);
        eventMapBuilderNewBuilder.appendParam("current_fetch_aweme_count", C1334740kjF.LIZ.LIZLLL());
        eventMapBuilderNewBuilder.appendParam("current_fetch_filtered_aweme_count", numValueOf2);
        eventMapBuilderNewBuilder.appendParam("current_fetch_number", i4);
        eventMapBuilderNewBuilder.appendParam("total_aweme_count", numValueOf3);
        eventMapBuilderNewBuilder.appendParam("from_detail_page", "trends_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tool_performance_music_detail_aweme_load_performance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils", "com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils", "mobTrendsDetailAwemeListLoadPerformance$follow_shot_impl_release", "(ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }
}
