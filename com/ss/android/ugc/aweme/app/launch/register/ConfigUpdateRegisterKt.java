package com.ss.android.ugc.aweme.app.launch.register;

import X.AbstractC1633080sUR;
import X.C21676819lj;
import X.C21684219mv;
import X.C790930Utc;
import Y.AConsumerS114S0100000_27;
import android.content.Context;
import com.bytedance.ies.ugc.statisticlogger.config.ConfigUpdateEvent;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.AFLambdaS404S0000000_45;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ConfigUpdateRegisterKt {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static final void LIZIZ() {
        if (LIZIZ.compareAndSet(false, true)) {
            AbstractC1633080sUR<C790930Utc> abstractC1633080sUR = C21684219mv.LIZ;
            Observable<C790930Utc> observableShare = C21684219mv.LIZ.share();
            Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
            observableShare.subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS404S0000000_45.get$arr$(2), 21));
        }
    }

    public static final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ.compareAndSet(false, true)) {
            BehaviorSubject<ConfigUpdateEvent> behaviorSubject = C21676819lj.LIZ;
            BehaviorSubject<ConfigUpdateEvent> behaviorSubject2 = C21676819lj.LIZ;
            final AFLambdaS363S0000000_10 aFLambdaS363S0000000_10 = AFLambdaS363S0000000_10.get$arr$(29);
            behaviorSubject2.filter(new Predicate(aFLambdaS363S0000000_10) { // from class: X.0ihI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS363S0000000_10, "function");
                    this.a = aFLambdaS363S0000000_10;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS911S0100000_27(context, 21), 21));
            final AFLambdaS363S0000000_10 aFLambdaS363S0000000_102 = AFLambdaS363S0000000_10.get$arr$(30);
            behaviorSubject2.filter(new Predicate(aFLambdaS363S0000000_102) { // from class: X.0ihI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS363S0000000_102, "function");
                    this.a = aFLambdaS363S0000000_102;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).firstElement().subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(31), 21));
        }
    }
}
