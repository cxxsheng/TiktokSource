package com.bytedance.oscar.core;

import X.C0G0J;
import X.C823930WDs;
import X.InterfaceC824000WDz;
import X.InterfaceC856790XcY;
import X.InterfaceC856930Xcm;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.api.director.DirectorModuleApi;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.module.manager.TaskManager;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class SpearCollector {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final SpearCollector LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SpearCollector.class), "director", "getDirector()Lcom/bytedance/oscar/api/director/DirectorModuleApi;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SpearCollector.class), "actor", "getActor()Lcom/bytedance/oscar/api/actor/ActorModuleApi;");
        Reflection.property1(propertyReference1Impl2);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        LIZLLL = new SpearCollector();
        LIZIZ = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(125));
        LIZJ = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(122));
    }

    public static void LIZ() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(123);
        ConcurrentHashMap<Object, Function0<Object>> concurrentHashMap = C823930WDs.LIZ;
        concurrentHashMap.put(DirectorModuleApi.class, aFLambdaS318S0000000_20);
        concurrentHashMap.put(InterfaceC824000WDz.class, AFLambdaS318S0000000_20.get$arr$(124));
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        LLog.LJIIIZ.getClass();
        if (LLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addSpearApi cost ");
            sb.append(jUptimeMillis2 - jUptimeMillis);
            sb.append("ms");
            LLog.LIZIZ("SpearCollector", StringBuilderCache.release(sb), new Object[0]);
        }
    }

    public static void LIZIZ(Object obj) {
        if (obj != null && (obj instanceof InterfaceC856930Xcm)) {
            InterfaceC856930Xcm interfaceC856930Xcm = (InterfaceC856930Xcm) obj;
            interfaceC856930Xcm.install();
            InterfaceC856790XcY interfaceC856790XcYTaskFactory = interfaceC856930Xcm.taskFactory();
            if (interfaceC856790XcYTaskFactory != null) {
                TaskManager.LJ.getClass();
                TaskManager.LIZ(interfaceC856790XcYTaskFactory);
            }
            List<InterfaceC856790XcY> listTaskFactories = interfaceC856930Xcm.taskFactories();
            if (listTaskFactories != null) {
                for (InterfaceC856790XcY interfaceC856790XcY : listTaskFactories) {
                    TaskManager.LJ.getClass();
                    TaskManager.LIZ(interfaceC856790XcY);
                }
            }
            LLog.LJIIIZ.getClass();
            if (LLog.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[installAndAddTask] ");
                sb.append(obj.getClass().getSimpleName());
                LLog.LIZIZ("SpearCollector", StringBuilderCache.release(sb), new Object[0]);
            }
        }
    }
}
