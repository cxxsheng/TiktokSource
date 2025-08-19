package com.bytedance.bdp.app.miniapp.pkg.base;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class PkgAbTestHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(118));

    public static boolean LIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return ((List) LIZ.getValue()).contains(str);
    }
}
