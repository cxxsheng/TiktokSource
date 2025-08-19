package com.ss.android.ugc.aweme.dpf.scenario;

import X.AbstractC1268480j0N;
import X.C1263970it6;
import X.InterfaceC1268560j0V;
import Y.AConsumerS114S0100000_27;
import com.ss.android.ugc.aweme.block.BlockCheckServiceImpl;
import io.reactivex.Observable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MainThreadJankScenario extends AbstractC1268480j0N implements InterfaceC1268560j0V {
    public final String a = "MainThreadJankScenario";

    @Override // X.InterfaceC1268310j06
    public final String name() {
        return this.a;
    }

    public MainThreadJankScenario() {
        BlockCheckServiceImpl.LJI().LJ(this);
    }

    @Override // X.InterfaceC1268560j0V
    public final void LJJIL(C1263970it6 profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("block_duration", Long.valueOf(profile.LJFF)), TuplesKt.to("block_ratio", Float.valueOf(profile.LJI)), TuplesKt.to("check_type", Integer.valueOf(profile.LIZ)), TuplesKt.to("java_used_rate", Float.valueOf(profile.LJII)));
        LJJJIL().LJ("on_main_thread_jank", mapMapOf);
        LJJJIL().LJFF(Boolean.TRUE, "during_main_thread_jank");
        Observable.just(1).delay(((Number) MainThreadJankBoostDuration.LIZ.getValue()).longValue(), TimeUnit.MILLISECONDS).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS500S0200000_27(this, (MainThreadJankScenario) mapMapOf, (Map<String, ? extends Object>) 16), 35));
        onEvent(this.a, 0, "onMainThreadJank", mapMapOf);
    }
}
