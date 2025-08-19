package com.bytedance.android.monitorV2;

import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class MonitorService {
    public static final MonitorService INSTANCE = new MonitorService();
    public static final Map<Class<?>, Object> LIZ = new ConcurrentHashMap();

    public final void registerClass(Class<?> intClazz, String serviceClassName) {
        Intrinsics.checkNotNullParameter(intClazz, "intClazz");
        Intrinsics.checkNotNullParameter(serviceClassName, "serviceClassName");
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(serviceClassName);
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getClass().isAssignableFrom(intClazz.getClass())) {
                MonitorService monitorService = INSTANCE;
                Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
                monitorService.getClass();
                if (objNewInstance != null) {
                    ((ConcurrentHashMap) LIZ).put(intClazz, objNewInstance);
                } else {
                    MonitorLog.e("MonitorService", "Null monitor service", new Throwable());
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.MonitorService", "registerClass", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
