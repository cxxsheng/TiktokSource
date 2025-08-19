package com.ss.android.ugc.aweme.app.launch;

import X.C21676819lj;
import Y.AConsumerS98S0100000_10;
import android.content.Context;
import com.bytedance.ies.ugc.statisticlogger.config.ConfigUpdateEvent;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class LagencyDeviceUpdateKt {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ.compareAndSet(false, true)) {
            BehaviorSubject<ConfigUpdateEvent> behaviorSubject = C21676819lj.LIZ;
            BehaviorSubject<ConfigUpdateEvent> behaviorSubject2 = C21676819lj.LIZ;
            final AFLambdaS363S0000000_10 aFLambdaS363S0000000_10 = AFLambdaS363S0000000_10.get$arr$(28);
            behaviorSubject2.filter(new Predicate(aFLambdaS363S0000000_10) { // from class: X.0IEN
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS363S0000000_10, "function");
                    this.a = aFLambdaS363S0000000_10;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS98S0100000_10((Function1) new ALambdaS894S0100000_10(context, 17), 7));
        }
    }
}
