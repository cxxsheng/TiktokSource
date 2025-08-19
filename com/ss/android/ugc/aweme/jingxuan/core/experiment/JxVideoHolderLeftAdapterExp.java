package com.ss.android.ugc.aweme.jingxuan.core.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("jx_player_left_adapter_enable")
/* loaded from: classes18.dex */
public final class JxVideoHolderLeftAdapterExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(543));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(636));

    public static boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static boolean LIZ(int i, String str, String str2, String str3) {
        Boolean bool = null;
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            bool = Boolean.FALSE;
        }
        if (LIZIZ() && JxVideoHolderDiffStructExp.LIZ(bool, str, str2, str3)) {
            return true;
        }
        return false;
    }
}
