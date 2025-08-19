package com.ss.android.ugc.aweme.abtest.bean;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("luna_8_elements_v2")
/* loaded from: classes35.dex */
public final class DownloadComplianceKeysChangeAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(327));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
