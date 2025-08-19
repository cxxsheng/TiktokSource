package com.ss.android.ugc.aweme.homepage.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("hp_grey_mode_move_to_hamb")
/* loaded from: classes12.dex */
public final class HomeGrayConfigMigrateExp {
    public static final HomeGrayConfigMigrateExp INSTANCE = new HomeGrayConfigMigrateExp();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(554));

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
