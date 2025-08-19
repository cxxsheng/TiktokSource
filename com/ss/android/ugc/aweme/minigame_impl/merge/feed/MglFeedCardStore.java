package com.ss.android.ugc.aweme.minigame_impl.merge.feed;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MglFeedCardStore {
    public static InterfaceC1659530tB6 LIZ;
    public static WeakReference<InterfaceC1659530tB6> LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static int LJFF = 1;
    public static final ConcurrentHashMap<String, Pair<Integer, Integer>> LJI = new ConcurrentHashMap<>();
    public static final StringBuilder LJII = new StringBuilder();
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(386));
    public static int LJIIIZ;

    public static InterfaceC1659530tB6 LIZIZ() {
        if (((Boolean) MglFeedCardAb.LIZ.getValue()).booleanValue()) {
            WeakReference<InterfaceC1659530tB6> weakReference = LIZIZ;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return LIZ;
    }

    public static void LIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = LJII;
        sb.append(content);
        sb.append((String) LJIIIIZZ.getValue());
    }

    public static void LIZJ(InterfaceC1659530tB6 interfaceC1659530tB6) {
        if (!((Boolean) MglFeedCardAb.LIZ.getValue()).booleanValue() && !ViewLeakFixV3.LIZ()) {
            LIZ = interfaceC1659530tB6;
        } else {
            if (interfaceC1659530tB6 == null) {
                return;
            }
            LIZIZ = new WeakReference<>(interfaceC1659530tB6);
        }
    }
}
