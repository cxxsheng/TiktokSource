package com.ss.android.ugc.aweme.feed.netdetector.fetchfeed;

import X.C980360bVf;
import X.InterfaceC1017540cTd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.netdetector.base.AbsRequestDetectInterceptor;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.network.observer.NetworkState;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FetchFeedRequestDetectInterceptor extends AbsRequestDetectInterceptor {
    public final InterfaceC1017540cTd LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.feed.netdetector.base.AbsRequestDetectInterceptor
    public final void LIZLLL() {
        super.LIZLLL();
        FeedNetworkStateManager.LIZ.getClass();
        FeedNetworkStateManager.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.netdetector.base.AbsRequestDetectInterceptor
    public final void LIZJ() {
        super.LIZJ();
        FeedNetworkStateManager.LIZ.getClass();
        FeedNetworkStateManager.LIZIZ();
        this.LJIIIIZZ.LIZ();
    }

    public FetchFeedRequestDetectInterceptor(FetchFeedDetectorManager fetchFeedDetectorCallBack) {
        Intrinsics.checkNotNullParameter(fetchFeedDetectorCallBack, "fetchFeedDetectorCallBack");
        this.LJIIIIZZ = fetchFeedDetectorCallBack;
    }

    @Override // com.ss.android.ugc.aweme.feed.netdetector.base.AbsRequestDetectInterceptor
    public final void LIZ(EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.appendParam("feed_start", this.LIZIZ);
        builder.appendParam("timing_res_feed", System.currentTimeMillis() - this.LIZIZ);
        Long l = this.LIZJ;
        if (l != null) {
            builder.appendParam("timing_no_network", l.longValue() - this.LIZIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.netdetector.base.AbsRequestDetectInterceptor
    public final void LIZIZ(NetworkState networkState, HashMap<String, HashMap<String, Object>> detailMap) {
        Unit unit;
        Intrinsics.checkNotNullParameter(networkState, "networkState");
        Intrinsics.checkNotNullParameter(detailMap, "detailMap");
        try {
            if (!detailMap.containsKey("extra_info")) {
                detailMap.put("extra_info", new HashMap<>());
            }
            HashMap<String, Object> map = detailMap.get("extra_info");
            if (map != null) {
                map.put("start_time", Long.valueOf(this.LIZIZ));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.net5.fet2.fet12", "net1det1calbac", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (networkState != NetworkState.NETWORK_GOOD && networkState != NetworkState.UNKNOWN_STATUS) {
            this.LJIIIIZZ.LIZIZ(this, networkState, detailMap);
        } else {
            new C980360bVf().LIZIZ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new ALambdaS246S0300000_23(this, (FetchFeedRequestDetectInterceptor) networkState, (NetworkState) detailMap, (HashMap<String, HashMap<String, Object>>) 26));
        }
    }
}
