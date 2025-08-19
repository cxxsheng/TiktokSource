package com.ss.android.ugc.aweme.pizza_impl.domain;

import X.C1790310wa2;
import X.C1790580waT;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.pizza_api.PzDomainName;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PzDomainsManager {
    public static final ConcurrentHashMap<String, PzDomain> LIZ = new ConcurrentHashMap<>();
    public static final Map<String, C1790310wa2> LIZIZ = new LinkedHashMap();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS333S0000000_35.get$arr$(192));

    public static PzDomain LIZIZ(String domainName) {
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        ConcurrentHashMap<String, PzDomain> concurrentHashMap = LIZ;
        PzDomain pzDomain = concurrentHashMap.get(domainName);
        if (pzDomain != null) {
            return pzDomain;
        }
        PzDomain pzDomain2 = new PzDomain(domainName);
        concurrentHashMap.put(domainName, pzDomain2);
        return pzDomain2;
    }

    public static boolean LIZ(String str) {
        for (PzDomainName pzDomainName : PzDomainName.values()) {
            if (Intrinsics.areEqual(pzDomainName.getValue(), str)) {
                return true;
            }
        }
        C1790580waT c1790580waT = C1790580waT.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the domain:");
        sb.append(str);
        sb.append(" didn't register");
        c1790580waT.LIZ("Verify", StringBuilderCache.release(sb));
        return false;
    }
}
