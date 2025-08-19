package com.bytedance.lynx.hybrid;

import X.C1562830qf8;
import X.InterfaceC1563170qfg;
import X.InterfaceC1563750qgc;
import android.app.Application;
import com.bytedance.lynx.hybrid.base.BaseInfoConfig;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class HybridEnvironment {
    public boolean LIZ;
    public Application LIZIZ;
    public final HashMap<String, InterfaceC1563170qfg> LIZJ = new HashMap<>();
    public BaseInfoConfig LIZLLL;
    public InterfaceC1563750qgc LJ;
    public static final C1562830qf8 LJI = new C1562830qf8();
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<HybridEnvironment>() { // from class: com.bytedance.lynx.hybrid.HybridEnvironment$Companion$instance$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HybridEnvironment invoke() {
            return new HybridEnvironment();
        }
    });

    public final Application LIZ() {
        Application application = this.LIZIZ;
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return application;
    }
}
