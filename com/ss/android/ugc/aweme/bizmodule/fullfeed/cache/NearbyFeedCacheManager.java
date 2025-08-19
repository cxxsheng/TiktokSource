package com.ss.android.ugc.aweme.bizmodule.fullfeed.cache;

import X.C1006140cBF;
import X.C1972707hK;
import X.C982570bZE;
import X.C999430c0Q;
import Y.AConsumerS110S0100000_23;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFeedCacheManager implements IAccountService.ILoginOrLogoutListener {
    public static final Lazy a;
    public static final Lazy b;
    public static final Lazy c;
    public static final Keva d;
    public static long e;
    public static String f;
    public static String g;
    public static volatile String h;
    public static volatile String i;
    public static volatile boolean j;
    public static final Disposable k;
    public static final Disposable l;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "NearbyC2FeedCacheComponent";
    }

    public static void LIZIZ() {
        h = null;
        e = 0L;
        f = null;
        g = "";
        j = true;
    }

    public static void LIZJ() {
        i = "";
        Keva keva = d;
        keva.storeString("aweme_id", "");
        keva.storeBoolean("permission", false);
        keva.storeString("city_code", "");
        keva.storeString("user_id", "");
        keva.storeString("feed_cache_aweme", "");
    }

    static {
        NearbyFeedCacheManager nearbyFeedCacheManager = new NearbyFeedCacheManager();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(341));
        a = lazy;
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(343));
        c = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(342));
        Keva repo = Keva.getRepo("nearby_feed_cache");
        d = repo;
        g = "";
        new LogPbBean();
        if (((Boolean) lazy.getValue()).booleanValue()) {
            h = repo.getString("aweme_id", "");
            C999430c0Q c999430c0Q = C999430c0Q.LIZ;
            Observable<String> observableHide = C999430c0Q.LIZIZ.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
            k = observableHide.subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(163), 35), new AConsumerS110S0100000_23(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.fullfeed.cache.NearbyFeedCacheManager.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable throwable = th;
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mVideoPlayEventDisposable get error: ");
                    sb.append(throwable.getMessage());
                    CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            }, 35));
            l = C982570bZE.LIZ.LIZ.hide().subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(164), 35), new AConsumerS110S0100000_23((Function1) AFLambdaS362S0000000_9.get$arr$(74), 35));
            AccountProxyService.get().addLoginOrLogoutListener(nearbyFeedCacheManager);
        }
    }

    public static void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String strLIZJ = C1006140cBF.LIZJ();
        if (strLIZJ.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        String curUserId = AccountProxyService.userService().getCurUserId();
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(aweme.getRequestId());
        i = aweme.getAid();
        Keva keva = d;
        keva.storeLong("cache_time", jCurrentTimeMillis);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        keva.storeString("aweme_id", aid);
        keva.storeBoolean("permission", zIsLocationEnabled);
        keva.storeString("city_code", strLIZJ);
        keva.storeString("user_id", curUserId);
        keva.storeString("feed_cache_aweme", GsonUtil.toJson(aweme));
        keva.storeString("log_pb", strLIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i2, boolean z, int i3, User user) {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAccountResult: ");
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        StringBuilderCache.release(sb);
        LIZIZ();
        LIZJ();
    }
}
