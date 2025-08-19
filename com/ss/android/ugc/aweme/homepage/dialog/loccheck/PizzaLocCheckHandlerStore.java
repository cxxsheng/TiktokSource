package com.ss.android.ugc.aweme.homepage.dialog.loccheck;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes.dex */
public final class PizzaLocCheckHandlerStore {
    public static final Lazy<Map<String, Class<IPizzaLocCheckHandler>>> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Map<String, ? extends Class<IPizzaLocCheckHandler>>>() { // from class: com.ss.android.ugc.aweme.homepage.dialog.loccheck.PizzaLocCheckHandlerStore$Companion$providerClass$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Class<IPizzaLocCheckHandler>> invoke() {
            ServiceManager.get();
            Set<IPizzaLocCheckHandler> setCom_ss_android_ugc_aweme_popview_pizza_IPizzaLocCheckHandler = MonsterSingleTon.com_ss_android_ugc_aweme_popview_pizza_IPizzaLocCheckHandler(false);
            Intrinsics.checkExpressionValueIsNotNull(setCom_ss_android_ugc_aweme_popview_pizza_IPizzaLocCheckHandler, "ServiceManager.get().getServices(T::class.java)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setCom_ss_android_ugc_aweme_popview_pizza_IPizzaLocCheckHandler, 10)), 16));
            for (IPizzaLocCheckHandler iPizzaLocCheckHandler : setCom_ss_android_ugc_aweme_popview_pizza_IPizzaLocCheckHandler) {
                Pair pair = TuplesKt.to(iPizzaLocCheckHandler.LIZIZ(), iPizzaLocCheckHandler.getClass());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }
    });
    public final ConcurrentHashMap<String, IPizzaLocCheckHandler> LIZ = new ConcurrentHashMap<>();
}
