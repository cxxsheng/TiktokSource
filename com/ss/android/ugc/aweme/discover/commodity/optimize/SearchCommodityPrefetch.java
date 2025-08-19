package com.ss.android.ugc.aweme.discover.commodity.optimize;

import X.C1181120gjT;
import X.C1181640gkJ;
import X.C219500mE;
import X.C877210YMq;
import Y.AConsumerS113S0100000_26;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.ISearchCommodityPrefetch;
import com.ss.android.ugc.aweme.discover.commodity.mob.ECSearchPrefetchStatusEvent;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchCommodityPrefetch implements ISearchCommodityPrefetch {
    public static final SearchCommodityPrefetch LIZ = new SearchCommodityPrefetch();
    public static final Map<C1181640gkJ, Pair<C1181640gkJ, Task<?>>> LIZIZ = new HashMap();
    public static long LIZJ;
    public static int LIZLLL;
    public static final boolean LJ;
    public static CompositeDisposable LJFF;

    public final void LIZLLL() {
        LIZLLL++;
        C1181120gjT.LIZLLL("SearchLog", "onSearchResultActivityLaunched : onCreateCount = searchResultActivityOnCreateCount");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.ISearchCommodityPrefetch
    public final boolean isEmpty() {
        return ((HashMap) LIZIZ).isEmpty();
    }

    static {
        boolean z = C219500mE.LIZ;
        LJ = C219500mE.LIZ;
    }

    public final boolean LJI() {
        if (!ComplianceServiceProvider.businessService().isGuestMode() && LJ) {
            return true;
        }
        return false;
    }

    public final void LJFF() {
        int i = LIZLLL - 1;
        LIZLLL = i;
        if (LJ && i <= 0) {
            try {
                CompositeDisposable compositeDisposable = LJFF;
                if (compositeDisposable != null && !compositeDisposable.isDisposed()) {
                    CompositeDisposable compositeDisposable2 = LJFF;
                    if (compositeDisposable2 != null) {
                        compositeDisposable2.dispose();
                    }
                    LJFF = null;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.opt.sea80", "res6", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            ((HashMap) LIZIZ).clear();
        }
    }

    public final void LIZ(ISearchCommodityRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (request instanceof C1181640gkJ) {
            ((HashMap) LIZIZ).remove(request);
        }
    }

    public static void LJ(C1181640gkJ c1181640gkJ) {
        if (LJFF == null) {
            LJFF = new CompositeDisposable();
        }
        Observable<Long> observableTimer = Observable.timer(5000L, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        Disposable disposableSubscribe = RxExtKt.LIZ(observableTimer).subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(c1181640gkJ, 42), 3));
        CompositeDisposable compositeDisposable = LJFF;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }

    public final void LIZIZ(ISearchCommodityRequest iSearchCommodityRequest) {
        Object objLIZ;
        if (iSearchCommodityRequest == null) {
            return;
        }
        C1181640gkJ request = (C1181640gkJ) iSearchCommodityRequest;
        Intrinsics.checkNotNullParameter(request, "request");
        if (LJ) {
            HashMap map = (HashMap) LIZIZ;
            if (!map.containsKey(request)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = jCurrentTimeMillis - LIZJ;
                LIZJ = jCurrentTimeMillis;
                if (j >= 1000) {
                    ISearchBusinessService.LIZ.getClass();
                    if (C877210YMq.LIZ().LJJIIZ()) {
                        objLIZ = request.LIZJ();
                    } else {
                        objLIZ = request.LIZ("goods", null);
                    }
                    map.put(request, new Pair(request, objLIZ));
                    try {
                        LJ(request);
                        ECSearchPrefetchStatusEvent eCSearchPrefetchStatusEvent = new ECSearchPrefetchStatusEvent();
                        eCSearchPrefetchStatusEvent.LJJZ(request.c);
                        eCSearchPrefetchStatusEvent.LJJIJIIJI(request.j);
                        eCSearchPrefetchStatusEvent.LJJJLL(request.k);
                        eCSearchPrefetchStatusEvent.LJJI("search_source", request.h);
                        eCSearchPrefetchStatusEvent.LJJI("prefetch_status", String.valueOf(3));
                        eCSearchPrefetchStatusEvent.LJLJL(request.D);
                        eCSearchPrefetchStatusEvent.LJLJLJ(false);
                        eCSearchPrefetchStatusEvent.post();
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.opt.sea80", "fetd", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
    }

    public final Pair<ISearchCommodityRequest, Task<?>> LIZJ(ISearchCommodityRequest request) {
        Pair<ISearchCommodityRequest, Task<?>> pair;
        Object objCreateFailure;
        String str;
        String str2;
        Boolean boolValueOf;
        String str3;
        String str4;
        String str5;
        boolean z;
        Intrinsics.checkNotNullParameter(request, "request");
        String str6 = null;
        if (!(request instanceof C1181640gkJ) || LIZ.isEmpty() || (pair = (Pair) ((HashMap) LIZIZ).get(request)) == null) {
            return null;
        }
        C1181640gkJ c1181640gkJ = (C1181640gkJ) pair.getFirst();
        Task<?> second = pair.getSecond();
        if (second != null && !second.isFaulted()) {
            try {
                StringBuilder sb = new StringBuilder("PREFETCH_USED keyword = ");
                if (c1181640gkJ == null) {
                    str = null;
                } else {
                    str = c1181640gkJ.c;
                }
                sb.append(str);
                sb.append(", searchSource = ");
                if (c1181640gkJ == null) {
                    str2 = null;
                } else {
                    str2 = c1181640gkJ.h;
                }
                sb.append(str2);
                sb.append(", isPredict = ");
                if (c1181640gkJ == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(c1181640gkJ.D);
                }
                sb.append(boolValueOf);
                Logger.d("ECSearchPrefetch", sb.toString());
                ECSearchPrefetchStatusEvent eCSearchPrefetchStatusEvent = new ECSearchPrefetchStatusEvent();
                if (c1181640gkJ == null) {
                    str3 = null;
                } else {
                    str3 = c1181640gkJ.c;
                }
                eCSearchPrefetchStatusEvent.LJJZ(str3);
                if (c1181640gkJ == null) {
                    str4 = null;
                } else {
                    str4 = c1181640gkJ.j;
                }
                eCSearchPrefetchStatusEvent.LJJIJIIJI(str4);
                if (c1181640gkJ == null) {
                    str5 = null;
                } else {
                    str5 = c1181640gkJ.k;
                }
                eCSearchPrefetchStatusEvent.LJJJLL(str5);
                if (c1181640gkJ != null) {
                    str6 = c1181640gkJ.h;
                }
                eCSearchPrefetchStatusEvent.LJJI("search_source", str6);
                eCSearchPrefetchStatusEvent.LJJI("prefetch_status", String.valueOf(2));
                if (c1181640gkJ == null) {
                    z = false;
                } else {
                    z = c1181640gkJ.D;
                }
                eCSearchPrefetchStatusEvent.LJLJL(z);
                eCSearchPrefetchStatusEvent.LJLJLJ(false);
                eCSearchPrefetchStatusEvent.post();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.opt.sea80", "g", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        return pair;
    }
}
