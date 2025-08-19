package com.ss.android.ugc.aweme.shortvideo.scan.utils;

import Y.ACallableS17S1000000_40;
import bolts.Task;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ScanPitayaUitls {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(745));

    public static void LIZ(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Lazy lazy = LIZ;
        if (!((List) lazy.getValue()).contains(businessName)) {
            ((List) lazy.getValue()).add(businessName);
            Task.callInBackground(new ACallableS17S1000000_40(businessName, 2));
        }
    }
}
