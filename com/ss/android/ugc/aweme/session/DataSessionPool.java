package com.ss.android.ugc.aweme.session;

import X.C0G62;
import X.C1257840ijD;
import X.C1279260jHl;
import X.C1279270jHm;
import X.C1279380jHx;
import com.ss.android.ugc.aweme.session.cleaner.SessionHistory;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public final class DataSessionPool {
    public static final DataSessionPool LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;
    public static final ConcurrentHashMap<C0G62, C1279270jHm> LIZLLL;
    public static final C1279260jHl LJ;
    public static final C1279380jHx LJFF;
    public static HashMap<Class<?>, Class<?>> LJI;
    public static HashMap<Class<?>, Class<?>> LJII;
    public static final Lazy LJIIIIZZ;

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0jHx] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(DataSessionPool.class, "mContext", "getMContext()Landroid/content/Context;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new DataSessionPool();
        LIZJ = new C1257840ijD(AFLambdaS325S0000000_27.get$arr$(1368));
        LIZLLL = new ConcurrentHashMap<>();
        LJ = new C1279260jHl();
        LJFF = new Object() { // from class: X.0jHx
        };
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1367));
    }

    @JvmStatic
    public static final void LIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        DataSessionPool dataSessionPool = LIZ;
        dataSessionPool.getClass();
        if (LIZJ.getValue(dataSessionPool, LIZIZ[0]) != null) {
            ConcurrentHashMap<C0G62, C1279270jHm> concurrentHashMap = LIZLLL;
            synchronized (concurrentHashMap) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<C0G62, C1279270jHm> entry : concurrentHashMap.entrySet()) {
                    if (Intrinsics.areEqual(entry.getKey().LIZ, sessionId)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    LIZ.getClass();
                    ((SessionHistory) LJIIIIZZ.getValue()).LIZLLL(((C0G62) entry2.getKey()).LIZ());
                    C1279270jHm c1279270jHm = (C1279270jHm) entry2.getValue();
                    c1279270jHm.LIZ.destroy();
                    c1279270jHm.LIZJ.evictAll();
                    c1279270jHm.LJFF.clear();
                    LIZLLL.remove(entry2.getKey());
                }
            }
            return;
        }
        throw new RuntimeException("DataSessionPool#init is not called");
    }
}
