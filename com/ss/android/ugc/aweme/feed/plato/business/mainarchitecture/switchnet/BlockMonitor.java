package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet;

import X.InterfaceC20134313jW;
import Y.AConsumerS127S0100000_40;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BlockType;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS165S1100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class BlockMonitor {
    public static long LIZ;
    public static int LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(427));
    public static Disposable LIZLLL;

    public static void LIZIZ(long j, InterfaceC20134313jW longBlockListener) {
        Intrinsics.checkNotNullParameter(longBlockListener, "longBlockListener");
        if (System.currentTimeMillis() - LIZ >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            Disposable disposable = LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            longBlockListener.LJFF(BlockType.BlockTimeOutOfRange, true);
        }
    }

    public static void LIZ(String str, InterfaceC20134313jW interfaceC20134313jW) {
        Disposable disposable = LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        LIZLLL = ((Observable) LIZJ.getValue()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS165S1100000_40(str, interfaceC20134313jW, 15), 40));
    }
}
