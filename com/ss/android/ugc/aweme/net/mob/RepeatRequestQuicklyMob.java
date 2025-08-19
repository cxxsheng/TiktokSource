package com.ss.android.ugc.aweme.net.mob;

import X.C02HG;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RepeatRequestQuicklyMob {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Map<String, Long> LIZLLL;
    public static final Lazy LJ;
    public static final C02HG LJFF;

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.net.mob.RepeatRequestQuicklyMob$limitTime$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "repeat_request_quickly_time_limit", 31744, 0));
            }
        });
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.net.mob.RepeatRequestQuicklyMob$cleanDelay$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                return Long.valueOf(RepeatRequestQuicklyMob.LIZ() << 1);
            }
        });
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.net.mob.RepeatRequestQuicklyMob$WHITE_PATH_LIST$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String[] invoke() {
                try {
                    Object value = SettingsManager.getInstance().getValue("rrq_path_white_list", String[].class);
                    Intrinsics.checkNotNull(value);
                    return (String[]) value;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.ex.rep50", "g", "java/lang/Throwable", ProfileManager.VERSION);
                    return new String[]{"/aweme/v1/aweme/stats/"};
                }
            }
        });
        LIZLLL = new LinkedHashMap();
        LJ = LazyKt__LazyJVMKt.lazy((RepeatRequestQuicklyMob$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.net.mob.RepeatRequestQuicklyMob$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("com.ss.android.ugc.aweme.net.mob.RepeatRequestQuicklyMob");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                QmiHandler.setName2(transmitHandler, "RepeatRequestQuicklyMob$handler$2_invoke");
                return transmitHandler;
            }
        });
        LJFF = C02HG.a;
    }
}
