package com.bytedance.locallife.aweme.groupon.bizmodule.homepage.manager;

import X.C1B2O;
import X.C975890bOS;
import X.C976280bP5;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import Y.AConsumerS110S0100000_23;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.locallife.aweme.groupon.bizmodule.homepage.NearbyHomepageApi;
import com.bytedance.locallife.aweme.groupon.bizmodule.homepage.task.UpdateTabData;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponTabUpdateManager {
    public final InterfaceC973680bKt LIZ;
    public Disposable LIZIZ;
    public final ScheduledExecutorService LIZJ;
    public ScheduledFuture<?> LIZLLL;
    public final C976280bP5 LJ;
    public final NearbyHomepageApi LJFF;
    public volatile boolean LJI;
    public volatile UpdateTabData LJII;

    public final void LIZIZ(final UpdateTabData updateTabData) {
        ScheduledFuture<?> scheduledFuture = this.LIZLLL;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.LIZLLL = null;
        if (updateTabData == null) {
            return;
        }
        long refreshCountdown = updateTabData.getRefreshCountdown();
        if (refreshCountdown > 0) {
            this.LIZLLL = this.LIZJ.schedule(new Runnable() { // from class: X.0bP2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.LJI) {
                        this.a.LIZ(updateTabData.getRefreshTabIds());
                    } else {
                        this.a.LJII = updateTabData;
                    }
                }
            }, refreshCountdown, TimeUnit.SECONDS);
        }
    }

    public final void LIZ(List<Integer> list) {
        Disposable disposable;
        Disposable disposable2 = this.LIZIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZIZ) != null) {
            disposable.dispose();
        }
        this.LIZIZ = this.LJFF.nodeRefresh(C975890bOS.LIZ(this.LIZ, list, null, 4)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 69), 10), new AConsumerS110S0100000_23((Function1) AFLambdaS375S0000000_18.get$arr$(1), 10));
    }

    public GrouponTabUpdateManager(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        C976280bP5 c976280bP5;
        ViewModelProvider viewModelProviderOf;
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.LIZ = nearbyC2Context;
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor(...)");
        this.LIZJ = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor;
        C1B2O fragment = nearbyC2Context.getFragment();
        if (fragment != null && fragment.getActivity() != null && (viewModelProviderOf = ViewModelProviders.of(fragment)) != null) {
            c976280bP5 = (C976280bP5) viewModelProviderOf.get(C976280bP5.class);
        } else {
            c976280bP5 = null;
        }
        this.LJ = c976280bP5;
        this.LJFF = (NearbyHomepageApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(NearbyHomepageApi.class);
        nearbyC2Context.getPageType();
    }
}
