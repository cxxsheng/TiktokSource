package com.ss.android.ugc.aweme.goldbooster.ug_common.common_service;

import X.InterfaceC518780KGb;
import com.bytedance.keva.Keva;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class UgLocalCacheService implements InterfaceC518780KGb {
    public static final UgLocalCacheService LIZIZ = new UgLocalCacheService();
    public static final Map<String, String> LIZJ = new ConcurrentHashMap();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(161));

    public final String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZJ;
        String str = (String) concurrentHashMap.get(key);
        if (str == null) {
            Object value = LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            String string = ((Keva) value).getString(key, "");
            concurrentHashMap.put(key, string);
            return string;
        }
        return str;
    }

    public final void LIZIZ(String key, String data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZJ;
        if (!Intrinsics.areEqual(data, concurrentHashMap.get(key))) {
            concurrentHashMap.put(key, data);
            Object value = LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Keva) value).storeString(key, data);
        }
    }
}
