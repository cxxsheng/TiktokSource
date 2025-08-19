package com.ss.android.ugc.aweme.bizmodule.common.detail;

import X.C1006140cBF;
import X.C976500bPR;
import X.C976730bPo;
import X.C990460blx;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.locallife.aweme.groupon.basic.interceptor.NearbyDualFeedNetRetryInterceptor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyInnerCacheAB;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyInnerCacheConfig;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.NearbyDualFeedApi;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyInnerClientExtra;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyInnerCacheManager implements IAccountService.ILoginOrLogoutListener, ByteXGenericLifecycleObserver {
    public static final NearbyInnerCacheManager a = new NearbyInnerCacheManager();
    public static final Lazy b;
    public static final Lazy c;
    public static boolean d;
    public static Disposable e;
    public static boolean f;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "NearbyInnerCacheManager";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        }
    }

    public static CopyOnWriteArrayList LIZLLL() {
        return (CopyOnWriteArrayList) c.getValue();
    }

    public static NearbyInnerCacheConfig LJ() {
        return (NearbyInnerCacheConfig) b.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    private final void onCreate() {
        if (NearbyInnerMobUtils.LIZ == 0) {
            NearbyInnerMobUtils.LIZ = SystemClock.elapsedRealtime();
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(325));
        c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(324));
        f = true;
    }

    public final void LIZ() {
        if (d && LJ().getPollCnt() >= 1) {
            LJII();
            if (LIZLLL().size() <= LJ().getReqThreshold()) {
                LJIIIIZZ();
            }
        }
    }

    public static void LJII() {
        Long lValueOf;
        boolean z = !LIZLLL().isEmpty();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (z) {
            do {
                Aweme aweme = (Aweme) LIZLLL().get(0);
                if (!LIZIZ(jElapsedRealtime, aweme)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("removeTimeOutCache: localTime=");
                    NearbyInnerClientExtra nearbyInnerClientExtra = aweme.getNearbyInnerClientExtra();
                    if (nearbyInnerClientExtra != null) {
                        lValueOf = Long.valueOf(nearbyInnerClientExtra.LIZIZ());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    sb.append(" currentTime=");
                    sb.append(jElapsedRealtime);
                    StringBuilderCache.release(sb);
                    if (!LIZLLL().isEmpty()) {
                        LIZLLL().remove(0);
                    }
                } else {
                    return;
                }
            } while (!LIZLLL().isEmpty());
        }
    }

    public final void LJIIIIZZ() {
        Boolean boolValueOf;
        String strLJIIJJI;
        String name;
        Disposable disposable;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request: isInit = ");
        sb.append(d);
        sb.append(" disposable?.isDisposed = ");
        Disposable disposable2 = e;
        String str = null;
        if (disposable2 != null) {
            boolValueOf = Boolean.valueOf(disposable2.isDisposed());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        if (!d) {
            return;
        }
        Disposable disposable3 = e;
        if (disposable3 != null && !disposable3.isDisposed() && (disposable = e) != null) {
            disposable.dispose();
        }
        final C976500bPR c976500bPR = new C976500bPR("nearby_inner_cache_request_monitor");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        NearbyDualFeedNetRetryInterceptor nearbyDualFeedNetRetryInterceptor = NearbyDualFeedApi.LIZ;
        NearbyDualFeedApi.RetrofitApi retrofitApiLIZ = C976730bPo.LIZ();
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
            strLJIIJJI = C1006140cBF.LIZJ();
        } else {
            strLJIIJJI = C1006140cBF.LJIIJJI();
        }
        NearbyCities.CityBean cityBeanLJIIIZ = C1006140cBF.LJIIIZ();
        if (cityBeanLJIIIZ != null) {
            name = cityBeanLJIIIZ.getName();
        } else {
            name = null;
        }
        NearbyCities.CityBean cityBeanLJIIIZ2 = C1006140cBF.LJIIIZ();
        if (cityBeanLJIIIZ2 != null) {
            str = cityBeanLJIIIZ2.roamCityCode;
        }
        retrofitApiLIZ.fetchNearbyFeedForInnerCache(1, zIsLocationEnabled ? 1 : 0, strLJIIJJI, name, str).subscribeOn(Schedulers.io()).subscribe(new Observer<NearbyFeedItemList>() { // from class: X.0buf
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d2) {
                Intrinsics.checkNotNullParameter(d2, "d");
                NearbyInnerCacheManager.e = d2;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e2) {
                Intrinsics.checkNotNullParameter(e2, "e");
                C976490bPQ.LIZ(c976500bPR, e2, SystemClock.elapsedRealtime() - jElapsedRealtime, false);
            }

            @Override // io.reactivex.Observer
            public final void onNext(NearbyFeedItemList nearbyFeedItemList) {
                List<Aweme> mutableList;
                NearbyFeedItemList data = nearbyFeedItemList;
                Intrinsics.checkNotNullParameter(data, "data");
                List<Aweme> items = data.getItems();
                if (items != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) items);
                } else {
                    mutableList = null;
                }
                int size = 0;
                if (mutableList != null && (!mutableList.isEmpty())) {
                    C0G28.LIZ(data, false);
                    NearbyInnerCacheManager nearbyInnerCacheManager = NearbyInnerCacheManager.a;
                    NearbyInnerCacheManager.LIZLLL().clear();
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    for (Aweme aweme : mutableList) {
                        NearbyInnerClientExtra nearbyInnerClientExtra = aweme.getNearbyInnerClientExtra();
                        if (nearbyInnerClientExtra == null) {
                            nearbyInnerClientExtra = new NearbyInnerClientExtra(0);
                        }
                        nearbyInnerClientExtra.LIZLLL(NearbyInnerClientExtra.CacheType.INNER_CACHE_UNCONSUMED);
                        nearbyInnerClientExtra.LJ(jElapsedRealtime2);
                        aweme.setNearbyInnerClientExtra(nearbyInnerClientExtra);
                        NearbyInnerCacheManager nearbyInnerCacheManager2 = NearbyInnerCacheManager.a;
                        NearbyInnerCacheManager.LIZLLL().add(aweme);
                    }
                }
                C976500bPR c976500bPR2 = c976500bPR;
                List<Aweme> items2 = data.getItems();
                if (items2 != null) {
                    size = items2.size();
                }
                C976490bPQ.LIZJ(c976500bPR2, data, size, SystemClock.elapsedRealtime() - jElapsedRealtime, data.getServerLatency(), false);
            }
        });
    }

    public final boolean LJI(Aweme aweme) {
        NearbyInnerClientExtra nearbyInnerClientExtra;
        int value;
        if (aweme == null || (nearbyInnerClientExtra = aweme.getNearbyInnerClientExtra()) == null || 1 > (value = nearbyInnerClientExtra.LIZ().getValue()) || value >= 3) {
            return false;
        }
        return true;
    }

    public final void LIZJ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (d && LJ().getPollCnt() >= 1) {
            if (!LIZLLL().isEmpty()) {
                LIZLLL().clear();
            }
            LJIIIIZZ();
        }
    }

    public final void LJFF(LifecycleOwner lifeCycleOwner) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        if (((Boolean) NearbyInnerCacheAB.LIZJ.getValue()).booleanValue() && !d) {
            d = true;
            AccountProxyService.get().addLoginOrLogoutListener(this);
            ((C990460blx) lifeCycleOwner).c.addObserver(this);
            LJIIIIZZ();
        }
    }

    public static boolean LIZIZ(long j, Aweme aweme) {
        NearbyInnerClientExtra nearbyInnerClientExtra;
        if (aweme == null || (nearbyInnerClientExtra = aweme.getNearbyInnerClientExtra()) == null || nearbyInnerClientExtra.LIZIZ() <= 0 || j - nearbyInnerClientExtra.LIZIZ() > LJ().getCacheTimeout()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        LIZJ("account_change");
    }
}
