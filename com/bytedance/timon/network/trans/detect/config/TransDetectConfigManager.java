package com.bytedance.timon.network.trans.detect.config;

import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class TransDetectConfigManager {
    public static boolean LIZ;
    public static int LIZIZ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static int LIZJ = 2;
    public static List<String> LJI = CollectionsKt__CollectionsKt.emptyList();
    public static List<String> LJII = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(320));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(321));

    public static CopyOnWriteArraySet LIZ() {
        return (CopyOnWriteArraySet) LJIIIIZZ.getValue();
    }
}
