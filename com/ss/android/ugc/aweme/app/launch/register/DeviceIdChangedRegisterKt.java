package com.ss.android.ugc.aweme.app.launch.register;

import Y.AConsumerS114S0100000_27;
import android.content.Context;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DeviceIdChangedRegisterKt {
    public static String LIZ = DeviceidManager.INSTANCE.tryGetDeviceId();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZIZ.compareAndSet(false, true)) {
            DeviceidManager.INSTANCE.getDiviceIdChangedOb().subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS911S0100000_27(context, 22), 22));
        }
    }
}
