package com.bytedance.ies.ugc.aweme.dito;

import X.C1909780zgj;
import X.C1912440zl1;
import X.InterfaceC1912460zl3;
import com.bytedance.ies.ugc.aweme.dito.settings.DitoSettings;
import com.google.gson.Gson;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class Dito {
    public static C1912440zl1 LJ;
    public static final Dito LIZ = new Dito();
    public static final C1909780zgj LIZIZ = new C1909780zgj();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(123));
    public static volatile boolean LIZLLL = true;
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS335S0000000_37.get$arr$(BuildConfig.VERSION_CODE));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(117));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(122));

    public static Gson LIZIZ() {
        return (Gson) LJI.getValue();
    }

    public static C1912440zl1 LIZ() {
        if (LIZLLL) {
            return (C1912440zl1) LJFF.getValue();
        }
        C1912440zl1 c1912440zl1 = LJ;
        if (c1912440zl1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            return null;
        }
        return c1912440zl1;
    }

    public static DitoSettings LIZJ() {
        DitoSettings ditoSettingsLIZ;
        InterfaceC1912460zl3 interfaceC1912460zl3 = (InterfaceC1912460zl3) LIZ().LIZ(InterfaceC1912460zl3.class);
        if (interfaceC1912460zl3 == null || (ditoSettingsLIZ = interfaceC1912460zl3.LIZ()) == null) {
            return (DitoSettings) LIZJ.getValue();
        }
        return ditoSettingsLIZ;
    }
}
