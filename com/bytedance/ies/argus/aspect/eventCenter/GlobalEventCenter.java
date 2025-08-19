package com.bytedance.ies.argus.aspect.eventCenter;

import X.C1524450pfE;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class GlobalEventCenter {
    public static final Lazy<GlobalEventCenter> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(140));
    public final ConcurrentHashMap<String, WeakReference<C1524450pfE>> LIZ = new ConcurrentHashMap<>();
    public final Map<String, Integer> LIZIZ = new LinkedHashMap();
}
