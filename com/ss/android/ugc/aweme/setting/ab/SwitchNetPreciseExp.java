package com.ss.android.ugc.aweme.setting.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.SwitchNetSetting;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class SwitchNetPreciseExp {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.setting.ab.SwitchNetPreciseExp$switchWaitDuration$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                return Long.valueOf(TimeUnit.SECONDS.toMillis(ABManager.getInstance().getLongValue(true, "switch_net_wait_duration", 31744, 10L)));
            }
        });
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.ab.SwitchNetPreciseExp$isDialogEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean zIsEnable;
                try {
                    zIsEnable = SwitchNetSetting.INSTANCE.isEnable();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ab.SwitchNetPreciseExp$isDialogEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    zIsEnable = false;
                }
                return Boolean.valueOf(zIsEnable);
            }
        });
    }
}
