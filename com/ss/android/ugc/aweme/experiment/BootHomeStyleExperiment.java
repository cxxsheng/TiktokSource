package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

@ABKey("boot_home_style_config")
/* loaded from: classes44.dex */
public final class BootHomeStyleExperiment {

    @Group(isDefault = true, value = "默认配置")
    public static final HomeStyleConfig LIZ = new HomeStyleConfig(null, 2000, 0, 0, 1000, false, false, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(100));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(99));

    public static List LIZIZ() {
        return LIZJ().getStyles();
    }

    public static HomeStyleConfig LIZJ() {
        return (HomeStyleConfig) LIZIZ.getValue();
    }

    public static BusinessStyleConfig LIZ(String business) {
        Intrinsics.checkNotNullParameter(business, "business");
        return (BusinessStyleConfig) ((Map) LIZJ.getValue()).get(business);
    }
}
