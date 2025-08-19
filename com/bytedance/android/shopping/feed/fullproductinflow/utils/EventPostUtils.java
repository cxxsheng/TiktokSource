package com.bytedance.android.shopping.feed.fullproductinflow.utils;

import X.C0DEI;
import Y.ACallableS105S0200000_7;
import Y.AConsumerS95S0100000_7;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.vcloud.vctrace.BuildConfig;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class EventPostUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BaseMetricsEvent event, C0DEI c0dei, boolean z, String key) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (c0dei == null) {
            return;
        }
        if (z) {
            if (key == null) {
                key = event.getEventName();
            }
            Intrinsics.checkNotNullParameter(key, "key");
            if (c0dei.LIZIZ.contains(key)) {
                return;
            } else {
                c0dei.LIZIZ.add(key);
            }
        }
        Single.fromCallable(new ACallableS105S0200000_7(event, c0dei, 0)).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(BuildConfig.VERSION_CODE), 63), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(191), 63));
    }
}
