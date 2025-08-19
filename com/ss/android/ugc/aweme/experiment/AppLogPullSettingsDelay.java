package com.ss.android.ugc.aweme.experiment;

import X.C937170aO0;
import Y.AConsumerS125S0100000_38;
import Y.AObjectS129S0000000_38;
import Y.AObjectS42S0000000_38;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.ss.android.common.applog.AppLog;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes33.dex */
public final class AppLogPullSettingsDelay implements CoroutineScope {
    public static final AppLogPullSettingsDelay a = new AppLogPullSettingsDelay();
    public static final Keva b = C937170aO0.LIZIZ();
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(new AObjectS42S0000000_38(6));
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(new AObjectS42S0000000_38(7));
    public static final Disposable e = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS125S0100000_38((Object) new AObjectS129S0000000_38(1), 39));
    public static final CoroutineDispatcher f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return f;
    }

    public final void LIZJ() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AppLogPullSettingsDelay$onBootFinish$1(null), 3, null);
    }

    public static void LIZ() {
        if (!AppLog.pullSampleSettingsEnable) {
            Keva keva = b;
            keva.storeBoolean("sampling_pulled", true);
            keva.storeLong("sampling_pulled_time", System.currentTimeMillis());
        }
        AppLog.pullSampleSettingsEnable = true;
    }

    public static void LIZIZ() {
        if (!AppLog.pullSettingsEnable) {
            Keva keva = b;
            keva.storeBoolean("settings_pulled", true);
            keva.storeLong("settings_pulled_time", System.currentTimeMillis());
        }
        AppLog.pullSettingsEnable = true;
    }
}
