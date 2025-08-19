package com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.monitor;

import X.InterfaceC20134313jW;
import Y.AConsumerS127S0100000_40;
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
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes36.dex */
public final class OfflineModeBlockMonitor {
    public static long LIZ;
    public static int LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(353));
    public static Disposable LIZLLL;
    public static String LJ;

    public static void LIZ(String str, InterfaceC20134313jW interfaceC20134313jW) {
        Disposable disposable = LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        LIZLLL = ((Observable) LIZJ.getValue()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS165S1100000_40(str, interfaceC20134313jW, 14), 27));
    }

    public static void LIZIZ(String str, long j, InterfaceC20134313jW longBlockListener) {
        Intrinsics.checkNotNullParameter(longBlockListener, "longBlockListener");
        long j2 = LIZ + j;
        LIZ = j2;
        if (j2 >= 3) {
            String str2 = LJ;
            if (str2 != null && str != null && StringsKt__StringsJVMKt.equals$default(str2, str, false, 2, null)) {
                Disposable disposable = LIZLLL;
                if (disposable != null) {
                    disposable.dispose();
                    return;
                }
                return;
            }
            Disposable disposable2 = LIZLLL;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            longBlockListener.LJFF(BlockType.BlockTimeOutOfRange, true);
        }
    }
}
