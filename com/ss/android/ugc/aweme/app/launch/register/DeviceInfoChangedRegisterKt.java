package com.ss.android.ugc.aweme.app.launch.register;

import X.C151800bJ;
import Y.AConsumerS132S0100000_45;
import android.text.TextUtils;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.ies.ugc.statisticlogger.Irrelevant;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class DeviceInfoChangedRegisterKt {
    public static final void LIZ() {
        DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
        Observable<Irrelevant> remoteRegisterInfoChangedOb = deviceidManager.getRemoteRegisterInfoChangedOb();
        final DeviceInfoChangedRegisterKt$registerDeviceInfoChanged$1 deviceInfoChangedRegisterKt$registerDeviceInfoChanged$1 = (DeviceInfoChangedRegisterKt$registerDeviceInfoChanged$1) new Function1<Irrelevant, Boolean>() { // from class: com.ss.android.ugc.aweme.app.launch.register.DeviceInfoChangedRegisterKt$registerDeviceInfoChanged$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Irrelevant irrelevant) {
                boolean z;
                Irrelevant it = irrelevant;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!TextUtils.isEmpty(DeviceidManager.INSTANCE.tryGetDeviceId()) && !C151800bJ.LIZ) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        remoteRegisterInfoChangedOb.filter(new Predicate(deviceInfoChangedRegisterKt$registerDeviceInfoChanged$1) { // from class: X.19lp
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(deviceInfoChangedRegisterKt$registerDeviceInfoChanged$1, "function");
                this.a = deviceInfoChangedRegisterKt$registerDeviceInfoChanged$1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).observeOn(Schedulers.io()).subscribe(new AConsumerS132S0100000_45((Function1) AFLambdaS385S0000000_27.get$arr$(32), 0));
        deviceidManager.getRemoteConfigUpdateResultOb().observeOn(Schedulers.io()).subscribe(new AConsumerS132S0100000_45((Function1) AFLambdaS391S0000000_33.get$arr$(48), 0));
    }
}
