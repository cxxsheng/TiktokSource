package com.ss.android.ugc.aweme.feed.recommend.postscript.repo;

import X.C0LS7;
import X.C547230LRm;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt;

/* loaded from: classes6.dex */
public final class FRPostscriptRepo {
    public static final FRPostscriptRepo LIZ = new FRPostscriptRepo();

    public static Flow LIZ(C0LS7 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EventBusWrapper.post(new C547230LRm(false, params));
        return FlowKt__ErrorsKt.retry$default(FlowKt.flowOn(FlowKt.flow(new FRPostscriptRepo$delete$1(params, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), 3L, null, 2, null);
    }

    public static Flow LIZIZ(C0LS7 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EventBusWrapper.post(new C547230LRm(true, params));
        return FlowKt__ErrorsKt.retry$default(FlowKt.flowOn(FlowKt.flow(new FRPostscriptRepo$submit$1(params, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), 3L, null, 2, null);
    }
}
