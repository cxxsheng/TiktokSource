package com.ss.android.ugc.aweme.compliance.protection.timingclose.ab;

import X.C778330UYi;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("timing_close_switch_config")
/* loaded from: classes13.dex */
public final class TimingClosePlayActionAB {

    @Group(isDefault = true, value = "默认配置")
    public static final C778330UYi LIZ = new C778330UYi(true, true);
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(432));
        LIZIZ = lazy;
        LIZJ = ((C778330UYi) lazy.getValue()).LIZIZ();
        LIZLLL = ((C778330UYi) lazy.getValue()).LIZ();
    }
}
