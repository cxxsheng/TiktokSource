package com.bytedance.android.locallife.core.service;

import X.InterfaceC1016610cS8;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LifeServiceManager {
    public static final ConcurrentHashMap<Class<?>, Object> LIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(20));
    public static InterfaceC1016610cS8 LIZJ;

    public static void LIZJ() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.locallife.init.LifeServiceInitializer");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("init", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance(), new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.lo.co.se.LifeServiceManager", "inser", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC1016610cS8 interfaceC1016610cS8 = LIZJ;
            if (interfaceC1016610cS8 != null) {
                interfaceC1016610cS8.LIZ(e);
            }
        }
    }

    public static List LIZIZ(Class clazz) {
        Object obj;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LIZ;
        Object obj2 = concurrentHashMap.get(clazz);
        if (obj2 == null) {
            LIZJ();
            obj2 = concurrentHashMap.get(clazz);
            if (obj2 == null && (obj2 = ((ConcurrentHashMap) LIZIZ.getValue()).get(clazz)) == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        if (!(obj2 instanceof List)) {
            obj = null;
        } else {
            obj = obj2;
        }
        List list = (List) obj;
        if (list == null) {
            return CollectionsKt__CollectionsJVMKt.listOf(obj2);
        }
        return list;
    }

    public static Object LIZ(Class clazz) {
        Object obj;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LIZ;
        Object obj2 = concurrentHashMap.get(clazz);
        if (obj2 == null) {
            LIZJ();
            obj2 = concurrentHashMap.get(clazz);
            if (obj2 == null) {
                obj2 = ((ConcurrentHashMap) LIZIZ.getValue()).get(clazz);
            }
        }
        if (!(obj2 instanceof List)) {
            obj = null;
        } else {
            obj = obj2;
        }
        List list = (List) obj;
        if (list != null && list.size() >= 1) {
            if (obj2 != null) {
                return ((List) obj2).get(0);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<*>");
        }
        return obj2;
    }
}
