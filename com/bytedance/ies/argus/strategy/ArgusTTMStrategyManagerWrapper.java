package com.bytedance.ies.argus.strategy;

import com.bytedance.ies.argus.strategy.provider.ttm.ITTMStrategyManager;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class ArgusTTMStrategyManagerWrapper {
    public static final Lazy<ArgusTTMStrategyManagerWrapper> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(148));
    public static final String LIZLLL = "TTMStrategyManagerWrapper";
    public final CopyOnWriteArrayList<Function0<Unit>> LIZ = new CopyOnWriteArrayList<>();
    public ITTMStrategyManager LIZIZ;
}
