package com.bytedance.android.shopping.mall.feed.jsb;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallPreloadResourceHelper {
    public static Function6<? super String, ? super String, ? super String, ? super Integer, ? super Integer, ? super Function1<? super ConcurrentHashMap<String, Object>, Unit>, Unit> LIZ = (ECMallPreloadResourceHelper$preLoadImageResource$1) new Function6<String, String, String, Integer, Integer, Function1<? super ConcurrentHashMap<String, Object>, ? extends Unit>, Unit>() { // from class: com.bytedance.android.shopping.mall.feed.jsb.ECMallPreloadResourceHelper$preLoadImageResource$1
        @Override // kotlin.jvm.functions.Function6
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3, Integer num, Integer num2, Function1<? super ConcurrentHashMap<String, Object>, ? extends Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "<unused var>");
            AFLambdaS311S0000000_14.get$arr$(252);
            return Unit.INSTANCE;
        }
    };
    public static final AtomicInteger LIZIZ = new AtomicInteger(0);
    public static final AtomicInteger LIZJ = new AtomicInteger(1);
    public static final AtomicReference<String> LIZLLL = new AtomicReference<>("success: all preload success");
    public static final ConcurrentHashMap<String, Object> LJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Object> LJFF = new ConcurrentHashMap<>();
    public static final ConcurrentLinkedQueue<ConcurrentHashMap<String, Object>> LJI = new ConcurrentLinkedQueue<>();
}
