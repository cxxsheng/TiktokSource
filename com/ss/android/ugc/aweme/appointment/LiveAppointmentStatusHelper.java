package com.ss.android.ugc.aweme.appointment;

import Y.AConsumerS109S0100000_22;
import com.ss.android.ugc.aweme.appointment.LiveAppointmentApi;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveAppointmentStatusHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(707));

    public static Disposable LIZ(long j, Function1 onSuccess, Function0 onFailed) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return null;
        }
        LiveAppointmentApi.LIZ.getClass();
        LiveAppointmentApi value = LiveAppointmentApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.getAppointmentStatus(j, true).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(onSuccess, (Function1<? super String, Unit>) 332), NitaOptAB.OPEN_ALL), new AConsumerS109S0100000_22((Function1) new ALambdaS890S0100000_6(onFailed, (Function0<Unit>) 670), NitaOptAB.OPEN_ALL));
    }
}
