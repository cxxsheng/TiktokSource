package com.ss.android.ugc.aweme.trends.viewModel;

import X.C1332420kfV;
import X.C1334710kjC;
import X.C1334770kjI;
import X.C1335010kjg;
import X.C1335420kkL;
import X.C1337940koP;
import X.C1338890kpw;
import X.InterfaceC1335140kjt;
import Y.AConsumerS115S0100000_28;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobCollectStatus;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.trends.network.TrendsDetail;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailApiRx;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.trends.utils.TrendsPageReqUtils;
import com.ss.android.ugc.aweme.utils.StepMobType;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS251S0300000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS54S0100100_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TrendsDetailViewModel extends C1334770kjI {
    public long e;
    public boolean h;
    public C1335420kkL i;
    public boolean j;
    public boolean k;
    public boolean l;
    public final MutableLiveData<TrendsDetail> b = new MutableLiveData<>();
    public final MutableLiveData<C1335010kjg> c = new MutableLiveData<>();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(705));
    public final Set<String> f = new LinkedHashSet();
    public final Set<Long> g = new LinkedHashSet();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<FlashMobCollectStatus> f13652m = new MutableLiveData<>(FlashMobCollectStatus.DEFAULT);

    public final void bl1(TrendsDetailActivityPageData trendsDetailActivityPageData) {
        Observable<TrendsDetail> observableQueryTrendsDetail;
        Observable<TrendsDetail> observableSubscribeOn;
        Observable<TrendsDetail> observableObserveOn;
        Disposable disposableSubscribe;
        this.e = SystemClock.elapsedRealtime();
        if (trendsDetailActivityPageData == null) {
            Zk1(new Exception("page params is null"), null);
            return;
        }
        C1338890kpw reqParam = TrendsPageReqUtils.LIZLLL(trendsDetailActivityPageData);
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        TrendsDetailApiRx trendsDetailApiRx = (TrendsDetailApiRx) TrendsPageReqUtils.LIZ.getValue();
        if (trendsDetailApiRx != null && (observableQueryTrendsDetail = trendsDetailApiRx.queryTrendsDetail(CommonUtilsKt.LJIIIZ(reqParam.LIZLLL))) != null && (observableSubscribeOn = observableQueryTrendsDetail.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS251S0300000_28(this, reqParam, trendsDetailActivityPageData, 30), 138), new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(this, trendsDetailActivityPageData, 106), 138))) != null) {
            Yk1(disposableSubscribe);
        }
    }

    public final void Zk1(Throwable th, TrendsDetailActivityPageData trendsDetailActivityPageData) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.e;
        al1(trendsDetailActivityPageData, new ALambdaS54S0100100_28(th, jElapsedRealtime, 4));
        this.b.setValue(null);
        TrendsDetailMobUtils.LJIIJJI(trendsDetailActivityPageData, jElapsedRealtime, 1);
        C1337940koP c1337940koP = C1337940koP.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[TrendsDetailViewModel.kt doOnFailed], e:");
        sb.append(th);
        ToolsLogUtil.d(c1337940koP, StringBuilderCache.release(sb));
    }

    public final void al1(TrendsDetailActivityPageData trendsDetailActivityPageData, Function1<? super C1334710kjC, Unit> function1) {
        Integer activityId;
        if (this.e > 0) {
            C1334710kjC c1334710kjC = new C1334710kjC();
            function1.invoke(c1334710kjC);
            if (trendsDetailActivityPageData != null) {
                activityId = trendsDetailActivityPageData.getActivityId();
            } else {
                activityId = null;
            }
            InterfaceC1335140kjt interfaceC1335140kjtLIZIZ = C1332420kfV.LIZIZ(activityId);
            if (interfaceC1335140kjtLIZIZ != null) {
                interfaceC1335140kjtLIZIZ.LIZ(StepMobType.DETAIL, c1334710kjC);
            }
            this.e = -1L;
        }
    }
}
